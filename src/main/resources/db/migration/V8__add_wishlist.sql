CREATE TABLE wishlist
(
    product_id BIGINT NOT NULL,
    user_id    BIGINT NOT NULL,
    CONSTRAINT pk_wishlist PRIMARY KEY (product_id, user_id)
);

ALTER TABLE wishlist
    ADD CONSTRAINT fk_wishlist_on_product FOREIGN KEY (product_id) REFERENCES products (id);

ALTER TABLE wishlist
    ADD CONSTRAINT fk_wishlist_on_user FOREIGN KEY (user_id) REFERENCES users (id);

ALTER TABLE users
    ALTER COLUMN email DROP NOT NULL;

ALTER TABLE users
    ALTER COLUMN name DROP NOT NULL;

ALTER TABLE users
    ALTER COLUMN password DROP NOT NULL;

ALTER TABLE user_tags
    DROP COLUMN tag_id;

ALTER TABLE user_tags
    ADD tag_id BIGINT NOT NULL PRIMARY KEY;

ALTER TABLE user_tags
    ADD CONSTRAINT fk_user_tags_on_tag FOREIGN KEY (tag_id) REFERENCES tags (id);