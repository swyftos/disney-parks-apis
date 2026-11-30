package com.disney.wdpro.dine.mvvm.modify.confirm;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.ReservationDetailManager;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.facilityui.manager.i;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmViewModel_Factory implements tk0.e<ModifyConfirmViewModel> {
    private final j<AddOnSummaryResourceWrapper> addOnSummaryResourceWrapperImplProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<ConfirmResourceWrapper> confirmResourceWrapperProvider;
    private final j<Context> contextProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<DineBookingManager> dineBookingManagerProvider;
    private final j<DineCMSManager> dineCMSManagerProvider;
    private final j<DineCrashHelper> dineCrashHelperProvider;
    private final j<DineItineraryCacheManager> dineItineraryCacheManagerProvider;
    private final j<i> facetCategoryConfigProvider;
    private final j<ModifyConfirmResourceWrapper> modifyConfirmResourceWrapperImplProvider;
    private final j<ModifySession.ModifySessionProvider> modifySessionProvider;
    private final j<ModifyConfirmNavigator> navigatorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ReservationDetailManager> reservationDetailManagerProvider;

    private ModifyConfirmViewModel_Factory(j<ConfirmResourceWrapper> jVar, j<ModifyConfirmResourceWrapper> jVar2, j<AddOnSummaryResourceWrapper> jVar3, j<DineDateTimeResourceWrapper> jVar4, j<i> jVar5, j<DineBookingManager> jVar6, j<DineItineraryCacheManager> jVar7, j<ModifyConfirmNavigator> jVar8, j<DineAnalyticsHelper> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<ModifySession.ModifySessionProvider> jVar12, j<DineCrashHelper> jVar13, j<com.disney.wdpro.httpclient.authentication.f> jVar14, j<BookingErrorMessageHandler> jVar15, j<DineCMSManager> jVar16, j<ReservationDetailManager> jVar17, j<ProfileManager> jVar18, j<Context> jVar19) {
        this.confirmResourceWrapperProvider = jVar;
        this.modifyConfirmResourceWrapperImplProvider = jVar2;
        this.addOnSummaryResourceWrapperImplProvider = jVar3;
        this.dateTimeResourceWrapperProvider = jVar4;
        this.facetCategoryConfigProvider = jVar5;
        this.dineBookingManagerProvider = jVar6;
        this.dineItineraryCacheManagerProvider = jVar7;
        this.navigatorProvider = jVar8;
        this.dineAnalyticsHelperProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.modifySessionProvider = jVar12;
        this.dineCrashHelperProvider = jVar13;
        this.authenticationManagerProvider = jVar14;
        this.bookingErrorMessageHandlerProvider = jVar15;
        this.dineCMSManagerProvider = jVar16;
        this.reservationDetailManagerProvider = jVar17;
        this.profileManagerProvider = jVar18;
        this.contextProvider = jVar19;
    }

    public static ModifyConfirmViewModel_Factory create(j<ConfirmResourceWrapper> jVar, j<ModifyConfirmResourceWrapper> jVar2, j<AddOnSummaryResourceWrapper> jVar3, j<DineDateTimeResourceWrapper> jVar4, j<i> jVar5, j<DineBookingManager> jVar6, j<DineItineraryCacheManager> jVar7, j<ModifyConfirmNavigator> jVar8, j<DineAnalyticsHelper> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<ModifySession.ModifySessionProvider> jVar12, j<DineCrashHelper> jVar13, j<com.disney.wdpro.httpclient.authentication.f> jVar14, j<BookingErrorMessageHandler> jVar15, j<DineCMSManager> jVar16, j<ReservationDetailManager> jVar17, j<ProfileManager> jVar18, j<Context> jVar19) {
        return new ModifyConfirmViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static ModifyConfirmViewModel newInstance(ConfirmResourceWrapper confirmResourceWrapper, ModifyConfirmResourceWrapper modifyConfirmResourceWrapper, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, i iVar, DineBookingManager dineBookingManager, DineItineraryCacheManager dineItineraryCacheManager, ModifyConfirmNavigator modifyConfirmNavigator, DineAnalyticsHelper dineAnalyticsHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ModifySession.ModifySessionProvider modifySessionProvider, DineCrashHelper dineCrashHelper, com.disney.wdpro.httpclient.authentication.f fVar, BookingErrorMessageHandler bookingErrorMessageHandler, DineCMSManager dineCMSManager, ReservationDetailManager reservationDetailManager, ProfileManager profileManager, Context context) {
        return new ModifyConfirmViewModel(confirmResourceWrapper, modifyConfirmResourceWrapper, addOnSummaryResourceWrapper, dineDateTimeResourceWrapper, iVar, dineBookingManager, dineItineraryCacheManager, modifyConfirmNavigator, dineAnalyticsHelper, remoteConfiguration, aVar, modifySessionProvider, dineCrashHelper, fVar, bookingErrorMessageHandler, dineCMSManager, reservationDetailManager, profileManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmViewModel m301get() {
        return newInstance((ConfirmResourceWrapper) this.confirmResourceWrapperProvider.get(), (ModifyConfirmResourceWrapper) this.modifyConfirmResourceWrapperImplProvider.get(), (AddOnSummaryResourceWrapper) this.addOnSummaryResourceWrapperImplProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (i) this.facetCategoryConfigProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineItineraryCacheManager) this.dineItineraryCacheManagerProvider.get(), (ModifyConfirmNavigator) this.navigatorProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ModifySession.ModifySessionProvider) this.modifySessionProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (DineCMSManager) this.dineCMSManagerProvider.get(), (ReservationDetailManager) this.reservationDetailManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
