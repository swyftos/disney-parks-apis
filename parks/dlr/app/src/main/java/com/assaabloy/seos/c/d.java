package com.assaabloy.seos.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class d<T> {

    public static class a extends d<com.assaabloy.seos.c.d.o> {
        public a() {
            super((byte) 0);
        }
    }

    public static class c extends d<byte[]> {
        private static int c = 0;
        private static int e = 1;
        private final byte[] d;

        public c(byte[] bArr) {
            super((byte) 0);
            this.d = (byte[]) bArr.clone();
        }

        public final byte[] b() {
            byte[] bArr;
            int i = c;
            int i2 = i & 107;
            int i3 = ((i | 107) & (~i2)) + (i2 << 1);
            e = i3 % 128;
            int i4 = i3 % 2;
            byte[] bArr2 = this.d;
            if (i4 == 0) {
                bArr = (byte[]) bArr2.clone();
                int i5 = 89 / 0;
            } else {
                bArr = (byte[]) bArr2.clone();
            }
            int i10 = e;
            int i11 = (i10 & (-4)) | ((~i10) & 3);
            int i12 = -(-((i10 & 3) << 1));
            c = ((i11 ^ i12) + ((i12 & i11) << 1)) % 128;
            return bArr;
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.seos.c.d$d, reason: collision with other inner class name */
    public static class C0113d extends d<m> {
        public C0113d() {
            super((byte) 0);
        }
    }

    public static class e extends d<byte[]> {
        private static int a = 0;
        private static int e = 1;
        private final byte[] b;

        public e(byte[] bArr) {
            super((byte) 0);
            this.b = (byte[]) bArr.clone();
        }

        public final byte[] e() throws CloneNotSupportedException {
            int i = a;
            int i2 = (-2) - (((i & 98) + (i | 98)) ^ (-1));
            e = i2 % 128;
            int i3 = i2 % 2;
            byte[] bArr = this.b;
            if (i3 == 0) {
                bArr.clone();
                throw null;
            }
            byte[] bArr2 = (byte[]) bArr.clone();
            int i4 = e;
            int i5 = ((i4 ^ 117) | (i4 & 117)) << 1;
            int i10 = -(((~i4) & 117) | (i4 & (-118)));
            int i11 = (i5 & i10) + (i10 | i5);
            a = i11 % 128;
            if (i11 % 2 == 0) {
                return bArr2;
            }
            throw null;
        }
    }

    private d() {
    }

    /* synthetic */ d(byte b) {
        this();
    }
}
