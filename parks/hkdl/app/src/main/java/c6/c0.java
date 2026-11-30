package c6;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f10867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10869d;

    public c0(g gVar, f fVar) {
        this.f10866a = (g) com.google.common.base.p.s(gVar);
        this.f10867b = (f) com.google.common.base.p.s(fVar);
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.f10866a.addTransferListener(d0Var);
    }

    @Override // c6.g
    public void close() throws IOException {
        try {
            this.f10866a.close();
        } finally {
            if (this.f10868c) {
                this.f10868c = false;
                this.f10867b.close();
            }
        }
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        return this.f10866a.getResponseHeaders();
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10866a.getUri();
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        long jOpen = this.f10866a.open(kVar);
        this.f10869d = jOpen;
        if (jOpen == 0) {
            return 0L;
        }
        if (kVar.f10903h == -1 && jOpen != -1) {
            kVar = kVar.f(0L, jOpen);
        }
        this.f10868c = true;
        this.f10867b.open(kVar);
        return this.f10869d;
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        if (this.f10869d == 0) {
            return -1;
        }
        int i8 = this.f10866a.read(bArr, i6, i7);
        if (i8 > 0) {
            this.f10867b.write(bArr, i6, i8);
            long j6 = this.f10869d;
            if (j6 != -1) {
                this.f10869d = j6 - ((long) i8);
            }
        }
        return i8;
    }
}
