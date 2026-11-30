package com.disney.wdpro.hawkeye.ui.di.deeplink;

import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/di/deeplink/g;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lhy/a;", "a", "(Lcom/disney/wdpro/aligator/c;)Lhy/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final int $stable = 0;

    @NotNull
    public final hy.a a(@NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        com.disney.wdpro.support.activities.f fVarH = navigator.h();
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = fVarH instanceof DaggerOptionalFoundationStackActivity ? (DaggerOptionalFoundationStackActivity) fVarH : null;
        if (daggerOptionalFoundationStackActivity != null) {
            return new hy.b(daggerOptionalFoundationStackActivity);
        }
        Intrinsics.checkNotNull(fVarH, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new hy.d(fVarH);
    }
}
