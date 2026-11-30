package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouterImpl;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlagImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/VQCreatePartyRouterModule;", "", "<init>", "()V", "provideVQTripsFeatureFlag", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "impl", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlagImpl;", "provideCreatePartyFragmentRouter", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouterImpl;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VQCreatePartyRouterModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final CreatePartyFragmentRouter provideCreatePartyFragmentRouter(@NotNull CreatePartyFragmentRouterImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final VQTripsFeatureFlag provideVQTripsFeatureFlag(@NotNull VQTripsFeatureFlagImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
