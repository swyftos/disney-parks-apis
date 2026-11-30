package com.disney.wdpro.ma.orion.ui.di;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/MAExtraModule;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcm/a;", "provideAdobeNotificationTrackingHelper", "(Lcom/disney/wdpro/analytics/k;)Lcm/a;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAExtraModule {
    public static final int $stable = 0;

    @NotNull
    public final cm.a provideAdobeNotificationTrackingHelper(@NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new cm.a(analyticsHelper);
    }
}
