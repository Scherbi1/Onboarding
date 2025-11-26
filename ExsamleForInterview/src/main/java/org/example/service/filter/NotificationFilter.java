package org.example.service.filter;

import lombok.extern.slf4j.Slf4j;
import org.example.entity.Notification;
import org.example.entity.User;
import org.example.service.NotificationHistoryService;
import org.example.service.UserSettingsService;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class NotificationFilter {
    UserSettingsService userSettingsService;
    NotificationHistoryService notificationHistoryService;

    public List<Notification> filter(Long senderId, List<Notification> msgs) {
        if(msgs.isEmpty()){
            log.info("Пришел пустой список");
            return new ArrayList<>();
        }

        List<Notification> resultsAfterTypeNotification = filtersForTypeNotification(msgs);

        List<Notification> resultsAfterFiltersForBlocked = filtersForBlocked(resultsAfterTypeNotification, senderId);

        List<Notification> result = filtersForHistory(resultsAfterFiltersForBlocked);
        log.info("Список отправлен  в сервис отправки! количество - {}", result.size());
        return result;
    }

    //TODO можно использовать один метод и передавать сразу лямду и лист
    private List<Notification> filtersForTypeNotification(List<Notification> notifications) {
        List<Notification> results = new ArrayList<>();

        notifications.forEach(notification -> {
            User user = userSettingsService.findById(notification.getUserId());
            if (user.getAllowedTypeNotification().contains(notification.getTypeNotification())) {
                results.add(notification);
            }
        });
        return results;
    }

    private List<Notification> filtersForBlocked(List<Notification> notifications, Long senderId) {
        List<Notification> results = new ArrayList<>();

        notifications.forEach(notification -> {
            User user = userSettingsService.findById(notification.getUserId());

            if (!user.getBlockedUserId().contains(senderId)) {
                results.add(notification);
            }
        });
        return results;
    }


    private List<Notification> filtersForHistory(List<Notification> notifications) {
        List<Notification> results = new ArrayList<>();

        notifications.forEach(notification -> {
            List<Long> history = notificationHistoryService.getHistoryByUserIdFor24History(notification.getUserId());
            if (!history.contains(notification.getUserId())) {
                results.add(notification);
            }
        });

        return results;
    }

}
