package com.fakedetection.service;

import com.fakedetection.dto.AddCheckRequest;
import com.fakedetection.dto.UpdateCheckRequest;
import com.fakedetection.entity.Check;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.CheckRepository;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckService {

    private final CheckRepository checkRepository;
    private final UserRepository userRepository;

    public CheckService(
            CheckRepository checkRepository,
            UserRepository userRepository
    ) {
        this.checkRepository = checkRepository;
        this.userRepository = userRepository;
    }

    public List<Check> getChecks() {
        return checkRepository.findAll();
    }

    public Check getCheckById(Integer id) {
        return checkRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Check not found")
                );
    }

    public List<Check> getChecksByUserId(Integer userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        return checkRepository.findByUserId(userId);
    }

    public Check addCheck(AddCheckRequest request) {

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("No user found")
                );

        Check check = new Check();

        check.setUser(user);
        check.setUserInput(request.userInput());
        check.setCheckResult(request.checkResult());

        return checkRepository.save(check);
    }

    public Check updateCheck(
            Integer id,
            UpdateCheckRequest request
    ) {

        Check check = getCheckById(id);

        if (request.userInput() != null) {
            check.setUserInput(request.userInput());
        }

        if (request.checkResult() != null) {
            check.setCheckResult(request.checkResult());
        }

        return checkRepository.save(check);
    }

    public void deleteCheck(Integer id) {
        Check check = getCheckById(id);

        checkRepository.delete(check);
    }
}