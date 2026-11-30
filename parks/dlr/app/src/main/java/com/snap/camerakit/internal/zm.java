package com.snap.camerakit.internal;

import android.view.TextureView;
import com.snap.camerakit.Session;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zm implements pq2 {
    public final /* synthetic */ h11 a;

    public zm(h11 h11Var) {
        this.a = h11Var;
    }

    public static final void b(wh0 wh0Var, TextureView textureView, oj5 oj5Var) {
        vc0.j(wh0Var, "$this_apply");
        vc0.j(textureView, "$view");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        d04.b(bs3Var, ki1.b(dk0.b.b((Session.Processor) wh0Var.b.getValue(), textureView, (Set) null, 2, (Object) null)));
        bs3Var.a(textureView);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final e34 a(final TextureView textureView) {
        vc0.j(textureView, "view");
        final h11 h11Var = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.ym
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                zm.b(h11Var, textureView, oj5Var);
            }
        });
    }
}
