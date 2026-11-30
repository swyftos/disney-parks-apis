package com.disney.wdpro.commons.config;

import android.text.TextUtils;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.StringExtensionsKt;
import com.disney.wdpro.dash.ChangeListener;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.facility.model.CacheTTLSection;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: LiveConfigurations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 S2\u00020\u0001:\u0001SBA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010JJ\u0010\"\u001aD\u0012\f\u0012\n %*\u0004\u0018\u00010$0$\u0012\f\u0012\n %*\u0004\u0018\u00010$0$\u0018\u0001 %* \u0012\f\u0012\n %*\u0004\u0018\u00010$0$\u0012\f\u0012\n %*\u0004\u0018\u00010$0$\u0018\u00010&0#H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J\n\u0010-\u001a\u0004\u0018\u00010$H\u0016J\u000f\u0010.\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010/J\n\u00100\u001a\u0004\u0018\u000101H\u0016J\n\u00102\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u00103\u001a\u0004\u0018\u00010$2\u0006\u00104\u001a\u000205H\u0016J\u0010\u00106\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016J\n\u00107\u001a\u0004\u0018\u00010\u001dH\u0016J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020$09H\u0016J\b\u0010:\u001a\u00020\u0016H\u0016J\n\u0010;\u001a\u0004\u0018\u00010<H\u0016J\n\u0010=\u001a\u0004\u0018\u00010>H\u0016J\n\u0010?\u001a\u0004\u0018\u00010$H\u0016J\n\u0010@\u001a\u0004\u0018\u00010$H\u0016J\n\u0010A\u001a\u0004\u0018\u00010$H\u0016J\n\u0010B\u001a\u0004\u0018\u00010$H\u0016J\n\u0010C\u001a\u0004\u0018\u00010$H\u0016J\n\u0010D\u001a\u0004\u0018\u00010$H\u0016J\n\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020\u0016H\u0016J\b\u0010H\u001a\u00020\u0016H\u0016J\b\u0010I\u001a\u00020 H\u0016J\u0010\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020$H\u0016J\u0010\u0010L\u001a\u00020 2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010M\u001a\u00020 H\u0016J\u000f\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0002\u0010NJ\u0010\u0010O\u001a\u00020 2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010P\u001a\u00020 2\u0006\u0010Q\u001a\u00020$H\u0012J\b\u0010R\u001a\u00020 H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0092D¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0092\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u0004\u0018\u00010 X\u0092\u000e¢\u0006\u0004\n\u0002\u0010!¨\u0006T"}, d2 = {"Lcom/disney/wdpro/commons/config/LiveConfigurations;", "", "experienceRepository", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "finderConfigurationRepository", "Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;", "glueTextRepository", "Lcom/disney/wdpro/facility/repository/GlueTextRepository;", "dashboardRepository", "Lcom/disney/wdpro/facility/repository/DashboardRepository;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "cacheTTlConfigUtil", "Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/facility/repository/ExperienceRepository;Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;Lcom/disney/wdpro/facility/repository/GlueTextRepository;Lcom/disney/wdpro/facility/repository/DashboardRepository;Lcom/disney/wdpro/commons/utils/AppVersionUtils;Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "ctasInfo", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "dashboardConfiguration", "Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "daysToShowDefault", "", "experienceInfo", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "finderConfig", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "glueTextLiveData", "Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/localization/GlueTextModel;", "glueTextModel", "isOnPropertyByDefault", "", "Ljava/lang/Boolean;", "getAnalyticsListValuesMap", "", "", "kotlin.jvm.PlatformType", "", "getCTAsSection", "getCtasInfo", "getDefaultLocation", "Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;", "getDestinationConfig", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel$DestinationConfig;", "getDistinctlyDisneyAnimationUrl", "getDistinctlyDisneyMaxDuration", "()Ljava/lang/Integer;", "getFDSSection", "Lcom/disney/wdpro/facility/model/ExperienceInfo$FDS;", "getFinderConfiguration", "getFinderStringByKey", "key", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Strings$KeyBuilder;", "getGlueTextLiveData", "getGlueTextModel", "getLiveChatEnabledResorts", "", "getLiveChatExpiryPeriod", "getLoadingScreenConfig", "Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenConfig;", "getLoadingScreenStrings", "Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenStrings;", "getMinAppVersionForAdobeEdge", "getMinAppVersionForAsyncMessaging", "getMinAppVersionForDynamicMessagingIOS", "getMinAppVersionForLinkToAccount", "getMinAppVersionForSkyliner", "getMinVersionEnableInstallTutorial", "getMobileNotificationServiceConfig", "Lcom/disney/wdpro/facility/model/ExperienceInfo$PushNotificationsServiceConfig;", "getMyPlansDaysToShow", "getParkDaysToShow", "isAPHybridBlockoutForParkHoursEnabled", "isAdobeEdgeEnabled", "minVersionForAdobe", "isAsyncMessagingEnabled", "isNextBusAvailable", "()Ljava/lang/Boolean;", "isSkylinerEnabled", "isUpgradeRequired", "minAppVersionCode", "shouldShowMap", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@Singleton
public class LiveConfigurations {
    private static final String MIN_VERSION_ENABLE_MAP = "minVersionEnableMap";
    public static final String REGEX_LIVE_CHAT_RESORTS = "\\s*;\\s*";
    private final AppVersionUtils appVersionUtils;
    private ExperienceInfo.Ctas ctasInfo;
    private DashboardConfiguration dashboardConfiguration;
    private final int daysToShowDefault;
    private ExperienceInfo experienceInfo;
    private FinderConfigurationModel finderConfig;
    private Result<GlueTextModel> glueTextLiveData;
    private GlueTextModel glueTextModel;
    private Boolean isOnPropertyByDefault;

    @Inject
    public LiveConfigurations(ExperienceRepository experienceRepository, FinderConfigurationRepository finderConfigurationRepository, GlueTextRepository glueTextRepository, DashboardRepository dashboardRepository, AppVersionUtils appVersionUtils, final CacheTTlConfigUtil cacheTTlConfigUtil, final AnalyticsHelper analyticsHelper) {
        Result<GlueTextModel> glueTextData;
        Result<GlueTextModel> glueTextData2;
        Intrinsics.checkNotNullParameter(experienceRepository, "experienceRepository");
        Intrinsics.checkNotNullParameter(finderConfigurationRepository, "finderConfigurationRepository");
        Intrinsics.checkNotNullParameter(dashboardRepository, "dashboardRepository");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(cacheTTlConfigUtil, "cacheTTlConfigUtil");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.appVersionUtils = appVersionUtils;
        this.daysToShowDefault = 42;
        Result<FinderConfigurationModel> finderConfiguration = finderConfigurationRepository.getFinderConfiguration();
        this.finderConfig = finderConfiguration != null ? (FinderConfigurationModel) CollectionsKt.firstOrNull(finderConfiguration) : null;
        Result<ExperienceInfo> experienceInfo = experienceRepository.getExperienceInfo();
        this.experienceInfo = experienceInfo != null ? (ExperienceInfo) CollectionsKt.firstOrNull(experienceInfo) : null;
        Result<DashboardConfiguration> dashboardConfiguration = dashboardRepository.getDashboardConfiguration();
        this.dashboardConfiguration = dashboardConfiguration != null ? (DashboardConfiguration) CollectionsKt.firstOrNull(dashboardConfiguration) : null;
        Result<FinderConfigurationModel> finderConfiguration2 = finderConfigurationRepository.getFinderConfiguration();
        if (finderConfiguration2 != null) {
            finderConfiguration2.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.dash.ChangeListener
                public final void onChange(Object obj) {
                    LiveConfigurations._init_$lambda$0(this.f$0, (Result) obj);
                }
            });
        }
        this.glueTextLiveData = glueTextRepository != null ? glueTextRepository.getGlueTextData() : null;
        this.glueTextModel = (glueTextRepository == null || (glueTextData2 = glueTextRepository.getGlueTextData()) == null) ? null : (GlueTextModel) CollectionsKt.lastOrNull(glueTextData2);
        if (glueTextRepository != null && (glueTextData = glueTextRepository.getGlueTextData()) != null) {
            glueTextData.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$$ExternalSyntheticLambda1
                @Override // com.disney.wdpro.dash.ChangeListener
                public final void onChange(Object obj) {
                    LiveConfigurations._init_$lambda$1(this.f$0, (Result) obj);
                }
            });
        }
        ExperienceInfo experienceInfo2 = this.experienceInfo;
        this.ctasInfo = experienceInfo2 != null ? experienceInfo2.getCtasSection() : null;
        Result<ExperienceInfo> experienceInfo3 = experienceRepository.getExperienceInfo();
        if (experienceInfo3 != null) {
            experienceInfo3.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.dash.ChangeListener
                public final void onChange(Object obj) {
                    LiveConfigurations._init_$lambda$4(this.f$0, analyticsHelper, cacheTTlConfigUtil, (Result) obj);
                }
            });
        }
        Result<Boolean> resultIsOnPropertyByDefault = dashboardRepository.isOnPropertyByDefault();
        if (resultIsOnPropertyByDefault != null) {
            resultIsOnPropertyByDefault.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$$ExternalSyntheticLambda3
                @Override // com.disney.wdpro.dash.ChangeListener
                public final void onChange(Object obj) {
                    LiveConfigurations._init_$lambda$5(this.f$0, (Result) obj);
                }
            });
        }
        Result<DashboardConfiguration> dashboardConfiguration2 = dashboardRepository.getDashboardConfiguration();
        if (dashboardConfiguration2 != null) {
            dashboardConfiguration2.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$$ExternalSyntheticLambda4
                @Override // com.disney.wdpro.dash.ChangeListener
                public final void onChange(Object obj) {
                    LiveConfigurations._init_$lambda$6(this.f$0, (Result) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(LiveConfigurations liveConfigurations, Result result) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "this$0");
        Intrinsics.checkNotNullExpressionValue(result, "it");
        liveConfigurations.finderConfig = (FinderConfigurationModel) CollectionsKt.lastOrNull(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(LiveConfigurations liveConfigurations, Result result) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "this$0");
        Intrinsics.checkNotNullExpressionValue(result, "it");
        liveConfigurations.glueTextModel = (GlueTextModel) CollectionsKt.lastOrNull(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(LiveConfigurations liveConfigurations, AnalyticsHelper analyticsHelper, CacheTTlConfigUtil cacheTTlConfigUtil, Result result) {
        ExperienceInfo.Config configSection;
        CacheTTLSection cacheTtlInMinutes;
        ExperienceInfo.Config configSection2;
        ExperienceInfo.General generalSection;
        String minAppVersionEnableAdobeEdge;
        Intrinsics.checkNotNullParameter(liveConfigurations, "this$0");
        Intrinsics.checkNotNullParameter(analyticsHelper, "$analyticsHelper");
        Intrinsics.checkNotNullParameter(cacheTTlConfigUtil, "$cacheTTlConfigUtil");
        Intrinsics.checkNotNullExpressionValue(result, "it");
        ExperienceInfo experienceInfo = (ExperienceInfo) CollectionsKt.lastOrNull(result);
        liveConfigurations.experienceInfo = experienceInfo;
        if (experienceInfo != null && (configSection2 = experienceInfo.getConfigSection()) != null && (generalSection = configSection2.getGeneralSection()) != null && (minAppVersionEnableAdobeEdge = generalSection.getMinAppVersionEnableAdobeEdge()) != null) {
            analyticsHelper.setEdgeAsDefaultTracker(Boolean.valueOf(liveConfigurations.isAdobeEdgeEnabled(minAppVersionEnableAdobeEdge)));
        }
        ExperienceInfo experienceInfo2 = liveConfigurations.experienceInfo;
        if (experienceInfo2 != null && (configSection = experienceInfo2.getConfigSection()) != null && (cacheTtlInMinutes = configSection.getCacheTtlInMinutes()) != null) {
            cacheTTlConfigUtil.saveCacheTTL(cacheTtlInMinutes);
        }
        ExperienceInfo experienceInfo3 = liveConfigurations.experienceInfo;
        liveConfigurations.ctasInfo = experienceInfo3 != null ? experienceInfo3.getCtasSection() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$5(LiveConfigurations liveConfigurations, Result result) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "this$0");
        Intrinsics.checkNotNullExpressionValue(result, "it");
        liveConfigurations.isOnPropertyByDefault = (Boolean) CollectionsKt.lastOrNull(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$6(LiveConfigurations liveConfigurations, Result result) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "this$0");
        Intrinsics.checkNotNullExpressionValue(result, "it");
        liveConfigurations.dashboardConfiguration = (DashboardConfiguration) CollectionsKt.lastOrNull(result);
    }

    public String getFinderStringByKey(ExperienceInfo.Strings.KeyBuilder key) {
        ExperienceInfo.Strings stringsSection;
        Map<String, String> finder;
        Intrinsics.checkNotNullParameter(key, "key");
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (stringsSection = experienceInfo.getStringsSection()) == null || (finder = stringsSection.getFinder()) == null) {
            return null;
        }
        return finder.get(key.build());
    }

    public int getLiveChatExpiryPeriod() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        String asyncMessagingEntryWindowDays = (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) ? null : asyncSection.getAsyncMessagingEntryWindowDays();
        if (asyncMessagingEntryWindowDays != null) {
            return Integer.parseInt(asyncMessagingEntryWindowDays);
        }
        return 0;
    }

    public List<String> getLiveChatEnabledResorts() {
        ExperienceInfo experienceInfo;
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        String asyncMessagingResorts;
        ExperienceInfo.Config configSection2;
        ExperienceInfo.Async asyncSection2;
        ArrayList arrayList = new ArrayList();
        ExperienceInfo experienceInfo2 = this.experienceInfo;
        String asyncMessagingResorts2 = (experienceInfo2 == null || (configSection2 = experienceInfo2.getConfigSection()) == null || (asyncSection2 = configSection2.getAsyncSection()) == null) ? null : asyncSection2.getAsyncMessagingResorts();
        if (asyncMessagingResorts2 != null && asyncMessagingResorts2.length() != 0 && (experienceInfo = this.experienceInfo) != null && (configSection = experienceInfo.getConfigSection()) != null && (asyncSection = configSection.getAsyncSection()) != null && (asyncMessagingResorts = asyncSection.getAsyncMessagingResorts()) != null) {
            Object[] array = new Regex(REGEX_LIVE_CHAT_RESORTS).split(asyncMessagingResorts, 0).toArray(new String[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] strArr = (String[]) array;
            Collections.addAll(arrayList, Arrays.copyOf(strArr, strArr.length));
        }
        return arrayList;
    }

    public String getMinAppVersionForAsyncMessaging() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) {
            return null;
        }
        return asyncSection.getMinAppVersionForAsyncMessaging();
    }

    public boolean isAsyncMessagingEnabled(AppVersionUtils appVersionUtils) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return appVersionUtils.lowerThanAppVersion(getMinAppVersionForAsyncMessaging(), false);
    }

    public String getMinAppVersionForDynamicMessagingIOS() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) {
            return null;
        }
        return asyncSection.getMinAppVersionForDynamicMessagingIOS();
    }

    public String getMinVersionEnableInstallTutorial() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinVersionEnableInstallTutorial();
    }

    public boolean isNextBusAvailable() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        AppVersionUtils appVersionUtils = this.appVersionUtils;
        ExperienceInfo experienceInfo = this.experienceInfo;
        return appVersionUtils.lowerThanAppVersion((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForNextBusSchedules(), false);
    }

    public boolean isAPHybridBlockoutForParkHoursEnabled() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        AppVersionUtils appVersionUtils = this.appVersionUtils;
        ExperienceInfo experienceInfo = this.experienceInfo;
        return appVersionUtils.lowerThanAppVersion((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForHybridAPBlockouts(), false);
    }

    private boolean isUpgradeRequired(String minAppVersionCode) {
        if (TextUtils.isEmpty(minAppVersionCode)) {
            DLog.w("No value for minAppVersionCodeString", new Object[0]);
            return false;
        }
        return this.appVersionUtils.lowerThanAppVersion(minAppVersionCode, false);
    }

    /* JADX INFO: renamed from: isOnPropertyByDefault, reason: from getter */
    public Boolean getIsOnPropertyByDefault() {
        return this.isOnPropertyByDefault;
    }

    public boolean shouldShowMap() {
        DashboardConfiguration.Configuration config;
        Map<String, String> minAppVersions;
        AppVersionUtils appVersionUtils = this.appVersionUtils;
        DashboardConfiguration dashboardConfiguration = this.dashboardConfiguration;
        return appVersionUtils.lowerThanAppVersion((dashboardConfiguration == null || (config = dashboardConfiguration.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null) ? null : minAppVersions.get(MIN_VERSION_ENABLE_MAP), false);
    }

    public ExperienceInfo.DefaultLocation getDefaultLocation() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getDefaultLocation();
    }

    public String getDistinctlyDisneyAnimationUrl() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getDistinctlyDisneyAnimationUrl();
    }

    public Integer getDistinctlyDisneyMaxDuration() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return Integer.valueOf(generalSection.getDistinctlyDisneyMaxDuration());
    }

    /* JADX INFO: renamed from: getFinderConfiguration, reason: from getter */
    public FinderConfigurationModel getFinderConfig() {
        return this.finderConfig;
    }

    public Map<String, String> getAnalyticsListValuesMap() {
        DashboardConfiguration.Configuration config;
        DashboardConfiguration.Analytics analytics;
        DashboardConfiguration dashboardConfiguration = this.dashboardConfiguration;
        if (dashboardConfiguration == null || (config = dashboardConfiguration.getConfig()) == null || (analytics = config.getAnalytics()) == null) {
            return null;
        }
        return analytics.getAnalyticsListValueMapping();
    }

    public boolean isSkylinerEnabled(AppVersionUtils appVersionUtils) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return appVersionUtils.lowerThanAppVersion(getMinAppVersionForSkyliner(), false);
    }

    public String getMinAppVersionForSkyliner() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Wayfinding wayFinding;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (wayFinding = configSection.getWayFinding()) == null) {
            return null;
        }
        return wayFinding.getMinAppVersionForSkyliner();
    }

    public boolean isAdobeEdgeEnabled(String minVersionForAdobe) {
        Intrinsics.checkNotNullParameter(minVersionForAdobe, "minVersionForAdobe");
        return this.appVersionUtils.lowerThanAppVersion(minVersionForAdobe, false);
    }

    public String getMinAppVersionForAdobeEdge() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinAppVersionEnableAdobeEdge();
    }

    public String getMinAppVersionForLinkToAccount() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinAppVersionForLinkToAcctTab();
    }

    public FinderConfigurationModel.DestinationConfig getDestinationConfig() {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel finderConfig = getFinderConfig();
        if (finderConfig == null || (config = finderConfig.getConfig()) == null) {
            return null;
        }
        return config.getDestinationConfig();
    }

    public ExperienceInfo.Ctas getCtasInfo() {
        return this.ctasInfo;
    }

    public ExperienceInfo.LoadingScreenModel.LoadingScreenConfig getLoadingScreenConfig() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getLoadingScreen();
    }

    public ExperienceInfo.LoadingScreenModel.LoadingScreenStrings getLoadingScreenStrings() {
        ExperienceInfo.Strings stringsSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (stringsSection = experienceInfo.getStringsSection()) == null) {
            return null;
        }
        return stringsSection.getLoadingScreen();
    }

    public Result<GlueTextModel> getGlueTextLiveData() {
        return this.glueTextLiveData;
    }

    public GlueTextModel getGlueTextModel() {
        return this.glueTextModel;
    }

    public ExperienceInfo.FDS getFDSSection() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getFds();
    }

    public ExperienceInfo.PushNotificationsServiceConfig getMobileNotificationServiceConfig() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getPushNotifications();
    }

    public int getParkDaysToShow() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.CalendarConfig calendar;
        String parkDaysToShow;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo != null && (configSection = experienceInfo.getConfigSection()) != null && (calendar = configSection.getCalendar()) != null && (parkDaysToShow = calendar.getParkDaysToShow()) != null) {
            return StringExtensionsKt.getIntValue(parkDaysToShow, this.daysToShowDefault);
        }
        return this.daysToShowDefault;
    }

    public ExperienceInfo.Ctas getCTAsSection() {
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo != null) {
            return experienceInfo.getCtasSection();
        }
        return null;
    }

    public int getMyPlansDaysToShow() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.CalendarConfig calendar;
        String myPlanDaysToShow;
        ExperienceInfo experienceInfo = this.experienceInfo;
        if (experienceInfo != null && (configSection = experienceInfo.getConfigSection()) != null && (calendar = configSection.getCalendar()) != null && (myPlanDaysToShow = calendar.getMyPlanDaysToShow()) != null) {
            return StringExtensionsKt.getIntValue(myPlanDaysToShow, this.daysToShowDefault);
        }
        return this.daysToShowDefault;
    }
}
