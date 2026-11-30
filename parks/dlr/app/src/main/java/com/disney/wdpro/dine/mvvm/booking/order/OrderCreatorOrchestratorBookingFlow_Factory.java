package com.disney.wdpro.dine.mvvm.booking.order;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class OrderCreatorOrchestratorBookingFlow_Factory implements e<OrderCreatorOrchestratorBookingFlow> {
    private final j<BookingReservationManager> bookingReservationManagerProvider;
    private final j<Context> contextProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<DineCrashHelper> dineCrashHelperProvider;
    private final j<ProfileManager> profileManagerProvider;

    private OrderCreatorOrchestratorBookingFlow_Factory(j<BookingReservationManager> jVar, j<DineDateTimeResourceWrapper> jVar2, j<DineConfiguration> jVar3, j<DineCrashHelper> jVar4, j<ProfileManager> jVar5, j<Context> jVar6) {
        this.bookingReservationManagerProvider = jVar;
        this.dateTimeResourceWrapperProvider = jVar2;
        this.dineConfigurationProvider = jVar3;
        this.dineCrashHelperProvider = jVar4;
        this.profileManagerProvider = jVar5;
        this.contextProvider = jVar6;
    }

    public static OrderCreatorOrchestratorBookingFlow_Factory create(j<BookingReservationManager> jVar, j<DineDateTimeResourceWrapper> jVar2, j<DineConfiguration> jVar3, j<DineCrashHelper> jVar4, j<ProfileManager> jVar5, j<Context> jVar6) {
        return new OrderCreatorOrchestratorBookingFlow_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrderCreatorOrchestratorBookingFlow newInstance(BookingReservationManager bookingReservationManager, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, DineConfiguration dineConfiguration, DineCrashHelper dineCrashHelper, ProfileManager profileManager, Context context) {
        return new OrderCreatorOrchestratorBookingFlow(bookingReservationManager, dineDateTimeResourceWrapper, dineConfiguration, dineCrashHelper, profileManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderCreatorOrchestratorBookingFlow m201get() {
        return newInstance((BookingReservationManager) this.bookingReservationManagerProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
