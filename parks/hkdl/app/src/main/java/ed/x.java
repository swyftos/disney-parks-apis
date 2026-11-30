package ed;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class x {
    private final String a;
    private final r b;
    private final byte[] c;
    private final Map<String, String> d;
    private final int e;
    private final int f;

    public x(String str, r rVar, byte[] bArr, Map<String, String> map, int i, int i2) {
        this.b = rVar;
        this.c = bArr;
        this.a = str;
        this.d = map;
        this.e = i;
        this.f = i2;
    }

    public byte[] a() {
        return this.c;
    }

    public int b() {
        return this.e;
    }

    public Map<String, String> c() {
        return this.d;
    }

    public r d() {
        return this.b;
    }

    public int e() {
        return this.f;
    }

    public String f() {
        return this.a;
    }
}
