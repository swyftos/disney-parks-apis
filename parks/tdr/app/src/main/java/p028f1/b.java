package p028f1;

import N0.C0574a;
import N0.G;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1153h;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.O;
import p023e1.r;
import p023e1.u;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements InterfaceC1161p {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f17289r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f17292u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f17303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f17304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private O f17305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private J f17306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f17287p = new u() { // from class: f1.a
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f17288q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f17290s = G.q0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f17291t = G.q0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f17289r = iArr;
        f17292u = iArr[8];
    }

    public b() {
        this(0);
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new b()};
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void g() {
        C0574a.i(this.f17305m);
        G.h(this.f17304l);
    }

    private static int i(int i5, long j5) {
        return (int) ((((long) i5) * 8000000) / j5);
    }

    private J j(long j5, boolean z4) {
        return new C1153h(j5, this.f17300h, i(this.f17301i, 20000L), this.f17301i, z4);
    }

    private int l(int i5) throws ParserException {
        if (n(i5)) {
            return this.f17295c ? f17289r[i5] : f17288q[i5];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f17295c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i5);
        throw ParserException.a(sb.toString(), null);
    }

    private boolean m(int i5) {
        if (this.f17295c) {
            return false;
        }
        return i5 < 12 || i5 > 14;
    }

    private boolean n(int i5) {
        if (i5 < 0 || i5 > 15) {
            return false;
        }
        return o(i5) || m(i5);
    }

    private boolean o(int i5) {
        if (this.f17295c) {
            return i5 < 10 || i5 > 13;
        }
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    private void p() {
        if (this.f17307o) {
            return;
        }
        this.f17307o = true;
        boolean z4 = this.f17295c;
        this.f17305m.a(new K0.r.b().o0(z4 ? "audio/amr-wb" : "audio/3gpp").f0(f17292u).N(1).p0(z4 ? 16000 : 8000).K());
    }

    @RequiresNonNull({"extractorOutput"})
    private void q(long j5, int i5) {
        int i6;
        if (this.f17299g) {
            return;
        }
        int i7 = this.f17294b;
        if ((i7 & 1) == 0 || j5 == -1 || !((i6 = this.f17301i) == -1 || i6 == this.f17297e)) {
            J.b bVar = new J.b(-9223372036854775807L);
            this.f17306n = bVar;
            this.f17304l.q(bVar);
            this.f17299g = true;
            return;
        }
        if (this.f17302j >= 20 || i5 == -1) {
            J j6 = j(j5, (i7 & 2) != 0);
            this.f17306n = j6;
            this.f17304l.q(j6);
            this.f17299g = true;
        }
    }

    private static boolean r(InterfaceC1162q interfaceC1162q, byte[] bArr) throws IOException {
        interfaceC1162q.g();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC1162q.o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int s(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.g();
        interfaceC1162q.o(this.f17293a, 0, 1);
        byte b5 = this.f17293a[0];
        if ((b5 & 131) <= 0) {
            return l((b5 >> 3) & 15);
        }
        throw ParserException.a("Invalid padding bits for frame header " + ((int) b5), null);
    }

    private boolean t(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr = f17290s;
        if (r(interfaceC1162q, bArr)) {
            this.f17295c = false;
            interfaceC1162q.m(bArr.length);
            return true;
        }
        byte[] bArr2 = f17291t;
        if (!r(interfaceC1162q, bArr2)) {
            return false;
        }
        this.f17295c = true;
        interfaceC1162q.m(bArr2.length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    private int u(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f17298f == 0) {
            try {
                int iS = s(interfaceC1162q);
                this.f17297e = iS;
                this.f17298f = iS;
                if (this.f17301i == -1) {
                    this.f17300h = interfaceC1162q.getPosition();
                    this.f17301i = this.f17297e;
                }
                if (this.f17301i == this.f17297e) {
                    this.f17302j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iF = this.f17305m.f(interfaceC1162q, this.f17298f, true);
        if (iF == -1) {
            return -1;
        }
        int i5 = this.f17298f - iF;
        this.f17298f = i5;
        if (i5 > 0) {
            return 0;
        }
        this.f17305m.b(this.f17303k + this.f17296d, 1, this.f17297e, 0, null);
        this.f17296d += 20000;
        return 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f17296d = 0L;
        this.f17297e = 0;
        this.f17298f = 0;
        if (j5 != 0) {
            J j7 = this.f17306n;
            if (j7 instanceof C1153h) {
                this.f17303k = ((C1153h) j7).b(j5);
                return;
            }
        }
        this.f17303k = 0L;
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return t(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        g();
        if (interfaceC1162q.getPosition() == 0 && !t(interfaceC1162q)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        p();
        int iU = u(interfaceC1162q);
        q(interfaceC1162q.b(), iU);
        return iU;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f17304l = rVar;
        this.f17305m = rVar.s(0, 1);
        rVar.n();
    }

    public b(int i5) {
        this.f17294b = (i5 & 2) != 0 ? i5 | 1 : i5;
        this.f17293a = new byte[1];
        this.f17301i = -1;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
