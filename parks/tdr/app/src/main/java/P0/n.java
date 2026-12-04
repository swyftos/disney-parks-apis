package P0;

import N0.C0574a;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f3702c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f3703d = Collections.EMPTY_MAP;

    public n(d dVar) {
        this.f3700a = (d) C0574a.e(dVar);
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws IOException {
        int iC = this.f3700a.c(bArr, i5, i6);
        if (iC != -1) {
            this.f3701b += (long) iC;
        }
        return iC;
    }

    @Override // P0.d
    public void close() throws IOException {
        this.f3700a.close();
    }

    @Override // P0.d
    public void d(o oVar) {
        C0574a.e(oVar);
        this.f3700a.d(oVar);
    }

    @Override // P0.d
    public Map<String, List<String>> f() {
        return this.f3700a.f();
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f3700a.getUri();
    }

    @Override // P0.d
    public long h(g gVar) throws IOException {
        this.f3702c = gVar.f3635a;
        this.f3703d = Collections.EMPTY_MAP;
        long jH = this.f3700a.h(gVar);
        this.f3702c = (Uri) C0574a.e(getUri());
        this.f3703d = f();
        return jH;
    }

    public long p() {
        return this.f3701b;
    }

    public Uri q() {
        return this.f3702c;
    }

    public Map<String, List<String>> r() {
        return this.f3703d;
    }

    public void s() {
        this.f3701b = 0L;
    }
}
