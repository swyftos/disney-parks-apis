package p124z1;

import K0.r;
import K0.x;
import N0.C0574a;
import N0.v;
import androidx.media3.common.ParserException;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p023e1.H;
import p023e1.S;
import v5.t;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f21835o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f21836p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21837n;

    h() {
    }

    private static boolean n(v vVar, byte[] bArr) {
        if (vVar.a() < bArr.length) {
            return false;
        }
        int iF = vVar.f();
        byte[] bArr2 = new byte[bArr.length];
        vVar.l(bArr2, 0, bArr.length);
        vVar.U(iF);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(v vVar) {
        return n(vVar, f21835o);
    }

    @Override // p124z1.i
    protected long f(v vVar) {
        return c(H.e(vVar.e()));
    }

    @Override // p124z1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j5, i.b bVar) throws ParserException {
        if (n(vVar, f21835o)) {
            byte[] bArrCopyOf = Arrays.copyOf(vVar.e(), vVar.g());
            int iC = H.c(bArrCopyOf);
            List<byte[]> listA = H.a(bArrCopyOf);
            if (bVar.f21851a != null) {
                return true;
            }
            bVar.f21851a = new r.b().o0("audio/opus").N(iC).p0(48000).b0(listA).K();
            return true;
        }
        byte[] bArr = f21836p;
        if (!n(vVar, bArr)) {
            C0574a.i(bVar.f21851a);
            return false;
        }
        C0574a.i(bVar.f21851a);
        if (this.f21837n) {
            return true;
        }
        this.f21837n = true;
        vVar.V(bArr.length);
        x xVarD = S.d(t.w(S.k(vVar, false, false).f17027b));
        if (xVarD == null) {
            return true;
        }
        bVar.f21851a = bVar.f21851a.a().h0(xVarD.b(bVar.f21851a.f1905k)).K();
        return true;
    }

    @Override // p124z1.i
    protected void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f21837n = false;
        }
    }
}
