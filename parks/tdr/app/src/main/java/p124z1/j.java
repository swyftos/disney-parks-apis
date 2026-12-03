package p124z1;

import K0.r;
import N0.C0574a;
import N0.v;
import androidx.media3.common.ParserException;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p023e1.S;
import v5.t;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f21853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private S.c f21856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private S.a f21857r;

    /* JADX INFO: compiled from: VorbisReader.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.c f21858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S.a f21859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f21860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S.b[] f21861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21862e;

        public a(S.c cVar, S.a aVar, byte[] bArr, S.b[] bVarArr, int i5) {
            this.f21858a = cVar;
            this.f21859b = aVar;
            this.f21860c = bArr;
            this.f21861d = bVarArr;
            this.f21862e = i5;
        }
    }

    j() {
    }

    static void n(v vVar, long j5) {
        if (vVar.b() < vVar.g() + 4) {
            vVar.R(Arrays.copyOf(vVar.e(), vVar.g() + 4));
        } else {
            vVar.T(vVar.g() + 4);
        }
        byte[] bArrE = vVar.e();
        bArrE[vVar.g() - 4] = (byte) (j5 & 255);
        bArrE[vVar.g() - 3] = (byte) ((j5 >>> 8) & 255);
        bArrE[vVar.g() - 2] = (byte) ((j5 >>> 16) & 255);
        bArrE[vVar.g() - 1] = (byte) ((j5 >>> 24) & 255);
    }

    private static int o(byte b5, a aVar) {
        return !aVar.f21861d[p(b5, aVar.f21862e, 1)].f17029a ? aVar.f21858a.f17039g : aVar.f21858a.f17040h;
    }

    static int p(byte b5, int i5, int i6) {
        return (b5 >> i6) & (255 >>> (8 - i5));
    }

    public static boolean r(v vVar) {
        try {
            return S.o(1, vVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p124z1.i
    protected void e(long j5) {
        super.e(j5);
        this.f21855p = j5 != 0;
        S.c cVar = this.f21856q;
        this.f21854o = cVar != null ? cVar.f17039g : 0;
    }

    @Override // p124z1.i
    protected long f(v vVar) {
        if ((vVar.e()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(vVar.e()[0], (a) C0574a.i(this.f21853n));
        long j5 = this.f21855p ? (this.f21854o + iO) / 4 : 0;
        n(vVar, j5);
        this.f21855p = true;
        this.f21854o = iO;
        return j5;
    }

    @Override // p124z1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j5, i.b bVar) throws IOException {
        if (this.f21853n != null) {
            C0574a.e(bVar.f21851a);
            return false;
        }
        a aVarQ = q(vVar);
        this.f21853n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        S.c cVar = aVarQ.f21858a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f17042j);
        arrayList.add(aVarQ.f21860c);
        bVar.f21851a = new r.b().o0("audio/vorbis").M(cVar.f17037e).j0(cVar.f17036d).N(cVar.f17034b).p0(cVar.f17035c).b0(arrayList).h0(S.d(t.w(aVarQ.f21859b.f17027b))).K();
        return true;
    }

    @Override // p124z1.i
    protected void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f21853n = null;
            this.f21856q = null;
            this.f21857r = null;
        }
        this.f21854o = 0;
        this.f21855p = false;
    }

    a q(v vVar) throws IOException {
        S.c cVar = this.f21856q;
        if (cVar == null) {
            this.f21856q = S.l(vVar);
            return null;
        }
        S.a aVar = this.f21857r;
        if (aVar == null) {
            this.f21857r = S.j(vVar);
            return null;
        }
        byte[] bArr = new byte[vVar.g()];
        System.arraycopy(vVar.e(), 0, bArr, 0, vVar.g());
        S.b[] bVarArrM = S.m(vVar, cVar.f17034b);
        return new a(cVar, aVar, bArr, bVarArrM, S.b(bVarArrM.length - 1));
    }
}
