package androidx.media3.exoplayer.source;

import M0.C1466a;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class n implements O0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.d f20637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f20639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f20640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20641e;

    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void b(M0.v vVar);
    }

    public n(O0.d dVar, int i10, a aVar) {
        C1466a.a(i10 > 0);
        this.f20637a = dVar;
        this.f20638b = i10;
        this.f20639c = aVar;
        this.f20640d = new byte[1];
        this.f20641e = i10;
    }

    private boolean p() throws IOException {
        if (this.f20637a.c(this.f20640d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f20640d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int iC = this.f20637a.c(bArr, i12, i11);
            if (iC == -1) {
                return false;
            }
            i12 += iC;
            i11 -= iC;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f20639c.b(new M0.v(bArr, i10));
        }
        return true;
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f20641e == 0) {
            if (!p()) {
                return -1;
            }
            this.f20641e = this.f20638b;
        }
        int iC = this.f20637a.c(bArr, i10, Math.min(this.f20641e, i11));
        if (iC != -1) {
            this.f20641e -= iC;
        }
        return iC;
    }

    @Override // O0.d
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // O0.d
    public Map<String, List<String>> e() {
        return this.f20637a.e();
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f20637a.getUri();
    }

    @Override // O0.d
    public void h(O0.o oVar) {
        C1466a.e(oVar);
        this.f20637a.h(oVar);
    }

    @Override // O0.d
    public long i(O0.g gVar) {
        throw new UnsupportedOperationException();
    }
}
