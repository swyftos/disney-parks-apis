package com.disney.wdpro.reservation_mods.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAComposite;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider;
import com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProviderImpl;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManager;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManagerImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/reservation_mods/di/ReservationModsModule;", "", "<init>", "()V", "provideCancelReservationManager", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "cancelReservationManagerImpl", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManagerImpl;", "provideCancelReservationManager$reservation_mods_release", "provideResortCTA", "Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "cancelReservationCTAProviderImpl", "Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProviderImpl;", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationModsModule {
    @Singleton
    @NotNull
    public final CancelReservationManager provideCancelReservationManager$reservation_mods_release(@NotNull ProxyFactory proxyFactory, @NotNull CancelReservationManagerImpl cancelReservationManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(cancelReservationManagerImpl, "cancelReservationManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(cancelReservationManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CancelReservationManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final CancelReservationCTAProvider provideResortCTA(@NotNull CancelReservationCTAProviderImpl cancelReservationCTAProviderImpl) {
        Intrinsics.checkNotNullParameter(cancelReservationCTAProviderImpl, "cancelReservationCTAProviderImpl");
        return new CancelReservationCTAComposite(cancelReservationCTAProviderImpl);
    }
}
