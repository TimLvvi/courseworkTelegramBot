-- liquibase formatted sql

-- changeset tim:1
CREATE TABLE notification_task (
id SERIAL PRIMARY KEY,
chatId INT NOT NULL,
notificationText TEXT NOT NULL,
notificationDateTime TIMESTAMP NOT NULL
);