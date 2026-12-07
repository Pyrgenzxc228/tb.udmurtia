-- Привязываем тестового врача к Ижевску (3 участок)
UPDATE app_user
SET district_id = (SELECT id FROM district WHERE name = '3 участок' LIMIT 1)
WHERE username = 'doctor';