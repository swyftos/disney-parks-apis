package androidx.media3.exoplayer.drm;

import J0.u;
import M0.C1466a;
import M0.G;
import android.net.Uri;
import java.util.Map;
import p267u5.Y;

/* JADX INFO: compiled from: DefaultDrmSessionManagerProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements T0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.f f20005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f20006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private O0.d.a f20007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f20008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.upstream.b f20009f;

    private i b(u.f fVar) {
        O0.d.a aVarC = this.f20007d;
        if (aVarC == null) {
            aVarC = new O0.i.b().c(this.f20008e);
        }
        Uri uri = fVar.f3585c;
        o oVar = new o(uri == null ? null : uri.toString(), fVar.f3590h, aVarC);
        Y<Map.Entry<String, String>> it = fVar.f3587e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            oVar.e(next.getKey(), next.getValue());
        }
        DefaultDrmSessionManager.b bVarE = new DefaultDrmSessionManager.b().f(fVar.f3583a, n.f20023d).c(fVar.f3588f).d(fVar.f3589g).e(p306x5.f.m(fVar.f3592j));
        androidx.media3.exoplayer.upstream.b bVar = this.f20009f;
        if (bVar != null) {
            bVarE.b(bVar);
        }
        DefaultDrmSessionManager defaultDrmSessionManagerA = bVarE.a(oVar);
        defaultDrmSessionManagerA.G(0, fVar.c());
        return defaultDrmSessionManagerA;
    }

    @Override // T0.k
    public i a(u uVar) {
        i iVar;
        C1466a.e(uVar.f3534b);
        u.f fVar = uVar.f3534b.f3628c;
        if (fVar == null) {
            return i.f20015a;
        }
        synchronized (this.f20004a) {
            try {
                if (!G.c(fVar, this.f20005b)) {
                    this.f20005b = fVar;
                    this.f20006c = b(fVar);
                }
                iVar = (i) C1466a.e(this.f20006c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }
}
