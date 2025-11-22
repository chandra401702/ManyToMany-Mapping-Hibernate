package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Subjects {
	
	@Id
	private int SubId;
	private String SubName;
	
	
	public int getSubId() {
		return SubId;
	}
	public void setSubId(int subId) {
		SubId = subId;
	}
	public String getSubName() {
		return SubName;
	}
	public void setSubName(String subName) {
		SubName = subName;
	}

}
