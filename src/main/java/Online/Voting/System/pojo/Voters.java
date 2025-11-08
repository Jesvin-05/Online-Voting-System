package Online.Voting.System.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Voters {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String CandidateName;
	private String emailId;
	private String VotersID;
	private String Password;
	private boolean hasvoted = false;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCandidateName() {
		return CandidateName;
	}
	public void setCandidateName(String candidateName) {
		CandidateName = candidateName;
	}
	public String getemailId() {
		return emailId;
	}
	public void setEmailId(String gmailId) {
		emailId = gmailId;
	}
	public String getVotersID() {
		return VotersID;
	}
	public void setVotersID(String votersID) {
		VotersID = votersID;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
	public boolean isHasvoted() {
		return hasvoted;
	}
	public void setHasvoted(boolean hasvoted) {
		this.hasvoted = hasvoted;
	}
	
	
}

