package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.acp.model.easyLogin.CTADialogInfo;
import com.disney.wdpro.support.acp.model.easyLogin.EasyLoginPageConfig;
import com.disney.wdpro.support.acp.model.easyLogin.Errors;
import com.disney.wdpro.support.acp.model.easyLogin.Reminder;
import com.disney.wdpro.support.acp.model.easyLogin.Terms;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import com.disney.wdpro.support.acp.model.vdm.VDMMigratedConfig;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class Properties implements Serializable {
    private boolean SHDRGlimmerAppToggle;
    private String SHDRGlimmerAppToggleOffUrl;
    private AddListPageConfig addListPage;

    @SerializedName("AdobeToggleOff")
    private boolean adobeToggleOff;
    private AllPlanPage allPlanPage;

    @SerializedName("ticketing")
    private AnnualPassProductType annualPassProductType;

    @SerializedName("arGameSetting")
    private ZootopiaARGameSetting arGameSetting;
    private List<ZootopiaARGuidePicture> arGuidePicture;
    private Integer attractionInventoryBuff;
    private BestSellerConfig bestSellerConfig;
    private int calendarDisplayDays;
    private CalendarPage calendarPage;
    private ClientIdConfig clientIds;

    @SerializedName("CTA")
    private CTADialogInfo ctaDialogInfo;

    @SerializedName(FacilityTypeSelectorFragment.ITEMS_ARGS)
    private List<DashboardNotice> dashboardNoticeContents;
    private String dcsBundlePackageProductTypeId;
    private String dcsFromPFCName;
    private String dcsFromTicketName;
    private List<DCSPackageProductTypeId> dcsPackageGroupIds;
    private List<DCSPackageProductTypeId> dcsPackageProductTypeIds;
    private String dcsStandaloneProductTypeId;
    private List<DCSPackageProductTypeId> dcsStandardProductTypeIds;
    private EasyLoginPageConfig easyLoginPage;
    private EditPage editPage;
    private EmptyPage emptyPage;
    private Integer entertainmentInventoryBuff;
    private EntryPassPage entryPassPage;
    private Errors errors;

    @SerializedName("experienceList")
    private List<DashboardPopularExperiences> experienceContents;
    private FacialPassSetting facialPass;
    private FacilityCloseNotice facilityCloseNotice;

    @SerializedName("MyFavourite")
    private MyFavourite favourite;
    private List<ScanFeatureData> features;

    @SerializedName("dummyTypeConfig")
    private List<FinderCategoryConfig> finderCategoryConfig;
    private FinderConfiguration finderConfiguration;
    private FinderReminder finderReminder;

    @SerializedName("finderReminderCopy")
    private FinderReminderNotification finderReminderNotification;
    private String flashLightOffButtonIcon;
    private String flashLightOnButtonIcon;
    private boolean forceUpgradeByWebsite;
    private String forceUpgradeLoadingDialogMessage;
    private String forceUpgradeNotificationMessage;
    private String forceUpgradeNotificationTitle;
    private String forceUpgradeUrl;
    private FormattingPattern formattingPattern;
    private GeneralSetting generalSetting;
    private GlimmerBasic glimmerBasic;
    private GlimmerBinding glimmerBinding;
    private GlimmerH5Links glimmerH5Links;
    private GlimmerIntroVideo glimmerIntroVideo;
    private GlimmerShare glimmerShare;
    private GlimmerTrafficControl glimmerTrafficControl;
    private GlimmerVideoTemplate glimmerVideoTemplate;

    @SerializedName("GovBusinessCheckLink")
    private String govBusinessCheckLink;
    private GreyscaleModeSetting greyscaleModeSetting;

    @SerializedName("createParty")
    private HarmonyCreateParty harmonyCreateParty;

    @SerializedName("dashboardEntry")
    private HarmonyDashBoardEntry harmonyDashBoardEntry;

    @SerializedName("dpaEntry")
    private HarmonyEntry harmonyDpaEntry;

    @SerializedName("resultPage")
    private HarmonyResultPage harmonyHarmonyResultPage;

    @SerializedName("landingPage")
    private HarmonyLandingPageHost harmonyLandingPageHostContents;

    @SerializedName("luckyDraw")
    private HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation;

    @SerializedName("share")
    private HarmonyShare harmonyShare;

    @SerializedName("spEntry")
    private HarmonyEntry harmonySpEntry;

    @SerializedName("termAndCondition")
    private HarmonyTermAndCondition harmonyTermAndCondition;
    private boolean harmonyVisible;

    @SerializedName("voucher")
    private HarmonyVoucherSetting harmonyVoucher;

    @SerializedName(HarmonyConstantsKt.WALLPAPER)
    private HarmonyWallpaper harmonyWallpaper;
    private List<String> hiddenInFinderFacilities;
    private ScanHintVideo hintAnimateVideo;

    @SerializedName("ICPCheckLink")
    private String icpCheckLink;

    @SerializedName("importantInfo")
    private List<ImportantInfo> importantInfoList;
    private String invalidQRCodeMessage;
    private boolean isUsingDrawerForH5;
    private LinkTicket linkTicket;
    private boolean mallPreloadToggle;
    private String manualInputButtonIcon;
    private String manualInputButtonTitle;
    private MapSettingEntity mapSetting;
    private String messageCTA;
    private String messageContent;
    private String messageTitle;

    @SerializedName("miniProgramItems")
    private List<MiniProgramLinkItem> miniProgramLinkItem;

    @SerializedName("myAccount")
    private MyAccountSetting myAccount;
    private MyCenterSetting myCenterSetting;

    @SerializedName("myPlan")
    private MyPlanSetting myPlan;
    private MyPlanEmptySetting myPlanEmpty;
    private MyPlanGengeralConfiguration myPlanGengeralConfiguration;
    private MyPlanListPage myPlanListPage;
    private MyPlanTemplateConfiguration myPlanTemplateConfiguration;

    @SerializedName("facilityBlockRoutes")
    private List<NavigationRouteItem> navigationBlockRouteList;

    @SerializedName("locations")
    private List<NavigationLocationItem> navigationLocationList;

    @SerializedName("routs")
    private List<NavigationRouteItem> navigationRouteList;

    @SerializedName("NewRelicToggleOff")
    private boolean newRelicToggleOff;
    private NoPlanPageConfig noPlanPage;

    @SerializedName("oneSourceIDs")
    private List<ConfigurableId> oneSourceIds;

    @SerializedName("payment")
    private PaymentMsg paymentMsg;
    private String photoAlbumButtonIcon;
    private String photoAlbumButtonTitle;
    private String photoPassURL;

    @SerializedName("POICloseStatusIcon")
    private POICloseStatusIcon poiCloseStatusIcon;
    private List<PremierAccessEntry> premierAccessEntryPointToggles;
    private String privacyAlbumAlertMessage;
    private String privacyAlbumAlertText;
    private String privacyCameraAlertMessage;
    private String privacyCameraAlertTitle;
    private PrivacyPolicySetting privacyPolicySetting;
    private List<ConfigurableId> products;

    @SerializedName("promotionList")
    private List<DashboardSpotlights> promotionContents;
    private RedemptionImageURL redemptionImageURL;
    private Reminder reminder;

    @SerializedName("sbpCopy")
    private Map<String, String> sbpCopy;

    @SerializedName("SensorAnalyticsSetting")
    private SensorAnalyticsSetting sensorAnalyticsSetting;
    private MyPlanShareConfig shareConfiguration;
    private boolean showInAppMessage;
    private ReminderSettingConfig showTimeReminderSettingPage;
    private String smedServiceHost;

    @SerializedName("SoftUpgradeSetting")
    private SoftUpgradeSetting softUpgradeSettingForDcs;

    @SerializedName(DbParams.TABLE_EVENTS)
    private List<SplashAnimation> splashAnimationList;

    @SerializedName("SBPMappingToDPA")
    private HashMap<String, String> standByPassIdMap;
    private List<HttpStatusCodeMessageEntity> statusCodeMessage;
    private List<EPEPStyle> style;

    @SerializedName("surveyUrl")
    private String surveyUrl;
    private Terms terms;
    private String title;
    private List<String> urlWhitelist;

    @SerializedName("values")
    private VDMMigratedConfig vDMMigratedConfig;
    private int waitTimesSyncIntervalInMinutes;
    private WhitelistSetting whitelistSetting;

    @SerializedName("zootopiaTicketListBinding")
    private ZootopiaTicketListBinding zootopiaBindingSetting;
    private ZootopiaLandEntryExitEntity zootopiaLandEntryExit;
    private ZootopiaMailBoxSetting zootopiaMailBoxSetting;

    @SerializedName("zootopiaProfileWelcomePage")
    private ZootopiaProfileWelcomePage zootopiaProfile;
    private ZootopiaShareSetting zootopiaShareSetting;

    @SerializedName("zootopiaTicketList")
    private Map<String, String> zootopiaTicketList;

    @SerializedName("zootopiaTicketListBackground")
    private String zootopiaTicketListBackground;
    private boolean isPhotoAlbumAllowed = true;
    private boolean navigationToggleOff = true;

    @SerializedName("DailyParkReminderToggleOff")
    private boolean dailyParkReminderToggleOff = true;

    public AddListPageConfig getAddListPage() {
        return this.addListPage;
    }

    public AllPlanPage getAllPlanPage() {
        return this.allPlanPage;
    }

    public AnnualPassProductType getAnnualPassProductType() {
        return this.annualPassProductType;
    }

    public ZootopiaARGameSetting getArGameSetting() {
        return this.arGameSetting;
    }

    public List<ZootopiaARGuidePicture> getArGuidePicture() {
        return this.arGuidePicture;
    }

    public BestSellerConfig getBestSellerConfig() {
        return this.bestSellerConfig;
    }

    public int getCalendarDisplayDays() {
        return this.calendarDisplayDays;
    }

    public CalendarPage getCalendarPage() {
        return this.calendarPage;
    }

    public ClientIdConfig getClientIdConfig() {
        return this.clientIds;
    }

    public String getDCSBundlePackageProductTypeId() {
        return this.dcsBundlePackageProductTypeId;
    }

    public String getDCSFromPFCName() {
        String str = this.dcsFromPFCName;
        return str == null ? "" : str;
    }

    public String getDCSFromTicketName() {
        String str = this.dcsFromTicketName;
        return str == null ? "" : str;
    }

    public List<DCSPackageProductTypeId> getDCSPackageGroupIds() {
        return this.dcsPackageGroupIds;
    }

    public List<DCSPackageProductTypeId> getDCSPackageProductTypeIds() {
        return this.dcsPackageProductTypeIds;
    }

    public String getDCSStandaloneProductTypeId() {
        return this.dcsStandaloneProductTypeId;
    }

    public List<DCSPackageProductTypeId> getDCSStandardProductTypeIds() {
        return this.dcsStandardProductTypeIds;
    }

    public List<DashboardNotice> getDashboardNoticeContents() {
        return this.dashboardNoticeContents;
    }

    public List<EPEPStyle> getEPEPStyle() {
        return this.style;
    }

    public CTADialogInfo getEasyLoginCTADialogInfoConfig() {
        return this.ctaDialogInfo;
    }

    public Errors getEasyLoginErrorsConfig() {
        return this.errors;
    }

    public EasyLoginPageConfig getEasyLoginPageConfig() {
        return this.easyLoginPage;
    }

    public Reminder getEasyLoginReminderConfig() {
        return this.reminder;
    }

    public Terms getEasyLoginTermsConfig() {
        return this.terms;
    }

    public EditPage getEditPage() {
        return this.editPage;
    }

    public EmptyPage getEmptyPage() {
        return this.emptyPage;
    }

    public EntryPassPage getEntryPassPage() {
        return this.entryPassPage;
    }

    public List<DashboardPopularExperiences> getExperienceContents() {
        return this.experienceContents;
    }

    public FacialPassSetting getFacialPassSetting() {
        return this.facialPass;
    }

    public FacilityCloseNotice getFacilityCloseNotice() {
        return this.facilityCloseNotice;
    }

    public MyFavourite getFavourite() {
        return this.favourite;
    }

    public List<FinderCategoryConfig> getFinderCategoryConfig() {
        return this.finderCategoryConfig;
    }

    public FinderConfiguration getFinderConfiguration() {
        return this.finderConfiguration;
    }

    public FinderReminder getFinderReminder() {
        return this.finderReminder;
    }

    public FinderReminderNotification getFinderReminderNotification() {
        return this.finderReminderNotification;
    }

    public String getFlashLightOffButtonIcon() {
        return this.flashLightOffButtonIcon;
    }

    public String getFlashLightOnButtonIcon() {
        return this.flashLightOnButtonIcon;
    }

    public String getForceUpgradeLoadingDialogMessage() {
        return this.forceUpgradeLoadingDialogMessage;
    }

    public String getForceUpgradeNotificationMessage() {
        return this.forceUpgradeNotificationMessage;
    }

    public String getForceUpgradeNotificationTitle() {
        return this.forceUpgradeNotificationTitle;
    }

    public String getForceUpgradeUrl() {
        return this.forceUpgradeUrl;
    }

    public FormattingPattern getFormattingPattern() {
        return this.formattingPattern;
    }

    public GeneralSetting getGeneralSetting() {
        return this.generalSetting;
    }

    public String getGlimmerAppToggleOffUrl() {
        return this.SHDRGlimmerAppToggleOffUrl;
    }

    public GlimmerBasic getGlimmerBasic() {
        return this.glimmerBasic;
    }

    public GlimmerBinding getGlimmerBinding() {
        return this.glimmerBinding;
    }

    public GlimmerH5Links getGlimmerH5Links() {
        return this.glimmerH5Links;
    }

    public GlimmerIntroVideo getGlimmerIntroVideo() {
        return this.glimmerIntroVideo;
    }

    public GlimmerShare getGlimmerShare() {
        return this.glimmerShare;
    }

    public GlimmerTrafficControl getGlimmerTrafficControl() {
        return this.glimmerTrafficControl;
    }

    public GlimmerVideoTemplate getGlimmerVideoTemplates() {
        return this.glimmerVideoTemplate;
    }

    public String getGovBusinessCheckLink() {
        return this.govBusinessCheckLink;
    }

    public GreyscaleModeSetting getGreyscaleModeSetting() {
        return this.greyscaleModeSetting;
    }

    public HarmonyCreateParty getHarmonyCreateParty() {
        return this.harmonyCreateParty;
    }

    public HarmonyDashBoardEntry getHarmonyDashBoardEntry() {
        return this.harmonyDashBoardEntry;
    }

    public HarmonyEntry getHarmonyDpaEntry() {
        return this.harmonyDpaEntry;
    }

    public HarmonyResultPage getHarmonyHarmonyResultPage() {
        return this.harmonyHarmonyResultPage;
    }

    public HarmonyLandingPageHost getHarmonyLandingPageHostContents() {
        return this.harmonyLandingPageHostContents;
    }

    public HarmonyLuckyDrawAnimation getHarmonyLuckyDrawAnimation() {
        return this.harmonyLuckyDrawAnimation;
    }

    public HarmonyShare getHarmonyShare() {
        return this.harmonyShare;
    }

    public HarmonyEntry getHarmonySpEntry() {
        return this.harmonySpEntry;
    }

    public HarmonyTermAndCondition getHarmonyTermAndCondition() {
        return this.harmonyTermAndCondition;
    }

    public HarmonyVoucherSetting getHarmonyVoucherSetting() {
        return this.harmonyVoucher;
    }

    public HarmonyWallpaper getHarmonyWallPaper() {
        return this.harmonyWallpaper;
    }

    public List<String> getHiddenInFinderFacilities() {
        return this.hiddenInFinderFacilities;
    }

    public ScanHintVideo getHintAnimateVideo() {
        return this.hintAnimateVideo;
    }

    public String getIcpCheckLink() {
        return this.icpCheckLink;
    }

    public List<ImportantInfo> getImportantInfo() {
        return this.importantInfoList;
    }

    public String getInvalidQRCodeMessage() {
        return this.invalidQRCodeMessage;
    }

    public LinkTicket getLinkTicket() {
        return this.linkTicket;
    }

    public boolean getMallPreloadToggle() {
        return this.mallPreloadToggle;
    }

    public String getManualInputButtonIcon() {
        return this.manualInputButtonIcon;
    }

    public String getManualInputButtonTitle() {
        return this.manualInputButtonTitle;
    }

    public MapSettingEntity getMapSettingEntity() {
        return this.mapSetting;
    }

    public String getMessageCTA() {
        return this.messageCTA;
    }

    public String getMessageContent() {
        return this.messageContent;
    }

    public String getMessageTitle() {
        return this.messageTitle;
    }

    public List<MiniProgramLinkItem> getMiniProgramLinkItem() {
        return this.miniProgramLinkItem;
    }

    public MyAccountSetting getMyAccountSetting() {
        return this.myAccount;
    }

    public MyCenterSetting getMyCenterSetting() {
        return this.myCenterSetting;
    }

    public MyPlanEmptySetting getMyPlanEmpty() {
        return this.myPlanEmpty;
    }

    public MyPlanGengeralConfiguration getMyPlanGengeralConfiguration() {
        return this.myPlanGengeralConfiguration;
    }

    public MyPlanListPage getMyPlanListPage() {
        return this.myPlanListPage;
    }

    public MyPlanSetting getMyPlanSetting() {
        return this.myPlan;
    }

    public MyPlanTemplateConfiguration getMyPlanTemplateConfiguration() {
        return this.myPlanTemplateConfiguration;
    }

    public List<NavigationRouteItem> getNavigationBlockRouteList() {
        return this.navigationBlockRouteList;
    }

    public List<NavigationLocationItem> getNavigationLocationList() {
        return this.navigationLocationList;
    }

    public List<NavigationRouteItem> getNavigationRouteList() {
        return this.navigationRouteList;
    }

    public NoPlanPageConfig getNoPlanPageConfig() {
        return this.noPlanPage;
    }

    public List<ConfigurableId> getOneSourceIds() {
        return this.oneSourceIds;
    }

    public PaymentMsg getPaymentMsg() {
        return this.paymentMsg;
    }

    public String getPhotoAlbumButtonIcon() {
        return this.photoAlbumButtonIcon;
    }

    public String getPhotoAlbumButtonTitle() {
        return this.photoAlbumButtonTitle;
    }

    public String getPhotoPassURL() {
        return this.photoPassURL;
    }

    public POICloseStatusIcon getPoiCloseStatusIcon() {
        return this.poiCloseStatusIcon;
    }

    public List<PremierAccessEntry> getPremierAccessEntryPointToggles() {
        return this.premierAccessEntryPointToggles;
    }

    public PremierAccessSetting getPremierAccessSetting() {
        Integer num = this.entertainmentInventoryBuff;
        int iIntValue = num == null ? 0 : num.intValue();
        Integer num2 = this.attractionInventoryBuff;
        return new PremierAccessSetting(iIntValue, num2 != null ? num2.intValue() : 0);
    }

    public String getPrivacyAlbumAlertMessage() {
        return this.privacyAlbumAlertMessage;
    }

    public String getPrivacyAlbumAlertText() {
        return this.privacyAlbumAlertText;
    }

    public String getPrivacyCameraAlertMessage() {
        return this.privacyCameraAlertMessage;
    }

    public String getPrivacyCameraAlertTitle() {
        return this.privacyCameraAlertTitle;
    }

    public PrivacyPolicySetting getPrivacyPolicySetting() {
        return this.privacyPolicySetting;
    }

    public List<ConfigurableId> getProducts() {
        return this.products;
    }

    public List<DashboardSpotlights> getPromotionContents() {
        return this.promotionContents;
    }

    public String getRedemptionImageURL() {
        RedemptionImageURL redemptionImageURL = this.redemptionImageURL;
        return redemptionImageURL == null ? "" : redemptionImageURL.getAndroidPlatform();
    }

    public List<ScanFeatureData> getScanFeatureData() {
        return this.features;
    }

    public SensorAnalyticsSetting getSensorAnalyticsSetting() {
        return this.sensorAnalyticsSetting;
    }

    public MyPlanShareConfig getShareConfiguration() {
        return this.shareConfiguration;
    }

    public ReminderSettingConfig getShowTimeReminderSettingPage() {
        return this.showTimeReminderSettingPage;
    }

    public String getSmedServiceHost() {
        return this.smedServiceHost;
    }

    public SoftUpgradeSetting getSoftUpgradeSettingForDcs() {
        return this.softUpgradeSettingForDcs;
    }

    public List<SplashAnimation> getSplashAnimationList() {
        return this.splashAnimationList;
    }

    public Map<String, String> getStandByPassCopy() {
        return this.sbpCopy;
    }

    public HashMap<String, String> getStandByPassIdMap() {
        return this.standByPassIdMap;
    }

    public List<HttpStatusCodeMessageEntity> getStatusCodeMessage() {
        return this.statusCodeMessage;
    }

    public String getSurveyUrl() {
        return this.surveyUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getUrlWhitelist() {
        return this.urlWhitelist;
    }

    public VDMMigratedConfig getVDMMigratedConfig() {
        return this.vDMMigratedConfig;
    }

    public int getWaitTimesSyncIntervalInMinutes() {
        return this.waitTimesSyncIntervalInMinutes;
    }

    public WhitelistSetting getWhitelistSetting() {
        return this.whitelistSetting;
    }

    public ZootopiaTicketListBinding getZootopiaBindingSetting() {
        return this.zootopiaBindingSetting;
    }

    public ZootopiaLandEntryExitEntity getZootopiaLandEntryExit() {
        return this.zootopiaLandEntryExit;
    }

    public ZootopiaMailBoxSetting getZootopiaMailBoxSetting() {
        return this.zootopiaMailBoxSetting;
    }

    public ZootopiaProfileWelcomePage getZootopiaProfile() {
        return this.zootopiaProfile;
    }

    public ZootopiaShareSetting getZootopiaShareSetting() {
        return this.zootopiaShareSetting;
    }

    public Map<String, String> getZootopiaTicketList() {
        return this.zootopiaTicketList;
    }

    public String getZootopiaTicketListBackground() {
        return this.zootopiaTicketListBackground;
    }

    public boolean isAdobeToggleOff() {
        return this.adobeToggleOff;
    }

    public boolean isDailyParkReminderToggleOff() {
        return this.dailyParkReminderToggleOff;
    }

    public boolean isForceUpgradeByWebsite() {
        return this.forceUpgradeByWebsite;
    }

    public boolean isHarmonyVisible() {
        return this.harmonyVisible;
    }

    public boolean isNavigationToggleOff() {
        return this.navigationToggleOff;
    }

    public boolean isNewRelicToggleOff() {
        return this.newRelicToggleOff;
    }

    public boolean isPhotoAlbumAllowed() {
        return this.isPhotoAlbumAllowed;
    }

    public boolean isSHDRGlimmerAppToggle() {
        return this.SHDRGlimmerAppToggle;
    }

    public boolean isShowInAppMessage() {
        return this.showInAppMessage;
    }

    public boolean isUsingDrawerForH5() {
        return this.isUsingDrawerForH5;
    }

    public void setFavourite(MyFavourite myFavourite) {
        this.favourite = myFavourite;
    }
}
