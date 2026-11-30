package c8;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.LinearLayoutManager;
import b8.k;
import b8.q;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.map.NodeType;
import com.google.common.base.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z5.e0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends e {
    private final int i;
    private final int j;
    private final int k;
    private final long l;
    private List<y5.a> o;
    private List<y5.a> p;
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
    private static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, NodeType.POI_ICON_ITEM, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] E = {193, LicenseCode.CODE_LICENSE_SERVICE_LICENSE_STATUS_ERROR, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION, LicenseCode.CODE_LICENSE_SERVICE_LICENSE_SIGN_ERROR, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final e0 h = new e0();
    private final ArrayList<C0065a> m = new ArrayList<>();
    private C0065a n = new C0065a(0, 4);
    private int w = 0;

    /* JADX INFO: renamed from: c8.a$a, reason: collision with other inner class name */
    private static final class C0065a {
        private final List<C0066a> a = new ArrayList();
        private final List<SpannableString> b = new ArrayList();
        private final StringBuilder c = new StringBuilder();
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* JADX INFO: renamed from: c8.a$a$a, reason: collision with other inner class name */
        private static class C0066a {
            public final int a;
            public final boolean b;
            public int c;

            public C0066a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }

        public C0065a(int i, int i2) {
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
                C0066a c0066a = this.a.get(i5);
                boolean z2 = c0066a.b;
                int i11 = c0066a.a;
                if (i11 != 8) {
                    boolean z3 = i11 == 7;
                    if (i11 != 7) {
                        i4 = a.B[i11];
                    }
                    z = z3;
                }
                int i12 = c0066a.c;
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
                    C0066a c0066a = this.a.get(size);
                    int i = c0066a.c;
                    if (i != length) {
                        return;
                    }
                    c0066a.c = i - 1;
                }
            }
        }

        public y5.a g(int i) {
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
            return new y5.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i5, 1).k(f).l(i).a();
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
            this.a.add(new C0066a(i, z, this.c.length()));
        }
    }

    public a(String str, int i, long j) {
        if (j != -9223372036854775807L) {
            p.d(j >= 16000);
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
            v.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = 0;
            this.j = 0;
        } else {
            this.k = 1;
            this.j = 1;
        }
        O(0);
        N();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    private void A(byte b, byte b2) {
        int i = z[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.n.d) {
            if (this.q != 1 && !this.n.i()) {
                C0065a c0065a = new C0065a(this.q, this.r);
                this.n = c0065a;
                this.m.add(c0065a);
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

    private static boolean B(byte b) {
        return (b & 224) == 0;
    }

    private static boolean C(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    private static boolean D(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    private static boolean E(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    private static boolean F(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    private static boolean G(byte b) {
        return (b & 240) == 16;
    }

    private boolean H(boolean z2, byte b, byte b2) {
        if (!z2 || !G(b)) {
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

    private static boolean I(byte b) {
        return (b & 246) == 20;
    }

    private static boolean J(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    private static boolean K(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    private static boolean L(byte b) {
        return 1 <= b && b <= 15;
    }

    private void M(byte b, byte b2) {
        if (L(b)) {
            this.x = false;
            return;
        }
        if (I(b)) {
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

    private void N() {
        this.n.j(this.q);
        this.m.clear();
        this.m.add(this.n);
    }

    private void O(int i) {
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
        N();
        if (i2 == 3 || i == 1 || i == 0) {
            this.o = Collections.EMPTY_LIST;
        }
    }

    private void P(int i) {
        this.r = i;
        this.n.m(i);
    }

    private boolean Q() {
        return (this.l == -9223372036854775807L || this.y == -9223372036854775807L || l() - this.y < this.l) ? false : true;
    }

    private boolean R(byte b) {
        if (B(b)) {
            this.w = s(b);
        }
        return this.w == this.k;
    }

    private static char r(byte b) {
        return (char) C[(b & 127) - 32];
    }

    private static int s(byte b) {
        return (b >> 3) & 1;
    }

    private List<y5.a> t() {
        int size = this.m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            y5.a aVarG = this.m.get(i).g(LinearLayoutManager.INVALID_OFFSET);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            y5.a aVar = (y5.a) arrayList.get(i2);
            if (aVar != null) {
                if (aVar.i != iMin) {
                    aVar = (y5.a) p.s(this.m.get(i2).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char u(byte b) {
        return (char) E[b & 31];
    }

    private static char v(byte b) {
        return (char) F[b & 31];
    }

    private static char w(byte b, byte b2) {
        return (b & 1) == 0 ? u(b2) : v(b2);
    }

    private static char x(byte b) {
        return (char) D[b & 15];
    }

    private void y(byte b) {
        this.n.e(' ');
        this.n.p((b >> 1) & 7, (b & 1) == 1);
    }

    private void z(byte b) {
        if (b == 32) {
            O(2);
            return;
        }
        if (b == 41) {
            O(3);
            return;
        }
        switch (b) {
            case 37:
                O(1);
                P(2);
                break;
            case 38:
                O(1);
                P(3);
                break;
            case 39:
                O(1);
                P(4);
                break;
            default:
                int i = this.q;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.o = Collections.EMPTY_LIST;
                                if (i == 1 || i == 3) {
                                    N();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.n.i()) {
                                    this.n.k();
                                    break;
                                }
                                break;
                            case 46:
                                N();
                                break;
                            case 47:
                                this.o = t();
                                N();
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

    @Override // c8.e, b8.l
    public /* bridge */ /* synthetic */ void f(long j) {
        super.f(j);
    }

    @Override // c8.e
    public void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        O(0);
        P(4);
        N();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // c8.e
    protected k g() {
        List<y5.a> list = this.o;
        this.p = list;
        return new f((List) p.s(list));
    }

    public String getName() {
        return "Cea608Decoder";
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // c8.e
    protected void h(b8.p pVar) {
        boolean z2;
        ByteBuffer byteBuffer = (ByteBuffer) p.s(((e6.f) pVar).d);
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
                byte b = (byte) (iQ2 & 127);
                byte b2 = (byte) (iQ3 & 127);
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
                    if (!H(z2, b, b2)) {
                        if (this.s) {
                            M(b, b2);
                            if (this.x && R(b)) {
                                if (!B(b)) {
                                    this.n.e(r(b));
                                    if ((b2 & 224) != 0) {
                                        this.n.e(r(b2));
                                    }
                                } else if (J(b, b2)) {
                                    this.n.e(x(b2));
                                } else if (C(b, b2)) {
                                    this.n.f();
                                    this.n.e(w(b, b2));
                                } else if (D(b, b2)) {
                                    y(b2);
                                } else if (F(b, b2)) {
                                    A(b, b2);
                                } else if (K(b, b2)) {
                                    this.n.f = b2 - 32;
                                } else if (E(b, b2)) {
                                    z(b2);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            N();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i2 = this.q;
            if (i2 == 1 || i2 == 3) {
                this.o = t();
                this.y = l();
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ b8.p d() {
        return super.d();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: j */
    public q a() {
        q qVarK;
        q qVarA = super.a();
        if (qVarA != null) {
            return qVarA;
        }
        if (!Q() || (qVarK = k()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        qVarK.s(l(), g(), Long.MAX_VALUE);
        return qVarK;
    }

    @Override // c8.e
    protected boolean m() {
        return this.o != this.p;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void b(b8.p pVar) {
        super.b(pVar);
    }

    @Override // c8.e
    public void release() {
    }
}
