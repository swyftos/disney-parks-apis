package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class e1 implements q0 {
    private final s0 a;
    private final String b;
    private final Object[] c;
    private final int d;

    e1(s0 s0Var, String str, Object[] objArr) {
        this.a = s0Var;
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

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public s0 b() {
        return this.a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public b1 c() {
        int i = this.d;
        if ((i & 1) != 0) {
            return b1.PROTO2;
        }
        return (i & 4) == 4 ? b1.EDITIONS : b1.PROTO3;
    }

    Object[] d() {
        return this.c;
    }

    String e() {
        return this.b;
    }
}
