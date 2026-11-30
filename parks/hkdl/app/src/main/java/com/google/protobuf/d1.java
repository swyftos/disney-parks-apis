package com.google.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class d1 implements o0 {
    private final q0 a;
    private final String b;
    private final Object[] c;
    private final int d;

    d1(q0 q0Var, String str, Object[] objArr) {
        this.a = q0Var;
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

    @Override // com.google.protobuf.o0
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.protobuf.o0
    public q0 b() {
        return this.a;
    }

    @Override // com.google.protobuf.o0
    public a1 c() {
        return (this.d & 1) == 1 ? a1.PROTO2 : a1.PROTO3;
    }

    Object[] d() {
        return this.c;
    }

    String e() {
        return this.b;
    }
}
