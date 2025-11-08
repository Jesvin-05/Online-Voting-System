package Online.Voting.System.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Online.Voting.System.DAO.VoteRepository;
import Online.Voting.System.DAO.VotersRepository;

import Online.Voting.System.pojo.Vote;
import Online.Voting.System.pojo.Voters;

@Service
public class VotersServices {
	@Autowired
	private VotersRepository votersRepository;
	@Autowired
	private VoteRepository voteRepository;
	public Voters registerVoters(Voters voters) {
		return votersRepository.save(voters);
	}
	@Service
	public class VotersService{
		@Autowired private VotersRepository votersRepository;
		public ResponseEntity<String> login(String emailId, String password) {
	        Voters voter = votersRepository.findByemailId(emailId);

	        if (voter == null) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            		.body("Voters not registered");
	        }
	        if(!voter.getPassword().equals(password)) {
	        	return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	        			.body("Invalid password");
	        }
	        return ResponseEntity.ok("Login Successfull");
	        }
	}
	
	        
	
	
	

	     public String castVote(Long voterId, String password) {
	         Optional<Voters> optionalVoter = votersRepository.findById(voterId);

	         if (optionalVoter.isPresent()) {
	             Voters voter = optionalVoter.get();

	             if (!voter.getPassword().equals(password)) {
	                 return "Invalid voter ID or password!";
	             }

	             if (voter.isHasvoted()) {
	                 return "You have already voted!";
	             }

	             voter.setHasvoted(true);
	             votersRepository.save(voter);

	             return "Vote cast successfully!";
	         } else {
	             return "Voter not found!";
	         }
	     }






		 public ResponseEntity<String> login(String getemailId, String password) {
			// TODO Auto-generated method stub
			return null;
		 }
	 }
		    


