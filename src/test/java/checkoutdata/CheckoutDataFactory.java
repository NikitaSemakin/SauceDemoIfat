package checkoutdata;

public class CheckoutDataFactory {
    public static CheckoutData validData() {
        return new CheckoutData(
                "Nikita",
                "Semakin",
                "426000"
        );
    }
}
