package service;

import model.PollResult;

public interface ResultStorageService {
    void save(PollResult result);
}