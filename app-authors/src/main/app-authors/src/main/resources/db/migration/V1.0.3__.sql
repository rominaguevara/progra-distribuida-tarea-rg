ALTER TABLE inventory
DROP
CONSTRAINT fk_inventory_on_book_isbn;

DROP TABLE books CASCADE;

DROP TABLE inventory CASCADE;