CREATE TABLE store.categories (
    id SMALLSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE store.products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    category_id SMALLINT NOT NULL,
    
    CONSTRAINT fk_products_categories 
        FOREIGN KEY (category_id) REFERENCES store.categories(id)
);

