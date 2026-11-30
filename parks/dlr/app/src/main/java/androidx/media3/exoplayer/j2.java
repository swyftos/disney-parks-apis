package androidx.media3.exoplayer;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class j2 {
    private final h2 a;
    private final int b;
    private final h2 c;
    private int d = 0;
    private boolean e = false;
    private boolean f = false;

    public j2(h2 h2Var, h2 h2Var2, int i) {
        this.a = h2Var;
        this.b = i;
        this.c = h2Var2;
    }

    private boolean A() {
        return this.d == 3;
    }

    private void C(h2 h2Var, b7.b1 b1Var, e eVar, long j, boolean z) throws m {
        if (z(h2Var)) {
            if (b1Var != h2Var.getStream()) {
                d(h2Var, eVar);
            } else if (z) {
                h2Var.i(j, true);
            }
        }
    }

    private void E(boolean z) {
        if (z) {
            if (this.e) {
                this.a.reset();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ((h2) com.google.common.base.s.s(this.c)).reset();
            this.f = false;
        }
    }

    private int K(h2 h2Var, l1 l1Var, e7.y yVar, e eVar) throws m {
        if (h2Var == null || !z(h2Var) || ((h2Var == this.a && w()) || (h2Var == this.c && A()))) {
            return 1;
        }
        b7.b1 stream = h2Var.getStream();
        b7.b1[] b1VarArr = l1Var.c;
        int i = this.b;
        boolean z = stream != b1VarArr[i];
        boolean zC = yVar.c(i);
        if (zC && !z) {
            return 1;
        }
        if (!h2Var.isCurrentStreamFinal()) {
            h2Var.q(i(yVar.c[this.b]), (b7.b1) com.google.common.base.s.s(l1Var.c[this.b]), l1Var.n(), l1Var.m(), l1Var.h.a);
            return 3;
        }
        if (!h2Var.isEnded()) {
            return 0;
        }
        d(h2Var, eVar);
        if (!zC || u()) {
            E(h2Var == this.a);
        }
        return 1;
    }

    private void P(h2 h2Var, long j) {
        h2Var.setCurrentStreamFinal();
        if (h2Var instanceof d7.i) {
            ((d7.i) h2Var).o0(j);
        }
    }

    private void a0(boolean z) throws m {
        if (z) {
            ((h2) com.google.common.base.s.s(this.c)).handleMessage(17, this.a);
        } else {
            this.a.handleMessage(17, com.google.common.base.s.s(this.c));
        }
    }

    private void d(h2 h2Var, e eVar) {
        com.google.common.base.s.y(this.a == h2Var || this.c == h2Var);
        if (z(h2Var)) {
            eVar.a(h2Var);
            g(h2Var);
            h2Var.disable();
        }
    }

    private void g(h2 h2Var) {
        if (h2Var.getState() == 2) {
            h2Var.stop();
        }
    }

    private static androidx.media3.common.a[] i(e7.r rVar) {
        int length = rVar != null ? rVar.length() : 0;
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[length];
        for (int i = 0; i < length; i++) {
            aVarArr[i] = ((e7.r) com.google.common.base.s.s(rVar)).getFormat(i);
        }
        return aVarArr;
    }

    private h2 l(l1 l1Var) {
        if (l1Var != null && l1Var.c[this.b] != null) {
            if (this.a.getStream() == l1Var.c[this.b]) {
                return this.a;
            }
            h2 h2Var = this.c;
            if (h2Var != null && h2Var.getStream() == l1Var.c[this.b]) {
                return this.c;
            }
        }
        return null;
    }

    private boolean p(l1 l1Var, h2 h2Var) {
        if (h2Var == null) {
            return true;
        }
        b7.b1 b1Var = l1Var.c[this.b];
        if (h2Var.getStream() == null || (h2Var.getStream() == b1Var && (b1Var == null || h2Var.hasReadStreamToEnd() || q(h2Var, l1Var)))) {
            return true;
        }
        l1 l1VarK = l1Var.k();
        return l1VarK != null && l1VarK.c[this.b] == h2Var.getStream();
    }

    private boolean q(h2 h2Var, l1 l1Var) {
        l1 l1VarK = l1Var.k();
        if (l1Var.h.g && l1VarK != null && l1VarK.f) {
            return (h2Var instanceof d7.i) || (h2Var instanceof v6.c) || h2Var.getReadingPositionUs() >= l1VarK.n();
        }
        return false;
    }

    private boolean w() {
        int i = this.d;
        return i == 2 || i == 4;
    }

    private static boolean z(h2 h2Var) {
        return h2Var.getState() != 0;
    }

    public void B(b7.b1 b1Var, e eVar, long j, boolean z) throws m {
        C(this.a, b1Var, eVar, j, z);
        h2 h2Var = this.c;
        if (h2Var != null) {
            C(h2Var, b1Var, eVar, j, z);
        }
    }

    public void D() throws m {
        int i = this.d;
        if (i == 3 || i == 4) {
            a0(i == 4);
            this.d = this.d != 4 ? 1 : 0;
        } else if (i == 2) {
            this.d = 0;
        }
    }

    public void F(e7.y yVar, e7.y yVar2, long j) {
        int i;
        boolean zC = yVar.c(this.b);
        boolean zC2 = yVar2.c(this.b);
        h2 h2Var = (this.c == null || (i = this.d) == 3 || (i == 0 && z(this.a))) ? this.a : (h2) com.google.common.base.s.s(this.c);
        if (!zC || h2Var.isCurrentStreamFinal()) {
            return;
        }
        boolean z = m() == -2;
        l6.a0[] a0VarArr = yVar.b;
        int i2 = this.b;
        l6.a0 a0Var = a0VarArr[i2];
        l6.a0 a0Var2 = yVar2.b[i2];
        if (!zC2 || !Objects.equals(a0Var2, a0Var) || z || u()) {
            P(h2Var, j);
        }
    }

    public void G(l1 l1Var) throws IOException {
        ((h2) com.google.common.base.s.s(l(l1Var))).maybeThrowStreamError();
    }

    public void H() {
        this.a.release();
        this.e = false;
        h2 h2Var = this.c;
        if (h2Var != null) {
            h2Var.release();
            this.f = false;
        }
    }

    public void I(long j, long j2) throws m {
        if (z(this.a)) {
            this.a.render(j, j2);
        }
        h2 h2Var = this.c;
        if (h2Var == null || !z(h2Var)) {
            return;
        }
        this.c.render(j, j2);
    }

    public int J(l1 l1Var, e7.y yVar, e eVar) throws m {
        int iK = K(this.a, l1Var, yVar, eVar);
        return iK == 1 ? K(this.c, l1Var, yVar, eVar) : iK;
    }

    public void L() {
        if (!z(this.a)) {
            E(true);
        }
        h2 h2Var = this.c;
        if (h2Var == null || z(h2Var)) {
            return;
        }
        E(false);
    }

    public void M(l1 l1Var, long j, boolean z) throws m {
        h2 h2VarL = l(l1Var);
        if (h2VarL != null) {
            h2VarL.i(j, z);
        }
    }

    public void N(long j) {
        int i;
        if (z(this.a) && (i = this.d) != 4 && i != 2) {
            P(this.a, j);
        }
        h2 h2Var = this.c;
        if (h2Var == null || !z(h2Var) || this.d == 3) {
            return;
        }
        P(this.c, j);
    }

    public void O(l1 l1Var, long j) {
        P((h2) com.google.common.base.s.s(l(l1Var)), j);
    }

    public void Q(float f, float f2) throws m {
        this.a.setPlaybackSpeed(f, f2);
        h2 h2Var = this.c;
        if (h2Var != null) {
            h2Var.setPlaybackSpeed(f, f2);
        }
    }

    public void R(l6.c0 c0Var) throws m {
        this.a.handleMessage(18, c0Var);
        h2 h2Var = this.c;
        if (h2Var != null) {
            h2Var.handleMessage(18, c0Var);
        }
    }

    public void S(e6.d0 d0Var) {
        this.a.o(d0Var);
        h2 h2Var = this.c;
        if (h2Var != null) {
            h2Var.o(d0Var);
        }
    }

    public void T(h7.t tVar) throws m {
        if (m() == 2 || m() == 4) {
            this.a.handleMessage(7, tVar);
            h2 h2Var = this.c;
            if (h2Var != null) {
                h2Var.handleMessage(7, tVar);
            }
        }
    }

    public void U(Object obj) throws m {
        if (m() != 2) {
            return;
        }
        int i = this.d;
        if (i == 4 || i == 1) {
            ((h2) com.google.common.base.s.s(this.c)).handleMessage(1, obj);
        } else {
            this.a.handleMessage(1, obj);
        }
    }

    public void V(float f) throws m {
        if (m() != 1) {
            return;
        }
        this.a.handleMessage(2, Float.valueOf(f));
        h2 h2Var = this.c;
        if (h2Var != null) {
            h2Var.handleMessage(2, Float.valueOf(f));
        }
    }

    public void W() throws m {
        if (this.a.getState() == 1 && this.d != 4) {
            this.a.start();
            return;
        }
        h2 h2Var = this.c;
        if (h2Var == null || h2Var.getState() != 1 || this.d == 3) {
            return;
        }
        this.c.start();
    }

    public void X() {
        int i;
        com.google.common.base.s.y(!u());
        if (z(this.a)) {
            i = 3;
        } else {
            h2 h2Var = this.c;
            i = (h2Var == null || !z(h2Var)) ? 2 : 4;
        }
        this.d = i;
    }

    public void Y() {
        if (z(this.a)) {
            g(this.a);
        }
        h2 h2Var = this.c;
        if (h2Var == null || !z(h2Var)) {
            return;
        }
        g(this.c);
    }

    public boolean Z(l1 l1Var, long j) {
        h2 h2VarL = l(l1Var);
        return h2VarL != null && h2VarL.s(j);
    }

    public boolean a(l1 l1Var) {
        h2 h2VarL = l(l1Var);
        return h2VarL == null || h2VarL.hasReadStreamToEnd() || h2VarL.isReady() || h2VarL.isEnded();
    }

    public void b(e eVar) throws m {
        d(this.a, eVar);
        h2 h2Var = this.c;
        if (h2Var != null) {
            boolean z = z(h2Var) && this.d != 3;
            d(this.c, eVar);
            E(false);
            if (z) {
                a0(true);
            }
        }
        this.d = 0;
    }

    public void c(e eVar) {
        if (u()) {
            int i = this.d;
            boolean z = i == 4 || i == 2;
            int i2 = i != 4 ? 0 : 1;
            d(z ? this.a : (h2) com.google.common.base.s.s(this.c), eVar);
            E(z);
            this.d = i2;
        }
    }

    public void e(l6.a0 a0Var, e7.r rVar, b7.b1 b1Var, long j, boolean z, boolean z2, long j2, long j3, b7.d0.b bVar, e eVar) throws m {
        androidx.media3.common.a[] aVarArrI = i(rVar);
        int i = this.d;
        if (i == 0 || i == 2 || i == 4) {
            this.e = true;
            this.a.k(a0Var, aVarArrI, b1Var, j, z, z2, j2, j3, bVar);
            eVar.c(this.a);
        } else {
            this.f = true;
            ((h2) com.google.common.base.s.s(this.c)).k(a0Var, aVarArrI, b1Var, j, z, z2, j2, j3, bVar);
            eVar.c(this.c);
        }
    }

    public void f() {
        if (z(this.a)) {
            this.a.p();
            return;
        }
        h2 h2Var = this.c;
        if (h2Var == null || !z(h2Var)) {
            return;
        }
        this.c.p();
    }

    public int h() {
        boolean z = z(this.a);
        h2 h2Var = this.c;
        return (z ? 1 : 0) + ((h2Var == null || !z(h2Var)) ? 0 : 1);
    }

    public long j(long j, long j2) {
        long jU = z(this.a) ? this.a.u(j, j2) : Long.MAX_VALUE;
        h2 h2Var = this.c;
        return (h2Var == null || !z(h2Var)) ? jU : Math.min(jU, this.c.u(j, j2));
    }

    public long k(l1 l1Var) {
        h2 h2VarL = l(l1Var);
        Objects.requireNonNull(h2VarL);
        return h2VarL.getReadingPositionUs();
    }

    public int m() {
        return this.a.getTrackType();
    }

    public void n(int i, Object obj, l1 l1Var) throws m {
        ((h2) com.google.common.base.s.s(l(l1Var))).handleMessage(i, obj);
    }

    public boolean o(l1 l1Var) {
        return p(l1Var, this.a) && p(l1Var, this.c);
    }

    public boolean r(l1 l1Var) {
        return ((h2) com.google.common.base.s.s(l(l1Var))).hasReadStreamToEnd();
    }

    public boolean s() {
        return this.c != null;
    }

    public boolean t() {
        boolean zIsEnded = z(this.a) ? this.a.isEnded() : true;
        h2 h2Var = this.c;
        return (h2Var == null || !z(h2Var)) ? zIsEnded : this.c.isEnded() & zIsEnded;
    }

    public boolean u() {
        return w() || A();
    }

    public boolean v(l1 l1Var) {
        return (w() && l(l1Var) == this.a) || (A() && l(l1Var) == this.c);
    }

    public boolean x(l1 l1Var) {
        return l(l1Var) != null;
    }

    public boolean y() {
        int i = this.d;
        return (i == 0 || i == 2 || i == 4) ? z(this.a) : z((h2) com.google.common.base.s.s(this.c));
    }
}
