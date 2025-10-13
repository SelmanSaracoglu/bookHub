

-- AUTHORS (sade)
CREATE TABLE IF NOT EXISTS authors (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(200) NOT NULL,
  bio TEXT NULL,
  birth_date DATE NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE INDEX idx_authors_name ON authors(name);

-- BOOKS (<=10 alan)
CREATE TABLE IF NOT EXISTS books (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  isbn VARCHAR(20) UNIQUE,
  description TEXT NULL,
  publication_date DATE NULL,
  price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  pages INT NULL,
  status ENUM('DRAFT','ACTIVE','ARCHIVED') NOT NULL DEFAULT 'DRAFT',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE INDEX idx_books_title ON books(title);
CREATE INDEX idx_books_status ON books(status);

-- BOOK_AUTHORS (N:N)
CREATE TABLE IF NOT EXISTS book_authors (
  book_id BIGINT NOT NULL,
  author_id BIGINT NOT NULL,
  PRIMARY KEY (book_id, author_id),
  CONSTRAINT fk_book_authors_book   FOREIGN KEY (book_id) REFERENCES books(id),
  CONSTRAINT fk_book_authors_author FOREIGN KEY (author_id) REFERENCES authors(id)
) ENGINE=InnoDB;
CREATE INDEX idx_book_authors_author ON book_authors(author_id);
