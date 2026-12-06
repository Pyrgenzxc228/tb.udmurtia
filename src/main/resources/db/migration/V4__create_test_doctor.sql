-- Создаем тестовый куст и район (если их нет)
INSERT INTO cluster (name) VALUES ('МПТД') ON CONFLICT DO NOTHING;
INSERT INTO district (name, cluster_id) VALUES ('г. Можга', (SELECT id FROM cluster WHERE name = 'МПТД' LIMIT 1));

-- Создаем врача с паролем "doctor"
INSERT INTO app_user (username, password_hash, full_name, role, district_id)
VALUES ('doctor', '$2a$10$8.unVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'Врач Иванов', 'DOCTOR', (SELECT id FROM district WHERE name = 'г. Можга' LIMIT 1));