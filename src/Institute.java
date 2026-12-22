import java.util.*;
class Institute {
    final String name;
    final String address;

    Institute(String name, String address) {
        this.name = Objects.requireNonNull(name);
        this.address = Objects.requireNonNull(address);
    }
}
