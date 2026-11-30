package i6;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.base.s;
import h6.b0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h {

    public static final class b {
        private final boolean a;

        private b(e eVar, d dVar) throws c {
            int i = dVar.a;
            s.d(i == 6 || i == 3);
            byte[] bArr = new byte[Math.min(4, dVar.b.remaining())];
            dVar.b.asReadOnlyBuffer().get(bArr);
            b0 b0Var = new b0(bArr);
            h.f(eVar.a);
            if (b0Var.g()) {
                this.a = false;
                return;
            }
            int iH = b0Var.h(2);
            boolean zG = b0Var.g();
            h.f(eVar.b);
            if (!zG) {
                this.a = true;
                return;
            }
            boolean zG2 = (iH == 3 || iH == 0) ? true : b0Var.g();
            b0Var.q();
            h.f(!eVar.d);
            if (b0Var.g()) {
                h.f(!eVar.e);
                b0Var.q();
            }
            h.f(eVar.c);
            if (iH != 3) {
                b0Var.q();
            }
            b0Var.r(eVar.f);
            if (iH != 2 && iH != 0 && !zG2) {
                b0Var.r(3);
            }
            this.a = ((iH == 3 || iH == 0) ? ApduCommand.APDU_DATA_MAX_LENGTH : b0Var.h(8)) != 0;
        }

        public static b b(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        public boolean a() {
            return this.a;
        }
    }

    private static class c extends Exception {
        private c() {
        }
    }

    public static final class d {
        public final int a;
        public final ByteBuffer b;

        private d(int i, ByteBuffer byteBuffer) {
            this.a = i;
            this.b = byteBuffer;
        }
    }

    public static final class e {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;
        public final boolean o;
        public final boolean p;
        public final int q;
        public final byte r;
        public final byte s;
        public final byte t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private e(d dVar) throws c {
            int iH;
            int iH2;
            boolean zG;
            ?? r10;
            s.d(dVar.a == 1);
            byte[] bArr = new byte[dVar.b.remaining()];
            dVar.b.asReadOnlyBuffer().get(bArr);
            b0 b0Var = new b0(bArr);
            this.g = b0Var.h(3);
            b0Var.q();
            boolean zG2 = b0Var.g();
            this.a = zG2;
            if (zG2) {
                iH2 = b0Var.h(5);
                this.b = false;
                this.j = false;
                r10 = 0;
                iH = 0;
            } else {
                if (b0Var.g()) {
                    b(b0Var);
                    boolean zG3 = b0Var.g();
                    this.b = zG3;
                    if (zG3) {
                        b0Var.r(47);
                    }
                } else {
                    this.b = false;
                }
                this.j = b0Var.g();
                int iH3 = b0Var.h(5);
                int iH4 = 0;
                int i = 0;
                boolean z = false;
                iH = 0;
                while (i <= iH3) {
                    b0Var.r(12);
                    if (i == 0) {
                        iH4 = b0Var.h(5);
                        if (iH4 > 7) {
                            zG = z;
                            zG = b0Var.g();
                        }
                    } else if (b0Var.h(5) > 7) {
                        zG = z;
                        b0Var.q();
                        zG = z;
                    }
                    zG = z;
                    zG = z;
                    if (this.b) {
                        b0Var.q();
                    }
                    if (this.j && b0Var.g()) {
                        if (i == 0) {
                            iH = b0Var.h(4);
                        } else {
                            b0Var.r(4);
                        }
                    }
                    i++;
                    z = zG;
                }
                iH2 = iH4;
                r10 = z;
            }
            int iH5 = b0Var.h(4);
            int iH6 = b0Var.h(4);
            b0Var.r(iH5 + 1);
            b0Var.r(iH6 + 1);
            if (this.a) {
                this.c = false;
            } else {
                this.c = b0Var.g();
            }
            if (this.c) {
                b0Var.r(4);
                b0Var.r(3);
            }
            b0Var.r(3);
            if (this.a) {
                this.e = true;
                this.d = true;
                this.f = 0;
            } else {
                b0Var.r(4);
                boolean zG4 = b0Var.g();
                if (zG4) {
                    b0Var.r(2);
                }
                if (b0Var.g()) {
                    this.d = true;
                } else {
                    this.d = b0Var.g();
                }
                if (!this.d || b0Var.g()) {
                    this.e = true;
                } else {
                    this.e = b0Var.g();
                }
                if (zG4) {
                    this.f = b0Var.h(3) + 1;
                } else {
                    this.f = 0;
                }
            }
            this.h = iH2;
            this.i = r10;
            this.k = iH;
            b0Var.r(3);
            boolean zG5 = b0Var.g();
            this.l = zG5;
            if (this.g == 2 && zG5) {
                this.m = b0Var.g();
            } else {
                this.m = false;
            }
            if (this.g != 1) {
                this.n = b0Var.g();
            } else {
                this.n = false;
            }
            if (b0Var.g()) {
                this.r = (byte) b0Var.h(8);
                this.s = (byte) b0Var.h(8);
                this.t = (byte) b0Var.h(8);
            } else {
                this.r = (byte) 0;
                this.s = (byte) 0;
                this.t = (byte) 0;
            }
            if (this.n) {
                b0Var.q();
                this.o = false;
                this.p = false;
                this.q = 0;
            } else if (this.r == 1 && this.s == 13 && this.t == 0) {
                this.o = false;
                this.p = false;
                this.q = 0;
            } else {
                b0Var.q();
                int i2 = this.g;
                if (i2 == 0) {
                    this.o = true;
                    this.p = true;
                } else if (i2 == 1) {
                    this.o = false;
                    this.p = false;
                } else if (this.m) {
                    boolean zG6 = b0Var.g();
                    this.o = zG6;
                    if (zG6) {
                        this.p = b0Var.g();
                    } else {
                        this.p = false;
                    }
                } else {
                    this.o = true;
                    this.p = false;
                }
                if (this.o && this.p) {
                    this.q = b0Var.h(2);
                } else {
                    this.q = 0;
                }
            }
            b0Var.q();
        }

        public static e a(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        private static void b(b0 b0Var) {
            b0Var.r(64);
            if (b0Var.g()) {
                h.d(b0Var);
            }
        }
    }

    private static int c(ByteBuffer byteBuffer) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            byte b2 = byteBuffer.get();
            i |= (b2 & 127) << (i2 * 7);
            if ((b2 & 128) == 0) {
                return i;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(b0 b0Var) {
        int i = 0;
        while (!b0Var.g()) {
            i++;
        }
        if (i < 32) {
            b0Var.r(i);
        }
    }

    public static List<d> e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b2 = byteBufferAsReadOnlyBuffer.get();
                int i = (b2 >> 3) & 15;
                if (((b2 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iC = ((b2 >> 1) & 1) != 0 ? c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iC > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iC);
                arrayList.add(new d(i, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iC);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(boolean z) throws c {
        if (z) {
            throw new c();
        }
    }
}
