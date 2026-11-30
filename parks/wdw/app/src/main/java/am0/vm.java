package am0;

import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes31.dex */
public abstract class vm {
    public static final Random a = new Random();

    public static UUID a() {
        Random random = a;
        return new UUID(random.nextLong(), random.nextLong());
    }
}
