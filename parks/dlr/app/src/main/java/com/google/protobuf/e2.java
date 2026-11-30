package com.google.protobuf;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class e2 implements i1 {
    private final k1 a;
    private final String b;
    private final Object[] c;
    private final int d;

    e2(k1 k1Var, String str, Object[] objArr) {
        this.a = k1Var;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.protobuf.i1
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.protobuf.i1
    public k1 b() {
        return this.a;
    }

    @Override // com.google.protobuf.i1
    public a2 c() {
        int i = this.d;
        if ((i & 1) != 0) {
            return a2.PROTO2;
        }
        return (i & 4) == 4 ? a2.EDITIONS : a2.PROTO3;
    }

    Object[] d() {
        return this.c;
    }

    String e() {
        return this.b;
    }
}
