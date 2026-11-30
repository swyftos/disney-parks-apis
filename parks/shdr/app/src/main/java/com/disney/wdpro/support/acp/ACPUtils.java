package com.disney.wdpro.support.acp;

import android.text.TextUtils;
import com.disney.wdpro.support.acp.model.ACPData;
import com.disney.wdpro.support.acp.model.AddListPageConfig;
import com.disney.wdpro.support.acp.model.AllPlanPage;
import com.disney.wdpro.support.acp.model.AnnualPassProductType;
import com.disney.wdpro.support.acp.model.BestSellerConfig;
import com.disney.wdpro.support.acp.model.CalendarPage;
import com.disney.wdpro.support.acp.model.ClientIdConfig;
import com.disney.wdpro.support.acp.model.ConfigurableId;
import com.disney.wdpro.support.acp.model.DCSPackageProductTypeId;
import com.disney.wdpro.support.acp.model.DashboardNotice;
import com.disney.wdpro.support.acp.model.DashboardPopularExperiences;
import com.disney.wdpro.support.acp.model.DashboardSpotlights;
import com.disney.wdpro.support.acp.model.EPEPStyle;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EmptyPage;
import com.disney.wdpro.support.acp.model.EntryPassPage;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.acp.model.FacilityCloseNotice;
import com.disney.wdpro.support.acp.model.FinderCategoryConfig;
import com.disney.wdpro.support.acp.model.FinderConfiguration;
import com.disney.wdpro.support.acp.model.FinderReminder;
import com.disney.wdpro.support.acp.model.FinderReminderNotification;
import com.disney.wdpro.support.acp.model.FormattingPattern;
import com.disney.wdpro.support.acp.model.GeneralSetting;
import com.disney.wdpro.support.acp.model.GlimmerBasic;
import com.disney.wdpro.support.acp.model.GlimmerBinding;
import com.disney.wdpro.support.acp.model.GlimmerH5Links;
import com.disney.wdpro.support.acp.model.GlimmerIntroVideo;
import com.disney.wdpro.support.acp.model.GlimmerShare;
import com.disney.wdpro.support.acp.model.GlimmerTrafficControl;
import com.disney.wdpro.support.acp.model.GlimmerVideoTemplate;
import com.disney.wdpro.support.acp.model.GreyscaleModeSetting;
import com.disney.wdpro.support.acp.model.HarmonyCreateParty;
import com.disney.wdpro.support.acp.model.HarmonyDashBoardEntry;
import com.disney.wdpro.support.acp.model.HarmonyEntry;
import com.disney.wdpro.support.acp.model.HarmonyLandingPageHost;
import com.disney.wdpro.support.acp.model.HarmonyLuckyDrawAnimation;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.acp.model.HarmonyResultPage;
import com.disney.wdpro.support.acp.model.HarmonyShare;
import com.disney.wdpro.support.acp.model.HarmonyTermAndCondition;
import com.disney.wdpro.support.acp.model.HarmonyVoucherSetting;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.acp.model.HttpStatusCodeMessageEntity;
import com.disney.wdpro.support.acp.model.ImportantInfo;
import com.disney.wdpro.support.acp.model.LinkTicket;
import com.disney.wdpro.support.acp.model.MapSettingEntity;
import com.disney.wdpro.support.acp.model.MiniProgramLinkItem;
import com.disney.wdpro.support.acp.model.MyAccountSetting;
import com.disney.wdpro.support.acp.model.MyCenterSetting;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.acp.model.MyPlanEmptySetting;
import com.disney.wdpro.support.acp.model.MyPlanGengeralConfiguration;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.acp.model.MyPlanSetting;
import com.disney.wdpro.support.acp.model.MyPlanShareConfig;
import com.disney.wdpro.support.acp.model.MyPlanTemplateConfiguration;
import com.disney.wdpro.support.acp.model.NoPlanPageConfig;
import com.disney.wdpro.support.acp.model.POICloseStatusIcon;
import com.disney.wdpro.support.acp.model.PaymentMsg;
import com.disney.wdpro.support.acp.model.PremierAccessEntry;
import com.disney.wdpro.support.acp.model.PremierAccessSetting;
import com.disney.wdpro.support.acp.model.PrivacyPolicySetting;
import com.disney.wdpro.support.acp.model.Properties;
import com.disney.wdpro.support.acp.model.ReminderSettingConfig;
import com.disney.wdpro.support.acp.model.ScanFeatureData;
import com.disney.wdpro.support.acp.model.ScanHintVideo;
import com.disney.wdpro.support.acp.model.SensorAnalyticsSetting;
import com.disney.wdpro.support.acp.model.SoftUpgradeSetting;
import com.disney.wdpro.support.acp.model.SplashAnimation;
import com.disney.wdpro.support.acp.model.WhitelistSetting;
import com.disney.wdpro.support.acp.model.ZootopiaLandEntryExitEntity;
import com.disney.wdpro.support.acp.model.ZootopiaProfileWelcomePage;
import com.disney.wdpro.support.acp.model.ZootopiaShareSetting;
import com.disney.wdpro.support.acp.model.ZootopiaTicketListBinding;
import com.disney.wdpro.support.acp.model.easyLogin.CTADialogInfo;
import com.disney.wdpro.support.acp.model.easyLogin.EasyLoginPageConfig;
import com.disney.wdpro.support.acp.model.easyLogin.Errors;
import com.disney.wdpro.support.acp.model.easyLogin.Reminder;
import com.disney.wdpro.support.acp.model.easyLogin.Terms;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import com.disney.wdpro.support.acp.model.vdm.VDMMigratedConfig;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.persistence.PersistenceManager;
import com.disney.wdpro.support.util.FileDownloadUtils;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ACPUtils {
    static final String APP_LAUNCH_ANIMATION = "App launch animation";
    static final String DASHBOARD_NOTICE = "Dashboard Notice";
    static final String DASHBOARD_POPULAR_EXPERIENCE_LIST = "Dashboard Popular Experience List";
    static final String DASHBOARD_PROMOTION_LIST = "Dashboard Promotion List";
    static final String DISNEY_CONCIERGE_SERVICE_SETTING = "DisneyConciergeServiceSetting";
    static final String DOCC_CONFIGURATION = "DOCC Configurations";
    static final String EARLY_PARK_ENTRY_PASS_SETTING = "EarlyParkEntryPassSetting";
    static final String GLIMMER_CONTENT_CONFIGURATION = "Glimmer Content Configuration";
    static final String HARMONY_MOBILE = "Harmony Mobile";
    private static final String LOWEST_VERSION_DEFAULT = "1";
    static final String MINI_PROGRAM = "SpotlightWXMiniProgramLinkItems";
    static final String MOBILE_REVAMP_SETTING = "SHDR App Revamp Setting";
    static final String MOBILE_SETTING = "SHDR Mobile Setting";
    static final String MYPLAN_MOBILE = "MyPlan Mobile";
    static final String PREMIER_ACCESS_SETTING = "PremierAccessSetting";
    static final String SHDR_EASY_LOGIN = "SHDR Easy Login";
    static final String SHDR_NAVIGATION_SETTING = "SHDR Navigation Setting";
    static final String STAND_BY_PASS_ID_MAPPING_MAP = "StandByPassSetting";
    static final String UNIFIED_BARCODE_SCANNER_SETTING = "SHDR Scanner Config";
    static final String VDM_MIGRATED = "VDM Migrated";
    static final String ZOOTOPIA_NATIVE_CONTENT_AND_CONFIGURE = "Zootopia Native Content and Configure";
    private final ACPEnvironment environment;
    private final PersistenceManager persistenceManager;

    @Inject
    public ACPUtils(PersistenceManager persistenceManager, ACPEnvironment aCPEnvironment) {
        this.persistenceManager = persistenceManager;
        this.environment = aCPEnvironment;
    }

    private long formatDate(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str.trim()).getTime();
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
            return System.currentTimeMillis();
        }
    }

    private List<DashboardNotice> getDashboardNoticeList(List<DashboardNotice> list) {
        return list == null ? new ArrayList() : list;
    }

    public static String getLanguage() {
        return !Locale.getDefault().getLanguage().equalsIgnoreCase("zh") ? HarmonyResource.LanguageType.EN.getLanguage() : HarmonyResource.LanguageType.ZH.getLanguage();
    }

    private String getPropertiesTitle(boolean z) {
        return z ? PREMIER_ACCESS_SETTING : STAND_BY_PASS_ID_MAPPING_MAP;
    }

    private List<DashboardNotice> getValidData(final int i, final boolean z, final boolean z2, final boolean z3) {
        if (getDashboardNoticeContents() == null) {
            return null;
        }
        return FluentIterable.from(getDashboardNoticeContents()).filter(new Predicate<DashboardNotice>() { // from class: com.disney.wdpro.support.acp.ACPUtils.3
            @Override // com.google.common.base.Predicate
            public boolean apply(@NullableDecl DashboardNotice dashboardNotice) {
                return dashboardNotice.isVisible() && ACPUtils.this.isEffectiveDate(dashboardNotice) && ACPUtils.this.isCurrentRow(dashboardNotice, i) && ACPUtils.this.isLogin(dashboardNotice, z3) && ACPUtils.this.isInPark(dashboardNotice, z2, z);
            }
        }).toList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCurrentRow(DashboardNotice dashboardNotice, int i) {
        return dashboardNotice.getPosition() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEffectiveDate(DashboardNotice dashboardNotice) {
        if (dashboardNotice != null && dashboardNotice.getValidStartDate() != null && dashboardNotice.getValidEndDate() != null) {
            long date = formatDate(dashboardNotice.getValidStartDate());
            long date2 = formatDate(dashboardNotice.getValidEndDate());
            if (System.currentTimeMillis() > date && System.currentTimeMillis() < date2) {
                return true;
            }
        }
        return false;
    }

    private boolean isHalfBoard() {
        return isHarmonyVisible() && getHarmonyDashBoardEntry() != null && getHarmonyDashBoardEntry().isHalfBoard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInPark(DashboardNotice dashboardNotice, boolean z, boolean z2) {
        return !dashboardNotice.isNeedInProperty() || z || z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLogin(DashboardNotice dashboardNotice, boolean z) {
        if (dashboardNotice.isNeedLogin()) {
            return z;
        }
        return true;
    }

    public String geAndroidPopupLowestVersion() {
        return (getSensorAnalyticsSetting() == null || getSensorAnalyticsSetting().getAndroidPopupLowestVersion() == null || getSensorAnalyticsSetting().getAndroidPopupLowestVersion().isEmpty()) ? "1" : getSensorAnalyticsSetting().getAndroidPopupLowestVersion();
    }

    public ACPData getACPData(String str) {
        if (str == null) {
            return ACPData.defaultACP();
        }
        return (ACPData) Optional.fromNullable((ACPData) this.persistenceManager.retrieveModelFromDiskWithoutSwid(str + getLanguage())).or(ACPData.defaultACP());
    }

    public boolean getARGameToggle() {
        ACPData aCPData = getACPData(ZOOTOPIA_NATIVE_CONTENT_AND_CONFIGURE);
        if (aCPData != null) {
            return aCPData.isArGameToggle();
        }
        return false;
    }

    public AddListPageConfig getAddListPageConfig() {
        return getProperties(MYPLAN_MOBILE).getAddListPage();
    }

    public AllPlanPage getAllPlanPage() {
        return getProperties(MYPLAN_MOBILE).getAllPlanPage();
    }

    public Float getAnchorBoardFloatByHarmony() {
        return (!isHalfBoard() || getHarmonyDashBoardEntry().anchorBoardFloat() <= 0.0f) ? Float.valueOf(-1.0f) : Float.valueOf(getHarmonyDashBoardEntry().anchorBoardFloat());
    }

    public AnnualPassProductType getAnnualPassProductType() {
        Properties properties = getProperties(MOBILE_SETTING);
        if (properties == null) {
            return null;
        }
        return properties.getAnnualPassProductType();
    }

    public BestSellerConfig getBestSellerConfig() {
        return getProperties(MOBILE_REVAMP_SETTING).getBestSellerConfig();
    }

    public int getCalendarDisplayDays() {
        return getProperties(MOBILE_SETTING).getCalendarDisplayDays();
    }

    public CalendarPage getCalendarPage() {
        return getProperties(MYPLAN_MOBILE).getCalendarPage();
    }

    public ClientIdConfig getClientIdConfig() {
        return getProperties(MOBILE_REVAMP_SETTING).getClientIdConfig();
    }

    public MyFavourite getCollectAcpConfigure() {
        Properties properties = getProperties(MOBILE_REVAMP_SETTING);
        if (properties == null || properties.getFavourite() == null) {
            return null;
        }
        return properties.getFavourite();
    }

    public String getDCSBundlePackageProductTypeId() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSBundlePackageProductTypeId();
    }

    public String getDCSFromPFCName() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSFromPFCName();
    }

    public String getDCSFromTicketName() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSFromTicketName();
    }

    public List<DCSPackageProductTypeId> getDCSPackageGroupIds() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSPackageGroupIds();
    }

    public List<DCSPackageProductTypeId> getDCSPackageProductTypeIds() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSPackageProductTypeIds();
    }

    public String getDCSStandaloneProductTypeId() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSStandaloneProductTypeId();
    }

    public List<DCSPackageProductTypeId> getDCSStandardProductTypeIds() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getDCSStandardProductTypeIds();
    }

    public List<DashboardNotice> getDashboardNoticeContents() {
        return getProperties(DASHBOARD_NOTICE).getDashboardNoticeContents();
    }

    public List<EPEPStyle> getEPEPStyle() {
        return getProperties(EARLY_PARK_ENTRY_PASS_SETTING).getEPEPStyle();
    }

    public CTADialogInfo getEasyLoginCTADialogInfo() {
        return getProperties(SHDR_EASY_LOGIN).getEasyLoginCTADialogInfoConfig();
    }

    public EasyLoginPageConfig getEasyLoginConfig() {
        return getProperties(SHDR_EASY_LOGIN).getEasyLoginPageConfig();
    }

    public Errors getEasyLoginErrors() {
        return getProperties(SHDR_EASY_LOGIN).getEasyLoginErrorsConfig();
    }

    public Reminder getEasyLoginReminder() {
        return getProperties(SHDR_EASY_LOGIN).getEasyLoginReminderConfig();
    }

    public Terms getEasyLoginTerms() {
        return getProperties(SHDR_EASY_LOGIN).getEasyLoginTermsConfig();
    }

    public EditPage getEditPage() {
        return getProperties(MYPLAN_MOBILE).getEditPage();
    }

    public EmptyPage getEmptyPage() {
        return getProperties(MYPLAN_MOBILE).getEmptyPage();
    }

    public EntryPassPage getEntryPassPage() {
        return getProperties(MYPLAN_MOBILE).getEntryPassPage();
    }

    public List<DashboardPopularExperiences> getExperienceContents() {
        return getProperties(DASHBOARD_POPULAR_EXPERIENCE_LIST).getExperienceContents();
    }

    public FacialPassSetting getFacialPassSetting() {
        Properties properties = getProperties(MOBILE_SETTING);
        if (properties == null) {
            return null;
        }
        return properties.getFacialPassSetting();
    }

    public FacilityCloseNotice getFacilityCloseNotice() {
        return getProperties(MOBILE_SETTING).getFacilityCloseNotice();
    }

    public List<FinderCategoryConfig> getFinderCategoryConfig() {
        return getProperties(MOBILE_REVAMP_SETTING).getFinderCategoryConfig();
    }

    public FinderConfiguration getFinderConfiguration() {
        return getProperties(MYPLAN_MOBILE).getFinderConfiguration();
    }

    public FinderReminder getFinderReminder() {
        return getProperties(MOBILE_SETTING).getFinderReminder();
    }

    public FinderReminderNotification getFinderReminderNotification() {
        return getProperties(MOBILE_SETTING).getFinderReminderNotification();
    }

    public String getFlashLightOffButtonIcon() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getFlashLightOffButtonIcon();
    }

    public String getFlashLightOnButtonIcon() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getFlashLightOnButtonIcon();
    }

    public String getForceUpgradeLoadingDialogMessage() {
        return getProperties(MOBILE_SETTING).getForceUpgradeLoadingDialogMessage();
    }

    public String getForceUpgradeNotificationMessage() {
        return getProperties(MOBILE_SETTING).getForceUpgradeNotificationMessage();
    }

    public String getForceUpgradeNotificationTitle() {
        return getProperties(MOBILE_SETTING).getForceUpgradeNotificationTitle();
    }

    public String getForceUpgradeUrl() {
        Properties properties = getProperties(MOBILE_SETTING);
        return (properties == null || TextUtils.isEmpty(properties.getForceUpgradeUrl())) ? this.environment.getAndroidDownloadLandingPageUrl() : properties.getForceUpgradeUrl();
    }

    public FormattingPattern getFormattingPattern() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getFormattingPattern();
    }

    public GeneralSetting getGeneralSetting() {
        return getProperties(MOBILE_REVAMP_SETTING).getGeneralSetting();
    }

    public String getGlimmerAppToggleOffUrl() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerAppToggleOffUrl();
    }

    public GlimmerBasic getGlimmerBasic() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerBasic();
    }

    public GlimmerBinding getGlimmerBinding() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerBinding();
    }

    public Properties getGlimmerContentProperties() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION) == null ? new Properties() : getProperties(GLIMMER_CONTENT_CONFIGURATION);
    }

    public GlimmerH5Links getGlimmerH5Links() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerH5Links();
    }

    public GlimmerIntroVideo getGlimmerIntroVideo() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerIntroVideo();
    }

    public GlimmerShare getGlimmerShare() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerShare();
    }

    public GlimmerTrafficControl getGlimmerTrafficControl() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerTrafficControl();
    }

    public GlimmerVideoTemplate getGlimmerVideoTemplate() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).getGlimmerVideoTemplates();
    }

    public String getGoogleForceUpgradeUrl() {
        return getProperties(MOBILE_SETTING).getForceUpgradeUrl();
    }

    public String getGovBusinessCheckLink() {
        return getProperties(MOBILE_SETTING).getGovBusinessCheckLink();
    }

    public GreyscaleModeSetting getGreyscaleModeSetting() {
        return getProperties(MOBILE_SETTING).getGreyscaleModeSetting();
    }

    public HarmonyCreateParty getHarmonyCreateParty() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyCreateParty() == null) {
            return null;
        }
        return properties.getHarmonyCreateParty();
    }

    public HarmonyDashBoardEntry getHarmonyDashBoardEntry() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyDashBoardEntry() == null) {
            return null;
        }
        return properties.getHarmonyDashBoardEntry();
    }

    public HarmonyEntry getHarmonyDpaEntry() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyDpaEntry() == null) {
            return null;
        }
        return properties.getHarmonyDpaEntry();
    }

    public HarmonyResultPage getHarmonyHarmonyResultPage() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyHarmonyResultPage() == null) {
            return null;
        }
        return properties.getHarmonyHarmonyResultPage();
    }

    public HarmonyLandingPageHost getHarmonyLandingPageHost() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyLandingPageHostContents() == null) {
            return null;
        }
        return properties.getHarmonyLandingPageHostContents();
    }

    public HarmonyLuckyDrawAnimation getHarmonyLuckyDrawAnimation() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyLuckyDrawAnimation() == null) {
            return null;
        }
        return properties.getHarmonyLuckyDrawAnimation();
    }

    public HarmonyResource.ResourceModel getHarmonyResFromDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (HarmonyResource.ResourceModel) this.persistenceManager.retrieveModelFromDiskWithoutSwid(str + getLanguage());
    }

    public List<HarmonyResource.ResourceModel> getHarmonyResources() {
        ArrayList arrayList = new ArrayList();
        if (getHarmonyLuckyDrawAnimation() != null && getHarmonyLuckyDrawAnimation().getLoadingAnimation() != null) {
            HarmonyResource.ResourceModel resourceModel = new HarmonyResource.ResourceModel();
            resourceModel.setKey(HarmonyResource.KeyType.LOADING_ANIMATION);
            resourceModel.setValue(getHarmonyLuckyDrawAnimation().getLoadingAnimation());
            resourceModel.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyLuckyDrawAnimation().getLoadingAnimation()));
            arrayList.add(resourceModel);
        }
        if (getHarmonyLuckyDrawAnimation() != null && getHarmonyLuckyDrawAnimation().getResultAnimation() != null) {
            HarmonyResource.ResourceModel resourceModel2 = new HarmonyResource.ResourceModel();
            resourceModel2.setKey(HarmonyResource.KeyType.RESULT_ANIMATION);
            resourceModel2.setValue(getHarmonyLuckyDrawAnimation().getResultAnimation());
            resourceModel2.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyLuckyDrawAnimation().getResultAnimation()));
            arrayList.add(resourceModel2);
        }
        if (getHarmonyHarmonyResultPage() != null && getHarmonyHarmonyResultPage().getListHeaderImage() != null) {
            HarmonyResource.ResourceModel resourceModel3 = new HarmonyResource.ResourceModel();
            resourceModel3.setKey(HarmonyResource.KeyType.RESULT_HEADER_IMAGE);
            resourceModel3.setValue(getHarmonyHarmonyResultPage().getListHeaderImage());
            resourceModel3.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyHarmonyResultPage().getListHeaderImage()));
            arrayList.add(resourceModel3);
        }
        if (getHarmonyHarmonyResultPage() != null && getHarmonyHarmonyResultPage().getBackgroundImage() != null) {
            HarmonyResource.ResourceModel resourceModel4 = new HarmonyResource.ResourceModel();
            resourceModel4.setKey(HarmonyResource.KeyType.RESULT_BACKGROUND_IMAGE);
            resourceModel4.setValue(getHarmonyHarmonyResultPage().getBackgroundImage());
            resourceModel4.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyHarmonyResultPage().getBackgroundImage()));
            arrayList.add(resourceModel4);
        }
        if (getHarmonyHarmonyResultPage() != null && !TextUtils.isEmpty(getHarmonyHarmonyResultPage().getHistoryBackgroundImage())) {
            HarmonyResource.ResourceModel resourceModel5 = new HarmonyResource.ResourceModel();
            resourceModel5.setKey(HarmonyResource.KeyType.HISTORY_BACKGROUND_IMAGE);
            resourceModel5.setValue(getHarmonyHarmonyResultPage().getHistoryBackgroundImage());
            resourceModel5.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyHarmonyResultPage().getHistoryBackgroundImage()));
            arrayList.add(resourceModel5);
        }
        if (getHarmonyShare() != null && getHarmonyShare().getShareImage() != null) {
            HarmonyResource.ResourceModel resourceModel6 = new HarmonyResource.ResourceModel();
            resourceModel6.setKey(HarmonyResource.KeyType.SHARE_IMAGE);
            resourceModel6.setValue(getHarmonyShare().getShareImage());
            resourceModel6.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyShare().getShareImage()));
            arrayList.add(resourceModel6);
        }
        if (getHarmonyWallPaper() != null && getHarmonyWallPaper().getBackgroundImage() != null) {
            HarmonyResource.ResourceModel resourceModel7 = new HarmonyResource.ResourceModel();
            resourceModel7.setKey(HarmonyResource.KeyType.WALLPAPER_BG_IMAGE);
            resourceModel7.setValue(getHarmonyWallPaper().getBackgroundImage());
            resourceModel7.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyWallPaper().getBackgroundImage()));
            arrayList.add(resourceModel7);
        }
        if (getHarmonyCreateParty() != null && getHarmonyCreateParty().getTermsAndConditions() != null && getHarmonyCreateParty().getTermsAndConditions().getConfirmPageBg() != null) {
            HarmonyResource.ResourceModel resourceModel8 = new HarmonyResource.ResourceModel();
            resourceModel8.setKey(HarmonyResource.KeyType.CONFIRM_BG_IMAGE);
            resourceModel8.setValue(getHarmonyCreateParty().getTermsAndConditions().getConfirmPageBg());
            resourceModel8.setFileName(FileDownloadUtils.getFileNameFromUrl(getHarmonyCreateParty().getTermsAndConditions().getConfirmPageBg()));
            arrayList.add(resourceModel8);
        }
        return arrayList;
    }

    public HarmonyShare getHarmonyShare() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyShare() == null) {
            return null;
        }
        return properties.getHarmonyShare();
    }

    public HarmonyEntry getHarmonySpEntry() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonySpEntry() == null) {
            return null;
        }
        return properties.getHarmonySpEntry();
    }

    public HarmonyTermAndCondition getHarmonyTermAndCondition() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyTermAndCondition() == null) {
            return null;
        }
        return properties.getHarmonyTermAndCondition();
    }

    public HarmonyVoucherSetting getHarmonyVoucherSetting() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyVoucherSetting() == null) {
            return null;
        }
        return properties.getHarmonyVoucherSetting();
    }

    public HarmonyWallpaper getHarmonyWallPaper() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null || properties.getHarmonyWallPaper() == null) {
            return null;
        }
        return properties.getHarmonyWallPaper();
    }

    public List<String> getHiddenFacilities() {
        return getProperties(DOCC_CONFIGURATION).getHiddenInFinderFacilities();
    }

    public ScanHintVideo getHintAnimateVideo() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getHintAnimateVideo();
    }

    public String getIcpCheckLink() {
        return getProperties(MOBILE_SETTING).getIcpCheckLink();
    }

    public List<ImportantInfo> getImportantInfo() {
        if (getProperties(MOBILE_SETTING).getImportantInfo() == null || getProperties(MOBILE_SETTING).getImportantInfo().size() <= 0) {
            return null;
        }
        return getProperties(MOBILE_SETTING).getImportantInfo();
    }

    public String getInvalidQRCodeMessage() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getInvalidQRCodeMessage();
    }

    public LinkTicket getLinkTicket() {
        return getProperties(MOBILE_SETTING).getLinkTicket();
    }

    public boolean getMallPreloadToggle() {
        return getProperties(MOBILE_SETTING).getMallPreloadToggle();
    }

    public String getManualInputButtonTitle() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getManualInputButtonTitle();
    }

    public MapSettingEntity getMapSettingEntity() {
        return getProperties(MOBILE_SETTING).getMapSettingEntity();
    }

    public String getMessageCTA(boolean z) {
        return getProperties(getPropertiesTitle(z)).getMessageCTA();
    }

    public String getMessageContent(boolean z) {
        return getProperties(getPropertiesTitle(z)).getMessageContent();
    }

    public String getMessageTitle(boolean z) {
        return getProperties(getPropertiesTitle(z)).getMessageTitle();
    }

    public List<MiniProgramLinkItem> getMiniProgramItem() {
        return getProperties(MINI_PROGRAM).getMiniProgramLinkItem();
    }

    public MyAccountSetting getMyAccountSetting() {
        return getProperties(MOBILE_SETTING).getMyAccountSetting();
    }

    public MyCenterSetting getMyCenterSetting() {
        return getProperties(MOBILE_REVAMP_SETTING).getMyCenterSetting();
    }

    public MyPlanEmptySetting getMyPlanEmpty() {
        return getProperties(MOBILE_SETTING).getMyPlanEmpty();
    }

    public MyPlanGengeralConfiguration getMyPlanGengeralConfiguration() {
        return getProperties(MYPLAN_MOBILE).getMyPlanGengeralConfiguration();
    }

    public MyPlanListPage getMyPlanListPage() {
        return getProperties(MYPLAN_MOBILE).getMyPlanListPage();
    }

    public MyPlanSetting getMyPlanSetting() {
        return getProperties(MOBILE_SETTING).getMyPlanSetting();
    }

    public MyPlanShareConfig getMyPlanShareConfig() {
        return getProperties(MYPLAN_MOBILE).getShareConfiguration();
    }

    public ReminderSettingConfig getMyPlanShowTimeReminderConfig() {
        return getProperties(MYPLAN_MOBILE).getShowTimeReminderSettingPage();
    }

    public MyPlanTemplateConfiguration getMyPlanTemplateConfiguration() {
        return getProperties(MYPLAN_MOBILE).getMyPlanTemplateConfiguration();
    }

    public List<NavigationRouteItem> getNavigationBlockRouteList() {
        return getNavigationProperties().getNavigationBlockRouteList();
    }

    public List<NavigationLocationItem> getNavigationLocationList() {
        return getNavigationProperties().getNavigationLocationList();
    }

    public Properties getNavigationProperties() {
        return getProperties(SHDR_NAVIGATION_SETTING) == null ? new Properties() : getProperties(SHDR_NAVIGATION_SETTING);
    }

    public List<NavigationRouteItem> getNavigationRouteList() {
        return getNavigationProperties().getNavigationRouteList();
    }

    public NoPlanPageConfig getNoPlanPageConfig() {
        return getProperties(MYPLAN_MOBILE).getNoPlanPageConfig();
    }

    public List<ConfigurableId> getOneSourceIds() {
        return getProperties(STAND_BY_PASS_ID_MAPPING_MAP).getOneSourceIds();
    }

    public PaymentMsg getPaymentMsg() {
        return getProperties(MOBILE_SETTING).getPaymentMsg();
    }

    public String getPhotoAlbumButtonIcon() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getPhotoAlbumButtonIcon();
    }

    public String getPhotoPassURL() {
        return getProperties(MOBILE_SETTING).getPhotoPassURL();
    }

    public POICloseStatusIcon getPoiCloseStatusIcon() {
        return getProperties(MOBILE_REVAMP_SETTING).getPoiCloseStatusIcon();
    }

    public List<PremierAccessEntry> getPremierAccessEntryPointToggles() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getPremierAccessEntryPointToggles();
    }

    public PremierAccessSetting getPremierAccessSetting() {
        return getProperties(PREMIER_ACCESS_SETTING).getPremierAccessSetting();
    }

    public String getPrivacyAlbumAlertMessage() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getPrivacyAlbumAlertMessage();
    }

    public String getPrivacyAlbumAlertText() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getPrivacyAlbumAlertText();
    }

    public String getPrivacyCameraAlertMessage() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getPrivacyCameraAlertMessage();
    }

    public String getPrivacyCameraAlertTitle() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getPrivacyCameraAlertTitle();
    }

    public PrivacyPolicySetting getPrivacyPolicySetting() {
        return getProperties(MOBILE_SETTING).getPrivacyPolicySetting();
    }

    public List<ConfigurableId> getProducts() {
        return getProperties(PREMIER_ACCESS_SETTING).getProducts();
    }

    public List<DashboardSpotlights> getPromotionContents() {
        return getProperties(DASHBOARD_PROMOTION_LIST).getPromotionContents();
    }

    public Properties getProperties(String str) {
        if (str == null) {
            return null;
        }
        return getACPData(str).getProperties();
    }

    public String getRedemptionImageURL() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getRedemptionImageURL();
    }

    public List<ScanFeatureData> getScanFeatureData() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).getScanFeatureData();
    }

    public SensorAnalyticsSetting getSensorAnalyticsSetting() {
        return getProperties(MOBILE_SETTING).getSensorAnalyticsSetting();
    }

    public String getSensorAndroidLowestVersion() {
        return (getSensorAnalyticsSetting() == null || getSensorAnalyticsSetting().getAndroidLowestVersion() == null || getSensorAnalyticsSetting().getAndroidLowestVersion().isEmpty()) ? "1" : getSensorAnalyticsSetting().getAndroidLowestVersion();
    }

    public String getSensorDataServerUrl() {
        return getSensorAnalyticsSetting() == null ? "" : getSensorAnalyticsSetting().getSensorDataServerUrl();
    }

    public String getSensorPopupServerUrl() {
        return getSensorAnalyticsSetting() == null ? "" : getSensorAnalyticsSetting().getPopupServiceUrl();
    }

    public String getSmedServiceHost() {
        Properties properties = getProperties(HARMONY_MOBILE);
        if (properties == null) {
            return null;
        }
        return properties.getSmedServiceHost();
    }

    public SoftUpgradeSetting getSoftUpgradeSettingForDcs() {
        return getProperties(DISNEY_CONCIERGE_SERVICE_SETTING).getSoftUpgradeSettingForDcs();
    }

    public List<SplashAnimation> getSplashAnimationList() {
        return getProperties(APP_LAUNCH_ANIMATION).getSplashAnimationList();
    }

    public Map<String, String> getStandByPassCopy() {
        return getProperties(STAND_BY_PASS_ID_MAPPING_MAP).getStandByPassCopy();
    }

    public HashMap getStandByPassIdMap() {
        return getProperties(STAND_BY_PASS_ID_MAPPING_MAP).getStandByPassIdMap();
    }

    public List<HttpStatusCodeMessageEntity> getStatusCodeMessage() {
        return getProperties(MOBILE_SETTING).getStatusCodeMessage();
    }

    public String getSurveyUrl() {
        return getProperties(MOBILE_SETTING).getSurveyUrl();
    }

    public List<String> getUrlWhitelist() {
        return getProperties(MOBILE_REVAMP_SETTING).getUrlWhitelist();
    }

    public VDMMigratedConfig getVDMMigratedConfig() {
        return getProperties(VDM_MIGRATED).getVDMMigratedConfig();
    }

    public int getWaitTimesSyncIntervalInMinutes() {
        return getProperties(MOBILE_SETTING).getWaitTimesSyncIntervalInMinutes();
    }

    public WhitelistSetting getWhitelistSetting() {
        return getProperties(MOBILE_SETTING).getWhitelistSetting();
    }

    public ZootopiaTicketListBinding getZootopiaBindingSetting() {
        return getZootopiaNativeContentProperties().getZootopiaBindingSetting();
    }

    public ZootopiaLandEntryExitEntity getZootopiaLandEntryExit() {
        return getProperties(MOBILE_SETTING).getZootopiaLandEntryExit();
    }

    public Properties getZootopiaNativeContentProperties() {
        return getProperties(ZOOTOPIA_NATIVE_CONTENT_AND_CONFIGURE) == null ? new Properties() : getProperties(ZOOTOPIA_NATIVE_CONTENT_AND_CONFIGURE);
    }

    public ZootopiaProfileWelcomePage getZootopiaProfileWelcomePage() {
        return getZootopiaNativeContentProperties().getZootopiaProfile();
    }

    public ZootopiaShareSetting getZootopiaShareSetting() {
        return getZootopiaNativeContentProperties().getZootopiaShareSetting();
    }

    public Map<String, String> getZootopiaTicketList() {
        return getZootopiaNativeContentProperties().getZootopiaTicketList() == null ? new HashMap() : getZootopiaNativeContentProperties().getZootopiaTicketList();
    }

    public String getZootopiaTicketListBackgroundUrl() {
        return getZootopiaNativeContentProperties().getZootopiaTicketListBackground();
    }

    public boolean isAdobeToggleOff() {
        return getProperties(MOBILE_SETTING).isAdobeToggleOff();
    }

    public boolean isDailyParkReminderToggleOff() {
        return getProperties(MOBILE_SETTING).isDailyParkReminderToggleOff();
    }

    public boolean isForceUpgradeByWebsite() {
        return getProperties(MOBILE_SETTING).isForceUpgradeByWebsite();
    }

    public boolean isHarmonyVisible() {
        Properties properties = getProperties(HARMONY_MOBILE);
        return properties != null && properties.isHarmonyVisible();
    }

    public boolean isNavigationToggleOff() {
        return getNavigationProperties().isNavigationToggleOff();
    }

    public boolean isNewRelicToggleOff() {
        return getProperties(MOBILE_SETTING).isNewRelicToggleOff();
    }

    public boolean isPhotoAlbumAllowed() {
        return getProperties(UNIFIED_BARCODE_SCANNER_SETTING).isPhotoAlbumAllowed();
    }

    public boolean isPopupToggleOff() {
        return getSensorAnalyticsSetting() != null && getSensorAnalyticsSetting().getPopupToggleOff();
    }

    public boolean isSHDRGlimmerAppToggle() {
        return getProperties(GLIMMER_CONTENT_CONFIGURATION).isSHDRGlimmerAppToggle();
    }

    public boolean isSensorAutoTrackToggleOff() {
        return getSensorAnalyticsSetting() != null && getSensorAnalyticsSetting().getSensorAutoTrackToggleOff();
    }

    public boolean isSensorLoginToggleOff() {
        return getSensorAnalyticsSetting() != null && getSensorAnalyticsSetting().getSensorLoginToggleOff();
    }

    public boolean isSensorToggleOff() {
        if (getSensorAnalyticsSetting() == null) {
            return false;
        }
        return getSensorAnalyticsSetting().getSensorToggleOff();
    }

    public boolean isShowHarmony() {
        return isHarmonyVisible() && getHarmonyDashBoardEntry() != null && getHarmonyDashBoardEntry().isVisible();
    }

    public boolean isShowInAppMessage(boolean z) {
        return getProperties(getPropertiesTitle(z)).isShowInAppMessage();
    }

    public boolean isShowInclementWeatherRefund(int i, boolean z, boolean z2, boolean z3) {
        List<DashboardNotice> validData = getValidData(i, z, z2, z3);
        return (validData == null || validData.isEmpty()) ? false : true;
    }

    public boolean isShowPopularExperiences() {
        Properties properties = getProperties(DASHBOARD_POPULAR_EXPERIENCE_LIST);
        return (properties == null || properties.getExperienceContents() == null || properties.getExperienceContents() == null || properties.getExperienceContents().size() <= 0 || FluentIterable.from(properties.getExperienceContents()).filter(new Predicate<DashboardPopularExperiences>() { // from class: com.disney.wdpro.support.acp.ACPUtils.1
            @Override // com.google.common.base.Predicate
            public boolean apply(DashboardPopularExperiences dashboardPopularExperiences) {
                return dashboardPopularExperiences.getVisible() && dashboardPopularExperiences.getFacilityId() != null;
            }
        }).toList().size() <= 0) ? false : true;
    }

    public boolean isShowSpotlights() {
        Properties properties = getProperties(DASHBOARD_PROMOTION_LIST);
        return (properties == null || properties.getPromotionContents() == null || properties.getPromotionContents() == null || properties.getPromotionContents().size() <= 0 || FluentIterable.from(properties.getPromotionContents()).filter(new Predicate<DashboardSpotlights>() { // from class: com.disney.wdpro.support.acp.ACPUtils.2
            @Override // com.google.common.base.Predicate
            public boolean apply(DashboardSpotlights dashboardSpotlights) {
                return dashboardSpotlights.isVisible();
            }
        }).toList().size() <= 0) ? false : true;
    }

    public boolean isUsingDrawerForH5() {
        return getProperties(MOBILE_REVAMP_SETTING).isUsingDrawerForH5();
    }
}
