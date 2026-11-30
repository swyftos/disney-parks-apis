package vd0;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q {
    private final String a;
    private final byte[] b;
    private final int c;
    private s[] d;
    private final a e;
    private Map<r, Object> f;
    private final long g;

    public q(String str, byte[] bArr, s[] sVarArr, a aVar) {
        this(str, bArr, sVarArr, aVar, System.currentTimeMillis());
    }

    public void a(s[] sVarArr) {
        s[] sVarArr2 = this.d;
        if (sVarArr2 == null) {
            this.d = sVarArr;
            return;
        }
        if (sVarArr == null || sVarArr.length <= 0) {
            return;
        }
        s[] sVarArr3 = new s[sVarArr2.length + sVarArr.length];
        System.arraycopy(sVarArr2, 0, sVarArr3, 0, sVarArr2.length);
        System.arraycopy(sVarArr, 0, sVarArr3, sVarArr2.length, sVarArr.length);
        this.d = sVarArr3;
    }

    public a b() {
        return this.e;
    }

    public byte[] c() {
        return this.b;
    }

    public Map<r, Object> d() {
        return this.f;
    }

    public s[] e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public void g(Map<r, Object> map) {
        if (map != null) {
            Map<r, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void h(r rVar, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(r.class);
        }
        this.f.put(rVar, obj);
    }

    public String toString() {
        return this.a;
    }

    public q(String str, byte[] bArr, s[] sVarArr, a aVar, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, sVarArr, aVar, j);
    }

    public q(String str, byte[] bArr, int i, s[] sVarArr, a aVar, long j) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = sVarArr;
        this.e = aVar;
        this.f = null;
        this.g = j;
    }
}
