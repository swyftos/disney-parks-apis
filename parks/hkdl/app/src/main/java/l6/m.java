package l6;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface m {

    public static class a extends IOException {
        public final int a;

        public a(Throwable th2, int i) {
            super(th2);
            this.a = i;
        }
    }

    static void e(m mVar, m mVar2) {
        if (mVar == mVar2) {
            return;
        }
        if (mVar2 != null) {
            mVar2.g(null);
        }
        if (mVar != null) {
            mVar.b(null);
        }
    }

    default boolean a() {
        return false;
    }

    void b(t.a aVar);

    e6.b c();

    Map<String, String> d();

    UUID f();

    void g(t.a aVar);

    a getError();

    int getState();

    boolean h(String str);
}
