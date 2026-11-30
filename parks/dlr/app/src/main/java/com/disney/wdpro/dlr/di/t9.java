package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.data.couchbase.ResortConfigurationDataSource;
import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Executors;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;
import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010!\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020/2\u0006\u0010'\u001a\u00020&2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u0002042\u0006\u0010'\u001a\u00020&2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u0002092\u0006\u0010'\u001a\u00020&2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010E\u001a\u00020D2\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dlr/di/t9;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "dlrEnvironment", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyEnvironment;", "e", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyEnvironment;", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsEnvironment;", "l", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsEnvironment;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "j", "(Landroid/content/Context;)Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "Lsk0/a;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "i", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lsk0/a;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;)Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;", "b", "()Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClientImpl;", "roomDetailsApiClient", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "h", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClientImpl;)Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl;", "resortManagerImpl", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "f", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortManagerImpl;)Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortStaticContentRepositoryImpl;", "resortStaticContentRepositoryImpl", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;", "g", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortStaticContentRepositoryImpl;)Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;", "Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClientImpl;", "resortCardsApiClient", "Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;", "d", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClientImpl;)Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "c", "()Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "a", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/ResortConfigurationRepository;", "k", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/eservices_ui/commons/data/repository/ResortConfigurationRepository;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t9 {

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"com/disney/wdpro/dlr/di/t9$a", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "Ljava/lang/Class;", "getActivityToFinishFlow", "()Ljava/lang/Class;", "activityToFinishFlow", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getLoginCancelledNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "loginCancelledNavigationEntry", "", "getResortCallCenterPhoneNumber", "()Ljava/lang/String;", "resortCallCenterPhoneNumber", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ResortConfiguration {
        final /* synthetic */ Context $context;

        a(Context context) {
            this.$context = context;
        }

        public Class<?> getActivityToFinishFlow() {
            return MyPlansLandingActivity.class;
        }

        public DestinationCode getDestinationCode() {
            return DestinationCode.DLR;
        }

        public NavigationEntry<?> getLoginCancelledNavigationEntry() {
            return new IntentNavigationEntry.b(new Intent(this.$context, (Class<?>) FinderActivity.class)).o().q().m();
        }

        public String getResortCallCenterPhoneNumber() {
            return "";
        }
    }

    @Singleton
    @NotNull
    public final DTREnvironment a(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final DigitalKeyConfiguration b() {
        return new DigitalKeyConfiguration.Builder().setApplicationId("AAH-DISNEY").setLockServiceCodes(new Integer[]{9, 33}).build();
    }

    @NotNull
    public final Executor c() {
        return new Executors((CoroutineContext) null, (CoroutineContext) null, 3, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final ResortCardsApiClient d(@NotNull ProxyFactory proxyFactory, @NotNull ResortCardsApiClientImpl resortCardsApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortCardsApiClient, "resortCardsApiClient");
        Object objCreateProxy = proxyFactory.createProxy(resortCardsApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortCardsApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ResortKeyEnvironment e(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final ResortManager f(@NotNull ProxyFactory proxyFactory, @NotNull ResortManagerImpl resortManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortManagerImpl, "resortManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(resortManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ResortStaticContentRepository g(@NotNull ProxyFactory proxyFactory, @NotNull ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resortStaticContentRepositoryImpl, "resortStaticContentRepositoryImpl");
        Object objCreateProxy = proxyFactory.createProxy(resortStaticContentRepositoryImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ResortStaticContentRepository) objCreateProxy;
    }

    @NotNull
    public final RoomDetailsApiClient h(@NotNull ProxyFactory proxyFactory, @NotNull RoomDetailsApiClientImpl roomDetailsApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(roomDetailsApiClient, "roomDetailsApiClient");
        Object objCreateProxy = proxyFactory.createProxy(roomDetailsApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RoomDetailsApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final AccessManager i(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull CommonPreferencesUtils preferencesUtils, @NotNull sk0.a<yn.l> facilityRepository, @NotNull CommonNewRelicUtils commonNewRelicUtils, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonNewRelicUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        return new AccessManager(profileUserInfoManager, dateTimeUtils, preferencesUtils, facilityRepository, commonNewRelicUtils, resortConfigurationHelper, resortConfigurationChecker);
    }

    @Singleton
    @NotNull
    public final ResortConfiguration j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new a(context);
    }

    @Singleton
    @NotNull
    public final ResortConfigurationRepository k(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e(DLRCouchbaseDBName.FINDER);
        Intrinsics.checkNotNull(wVarE);
        return new ResortConfigurationDataSource(wVarE, DLRCouchBaseChannel.RESORT_UI);
    }

    @Singleton
    @NotNull
    public final RoomDetailsEnvironment l(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }
}
