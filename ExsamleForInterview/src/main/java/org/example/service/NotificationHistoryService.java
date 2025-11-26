package org.example.service;

import java.util.List;

public interface NotificationHistoryService {

    List<Long> getHistoryByUserIdFor24History(Long userId);
}
