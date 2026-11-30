package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManagerImpl;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnManagerImpl;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/MobileOrderSynchronousModule;", "", "<init>", "()V", "provideSyncVnManager", "Lcom/disney/wdpro/opp/dine/service/manager/VnManager;", "impl", "Lcom/disney/wdpro/opp/dine/service/manager/VnManagerImpl;", "providesSyncOppProfileManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManagerImpl;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderSynchronousModule {
    public static final int $stable = 0;

    @NotNull
    public static final String MOBILE_ORDER_SYNCHRONOUS_OPP_PROFILE_MANAGER = "MOBILE_ORDER_SYNCHRONOUS_OPP_PROFILE_MANAGER";

    @NotNull
    public static final String MOBILE_ORDER_SYNCHRONOUS_VN_MANAGER = "MOBILE_ORDER_SYNCHRONOUS_VN_MANAGER";

    @NotNull
    private static final String SYNCHRONOUS_MODULE_PREFIX = "MOBILE_ORDER_SYNCHRONOUS_";

    @Singleton
    @Named(MOBILE_ORDER_SYNCHRONOUS_VN_MANAGER)
    @NotNull
    public final VnManager provideSyncVnManager(@NotNull VnManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @Named(MOBILE_ORDER_SYNCHRONOUS_OPP_PROFILE_MANAGER)
    @NotNull
    public final OppProfileManager providesSyncOppProfileManager(@NotNull OppProfileManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
