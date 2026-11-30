package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class g implements f2 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static final class b extends g {
        private final boolean a;
        private final byte[] b;
        private int c;
        private final int d;
        private int e;
        private int f;
        private int g;

        public b(ByteBuffer byteBuffer, boolean z) {
            super(null);
            this.a = z;
            this.b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.c = iArrayOffset;
            this.d = iArrayOffset;
            this.e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean R() {
            return this.c == this.e;
        }

        private byte S() throws IOException {
            int i = this.c;
            if (i == this.e) {
                throw n0.m();
            }
            byte[] bArr = this.b;
            this.c = i + 1;
            return bArr[i];
        }

        private Object T(e3.b bVar, Class<?> cls, z zVar) throws IOException {
            switch (a.a[bVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(v());
                case 2:
                    return g();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(d());
                case 5:
                    return Integer.valueOf(D());
                case 6:
                    return Long.valueOf(t());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(A());
                case 9:
                    return Long.valueOf(s());
                case 10:
                    return P(cls, zVar);
                case TYPE_MESSAGE_VALUE:
                    return Integer.valueOf(G());
                case TYPE_BYTES_VALUE:
                    return Long.valueOf(b());
                case TYPE_UINT32_VALUE:
                    return Integer.valueOf(e());
                case 14:
                    return Long.valueOf(E());
                case TYPE_SFIXED32_VALUE:
                    return H();
                case 16:
                    return Integer.valueOf(c());
                case TYPE_SINT32_VALUE:
                    return Long.valueOf(i());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T U(i2<T> i2Var, z zVar) throws IOException {
            T tNewInstance = i2Var.newInstance();
            J(tNewInstance, i2Var, zVar);
            i2Var.c(tNewInstance);
            return tNewInstance;
        }

        private int V() throws IOException {
            f0(4);
            return W();
        }

        private int W() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        private long X() throws IOException {
            f0(8);
            return Y();
        }

        private long Y() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private <T> T Z(i2<T> i2Var, z zVar) throws IOException {
            T tNewInstance = i2Var.newInstance();
            K(tNewInstance, i2Var, zVar);
            i2Var.c(tNewInstance);
            return tNewInstance;
        }

        private int c0() throws IOException {
            int i;
            int i2 = this.c;
            int i3 = this.e;
            if (i3 == i2) {
                throw n0.m();
            }
            byte[] bArr = this.b;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.c = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return (int) e0();
            }
            int i5 = i2 + 2;
            int i6 = (bArr[i4] << 7) ^ b;
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i2 + 3;
                int i8 = (bArr[i5] << 14) ^ i6;
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    int i9 = i2 + 4;
                    int i10 = i8 ^ (bArr[i7] << 21);
                    if (i10 < 0) {
                        i = (-2080896) ^ i10;
                    } else {
                        i7 = i2 + 5;
                        byte b2 = bArr[i9];
                        int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                        if (b2 < 0) {
                            i9 = i2 + 6;
                            if (bArr[i7] < 0) {
                                i7 = i2 + 7;
                                if (bArr[i9] < 0) {
                                    i9 = i2 + 8;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 9;
                                        if (bArr[i9] < 0) {
                                            int i12 = i2 + 10;
                                            if (bArr[i7] < 0) {
                                                throw n0.f();
                                            }
                                            i5 = i12;
                                            i = i11;
                                        }
                                    }
                                }
                            }
                            i = i11;
                        }
                        i = i11;
                    }
                    i5 = i9;
                }
                i5 = i7;
            }
            this.c = i5;
            return i;
        }

        private long e0() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bS = S();
                j |= ((long) (bS & 127)) << i;
                if ((bS & 128) == 0) {
                    return j;
                }
            }
            throw n0.f();
        }

        private void f0(int i) throws IOException {
            if (i < 0 || i > this.e - this.c) {
                throw n0.m();
            }
        }

        private void g0(int i) throws IOException {
            if (this.c != i) {
                throw n0.m();
            }
        }

        private void h0(int i) throws IOException {
            if (e3.b(this.f) != i) {
                throw n0.e();
            }
        }

        private void i0(int i) throws IOException {
            f0(i);
            this.c += i;
        }

        private void j0() throws IOException {
            int i = this.g;
            this.g = e3.c(e3.a(this.f), 4);
            while (m() != Integer.MAX_VALUE && p()) {
            }
            if (this.f != this.g) {
                throw n0.h();
            }
            this.g = i;
        }

        private void k0() throws IOException {
            int i = this.e;
            int i2 = this.c;
            if (i - i2 >= 10) {
                byte[] bArr = this.b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            l0();
        }

        private void l0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (S() >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private void m0(int i) throws IOException {
            f0(i);
            if ((i & 3) != 0) {
                throw n0.h();
            }
        }

        private void n0(int i) throws IOException {
            f0(i);
            if ((i & 7) != 0) {
                throw n0.h();
            }
        }

        @Override // com.google.protobuf.f2
        public int A() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.f2
        public void B(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w0)) {
                int iB = e3.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(t()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            w0 w0Var = (w0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 1) {
                do {
                    w0Var.g(t());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                w0Var.g(Y());
            }
        }

        @Override // com.google.protobuf.f2
        public void C(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw n0.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(c()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw n0.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    l0Var.addInt(c0());
                }
                return;
            }
            do {
                l0Var.addInt(c());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public int D() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.f2
        public long E() throws IOException {
            h0(0);
            return k.d(d0());
        }

        @Override // com.google.protobuf.f2
        public String F() throws IOException {
            return a0(false);
        }

        @Override // com.google.protobuf.f2
        public int G() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.f2
        public String H() throws IOException {
            return a0(true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.f2
        public <K, V> void I(Map<K, V> map, z0.b<K, V> bVar, z zVar) throws IOException {
            h0(2);
            int iC0 = c0();
            f0(iC0);
            int i = this.e;
            this.e = this.c + iC0;
            try {
                Object objT = bVar.b;
                Object objT2 = bVar.d;
                while (true) {
                    int iM = m();
                    if (iM == Integer.MAX_VALUE) {
                        map.put(objT, objT2);
                        this.e = i;
                        return;
                    } else if (iM == 1) {
                        objT = T(bVar.a, null, null);
                    } else if (iM != 2) {
                        try {
                            if (!p()) {
                                throw new n0("Unable to parse map entry.");
                            }
                        } catch (n0.a unused) {
                            if (!p()) {
                                throw new n0("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objT2 = T(bVar.c, bVar.d.getClass(), zVar);
                    }
                }
            } catch (Throwable th) {
                this.e = i;
                throw th;
            }
        }

        @Override // com.google.protobuf.f2
        public <T> void J(T t, i2<T> i2Var, z zVar) throws IOException {
            int i = this.g;
            this.g = e3.c(e3.a(this.f), 4);
            try {
                i2Var.g(t, this, zVar);
                if (this.f != this.g) {
                    throw n0.h();
                }
                this.g = i;
            } catch (Throwable th) {
                this.g = i;
                throw th;
            }
        }

        @Override // com.google.protobuf.f2
        public <T> void K(T t, i2<T> i2Var, z zVar) throws IOException {
            int iC0 = c0();
            f0(iC0);
            int i = this.e;
            int i2 = this.c + iC0;
            this.e = i2;
            try {
                i2Var.g(t, this, zVar);
                if (this.c != i2) {
                    throw n0.h();
                }
                this.e = i;
            } catch (Throwable th) {
                this.e = i;
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.f2
        @Deprecated
        public <T> void M(List<T> list, i2<T> i2Var, z zVar) throws IOException {
            int i;
            if (e3.b(this.f) != 3) {
                throw n0.e();
            }
            int i2 = this.f;
            do {
                list.add(U(i2Var, zVar));
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == i2);
            this.c = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.f2
        public <T> void N(List<T> list, i2<T> i2Var, z zVar) throws IOException {
            int i;
            if (e3.b(this.f) != 2) {
                throw n0.e();
            }
            int i2 = this.f;
            do {
                list.add(Z(i2Var, zVar));
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.f2
        @Deprecated
        public <T> T O(Class<T> cls, z zVar) throws IOException {
            h0(3);
            return (T) U(b2.a().d(cls), zVar);
        }

        @Override // com.google.protobuf.f2
        public <T> T P(Class<T> cls, z zVar) throws IOException {
            h0(2);
            return (T) Z(b2.a().d(cls), zVar);
        }

        @Override // com.google.protobuf.f2
        public void a(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w0)) {
                int iB = e3.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw n0.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Long.valueOf(k.d(d0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(E()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            w0 w0Var = (w0) list;
            int iB2 = e3.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw n0.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    w0Var.g(k.d(d0()));
                }
                return;
            }
            do {
                w0Var.g(E());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        public String a0(boolean z) throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return "";
            }
            f0(iC0);
            if (z) {
                byte[] bArr = this.b;
                int i = this.c;
                if (!d3.t(bArr, i, i + iC0)) {
                    throw n0.d();
                }
            }
            String str = new String(this.b, this.c, iC0, m0.b);
            this.c += iC0;
            return str;
        }

        @Override // com.google.protobuf.f2
        public long b() throws IOException {
            h0(1);
            return X();
        }

        public void b0(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (e3.b(this.f) != 2) {
                throw n0.e();
            }
            if (!(list instanceof u0) || z) {
                do {
                    list.add(a0(z));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            u0 u0Var = (u0) list;
            do {
                u0Var.w(g());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public int c() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.f2
        public int d() throws IOException {
            h0(0);
            return c0();
        }

        public long d0() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.c;
            int i2 = this.e;
            if (i2 == i) {
                throw n0.m();
            }
            byte[] bArr = this.b;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.c = i3;
                return b;
            }
            if (i2 - i3 < 9) {
                return e0();
            }
            int i4 = i + 2;
            int i5 = (bArr[i3] << 7) ^ b;
            if (i5 < 0) {
                j = i5 ^ (-128);
            } else {
                int i6 = i + 3;
                int i7 = (bArr[i4] << 14) ^ i5;
                if (i7 >= 0) {
                    j = i7 ^ 16256;
                    i4 = i6;
                } else {
                    int i8 = i + 4;
                    int i9 = i7 ^ (bArr[i6] << 21);
                    if (i9 < 0) {
                        long j4 = (-2080896) ^ i9;
                        i4 = i8;
                        j = j4;
                    } else {
                        long j5 = i9;
                        i4 = i + 5;
                        long j6 = j5 ^ (((long) bArr[i8]) << 28);
                        if (j6 >= 0) {
                            j3 = 266354560;
                        } else {
                            int i10 = i + 6;
                            long j7 = j6 ^ (((long) bArr[i4]) << 35);
                            if (j7 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i4 = i + 7;
                                j6 = j7 ^ (((long) bArr[i10]) << 42);
                                if (j6 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i10 = i + 8;
                                    j7 = j6 ^ (((long) bArr[i4]) << 49);
                                    if (j7 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        i4 = i + 9;
                                        long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                        if (j8 < 0) {
                                            int i11 = i + 10;
                                            if (bArr[i4] < 0) {
                                                throw n0.f();
                                            }
                                            i4 = i11;
                                        }
                                        j = j8;
                                    }
                                }
                            }
                            j = j7 ^ j2;
                            i4 = i10;
                        }
                        j = j6 ^ j3;
                    }
                }
            }
            this.c = i4;
            return j;
        }

        @Override // com.google.protobuf.f2
        public int e() throws IOException {
            h0(0);
            return k.c(c0());
        }

        @Override // com.google.protobuf.f2
        public void f(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h)) {
                int iB = e3.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw n0.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Boolean.valueOf(c0() != 0));
                    }
                    g0(iC0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(v()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            h hVar = (h) list;
            int iB2 = e3.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw n0.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    hVar.g(c0() != 0);
                }
                g0(iC1);
                return;
            }
            do {
                hVar.g(v());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public j g() throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return j.b;
            }
            f0(iC0);
            j jVarT = this.a ? j.T(this.b, this.c, iC0) : j.p(this.b, this.c, iC0);
            this.c += iC0;
            return jVarT;
        }

        @Override // com.google.protobuf.f2
        public int getTag() {
            return this.f;
        }

        @Override // com.google.protobuf.f2
        public void h(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw n0.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(k.c(c0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(e()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw n0.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    l0Var.addInt(k.c(c0()));
                }
                return;
            }
            do {
                l0Var.addInt(e());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public long i() throws IOException {
            h0(0);
            return d0();
        }

        @Override // com.google.protobuf.f2
        public void j(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w0)) {
                int iB = e3.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(b()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            w0 w0Var = (w0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 1) {
                do {
                    w0Var.g(b());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                w0Var.g(Y());
            }
        }

        @Override // com.google.protobuf.f2
        public void k(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Integer.valueOf(A()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Integer.valueOf(c0()));
                }
                g0(iC0);
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 0) {
                do {
                    l0Var.addInt(A());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                l0Var.addInt(c0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.f2
        public void l(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw n0.e();
                }
                do {
                    list.add(Integer.valueOf(D()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    l0Var.addInt(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw n0.e();
            }
            do {
                l0Var.addInt(D());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public int m() throws IOException {
            if (R()) {
                return Integer.MAX_VALUE;
            }
            int iC0 = c0();
            this.f = iC0;
            if (iC0 == this.g) {
                return Integer.MAX_VALUE;
            }
            return e3.a(iC0);
        }

        @Override // com.google.protobuf.f2
        public void n(List<String> list) throws IOException {
            b0(list, false);
        }

        @Override // com.google.protobuf.f2
        public void o(List<Float> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof h0)) {
                int iB = e3.b(this.f);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Float.valueOf(Float.intBitsToFloat(W())));
                    }
                    return;
                }
                if (iB != 5) {
                    throw n0.e();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            h0 h0Var = (h0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    h0Var.f(Float.intBitsToFloat(W()));
                }
                return;
            }
            if (iB2 != 5) {
                throw n0.e();
            }
            do {
                h0Var.f(readFloat());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public boolean p() throws IOException {
            int i;
            if (R() || (i = this.f) == this.g) {
                return false;
            }
            int iB = e3.b(i);
            if (iB == 0) {
                k0();
                return true;
            }
            if (iB == 1) {
                i0(8);
                return true;
            }
            if (iB == 2) {
                i0(c0());
                return true;
            }
            if (iB == 3) {
                j0();
                return true;
            }
            if (iB != 5) {
                throw n0.e();
            }
            i0(4);
            return true;
        }

        @Override // com.google.protobuf.f2
        public void q(List<j> list) throws IOException {
            int i;
            if (e3.b(this.f) != 2) {
                throw n0.e();
            }
            do {
                list.add(g());
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == this.f);
            this.c = i;
        }

        @Override // com.google.protobuf.f2
        public void r(List<Double> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof r)) {
                int iB = e3.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Double.valueOf(Double.longBitsToDouble(Y())));
                }
                return;
            }
            r rVar = (r) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 1) {
                do {
                    rVar.f(readDouble());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                rVar.f(Double.longBitsToDouble(Y()));
            }
        }

        @Override // com.google.protobuf.f2
        public double readDouble() throws IOException {
            h0(1);
            return Double.longBitsToDouble(X());
        }

        @Override // com.google.protobuf.f2
        public float readFloat() throws IOException {
            h0(5);
            return Float.intBitsToFloat(V());
        }

        @Override // com.google.protobuf.f2
        public long s() throws IOException {
            h0(0);
            return d0();
        }

        @Override // com.google.protobuf.f2
        public long t() throws IOException {
            h0(1);
            return X();
        }

        @Override // com.google.protobuf.f2
        public void u(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw n0.e();
                }
                do {
                    list.add(Integer.valueOf(G()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    l0Var.addInt(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw n0.e();
            }
            do {
                l0Var.addInt(G());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public boolean v() throws IOException {
            h0(0);
            return c0() != 0;
        }

        @Override // com.google.protobuf.f2
        public void w(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w0)) {
                int iB = e3.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(i()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            w0 w0Var = (w0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 0) {
                do {
                    w0Var.g(i());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                w0Var.g(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.f2
        public void x(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w0)) {
                int iB = e3.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(s()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw n0.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            w0 w0Var = (w0) list;
            int iB2 = e3.b(this.f);
            if (iB2 == 0) {
                do {
                    w0Var.g(s());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw n0.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                w0Var.g(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.f2
        public void y(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l0)) {
                int iB = e3.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw n0.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(d()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f);
                this.c = i;
                return;
            }
            l0 l0Var = (l0) list;
            int iB2 = e3.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw n0.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    l0Var.addInt(c0());
                }
                return;
            }
            do {
                l0Var.addInt(d());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f);
            this.c = i2;
        }

        @Override // com.google.protobuf.f2
        public void z(List<String> list) throws IOException {
            b0(list, true);
        }
    }

    /* synthetic */ g(a aVar) {
        this();
    }

    public static g Q(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    @Override // com.google.protobuf.f2
    public boolean L() {
        return false;
    }

    private g() {
    }
}
