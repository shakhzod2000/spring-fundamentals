CREATE OR REPLACE FUNCTION findProductsByPrice(
    minPrice DECIMAL(10, 2),
    maxPrice DECIMAL(10, 2)
) 
RETURNS SETOF products AS $$ -- wrapping function with Dollar Quoting
BEGIN -- here begins a Stored Procedure/Function
    RETURN QUERY 
    SELECT id, name, price, category_id, description
    FROM products
    WHERE price BETWEEN minPrice AND maxPrice
    ORDER BY name;
END;
$$ LANGUAGE plpgsql;