package com.disney.wdpro.mmdp.common.ext;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/lifecycle/s0;", "observer", "", "removeObserverAndObserveAgain", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LiveDataExtensionsKt {
    public static final <T> void removeObserverAndObserveAgain(@NotNull m0<T> m0Var, @NotNull e0 e0Var, @NotNull s0<T> s0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(s0Var, "observer");
        m0Var.removeObserver(s0Var);
        m0Var.observe(e0Var, s0Var);
    }
}
