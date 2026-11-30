package com.newrelic.agent.android.instrumentation;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import androidx.navigation.v1;
import k1.m0;
import k1.n0;
import k1.q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/v1;", "withNewRelicNavigationListener", "(Landroidx/navigation/v1;Landroidx/compose/runtime/Composer;I)Landroidx/navigation/v1;", "android-agent_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ComposeNavigationInstrumentationKt {
    public static final v1 withNewRelicNavigationListener(final v1 v1Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(v1Var, "<this>");
        composer.N(1879226485);
        final u lifecycle = ((e0) composer.p(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "LocalLifecycleOwner.current.lifecycle");
        q0.b(lifecycle, v1Var, new Function1<n0, m0>() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt.withNewRelicNavigationListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final m0 invoke(n0 n0Var) {
                Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
                final MeasureNavigationObserver measureNavigationObserver = new MeasureNavigationObserver(v1Var);
                lifecycle.a(measureNavigationObserver);
                final u uVar = lifecycle;
                return new m0() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt$withNewRelicNavigationListener$1$invoke$$inlined$onDispose$1
                    public void dispose() {
                        measureNavigationObserver.dispose();
                        uVar.d(measureNavigationObserver);
                    }
                };
            }
        }, composer, 72);
        composer.Z();
        return v1Var;
    }
}
