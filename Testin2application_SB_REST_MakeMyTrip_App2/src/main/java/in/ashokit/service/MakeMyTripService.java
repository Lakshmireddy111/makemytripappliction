package in.ashokit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;

@Service
public class MakeMyTripService {
	
	private static final String IRCTC_ENDPOINT = "http://3.110.101.161:8080/ticket";
	
	public Ticket processTicketBooking(Passenger passenger) {
		RestTemplate rt = new RestTemplate();
            
		ResponseEntity<Ticket> responseEntity = rt.postForEntity(IRCTC_ENDPOINT, passenger, Ticket.class);
		
		int statusCode = responseEntity.getStatusCodeValue();
		
		if(statusCode == 200) {
			Ticket ticket = responseEntity.getBody();
			return ticket;
		}
		return null;
	}

}
