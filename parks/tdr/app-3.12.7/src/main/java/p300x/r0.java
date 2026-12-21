package p300x;

import A.n;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: SessionProcessorSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r0 extends DeferrableSurface {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Surface f60058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f60059p;

    @Override // androidx.camera.core.impl.DeferrableSurface
    public f<Surface> o() {
        return n.p(this.f60058o);
    }

    public int q() {
        return this.f60059p;
    }
}
