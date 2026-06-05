import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {

    @Test
    public void shouldRemoveExistingProduct() {
        // Создаём репозиторий и добавляем товары
        ShopRepository repo = new ShopRepository();
        Product p1 = new Product(1, "Хлеб", 50);
        Product p2 = new Product(2, "Молоко", 80);

        repo.add(p1);
        repo.add(p2);

        // Проверяем, что товары есть (сравниваем длины массивов)
        Assertions.assertEquals(2, repo.findAll().length);

        // Удаляем существующий товар
        repo.remove(1);

        // ✅ Проверяем результат: длина массива уменьшилась
        Assertions.assertEquals(1, repo.findAll().length);

        // ✅ Если нужно сравнить содержимое массива — используем assertArrayEquals
        Product[] expected = {p2};
        Product[] actual = repo.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowNotFoundExceptionWhenRemovingNonExisting() {
        // Создаём репозиторий с одним товаром
        ShopRepository repo = new ShopRepository();
        repo.add(new Product(1, "Хлеб", 50));

        // Пытаемся удалить товар, которого нет (id=999)
        // Ожидаем, что будет выброшено NotFoundException
        NotFoundException exception = Assertions.assertThrows(
                NotFoundException.class,
                () -> repo.remove(999)
        );

        // Проверяем текст сообщения исключения
        Assertions.assertEquals("Element with id: 999 not found", exception.getMessage());
    }
}