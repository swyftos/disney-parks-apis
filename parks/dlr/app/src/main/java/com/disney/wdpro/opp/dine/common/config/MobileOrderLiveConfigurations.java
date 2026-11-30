package com.disney.wdpro.opp.dine.common.config;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderAwarenessNotifications;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderConfiguration;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderDetails;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderGlobalConfiguration;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderHybridMenuConfig;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderInformation;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderItemBase;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderItemDetails;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderLocationsNearMe;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderMediaGallery;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderMenu;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderNewRelicLogging;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderOther;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderPromosAndDiscounts;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderPullToRefresh;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderRecommendArrivalWindow;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderRestaurantList;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderScreenConfiguration;
import com.disney.wdpro.opp.dine.common.data.config.model.MobileOrderSummary;
import com.disney.wdpro.opp.dine.common.data.config.model.OrderHistoryNavigationConfig;
import com.disney.wdpro.opp.dine.common.data.config.model.ThreatMetrixConfig;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Singleton
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 <2\u00020\u0001:\u0001<B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010\u001fJ\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\nJ\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\nJ\u000f\u0010-\u001a\u00020\u001dH\u0016¢\u0006\u0004\b-\u0010\u001fJ\u000f\u0010.\u001a\u00020\u001dH\u0016¢\u0006\u0004\b.\u0010\u001fJ\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\nJ\u001b\u00101\u001a\u00020\b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\nJ\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\nJ\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "", "Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderConfigurationRepository;", "mobileOrderConfigRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderConfigurationRepository;Lcom/disney/wdpro/commons/utils/a;)V", "", "isMobileOrderBeaconDetectionEnabled", "()Z", "", "getDineMobileOrderBeaconRangingDurationMillis", "()J", "isMobileOrderJwtTokenEnabled", "isMobileOrderDinePlanEnabled", "isMobileOrderCustomizationsDefaultToOpen", "isMobileOrderCrashHelperCustomEventsEnabled", "isMobileOrderDiscountsEnabled", "isMobileOrderArrivalTimeWindowsEnabled", "isMobileOrderGatingEnabled", "isEnableDineMobileOrderPickupInstructions", "isPrepareOrderDoubleConfirmEnabled", "", "getDineMobileOrderPushNotificationWarningStates", "()Ljava/lang/String;", "isMobileAwarenessCampaignEnabled", "isMobileOrderMenuSeeAllCategoriesButtonEnabled", "isMobileOrderLocationsNearMeEnabled", "", "mobileOrderLocationsNearMeMaxLocations", "()I", "mobileOrderLocationsNearMeMaxDistance", "isMobileOrderPullToRefreshEnabled", "getMobileOrderPullToRefreshIntervalInMilliseconds", "getMobileOrderUIPullToRefreshDurationInMilliseconds", "isMobileOrderPackagingOptionsExpanded", "isDisneyVisaComplianceArtUpdateEnabled", "getMobileOrderAvailabilityTTLinSeconds", "getMediaGalleryDurationInSeconds", "", "getNewRelicBlockList", "()Ljava/util/List;", "getNewRelicLoggingEnabled", "isThreatMetrixEnabled", "getRecommendedArrivalWindowTtl", "getRecommendArrivalWindowFooterAnimationDelay", "isOrderHistoryNavigationEnabled", "minAppVersionOverride", "isHybridMenuEnabled", "(Ljava/lang/String;)Z", "isInventoryCheckEnabled", "geolocationValidationEnabled", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", "getAutoVendedSettings", "()Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/opp/dine/common/data/config/model/MobileOrderInformation;", "information", "Lcom/disney/wdpro/opp/dine/common/data/config/model/MobileOrderInformation;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MobileOrderLiveConfigurations {
    private static final long BEACON_RANGING_DURATION_MILLIS_DEFAULT = 0;
    private static final int DEFAULT_MEDIA_GALLERY_DURATION_IN_SECONDS = 5;
    private static final int LOCATION_NEAR_ME_MAX_DISTANCE_DEFAULT = 400;
    private static final int LOCATION_NEAR_ME_MAX_LOCATIONS_DEFAULT = 3;
    private static final int PULL_TO_REFRESH_INTERVAL_IN_MILLISECONDS_DEFAULT = 30000;

    @NotNull
    private static final String PUSH_NOTIFICATION_WARNING_STATES_DEFAULT = "placed";
    private static final int RECOMMENDED_ARRIVAL_WINDOW_TTL_IN_SECONDS = 300;
    private static final int RECOMMEND_ARRIVAL_WINDOW_FOOTER_ANIMATION_DELAY_EXTRA_IN_MILLIS = 650;
    private static final int RECOMMEND_ARRIVAL_WINDOW_FOOTER_ANIMATION_DELAY_IN_MILLIS = 350;
    private static final int TTL_SECONDS_STORAGE_ARRIVAL_WINDOWS = 300;
    private static final int UI_PULL_TO_REFRESH_DURATION_IN_MILLISECONDS_DEFAULT = 750;

    @NotNull
    private final a appVersionUtils;

    @Nullable
    private MobileOrderInformation information;
    public static final int $stable = 8;

    @Inject
    public MobileOrderLiveConfigurations(@NotNull MobileOrderConfigurationRepository mobileOrderConfigurationRepository, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(mobileOrderConfigurationRepository, "mobileOrderConfigRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.appVersionUtils = aVar;
        g<MobileOrderInformation> mobileOrderConfiguration = mobileOrderConfigurationRepository.getMobileOrderConfiguration();
        this.information = mobileOrderConfiguration != null ? (MobileOrderInformation) CollectionsKt.lastOrNull(mobileOrderConfiguration) : null;
        g<MobileOrderInformation> mobileOrderConfiguration2 = mobileOrderConfigurationRepository.getMobileOrderConfiguration();
        if (mobileOrderConfiguration2 != null) {
            mobileOrderConfiguration2.q1(new com.disney.wdpro.dash.a() { // from class: s20.a
                public final void a(Object obj) {
                    MobileOrderLiveConfigurations._init_$lambda$0(this.a, (g) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MobileOrderLiveConfigurations mobileOrderLiveConfigurations, g gVar) {
        Intrinsics.checkNotNull(gVar);
        mobileOrderLiveConfigurations.information = (MobileOrderInformation) CollectionsKt.lastOrNull(gVar);
    }

    public static /* synthetic */ boolean isHybridMenuEnabled$default(MobileOrderLiveConfigurations mobileOrderLiveConfigurations, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isHybridMenuEnabled");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        return mobileOrderLiveConfigurations.isHybridMenuEnabled(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isHybridMenuEnabled$lambda$0(MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderHybridMenuConfig hybridMenu;
        MobileOrderInformation mobileOrderInformation = mobileOrderLiveConfigurations.information;
        String minAppVersion = (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (hybridMenu = globalConfiguration.getHybridMenu()) == null) ? null : hybridMenu.getMinAppVersion();
        return minAppVersion == null ? "" : minAppVersion;
    }

    public boolean geolocationValidationEnabled() {
        return true;
    }

    @NotNull
    public RemoteAutoVendedSettings getAutoVendedSettings() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        RemoteAutoVendedSettings.Companion companion = RemoteAutoVendedSettings.Companion;
        MobileOrderInformation mobileOrderInformation = this.information;
        return companion.from((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null) ? null : orderDetails.getAutoVended());
    }

    public long getDineMobileOrderBeaconRangingDurationMillis() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderAwarenessNotifications awarenessNotifications;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (awarenessNotifications = screenConfigurations.getAwarenessNotifications()) == null) ? BEACON_RANGING_DURATION_MILLIS_DEFAULT : awarenessNotifications.getDineMobileOrderBeaconRangingDurationMillis();
    }

    @NotNull
    public String getDineMobileOrderPushNotificationWarningStates() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        String pushNotificationWarningStates;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null || (pushNotificationWarningStates = orderDetails.getPushNotificationWarningStates()) == null) ? PUSH_NOTIFICATION_WARNING_STATES_DEFAULT : pushNotificationWarningStates;
    }

    public int getMediaGalleryDurationInSeconds() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderMediaGallery mediaGallery;
        MobileOrderInformation mobileOrderInformation = this.information;
        if (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (mediaGallery = screenConfigurations.getMediaGallery()) == null) {
            return 5;
        }
        return mediaGallery.getStoryDurationInSeconds();
    }

    public int getMobileOrderAvailabilityTTLinSeconds() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRestaurantList restaurantList;
        MobileOrderInformation mobileOrderInformation = this.information;
        Integer numValueOf = (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (restaurantList = screenConfigurations.getRestaurantList()) == null) ? null : Integer.valueOf(restaurantList.getAvailabilityTTLinSeconds());
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            numValueOf = Integer.valueOf(OrionFlexModsReviewAndConfirmActivity.MODS_FLOW_MODIFICATION_CONFIRMED_RESULT_CODE);
        }
        return numValueOf.intValue();
    }

    public int getMobileOrderPullToRefreshIntervalInMilliseconds() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        MobileOrderPullToRefresh pullToRefresh;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null || (pullToRefresh = orderDetails.getPullToRefresh()) == null) ? PULL_TO_REFRESH_INTERVAL_IN_MILLISECONDS_DEFAULT : pullToRefresh.getRefreshIntervalInMilliseconds();
    }

    public int getMobileOrderUIPullToRefreshDurationInMilliseconds() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        MobileOrderPullToRefresh pullToRefresh;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null || (pullToRefresh = orderDetails.getPullToRefresh()) == null) ? UI_PULL_TO_REFRESH_DURATION_IN_MILLISECONDS_DEFAULT : pullToRefresh.getUiRefreshIntervalInMilliseconds();
    }

    @NotNull
    public List<String> getNewRelicBlockList() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderNewRelicLogging newRelicLogging;
        List<String> blockList;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (newRelicLogging = globalConfiguration.getNewRelicLogging()) == null || (blockList = newRelicLogging.getBlockList()) == null) ? CollectionsKt.emptyList() : blockList;
    }

    public boolean getNewRelicLoggingEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderNewRelicLogging newRelicLogging;
        a aVar = this.appVersionUtils;
        MobileOrderInformation mobileOrderInformation = this.information;
        return aVar.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (newRelicLogging = globalConfiguration.getNewRelicLogging()) == null) ? null : newRelicLogging.getMinAppVersionEnabled(), false);
    }

    public int getRecommendArrivalWindowFooterAnimationDelay() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRecommendArrivalWindow recommendArrivalWindow;
        MobileOrderInformation mobileOrderInformation = this.information;
        return ((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (recommendArrivalWindow = screenConfigurations.getRecommendArrivalWindow()) == null) ? RECOMMEND_ARRIVAL_WINDOW_FOOTER_ANIMATION_DELAY_IN_MILLIS : recommendArrivalWindow.getMainScreenFooterDelay()) + RECOMMEND_ARRIVAL_WINDOW_FOOTER_ANIMATION_DELAY_EXTRA_IN_MILLIS;
    }

    public int getRecommendedArrivalWindowTtl() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRecommendArrivalWindow recommendArrivalWindow;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (recommendArrivalWindow = screenConfigurations.getRecommendArrivalWindow()) == null) ? OrionFlexModsReviewAndConfirmActivity.MODS_FLOW_MODIFICATION_CONFIRMED_RESULT_CODE : recommendArrivalWindow.getHoldOfferTtlInSeconds();
    }

    public boolean isDisneyVisaComplianceArtUpdateEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null) ? null : orderDetails.getMinAppVersionForDisneyVisaComplianceArtUpdate(), false);
    }

    public boolean isEnableDineMobileOrderPickupInstructions() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderSummary orderSummary;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderSummary = screenConfigurations.getOrderSummary()) == null) ? null : orderSummary.getMinAppVersionPickupInstructionsEnabled(), false);
    }

    public boolean isHybridMenuEnabled(@Nullable String minAppVersionOverride) {
        return this.appVersionUtils.b(y.f(minAppVersionOverride, new Function0() { // from class: s20.b
            public final Object invoke() {
                return MobileOrderLiveConfigurations.isHybridMenuEnabled$lambda$0(this.a);
            }
        }), false);
    }

    public boolean isInventoryCheckEnabled() {
        return false;
    }

    public boolean isMobileAwarenessCampaignEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderAwarenessNotifications awarenessNotifications;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (awarenessNotifications = screenConfigurations.getAwarenessNotifications()) == null) ? null : awarenessNotifications.getMinAppVersion(), false);
    }

    public boolean isMobileOrderArrivalTimeWindowsEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderItemBase arrivalWindows;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (arrivalWindows = globalConfiguration.getArrivalWindows()) == null) ? null : arrivalWindows.getMinAppVersion(), false);
    }

    public boolean isMobileOrderBeaconDetectionEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderAwarenessNotifications awarenessNotifications;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (awarenessNotifications = screenConfigurations.getAwarenessNotifications()) == null) ? null : awarenessNotifications.getMinAppVersionForDineMobileOrderBeaconDetection(), false);
    }

    public boolean isMobileOrderCrashHelperCustomEventsEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderOther other;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (other = screenConfigurations.getOther()) == null) ? null : other.getMinAppVersionMobileOrderLogEventsEnabled(), false);
    }

    public boolean isMobileOrderCustomizationsDefaultToOpen() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderItemDetails itemDetails;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (itemDetails = screenConfigurations.getItemDetails()) == null) ? null : itemDetails.getMinAppVersionCustomizationsDefaultToOpen(), false);
    }

    public boolean isMobileOrderDinePlanEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderItemBase dinePlans;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (dinePlans = globalConfiguration.getDinePlans()) == null) ? null : dinePlans.getMinAppVersion(), false);
    }

    public boolean isMobileOrderDiscountsEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderPromosAndDiscounts promosAndDiscounts;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (promosAndDiscounts = globalConfiguration.getPromosAndDiscounts()) == null) ? null : promosAndDiscounts.getMinAppVersion(), false);
    }

    public boolean isMobileOrderGatingEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderOther other;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (other = screenConfigurations.getOther()) == null) ? null : other.getMinAppMobileOrderEnableGating(), false);
    }

    public boolean isMobileOrderJwtTokenEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        MobileOrderItemBase jwt;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (jwt = globalConfiguration.getJwt()) == null) ? null : jwt.getMinAppVersion(), false);
    }

    public boolean isMobileOrderLocationsNearMeEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRestaurantList restaurantList;
        MobileOrderLocationsNearMe locationsNearMe;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (restaurantList = screenConfigurations.getRestaurantList()) == null || (locationsNearMe = restaurantList.getLocationsNearMe()) == null) ? null : locationsNearMe.getMinAppVersion(), false);
    }

    public boolean isMobileOrderMenuSeeAllCategoriesButtonEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderMenu menu;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (menu = screenConfigurations.getMenu()) == null) ? null : menu.getMinAppVersionSeeAllCategoriesEnabled(), false);
    }

    public boolean isMobileOrderPackagingOptionsExpanded() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderSummary orderSummary;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderSummary = screenConfigurations.getOrderSummary()) == null) ? null : orderSummary.getMinAppVersionExpandedPackagingOptions(), false);
    }

    public boolean isMobileOrderPullToRefreshEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        MobileOrderPullToRefresh pullToRefresh;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null || (pullToRefresh = orderDetails.getPullToRefresh()) == null) ? null : pullToRefresh.getMinAppVersion(), false);
    }

    public boolean isOrderHistoryNavigationEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        OrderHistoryNavigationConfig orderHistoryNavigationConfig;
        a aVar = this.appVersionUtils;
        MobileOrderInformation mobileOrderInformation = this.information;
        String minAppVersion = (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (orderHistoryNavigationConfig = globalConfiguration.getOrderHistoryNavigationConfig()) == null) ? null : orderHistoryNavigationConfig.getMinAppVersion();
        if (minAppVersion == null) {
            minAppVersion = "";
        }
        return aVar.b(minAppVersion, false);
    }

    public boolean isPrepareOrderDoubleConfirmEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderDetails orderDetails;
        MobileOrderInformation mobileOrderInformation = this.information;
        return this.appVersionUtils.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (orderDetails = screenConfigurations.getOrderDetails()) == null) ? null : orderDetails.getMinAppVersionDoubleConfirmEnabled(), false);
    }

    public boolean isThreatMetrixEnabled() {
        MobileOrderConfiguration configuration;
        MobileOrderGlobalConfiguration globalConfiguration;
        ThreatMetrixConfig threatMetrixConfig;
        a aVar = this.appVersionUtils;
        MobileOrderInformation mobileOrderInformation = this.information;
        return aVar.b((mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (globalConfiguration = configuration.getGlobalConfiguration()) == null || (threatMetrixConfig = globalConfiguration.getThreatMetrixConfig()) == null) ? null : threatMetrixConfig.getMinAppVersion(), true);
    }

    public int mobileOrderLocationsNearMeMaxDistance() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRestaurantList restaurantList;
        MobileOrderLocationsNearMe locationsNearMe;
        MobileOrderInformation mobileOrderInformation = this.information;
        return (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (restaurantList = screenConfigurations.getRestaurantList()) == null || (locationsNearMe = restaurantList.getLocationsNearMe()) == null) ? LOCATION_NEAR_ME_MAX_DISTANCE_DEFAULT : locationsNearMe.getMaxDistance();
    }

    public int mobileOrderLocationsNearMeMaxLocations() {
        MobileOrderConfiguration configuration;
        MobileOrderScreenConfiguration screenConfigurations;
        MobileOrderRestaurantList restaurantList;
        MobileOrderLocationsNearMe locationsNearMe;
        MobileOrderInformation mobileOrderInformation = this.information;
        if (mobileOrderInformation == null || (configuration = mobileOrderInformation.getConfiguration()) == null || (screenConfigurations = configuration.getScreenConfigurations()) == null || (restaurantList = screenConfigurations.getRestaurantList()) == null || (locationsNearMe = restaurantList.getLocationsNearMe()) == null) {
            return 3;
        }
        return locationsNearMe.getMaxLocations();
    }
}
