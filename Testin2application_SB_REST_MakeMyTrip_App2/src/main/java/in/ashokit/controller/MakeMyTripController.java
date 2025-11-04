package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;
import in.ashokit.service.MakeMyTripService;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/book")
	public String index() {
		return "index";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(Passenger request,Model model) {
		
		Ticket ticketinfo = service.processTicketBooking(request);
		model.addAttribute("ticket", ticketinfo);
		
		return "success";
	}

}
