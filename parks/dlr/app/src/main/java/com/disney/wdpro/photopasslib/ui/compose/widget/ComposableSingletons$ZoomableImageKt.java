package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$ZoomableImageKt {

    @NotNull
    public static final ComposableSingletons$ZoomableImageKt INSTANCE = new ComposableSingletons$ZoomableImageKt();

    /* JADX INFO: renamed from: lambda$-331935896, reason: not valid java name */
    @NotNull
    private static Function3<androidx.compose.foundation.layout.v, n1.m, Integer, Unit> f41lambda$331935896 = v1.v.c(-331935896, false, new Function3() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.z
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ZoomableImageKt.lambda__331935896$lambda$0((androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__331935896$lambda$0(androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$ZoomableImage");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-331935896, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$ZoomableImageKt.lambda$-331935896.<anonymous> (ZoomableImage.kt:129)");
            }
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.d(), (x1) null, 2, (Object) null), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-331935896$photopass_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.v, n1.m, Integer, Unit> m411getLambda$331935896$photopass_release() {
        return f41lambda$331935896;
    }
}
