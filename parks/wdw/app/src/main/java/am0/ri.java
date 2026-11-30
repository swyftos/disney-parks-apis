package am0;

import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes31.dex */
public final class ri implements l3 {
    public final Surface a;
    public final boolean b;

    public ri(Surface surface, boolean z) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.a = surface;
        this.b = z;
    }

    @Override // am0.l3
    public final void a() {
        if (this.b) {
            this.a.release();
        }
    }

    @Override // am0.l3
    public final Surface b() {
        return this.a;
    }
}
