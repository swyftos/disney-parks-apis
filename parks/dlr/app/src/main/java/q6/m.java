package q6;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface m {

    public static class a extends IOException {
        public final int a;

        public a(Throwable th2, int i) {
            super(th2);
            this.a = i;
        }
    }

    static void b(m mVar, m mVar2) {
        if (mVar == mVar2) {
            return;
        }
        if (mVar2 != null) {
            mVar2.a(null);
        }
        if (mVar != null) {
            mVar.c(null);
        }
    }

    void a(t.a aVar);

    void c(t.a aVar);

    k6.b getCryptoConfig();

    a getError();

    UUID getSchemeUuid();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }

    Map<String, String> queryKeyStatus();

    boolean requiresSecureDecoder(String str);
}
