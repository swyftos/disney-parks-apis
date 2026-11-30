package cb0;

import bb0.t;
import na0.v;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final a a;

    private b(a aVar) {
        this.a = aVar;
    }

    public static b a(byte[] bArr, v vVar) {
        if (vVar != null) {
            return new b(a.a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static b b(int i) {
        return new b(a.a(t.a(i)));
    }

    public int c() {
        return this.a.c();
    }

    public byte[] d(v vVar) {
        if (vVar != null) {
            return this.a.d();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
