package pro.sky.telegrambot.service;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.RepositoryNotificationTask;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class NotificationTaskScheduler {

    private RepositoryNotificationTask repositoryNotificationTask;
    private TelegramBot telegramBot;

    public NotificationTaskScheduler(RepositoryNotificationTask repositoryNotificationTask, TelegramBot telegramBot) {
        this.repositoryNotificationTask = repositoryNotificationTask;
        this.telegramBot = telegramBot;
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendNotifications() {

        LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);


        List<NotificationTask> tasks = repositoryNotificationTask.findByNotificationDateTime(now);
        System.out.println("ddddddddddddddddddddaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"+tasks);

        for (NotificationTask task : tasks) {
            String message = task.getNotificationText();
            SendMessage sendMessage = new SendMessage(task.getChatId(), message);
            telegramBot.execute(sendMessage);
        }
    }
}