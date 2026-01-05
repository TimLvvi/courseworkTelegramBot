package pro.sky.telegrambot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.service.NotificationTaskService;

import javax.annotation.PostConstruct;
import java.util.List;

@Service
public class TelegramBotUpdatesListener implements UpdatesListener {

    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);

    @Autowired
    private NotificationTaskService notificationTaskService;

    @Autowired
    private TelegramBot telegramBot;

    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }

    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            logger.info("Processing update: {}", update);


            if (update.message() == null || update.message().text() == null) {
                logger.info("Skipping update - no message or text");
                return;
            }

            String messageText = update.message().text();
            Long chatId = update.message().chat().id();

            if (messageText.equals("/start")) {
                String welcomeMessage = "Добро пожаловать";
                SendMessage message = new SendMessage(chatId, welcomeMessage);
                telegramBot.execute(message);
            } else {
                boolean saved = notificationTaskService.saved(chatId, messageText);
                    if (saved) {
                        telegramBot.execute(new SendMessage(chatId,"Напоминание создано"));
                    } else {
                        telegramBot.execute(new SendMessage(chatId,"Неверный формат"));
                    }
            }


        });
        return UpdatesListener.CONFIRMED_UPDATES_ALL;
    }

}
