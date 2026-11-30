package com.snap.camerakit.internal;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class q81 {
    public static final fw4 a(final Context context, final boolean z) {
        vc0.j(context, "context");
        return new fw4() { // from class: com.snap.camerakit.internal.o81
            @Override // com.snap.camerakit.internal.fw4
            public final k80[] a(Handler handler, ya4 ya4Var, r03 r03Var, k90 k90Var, oa2 oa2Var) {
                return q81.b(context, z, handler, ya4Var, r03Var, k90Var, oa2Var);
            }
        };
    }

    public static final k80[] b(Context context, boolean z, Handler handler, ya4 ya4Var, r03 r03Var, k90 k90Var, oa2 oa2Var) {
        vc0.j(context, "$context");
        vc0.j(handler, "handler");
        vc0.j(ya4Var, "videoRendererEventListener");
        vc0.j(r03Var, "audioRendererEventListener");
        vc0.j(k90Var, "<anonymous parameter 3>");
        vc0.j(oa2Var, "<anonymous parameter 4>");
        gl4 gl4Var = gl4.a;
        return new k80[]{new sy0(context, handler, ya4Var, z, new sj3(), gl4Var), new e33(context, gl4Var, handler, r03Var)};
    }

    public static final f95[] c() {
        return new f95[]{new lb2(), new y90(), new eu3()};
    }

    public static final x d() {
        return new x() { // from class: com.snap.camerakit.internal.p81
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return q81.c();
            }
        };
    }
}
