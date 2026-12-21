package K;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.t;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g implements D<e>, q, B.l {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<List<E.b>> f4387J = androidx.camera.core.impl.k.a.a("camerax.core.streamSharing.captureTypes", List.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f4388I;

    g(t tVar) {
        this.f4388I = tVar;
    }

    public List<E.b> Y() {
        return (List) a(f4387J);
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.f4388I;
    }
}
