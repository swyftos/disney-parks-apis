package androidx.media3.exoplayer.source;

import N0.C0574a;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class n implements P0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P0.d f11285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f11287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f11288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11289e;

    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void a(N0.v vVar);
    }

    public n(P0.d dVar, int i5, a aVar) {
        C0574a.a(i5 > 0);
        this.f11285a = dVar;
        this.f11286b = i5;
        this.f11287c = aVar;
        this.f11288d = new byte[1];
        this.f11289e = i5;
    }

    private boolean p() throws IOException {
        if (this.f11285a.c(this.f11288d, 0, 1) == -1) {
            return false;
        }
        int i5 = (this.f11288d[0] & 255) << 4;
        if (i5 == 0) {
            return true;
        }
        byte[] bArr = new byte[i5];
        int i6 = i5;
        int i7 = 0;
        while (i6 > 0) {
            int iC = this.f11285a.c(bArr, i7, i6);
            if (iC == -1) {
                return false;
            }
            i7 += iC;
            i6 -= iC;
        }
        while (i5 > 0 && bArr[i5 - 1] == 0) {
            i5--;
        }
        if (i5 > 0) {
            this.f11287c.a(new N0.v(bArr, i5));
        }
        return true;
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f11289e == 0) {
            if (!p()) {
                return -1;
            }
            this.f11289e = this.f11286b;
        }
        int iC = this.f11285a.c(bArr, i5, Math.min(this.f11289e, i6));
        if (iC != -1) {
            this.f11289e -= iC;
        }
        return iC;
    }

    @Override // P0.d
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // P0.d
    public void d(P0.o oVar) {
        C0574a.e(oVar);
        this.f11285a.d(oVar);
    }

    @Override // P0.d
    public Map<String, List<String>> f() {
        return this.f11285a.f();
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f11285a.getUri();
    }

    @Override // P0.d
    public long h(P0.g gVar) {
        throw new UnsupportedOperationException();
    }
}
