import java.lang.ScopedValue;
// Define a ScopedValue (immutable, thread-safe)
static final ScopedValue<String> NAME = ScopedValue.newInstance();

            public static void main(String[] args) {
                ScopedValue.where(NAME, "Substring Tech")
                        .run(() -> {
                            System.out.println("Hello from " + NAME.get());
                        });
            }

