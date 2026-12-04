package androidx.media3.exoplayer.drm;

import K0.u;
import N0.C0574a;
import N0.G;
import android.net.Uri;
import java.util.Map;
import v5.Y;

/* JADX INFO: compiled from: DefaultDrmSessionManagerProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements U0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10652a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.f f10653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f10654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private P0.d.a f10655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.upstream.b f10657f;

    private i b(u.f fVar) {
        P0.d.a aVarC = this.f10655d;
        if (aVarC == null) {
            aVarC = new P0.i.b().c(this.f10656e);
        }
        Uri uri = fVar.f2030c;
        o oVar = new o(uri == null ? null : uri.toString(), fVar.f2035h, aVarC);
        Y yK = fVar.f2032e.h().k();
        while (yK.hasNext()) {
            Map.Entry entry = (Map.Entry) yK.next();
            oVar.e((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager.b bVarE = new DefaultDrmSessionManager.b().f(fVar.f2028a, n.f10671d).c(fVar.f2033f).d(fVar.f2034g).e(y5.f.m(fVar.f2037j));
        androidx.media3.exoplayer.upstream.b bVar = this.f10657f;
        if (bVar != null) {
            bVarE.b(bVar);
        }
        DefaultDrmSessionManager defaultDrmSessionManagerA = bVarE.a(oVar);
        defaultDrmSessionManagerA.G(0, fVar.c());
        return defaultDrmSessionManagerA;
    }

    @Override // U0.k
    public i a(u uVar) {
        i iVar;
        C0574a.e(uVar.f1979b);
        u.f fVar = uVar.f1979b.f2073c;
        if (fVar == null) {
            return i.f10663a;
        }
        synchronized (this.f10652a) {
            try {
                if (!G.c(fVar, this.f10653b)) {
                    this.f10653b = fVar;
                    this.f10654c = b(fVar);
                }
                iVar = (i) C0574a.e(this.f10654c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }
}
