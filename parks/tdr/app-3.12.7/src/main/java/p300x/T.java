package p300x;

import A.n;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class T extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f59947o;

    public T(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f59947o = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public f<Surface> o() {
        return n.p(this.f59947o);
    }

    public T(Surface surface) {
        this.f59947o = surface;
    }
}
