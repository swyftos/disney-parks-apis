package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.host.DineItineraryCacheManager;
import com.disney.wdpro.dine.host.DineItineraryCacheManagerImpl;
import com.disney.wdpro.dine.service.manager.DineSearchCalendarManager;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.dlr.model.DLRFacilityType;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.UserMinimumProfile;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dlr/di/y5;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "dlrEnvironment", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;", "a", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;", "Lro/w;", "e", "()Lro/w;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/dine/service/manager/searchcalendar/DineSearchCalendarDaysAndResort$SearchConfig;", "h", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)Lcom/disney/wdpro/dine/service/manager/searchcalendar/DineSearchCalendarDaysAndResort$SearchConfig;", "Lcom/disney/wdpro/dine/service/manager/searchcalendar/DineSearchCalendarDaysAndResort;", "impl", "Lcom/disney/wdpro/dine/service/manager/DineSearchCalendarManager;", "d", "(Lcom/disney/wdpro/dine/service/manager/searchcalendar/DineSearchCalendarDaysAndResort;)Lcom/disney/wdpro/dine/service/manager/DineSearchCalendarManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "g", "(Lcom/disney/wdpro/httpclient/authentication/f;)Lcom/disney/wdpro/friendsservices/XIdProvider;", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManagerImpl;", "dineItineraryCacheManager", "Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "c", "(Lcom/disney/wdpro/dine/host/DineItineraryCacheManagerImpl;)Lcom/disney/wdpro/dine/host/DineItineraryCacheManager;", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "f", "()Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y5 {

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006¨\u0006\u001a"}, d2 = {"com/disney/wdpro/dlr/di/y5$a", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "", "apimExpandServiceUrl", "Ljava/lang/String;", "getApimExpandServiceUrl", "()Ljava/lang/String;", "assemblyServiceUrl", "getAssemblyServiceUrl", "", "friendsByPlansAPIURLVersion", "I", "getFriendsByPlansAPIURLVersion", "()I", "friendsByPlansServiceUrl", "getFriendsByPlansServiceUrl", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "gamFriendsByPlansServiceUrl", "getGamFriendsByPlansServiceUrl", "serviceBaseUrl", "getServiceBaseUrl", "profileServicesUrl", "getProfileServicesUrl", "chargeAccountServiceUrl", "getChargeAccountServiceUrl", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements FriendEnvironment {
        private final int friendsByPlansAPIURLVersion;
        private final String apimExpandServiceUrl = "";
        private final String assemblyServiceUrl = "";
        private final String friendsByPlansServiceUrl = "";
        private final String gamAssemblyServiceUrl = "";
        private final String gamFriendsByPlansServiceUrl = "";
        private final String serviceBaseUrl = "";
        private final String profileServicesUrl = "";
        private final String chargeAccountServiceUrl = "";

        a() {
        }

        public String getApimExpandServiceUrl() {
            return this.apimExpandServiceUrl;
        }

        public String getAssemblyServiceUrl() {
            return this.assemblyServiceUrl;
        }

        public String getChargeAccountServiceUrl() {
            return this.chargeAccountServiceUrl;
        }

        public int getFriendsByPlansAPIURLVersion() {
            return this.friendsByPlansAPIURLVersion;
        }

        public String getFriendsByPlansServiceUrl() {
            return this.friendsByPlansServiceUrl;
        }

        public String getGamAssemblyServiceUrl() {
            return this.gamAssemblyServiceUrl;
        }

        public String getGamFriendsByPlansServiceUrl() {
            return this.gamFriendsByPlansServiceUrl;
        }

        public String getProfileServicesUrl() {
            return this.profileServicesUrl;
        }

        public String getServiceBaseUrl() {
            return this.serviceBaseUrl;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/dlr/di/y5$b", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "", "xid", "Ljava/lang/String;", "getXid", "()Ljava/lang/String;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements XIdProvider {
        private final String xid;

        b(com.disney.wdpro.httpclient.authentication.f fVar) {
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) fVar.b();
            this.xid = userMinimumProfile != null ? userMinimumProfile.getXid() : null;
        }

        public String getXid() {
            return this.xid;
        }
    }

    @Singleton
    @NotNull
    public final DineCheckInServiceEnvironment a(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final DineConfiguration b(@NotNull Context context, @NotNull DestinationCode destinationCode, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        DineConfiguration.Builder diningAssistancePhoneNumber = new DineConfiguration.Builder().setIsFriendsEnabled(false).setIsWayFindingEnabled(false).setTimeRangeSearchResultsDisclaimerNumberOfMinutes(90).setDiningAssistancePhoneNumber(globalResourceManager.getHelpDeskNumber("dine"));
        String string = context.getString(com.disney.wdpro.dlr.t.dine_more_about_special_req);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return diningAssistancePhoneNumber.setSpecialDietaryRestrictionsLink(string).setDestinationCode(destinationCode).build();
    }

    @Singleton
    @NotNull
    public final DineItineraryCacheManager c(@NotNull DineItineraryCacheManagerImpl dineItineraryCacheManager) {
        Intrinsics.checkNotNullParameter(dineItineraryCacheManager, "dineItineraryCacheManager");
        return dineItineraryCacheManager;
    }

    @Singleton
    @NotNull
    public final DineSearchCalendarManager d(@NotNull DineSearchCalendarDaysAndResort impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @Named("DiningFacilityType")
    @NotNull
    public final ro.w e() {
        return DLRFacilityType.DINING;
    }

    @Singleton
    @NotNull
    public final FriendEnvironment f() {
        return new a();
    }

    @Singleton
    @NotNull
    public final XIdProvider g(@NotNull com.disney.wdpro.httpclient.authentication.f authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new b(authenticationManager);
    }

    @Singleton
    @NotNull
    public final DineSearchCalendarDaysAndResort.SearchConfig h(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        return new DineSearchCalendarDaysAndResort.SearchConfig(remoteConfiguration);
    }
}
