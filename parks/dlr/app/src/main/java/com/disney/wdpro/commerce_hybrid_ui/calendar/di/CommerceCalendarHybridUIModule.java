package com.disney.wdpro.commerce_hybrid_ui.calendar.di;

import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager;
import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/di/CommerceCalendarHybridUIModule;", "", "<init>", "()V", "provideCommerceCalendarHybridDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "commerceCalendarHybridDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManagerImpl;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceCalendarHybridUIModule {
    @Singleton
    @NotNull
    public final CommerceCalendarHybridDataManager provideCommerceCalendarHybridDataManager(@NotNull ProxyFactory proxyFactory, @NotNull CommerceCalendarHybridDataManagerImpl commerceCalendarHybridDataManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(commerceCalendarHybridDataManager, "commerceCalendarHybridDataManager");
        Object objCreateProxy = proxyFactory.createProxy(commerceCalendarHybridDataManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CommerceCalendarHybridDataManager) objCreateProxy;
    }
}
