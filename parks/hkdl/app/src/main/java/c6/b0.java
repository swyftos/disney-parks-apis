package c6;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f10864c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f10865d = Collections.EMPTY_MAP;

    public b0(g gVar) {
        this.f10862a = (g) com.google.common.base.p.s(gVar);
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.f10862a.addTransferListener(d0Var);
    }

    @Override // c6.g
    public void close() throws IOException {
        this.f10862a.close();
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        return this.f10862a.getResponseHeaders();
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10862a.getUri();
    }

    public long k() {
        return this.f10863b;
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        this.f10864c = kVar.f10896a;
        this.f10865d = Collections.EMPTY_MAP;
        try {
            return this.f10862a.open(kVar);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.f10864c = uri;
            }
            this.f10865d = getResponseHeaders();
        }
    }

    public Uri q() {
        return this.f10864c;
    }

    public Map<String, List<String>> r() {
        return this.f10865d;
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        int i8 = this.f10862a.read(bArr, i6, i7);
        if (i8 != -1) {
            this.f10863b += (long) i8;
        }
        return i8;
    }

    public void s() {
        this.f10863b = 0L;
    }
}
