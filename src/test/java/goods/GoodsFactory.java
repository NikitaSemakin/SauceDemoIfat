package goods;

import java.util.List;

public class GoodsFactory {
    public static List<String> getDefaultGoods() {
        return List.of(
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Bike Light",
                "Sauce Labs Fleece Jacket"
        );
    }
}
