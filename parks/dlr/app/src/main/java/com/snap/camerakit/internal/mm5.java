package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mm5 {
    public final fl1 a;
    public final sd b;
    public uw1 c;
    public boolean d;
    public boolean e;
    public int f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public byte[] j;
    public byte[] k;
    public byte[] l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public byte[] p;
    public int q;
    public int r;
    public long s;
    public byte[] t;
    public int u;
    public long v;
    public long w;

    public mm5(fl1 fl1Var) {
        sd sdVar = new sd();
        this.a = fl1Var;
        this.b = sdVar;
    }

    public final void a() {
        if (this.v > 0) {
            System.arraycopy(this.n, 0, this.o, 0, 16);
            this.w = this.v;
        }
        int i = this.u;
        if (i > 0) {
            b(0, i, this.o, this.t);
            this.w += (long) this.u;
        }
        if (this.w > 0) {
            System.arraycopy(this.o, 0, this.m, 0, 16);
        }
    }

    public final void b(int i, int i2, byte[] bArr, byte[] bArr2) {
        while (true) {
            i2--;
            if (i2 < 0) {
                this.b.a(bArr);
                return;
            }
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i + i2]);
        }
    }

    public final void c(byte[] bArr) {
        int i = this.q;
        if (i == 0) {
            throw new IllegalStateException("Attempt to process too many blocks");
        }
        this.q = i - 1;
        byte[] bArr2 = this.p;
        int i2 = (bArr2[15] & UByte.MAX_VALUE) + 1;
        bArr2[15] = (byte) i2;
        int i3 = (i2 >>> 8) + (bArr2[14] & UByte.MAX_VALUE);
        bArr2[14] = (byte) i3;
        int i4 = (i3 >>> 8) + (bArr2[13] & UByte.MAX_VALUE);
        bArr2[13] = (byte) i4;
        bArr2[12] = (byte) ((i4 >>> 8) + (bArr2[12] & UByte.MAX_VALUE));
        this.a.b(bArr2, bArr);
    }

    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void d(byte[] r41, int r42) {
        /*
            Method dump skipped, instruction units count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snap.camerakit.internal.mm5.d(byte[], int):void");
    }

    public final void e(int i, int i2, byte[] bArr, byte[] bArr2) {
        if (bArr2.length - i2 < 16) {
            throw new e25("Output buffer too short");
        }
        if (this.s == 0) {
            a();
        }
        byte[] bArr3 = new byte[16];
        c(bArr3);
        int i3 = 0;
        if (this.d) {
            rw5.c(bArr3, bArr, i);
            byte[] bArr4 = this.m;
            rw5.b(bArr4, bArr3);
            this.b.a(bArr4);
            System.arraycopy(bArr3, 0, bArr2, i2, 16);
        } else {
            byte[] bArr5 = this.m;
            rw5.c(bArr5, bArr, i);
            this.b.a(bArr5);
            do {
                bArr2[i2 + i3] = (byte) (bArr3[i3] ^ bArr[i + i3]);
                int i4 = i3 + 1;
                bArr2[i2 + i4] = (byte) (bArr[i4 + i] ^ bArr3[i4]);
                int i5 = i3 + 2;
                bArr2[i2 + i5] = (byte) (bArr[i5 + i] ^ bArr3[i5]);
                int i6 = i3 + 3;
                bArr2[i2 + i6] = (byte) (bArr[i6 + i] ^ bArr3[i6]);
                i3 += 4;
            } while (i3 < 16);
        }
        this.s += 16;
    }

    public final void f(byte[] bArr, int i) {
        if (!this.e) {
            if (!this.d) {
                throw new IllegalStateException("GCM cipher needs to be initialised");
            }
            throw new IllegalStateException("GCM cipher cannot be reused for encryption");
        }
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr2 = this.t;
            int i3 = this.u;
            bArr2[i3] = bArr[i2];
            int i4 = i3 + 1;
            this.u = i4;
            if (i4 == 16) {
                byte[] bArr3 = this.n;
                rw5.b(bArr3, bArr2);
                this.b.a(bArr3);
                this.u = 0;
                this.v += 16;
            }
        }
    }
}
