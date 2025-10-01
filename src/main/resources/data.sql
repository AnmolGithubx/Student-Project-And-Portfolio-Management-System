-- Insert admin account with encrypted password
INSERT INTO admin_table (admin_username, admin_password) 
VALUES ('admin', '$2a$10$G6KxR5p39cJcg15UrXKi3OUQoweJK62bZu9fKNCgZg7KlnO5rwkqm')
ON DUPLICATE KEY UPDATE admin_username=admin_username;
