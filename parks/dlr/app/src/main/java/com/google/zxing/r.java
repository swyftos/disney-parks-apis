package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class r {
    private final String a;
    private final byte[] b;
    private final int c;
    private t[] d;
    private final a e;
    private Map<s, Object> f;
    private final long g;

    public r(String str, byte[] bArr, t[] tVarArr, a aVar) {
        this(str, bArr, tVarArr, aVar, System.currentTimeMillis());
    }

    public void a(t[] tVarArr) {
        t[] tVarArr2 = this.d;
        if (tVarArr2 == null) {
            this.d = tVarArr;
            return;
        }
        if (tVarArr == null || tVarArr.length <= 0) {
            return;
        }
        t[] tVarArr3 = new t[tVarArr2.length + tVarArr.length];
        System.arraycopy(tVarArr2, 0, tVarArr3, 0, tVarArr2.length);
        System.arraycopy(tVarArr, 0, tVarArr3, tVarArr2.length, tVarArr.length);
        this.d = tVarArr3;
    }

    public a b() {
        return this.e;
    }

    public byte[] c() {
        return this.b;
    }

    public Map<s, Object> d() {
        return this.f;
    }

    public t[] e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public long g() {
        return this.g;
    }

    public void h(Map<s, Object> map) {
        if (map != null) {
            Map<s, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void i(s sVar, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(s.class);
        }
        this.f.put(sVar, obj);
    }

    public String toString() {
        return this.a;
    }

    public r(String str, byte[] bArr, t[] tVarArr, a aVar, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, tVarArr, aVar, j);
    }

    public r(String str, byte[] bArr, int i, t[] tVarArr, a aVar, long j) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = tVarArr;
        this.e = aVar;
        this.f = null;
        this.g = j;
    }
}
