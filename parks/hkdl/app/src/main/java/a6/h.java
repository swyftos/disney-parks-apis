package a6;

import com.google.common.base.p;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import z5.d0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f692a;

        private b(e eVar, d dVar) throws c {
            int i6 = dVar.f693a;
            p.d(i6 == 6 || i6 == 3);
            byte[] bArr = new byte[Math.min(4, dVar.f694b.remaining())];
            dVar.f694b.asReadOnlyBuffer().get(bArr);
            d0 d0Var = new d0(bArr);
            h.f(eVar.f695a);
            if (d0Var.g()) {
                this.f692a = false;
                return;
            }
            int iH = d0Var.h(2);
            boolean zG = d0Var.g();
            h.f(eVar.f696b);
            if (!zG) {
                this.f692a = true;
                return;
            }
            boolean zG2 = (iH == 3 || iH == 0) ? true : d0Var.g();
            d0Var.q();
            h.f(!eVar.f698d);
            if (d0Var.g()) {
                h.f(!eVar.f699e);
                d0Var.q();
            }
            h.f(eVar.f697c);
            if (iH != 3) {
                d0Var.q();
            }
            d0Var.r(eVar.f700f);
            if (iH != 2 && iH != 0 && !zG2) {
                d0Var.r(3);
            }
            this.f692a = ((iH == 3 || iH == 0) ? 255 : d0Var.h(8)) != 0;
        }

        public static b b(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        public boolean a() {
            return this.f692a;
        }
    }

    private static class c extends Exception {
        private c() {
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f694b;

        private d(int i6, ByteBuffer byteBuffer) {
            this.f693a = i6;
            this.f694b = byteBuffer;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f700f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f701g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f702h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f703i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f704j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f705k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f706l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f707m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f708n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f709o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f710p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f711q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final byte f712r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final byte f713s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final byte f714t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private e(d dVar) throws c {
            int iH;
            int iH2;
            boolean zG;
            ?? r8;
            p.d(dVar.f693a == 1);
            byte[] bArr = new byte[dVar.f694b.remaining()];
            dVar.f694b.asReadOnlyBuffer().get(bArr);
            d0 d0Var = new d0(bArr);
            this.f701g = d0Var.h(3);
            d0Var.q();
            boolean zG2 = d0Var.g();
            this.f695a = zG2;
            if (zG2) {
                iH2 = d0Var.h(5);
                this.f696b = false;
                this.f704j = false;
                r8 = 0;
                iH = 0;
            } else {
                if (d0Var.g()) {
                    b(d0Var);
                    boolean zG3 = d0Var.g();
                    this.f696b = zG3;
                    if (zG3) {
                        d0Var.r(47);
                    }
                } else {
                    this.f696b = false;
                }
                this.f704j = d0Var.g();
                int iH3 = d0Var.h(5);
                int iH4 = 0;
                int i6 = 0;
                boolean z6 = false;
                iH = 0;
                while (i6 <= iH3) {
                    d0Var.r(12);
                    if (i6 == 0) {
                        iH4 = d0Var.h(5);
                        if (iH4 > 7) {
                            zG = z6;
                            zG = d0Var.g();
                        }
                    } else if (d0Var.h(5) > 7) {
                        zG = z6;
                        d0Var.q();
                        zG = z6;
                    }
                    zG = z6;
                    zG = z6;
                    if (this.f696b) {
                        d0Var.q();
                    }
                    if (this.f704j && d0Var.g()) {
                        if (i6 == 0) {
                            iH = d0Var.h(4);
                        } else {
                            d0Var.r(4);
                        }
                    }
                    i6++;
                    z6 = zG;
                }
                iH2 = iH4;
                r8 = z6;
            }
            int iH5 = d0Var.h(4);
            int iH6 = d0Var.h(4);
            d0Var.r(iH5 + 1);
            d0Var.r(iH6 + 1);
            if (this.f695a) {
                this.f697c = false;
            } else {
                this.f697c = d0Var.g();
            }
            if (this.f697c) {
                d0Var.r(4);
                d0Var.r(3);
            }
            d0Var.r(3);
            if (this.f695a) {
                this.f699e = true;
                this.f698d = true;
                this.f700f = 0;
            } else {
                d0Var.r(4);
                boolean zG4 = d0Var.g();
                if (zG4) {
                    d0Var.r(2);
                }
                if (d0Var.g()) {
                    this.f698d = true;
                } else {
                    this.f698d = d0Var.g();
                }
                if (!this.f698d || d0Var.g()) {
                    this.f699e = true;
                } else {
                    this.f699e = d0Var.g();
                }
                if (zG4) {
                    this.f700f = d0Var.h(3) + 1;
                } else {
                    this.f700f = 0;
                }
            }
            this.f702h = iH2;
            this.f703i = r8;
            this.f705k = iH;
            d0Var.r(3);
            boolean zG5 = d0Var.g();
            this.f706l = zG5;
            if (this.f701g == 2 && zG5) {
                this.f707m = d0Var.g();
            } else {
                this.f707m = false;
            }
            if (this.f701g != 1) {
                this.f708n = d0Var.g();
            } else {
                this.f708n = false;
            }
            if (d0Var.g()) {
                this.f712r = (byte) d0Var.h(8);
                this.f713s = (byte) d0Var.h(8);
                this.f714t = (byte) d0Var.h(8);
            } else {
                this.f712r = (byte) 0;
                this.f713s = (byte) 0;
                this.f714t = (byte) 0;
            }
            if (this.f708n) {
                d0Var.q();
                this.f709o = false;
                this.f710p = false;
                this.f711q = 0;
            } else if (this.f712r == 1 && this.f713s == 13 && this.f714t == 0) {
                this.f709o = false;
                this.f710p = false;
                this.f711q = 0;
            } else {
                d0Var.q();
                int i7 = this.f701g;
                if (i7 == 0) {
                    this.f709o = true;
                    this.f710p = true;
                } else if (i7 == 1) {
                    this.f709o = false;
                    this.f710p = false;
                } else if (this.f707m) {
                    boolean zG6 = d0Var.g();
                    this.f709o = zG6;
                    if (zG6) {
                        this.f710p = d0Var.g();
                    } else {
                        this.f710p = false;
                    }
                } else {
                    this.f709o = true;
                    this.f710p = false;
                }
                if (this.f709o && this.f710p) {
                    this.f711q = d0Var.h(2);
                } else {
                    this.f711q = 0;
                }
            }
            d0Var.q();
        }

        public static e a(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        private static void b(d0 d0Var) {
            d0Var.r(64);
            if (d0Var.g()) {
                h.d(d0Var);
            }
        }
    }

    private static int c(ByteBuffer byteBuffer) {
        int i6 = 0;
        for (int i7 = 0; i7 < 8; i7++) {
            byte b7 = byteBuffer.get();
            i6 |= (b7 & 127) << (i7 * 7);
            if ((b7 & 128) == 0) {
                return i6;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(d0 d0Var) {
        int i6 = 0;
        while (!d0Var.g()) {
            i6++;
        }
        if (i6 < 32) {
            d0Var.r(i6);
        }
    }

    public static List<d> e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b7 = byteBufferAsReadOnlyBuffer.get();
                int i6 = (b7 >> 3) & 15;
                if (((b7 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iC = ((b7 >> 1) & 1) != 0 ? c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iC > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iC);
                arrayList.add(new d(i6, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iC);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(boolean z6) throws c {
        if (z6) {
            throw new c();
        }
    }
}
