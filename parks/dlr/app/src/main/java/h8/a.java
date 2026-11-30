package h8;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.l;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.google.common.base.s;
import g8.k;
import g8.m;
import g8.p;
import g8.q;
import h6.c0;
import h6.t;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends e {
    private final int i;
    private final int j;
    private final int k;
    private final long l;
    private List<g6.a> o;
    private List<g6.a> p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private byte u;
    private byte v;
    private boolean x;
    private long y;
    private static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, l.e.DEFAULT_DRAG_ANIMATION_DURATION, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final c0 h = new c0();
    private final ArrayList<C0215a> m = new ArrayList<>();
    private C0215a n = new C0215a(0, 4);
    private int w = 0;

    /* JADX INFO: renamed from: h8.a$a, reason: collision with other inner class name */
    private static final class C0215a {
        private final List<C0216a> a = new ArrayList();
        private final List<SpannableString> b = new ArrayList();
        private final StringBuilder c = new StringBuilder();
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* JADX INFO: renamed from: h8.a$a$a, reason: collision with other inner class name */
        private static class C0216a {
            public final int a;
            public final boolean b;
            public int c;

            public C0216a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }

        public C0215a(int i, int i2) {
            j(i);
            this.h = i2;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
            int length = spannableStringBuilder.length();
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i10 = 0;
            boolean z = false;
            while (i5 < this.a.size()) {
                C0216a c0216a = this.a.get(i5);
                boolean z2 = c0216a.b;
                int i11 = c0216a.a;
                if (i11 != 8) {
                    boolean z3 = i11 == 7;
                    if (i11 != 7) {
                        i4 = a.B[i11];
                    }
                    z = z3;
                }
                int i12 = c0216a.c;
                i5++;
                if (i12 != (i5 < this.a.size() ? this.a.get(i5).c : length)) {
                    if (i != -1 && !z2) {
                        q(spannableStringBuilder, i, i12);
                        i = -1;
                    } else if (i == -1 && z2) {
                        i = i12;
                    }
                    if (i2 != -1 && !z) {
                        o(spannableStringBuilder, i2, i12);
                        i2 = -1;
                    } else if (i2 == -1 && z) {
                        i2 = i12;
                    }
                    if (i4 != i3) {
                        n(spannableStringBuilder, i10, i12, i3);
                        i3 = i4;
                        i10 = i12;
                    }
                }
            }
            if (i != -1 && i != length) {
                q(spannableStringBuilder, i, length);
            }
            if (i2 != -1 && i2 != length) {
                o(spannableStringBuilder, i2, length);
            }
            if (i10 != length) {
                n(spannableStringBuilder, i10, length, i3);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        public void e(char c) {
            if (this.c.length() < 32) {
                this.c.append(c);
            }
        }

        public void f() {
            int length = this.c.length();
            if (length > 0) {
                this.c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0216a c0216a = this.a.get(size);
                    int i = c0216a.c;
                    if (i != length) {
                        return;
                    }
                    c0216a.c = i - 1;
                }
            }
        }

        public g6.a g(int i) {
            float f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < this.b.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.b.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i3 = this.e + this.f;
            int length = (32 - i3) - spannableStringBuilder.length();
            int i4 = i3 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.g != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.g != 2 || i4 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i3 = 32 - length;
                }
                f = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i5 = this.d;
            if (i5 > 7) {
                i5 -= 17;
            } else if (this.g == 1) {
                i5 -= this.h - 1;
            }
            return new g6.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i5, 1).k(f).l(i).a();
        }

        public boolean i() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
        }

        public void j(int i) {
            this.g = i;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void k() {
            this.b.add(h());
            this.c.setLength(0);
            this.a.clear();
            int iMin = Math.min(this.h, this.d);
            while (this.b.size() >= iMin) {
                this.b.remove(0);
            }
        }

        public void l(int i) {
            this.g = i;
        }

        public void m(int i) {
            this.h = i;
        }

        public void p(int i, boolean z) {
            this.a.add(new C0216a(i, z, this.c.length()));
        }
    }

    public a(String str, int i, long j) {
        if (j != -9223372036854775807L) {
            s.d(j >= 16000);
            this.l = j * 1000;
        } else {
            this.l = -9223372036854775807L;
        }
        this.i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.k = 0;
            this.j = 0;
        } else if (i == 2) {
            this.k = 1;
            this.j = 0;
        } else if (i == 3) {
            this.k = 0;
            this.j = 1;
        } else if (i != 4) {
            t.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = 0;
            this.j = 0;
        } else {
            this.k = 1;
            this.j = 1;
        }
        K(0);
        J();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    private static boolean A(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    private static boolean B(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & SeosApduFactory.INS_RESPONSE) == 64;
    }

    private static boolean C(byte b) {
        return (b & 240) == 16;
    }

    private boolean D(boolean z2, byte b, byte b2) {
        if (!z2 || !C(b)) {
            this.t = false;
        } else {
            if (this.t && this.u == b && this.v == b2) {
                this.t = false;
                return true;
            }
            this.t = true;
            this.u = b;
            this.v = b2;
        }
        return false;
    }

    private static boolean E(byte b) {
        return (b & 246) == 20;
    }

    private static boolean F(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    private static boolean G(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    private static boolean H(byte b) {
        return 1 <= b && b <= 15;
    }

    private void I(byte b, byte b2) {
        if (H(b)) {
            this.x = false;
            return;
        }
        if (E(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 42:
                            case 43:
                                this.x = false;
                                break;
                        }
                        return;
                }
            }
            this.x = true;
        }
    }

    private void J() {
        this.n.j(this.q);
        this.m.clear();
        this.m.add(this.n);
    }

    private void K(int i) {
        int i2 = this.q;
        if (i2 == i) {
            return;
        }
        this.q = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                this.m.get(i3).l(i);
            }
            return;
        }
        J();
        if (i2 == 3 || i == 1 || i == 0) {
            this.o = Collections.EMPTY_LIST;
        }
    }

    private void L(int i) {
        this.r = i;
        this.n.m(i);
    }

    private boolean M() {
        return (this.l == -9223372036854775807L || this.y == -9223372036854775807L || h() - this.y < this.l) ? false : true;
    }

    private boolean N(byte b) {
        if (x(b)) {
            this.w = o(b);
        }
        return this.w == this.k;
    }

    private static char n(byte b) {
        return (char) C[(b & 127) - 32];
    }

    private static int o(byte b) {
        return (b >> 3) & 1;
    }

    private List<g6.a> p() {
        int size = this.m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            g6.a aVarG = this.m.get(i).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            g6.a aVar = (g6.a) arrayList.get(i2);
            if (aVar != null) {
                if (aVar.i != iMin) {
                    aVar = (g6.a) s.s(this.m.get(i2).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char q(byte b) {
        return (char) E[b & 31];
    }

    private static char r(byte b) {
        return (char) F[b & 31];
    }

    private static char s(byte b, byte b2) {
        return (b & 1) == 0 ? q(b2) : r(b2);
    }

    private static char t(byte b) {
        return (char) D[b & 15];
    }

    private void u(byte b) {
        this.n.e(' ');
        this.n.p((b >> 1) & 7, (b & 1) == 1);
    }

    private void v(byte b) {
        if (b == 32) {
            K(2);
            return;
        }
        if (b == 41) {
            K(3);
            return;
        }
        switch (b) {
            case 37:
                K(1);
                L(2);
                break;
            case 38:
                K(1);
                L(3);
                break;
            case 39:
                K(1);
                L(4);
                break;
            default:
                int i = this.q;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.o = Collections.EMPTY_LIST;
                                if (i == 1 || i == 3) {
                                    J();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.n.i()) {
                                    this.n.k();
                                    break;
                                }
                                break;
                            case 46:
                                J();
                                break;
                            case 47:
                                this.o = p();
                                J();
                                break;
                        }
                    } else {
                        this.n.f();
                        break;
                    }
                }
                break;
        }
    }

    private void w(byte b, byte b2) {
        int i = z[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.n.d) {
            if (this.q != 1 && !this.n.i()) {
                C0215a c0215a = new C0215a(this.q, this.r);
                this.n = c0215a;
                this.m.add(c0215a);
            }
            this.n.d = i;
        }
        boolean z2 = (b2 & 16) == 16;
        boolean z3 = (b2 & 1) == 1;
        int i2 = (b2 >> 1) & 7;
        this.n.p(z2 ? 8 : i2, z3);
        if (z2) {
            this.n.e = A[i2];
        }
    }

    private static boolean x(byte b) {
        return (b & 224) == 0;
    }

    private static boolean y(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    private static boolean z(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    @Override // h8.e
    protected k c() {
        List<g6.a> list = this.o;
        this.p = list;
        return new f((List) s.s(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // h8.e
    protected void d(p pVar) {
        boolean z2;
        ByteBuffer byteBuffer = (ByteBuffer) s.s(pVar.d);
        this.h.d0(byteBuffer.array(), byteBuffer.limit());
        boolean z3 = false;
        while (true) {
            int iA = this.h.a();
            int i = this.i;
            if (iA < i) {
                break;
            }
            int iQ = i == 2 ? -4 : this.h.Q();
            int iQ2 = this.h.Q();
            int iQ3 = this.h.Q();
            if ((iQ & 2) == 0 && (iQ & 1) == this.j) {
                byte b = (byte) (iQ2 & SignalFilter.MAX_RSSI);
                byte b2 = (byte) (iQ3 & SignalFilter.MAX_RSSI);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.s;
                    if ((iQ & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[iQ2] && zArr[iQ3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.s = z2;
                    if (!D(z2, b, b2)) {
                        if (this.s) {
                            I(b, b2);
                            if (this.x && N(b)) {
                                if (!x(b)) {
                                    this.n.e(n(b));
                                    if ((b2 & 224) != 0) {
                                        this.n.e(n(b2));
                                    }
                                } else if (F(b, b2)) {
                                    this.n.e(t(b2));
                                } else if (y(b, b2)) {
                                    this.n.f();
                                    this.n.e(s(b, b2));
                                } else if (z(b, b2)) {
                                    u(b2);
                                } else if (B(b, b2)) {
                                    w(b, b2);
                                } else if (G(b, b2)) {
                                    this.n.f = b2 - 32;
                                } else if (A(b, b2)) {
                                    v(b2);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            J();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i2 = this.q;
            if (i2 == 1 || i2 == 3) {
                this.o = p();
                this.y = h();
            }
        }
    }

    @Override // h8.e
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ p dequeueInputBuffer() throws m {
        return super.dequeueInputBuffer();
    }

    @Override // h8.e, k6.d
    /* JADX INFO: renamed from: f */
    public q dequeueOutputBuffer() throws m {
        q qVarG;
        q qVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (qVarDequeueOutputBuffer != null) {
            return qVarDequeueOutputBuffer;
        }
        if (!M() || (qVarG = g()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        qVarG.o(h(), c(), Long.MAX_VALUE);
        return qVarG;
    }

    @Override // h8.e, k6.d
    public void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        K(0);
        L(4);
        J();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // h8.e
    protected boolean i() {
        return this.o != this.p;
    }

    @Override // h8.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ void queueInputBuffer(p pVar) throws m {
        super.queueInputBuffer(pVar);
    }

    @Override // h8.e, k6.d
    public void release() {
    }

    @Override // h8.e, g8.l
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }
}
