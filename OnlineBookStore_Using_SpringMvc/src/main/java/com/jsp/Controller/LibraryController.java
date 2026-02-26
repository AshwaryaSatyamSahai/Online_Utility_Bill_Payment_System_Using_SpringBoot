package com.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.Dao.BookDao;
import com.jsp.Dao.OrderDao;
import com.jsp.Dao.UserDao;
import com.jsp.Dto.Book;
import com.jsp.Dto.User;

@Controller
public class LibraryController {

	@Autowired
	BookDao bookDao;

	@Autowired
	UserDao userDao;

	@Autowired
	OrderDao orderDao;

	// to get Register.jsp file
	@GetMapping("/register")
	public String showRegisterPage() {
		return "register";
	}

	// to save user
	@PostMapping("/create")
	public String registerUser(@ModelAttribute User user) {
		userDao.saveUser(user);
		return "redirect:/login";
	}

	// to get login.jsp file
	@GetMapping("/login")
	public String showLoginPage() {
		return "login";
	}

	// to verify login credentials
	@PostMapping("/loginhere")
	public String loginUser(@RequestParam String email, @RequestParam String password, HttpSession session,
			HttpServletRequest request) {

		User user = userDao.findUserByEmailAndPassword(email, password);
		if (user != null) {
			session.setAttribute("user", user);
			return "home";
		} else {
			request.setAttribute("error", "INCORRECT USERNAME OR PASSWORD...!");
			return "login";
		}
	}

	// to search for a book
	@GetMapping("/search")
	public String searchBook(@RequestParam String title, Model model) {

		List<Book> books = bookDao.getBookByTitle(title);
		model.addAttribute("books", books);
		return "home";
	}

	// // to add the book to the cart of the user who is logged in
	@PostMapping("/addToCart")
	public String addToCart(@RequestParam int bookid, HttpSession session) {

		// first , get the object of user who is logged in currently.
		// so , getting the logged in user object from current session.
		User loggedUser = (User) session.getAttribute("user");

		// based on book id , getting the book from DB which should be added to cart
		Book book = bookDao.getBookById(bookid);

		// here , we will check if the users cart(book list) exists or not
		if (loggedUser.getCart() == null) {
			// if not , then we are creating a new list(new cart) and setting it to the user
			loggedUser.setCart(new ArrayList<Book>());
			// so now, the logged in user has a cart to which we can add books.
		}
		// getting the cart for this user and adding the book to that cart.
		loggedUser.getCart().add(book);

		// finally , merge the updated user object into DB.
		userDao.updateLoggedInUser(loggedUser);

		return "home";
	}

	// to get cart.jsp page
	@GetMapping("/cart")
	public String getCart() {
		return "cart";
	}
	
	// to get home.jsp page
	@GetMapping("/home")
	public String getHome() {
		return "home";
	}
}
















