package O0;

import M0.C1466a;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f9441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f9443c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f9444d = Collections.EMPTY_MAP;

    public n(d dVar) {
        this.f9441a = (d) C1466a.e(dVar);
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws IOException {
        int iC = this.f9441a.c(bArr, i10, i11);
        if (iC != -1) {
            this.f9442b += (long) iC;
        }
        return iC;
    }

    @Override // O0.d
    public void close() throws IOException {
        this.f9441a.close();
    }

    @Override // O0.d
    public Map<String, List<String>> e() {
        return this.f9441a.e();
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f9441a.getUri();
    }

    @Override // O0.d
    public void h(o oVar) {
        C1466a.e(oVar);
        this.f9441a.h(oVar);
    }

    @Override // O0.d
    public long i(g gVar) throws IOException {
        this.f9443c = gVar.f9376a;
        this.f9444d = Collections.EMPTY_MAP;
        long jI = this.f9441a.i(gVar);
        this.f9443c = (Uri) C1466a.e(getUri());
        this.f9444d = e();
        return jI;
    }

    public long p() {
        return this.f9442b;
    }

    public Uri q() {
        return this.f9443c;
    }

    public Map<String, List<String>> r() {
        return this.f9444d;
    }

    public void s() {
        this.f9442b = 0L;
    }
}
