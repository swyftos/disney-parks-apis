package q6;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class z implements m {
    private final m.a a;

    public z(m.a aVar) {
        this.a = (m.a) com.google.common.base.s.s(aVar);
    }

    @Override // q6.m
    public void a(t.a aVar) {
    }

    @Override // q6.m
    public void c(t.a aVar) {
    }

    @Override // q6.m
    public k6.b getCryptoConfig() {
        return null;
    }

    @Override // q6.m
    public m.a getError() {
        return this.a;
    }

    @Override // q6.m
    public final UUID getSchemeUuid() {
        return e6.f.a;
    }

    @Override // q6.m
    public int getState() {
        return 1;
    }

    @Override // q6.m
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // q6.m
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // q6.m
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
