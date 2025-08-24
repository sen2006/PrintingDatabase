package PrinterDatabase;

import java.util.function.Supplier;

public class Util {
    public static <T> T make(Supplier<T> supplier) {
        return supplier.get();
    }
}
