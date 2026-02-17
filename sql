CREATE TABLE messages (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sender VARCHAR(50),
    receiver VARCHAR(50),
    content TEXT,
    timestamp DATETIME,
    status VARCHAR(20)
);