package pro.sky.telegrambot.service;


import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.RepositoryNotificationTask;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class NotificationTaskService {

    private static final Pattern PATTERN = Pattern.compile("(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})\\s+(.+)");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final RepositoryNotificationTask repositoryNotificationTask;

    public NotificationTaskService(RepositoryNotificationTask repositoryNotificationTask) {
        this.repositoryNotificationTask = repositoryNotificationTask;
    }


    public boolean saved(Long chatId, String messageText) {
        Matcher matcher = PATTERN.matcher(messageText);

        if (matcher.matches()) {
            try {
                String dateTimeString = matcher.group(1);
                String taskText = matcher.group(2);

                LocalDateTime dateTime = LocalDateTime.parse(dateTimeString, FORMATTER);

                NotificationTask task = new NotificationTask(chatId, taskText, dateTime);
                repositoryNotificationTask.save(task);
                return true;

            } catch (Exception e) {
                return false;
            }
        }
        return false;

    }


}
