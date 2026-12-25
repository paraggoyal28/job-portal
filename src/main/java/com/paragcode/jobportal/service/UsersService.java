package com.paragcode.jobportal.service;

import com.paragcode.jobportal.entity.JobSeekerProfile;
import com.paragcode.jobportal.entity.RecruiterProfile;
import com.paragcode.jobportal.entity.Users;
import com.paragcode.jobportal.repository.JobSeekerProfileRepository;
import com.paragcode.jobportal.repository.RecruiterProfileRepository;
import com.paragcode.jobportal.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class UsersService {
  private final UsersRepository usersRepository;
  private final JobSeekerProfileRepository jobSeekerProfileRepository;
  private final RecruiterProfileRepository recruiterProfileRepository;

  @Autowired
  public UsersService(UsersRepository usersRepository,
					  JobSeekerProfileRepository jobSeekerProfileRepository,
					  RecruiterProfileRepository recruiterProfileRepository) {
    this.usersRepository = usersRepository;
	this.jobSeekerProfileRepository = jobSeekerProfileRepository;
	this.recruiterProfileRepository = recruiterProfileRepository;
  }

  public Users addNew(Users users) {
    users.setActive(true);
	users.setRegistrationDate(new Date(System.currentTimeMillis()));
	Users savedUser = usersRepository.save(users);
	int userTypeId = savedUser.getUserTypeId().getUserTypeId();
	if (userTypeId == 1) {
		// Recruiter user
		recruiterProfileRepository.save(new RecruiterProfile(savedUser));
	} else {
		jobSeekerProfileRepository.save(new JobSeekerProfile(savedUser));
	}

	return savedUser;
  }

  public Optional<Users> getUserByEmail(String email) {
	  return usersRepository.findByEmail(email);
  }

}
