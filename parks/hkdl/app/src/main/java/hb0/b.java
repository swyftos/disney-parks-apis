package hb0;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class b extends h {
    private Integer a;
    private Map b;

    b() {
    }

    @Override // hb0.h
    final h a(int i) {
        this.a = Integer.valueOf(i);
        return this;
    }

    @Override // hb0.h
    final h b(Map map) {
        if (map == null) {
            throw new NullPointerException("Null splitInstallErrorCodeByModule");
        }
        this.b = map;
        return this;
    }

    @Override // hb0.h
    final i c() {
        if (this.b != null) {
            return new e(this.a, this.b, null);
        }
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // hb0.h
    final Map d() {
        Map map = this.b;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
