package p124z1;

import N0.C0574a;
import N0.G;
import N0.v;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.w;
import p023e1.x;
import p023e1.y;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f21809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f21810o;

    /* JADX INFO: compiled from: FlacReader.java */
    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f21811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.a f21812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21813c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f21814d = -1;

        public a(y yVar, y.a aVar) {
            this.f21811a = yVar;
            this.f21812b = aVar;
        }

        @Override // p124z1.g
        public long a(InterfaceC1162q interfaceC1162q) {
            long j5 = this.f21814d;
            if (j5 < 0) {
                return -1L;
            }
            long j6 = -(j5 + 2);
            this.f21814d = -1L;
            return j6;
        }

        @Override // p124z1.g
        public J b() {
            C0574a.g(this.f21813c != -1);
            return new x(this.f21811a, this.f21813c);
        }

        @Override // p124z1.g
        public void c(long j5) {
            long[] jArr = this.f21812b.f17181a;
            this.f21814d = jArr[G.g(jArr, j5, true, true)];
        }

        public void d(long j5) {
            this.f21813c = j5;
        }
    }

    b() {
    }

    private int n(v vVar) {
        int i5 = (vVar.e()[2] & 255) >> 4;
        if (i5 == 6 || i5 == 7) {
            vVar.V(4);
            vVar.O();
        }
        int iJ = p023e1.v.j(vVar, i5);
        vVar.U(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(v vVar) {
        return vVar.a() >= 5 && vVar.H() == 127 && vVar.J() == 1179402563;
    }

    @Override // p124z1.i
    protected long f(v vVar) {
        if (o(vVar.e())) {
            return n(vVar);
        }
        return -1L;
    }

    @Override // p124z1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j5, i.b bVar) {
        byte[] bArrE = vVar.e();
        y yVar = this.f21809n;
        if (yVar == null) {
            y yVar2 = new y(bArrE, 17);
            this.f21809n = yVar2;
            bVar.f21851a = yVar2.g(Arrays.copyOfRange(bArrE, 9, vVar.g()), null);
            return true;
        }
        if ((bArrE[0] & 127) == 3) {
            y.a aVarF = w.f(vVar);
            y yVarB = yVar.b(aVarF);
            this.f21809n = yVarB;
            this.f21810o = new a(yVarB, aVarF);
            return true;
        }
        if (!o(bArrE)) {
            return true;
        }
        a aVar = this.f21810o;
        if (aVar != null) {
            aVar.d(j5);
            bVar.f21852b = this.f21810o;
        }
        C0574a.e(bVar.f21851a);
        return false;
    }

    @Override // p124z1.i
    protected void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f21809n = null;
            this.f21810o = null;
        }
    }
}
