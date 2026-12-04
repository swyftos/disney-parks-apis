package p112x;

import A.n;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: SessionProcessorSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r0 extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f21263o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f21264p;

    @Override // androidx.camera.core.impl.DeferrableSurface
    public f<Surface> o() {
        return n.p(this.f21263o);
    }

    public int q() {
        return this.f21264p;
    }
}
