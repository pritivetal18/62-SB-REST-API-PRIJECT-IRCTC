package com.cjc.app.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;

import lombok.Data;

@Data
@Entity
public class Ticket {

	@Id
	@SequenceGenerator(sequenceName = "ticket_sequence", initialValue = 5001, name = "tic_sequence", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tic_sequence")
	private Integer id;

	private String fullName;

	private Long mobilNo;

	private String emailId;

	private Integer age;

	private String gender;

	private Long adharNo;

	private String trainName;

	private Integer trainNumber;

	private String source;

	private String destination;

	private Double cost;

	private String pnrNo;

}
