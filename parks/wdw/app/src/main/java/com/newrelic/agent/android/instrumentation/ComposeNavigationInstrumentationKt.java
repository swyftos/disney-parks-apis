package com.newrelic.agent.android.instrumentation;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.v0;
import n1.w0;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.v1;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lu8/v1;", "withNewRelicNavigationListener", "(Lu8/v1;Ln1/m;I)Lu8/v1;", "android-agent_release"}, k = 2, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ComposeNavigationInstrumentationKt {
    @NotNull
    public static final v1 withNewRelicNavigationListener(@NotNull final v1 v1Var, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(v1Var, "<this>");
        mVar.L(1879226485);
        final u lifecycle = ((e0) mVar.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "LocalLifecycleOwner.current.lifecycle");
        z0.b(lifecycle, v1Var, new Function1<w0, v0>() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt.withNewRelicNavigationListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final v0 invoke(@NotNull w0 w0Var) {
                Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
                final MeasureNavigationObserver measureNavigationObserver = new MeasureNavigationObserver(v1Var);
                lifecycle.a(measureNavigationObserver);
                final u uVar = lifecycle;
                return new v0() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt$withNewRelicNavigationListener$1$invoke$$inlined$onDispose$1
                    public void dispose() {
                        measureNavigationObserver.dispose();
                        uVar.d(measureNavigationObserver);
                    }
                };
            }
        }, mVar, 72);
        mVar.X();
        return v1Var;
    }
}
