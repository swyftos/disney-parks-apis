package am0;

import java.util.Objects;

/* JADX INFO: loaded from: classes31.dex */
public interface p4 {
    static qn a() {
        return new qn(ec.a);
    }

    void b();

    static qn a(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new qn(runnable);
    }
}
