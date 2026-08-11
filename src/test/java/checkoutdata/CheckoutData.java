package checkoutdata;

import lombok.Getter;

@Getter
public class CheckoutData {
    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public CheckoutData(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

}
