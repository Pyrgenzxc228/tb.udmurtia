CREATE TABLE audit_log (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL,       -- Кто сделал
    action VARCHAR(50) NOT NULL,          -- Что сделал (CREATE, DELETE, UPDATE)
    entity_type VARCHAR(100) NOT NULL,    -- С чем (Отчет, Пользователь)
    entity_id BIGINT,                     -- ID записи
    details TEXT,                         -- Подробности
    timestamp TIMESTAMP NOT NULL          -- Когда
);