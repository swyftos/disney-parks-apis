package K;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.t;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g implements D<e>, q, B.l {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<List<E.b>> f1505J = androidx.camera.core.impl.k.a.a("camerax.core.streamSharing.captureTypes", List.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f1506I;

    g(t tVar) {
        this.f1506I = tVar;
    }

    public List<E.b> Y() {
        return (List) a(f1505J);
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.f1506I;
    }
}
