package c6;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class z implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a0 f10979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10980c;

    public z(g gVar, x5.a0 a0Var, int i6) {
        this.f10978a = (g) com.google.common.base.p.s(gVar);
        this.f10979b = (x5.a0) com.google.common.base.p.s(a0Var);
        this.f10980c = i6;
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.f10978a.addTransferListener(d0Var);
    }

    @Override // c6.g
    public void close() throws IOException {
        this.f10978a.close();
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        return this.f10978a.getResponseHeaders();
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10978a.getUri();
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        this.f10979b.c(this.f10980c);
        return this.f10978a.open(kVar);
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        this.f10979b.c(this.f10980c);
        return this.f10978a.read(bArr, i6, i7);
    }
}
