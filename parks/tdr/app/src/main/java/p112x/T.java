package p112x;

import A.n;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class T extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f21152o;

    public T(Surface surface, Size size, int i5) {
        super(size, i5);
        this.f21152o = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public f<Surface> o() {
        return n.p(this.f21152o);
    }

    public T(Surface surface) {
        this.f21152o = surface;
    }
}
