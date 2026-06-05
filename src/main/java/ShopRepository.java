public class ShopRepository {
    private Product[] products = new Product[0];

    // Вспомогательный метод для добавления в массив
    private Product[] addToArray(Product[] current, Product product) {
        Product[] tmp = new Product[current.length + 1];
        for (int i = 0; i < current.length; i++) {
            tmp[i] = current[i];
        }
        tmp[tmp.length - 1] = product;
        return tmp;
    }

    // Добавление товара
    public void add(Product product) {
        products = addToArray(products, product);
    }

    // Получение всех товаров
    public Product[] findAll() {
        return products;
    }

    // 🔍 НОВЫЙ МЕТОД: поиск товара по ID
    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product; // нашли — возвращаем
            }
        }
        return null; // не нашли — возвращаем null
    }

    // ❌ Удаление товара с проверкой на исключение
    public void remove(int id) {
        // Сначала проверяем: есть ли такой товар?
        if (findById(id) == null) {
            // Если нет — выбрасываем наше исключение
            throw new NotFoundException("Element with id: " + id + " not found");
        }

        // Если товар есть — удаляем (старая логика)
        Product[] tmp = new Product[products.length - 1];
        int copyToIndex = 0;
        for (Product product : products) {
            if (product.getId() != id) {
                tmp[copyToIndex] = product;
                copyToIndex++;
            }
        }
        products = tmp;
    }
}