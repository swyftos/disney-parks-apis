package com.disney.wdpro.park.settings;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodEnvironment;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.commons.environment.BaseEnvironment;
import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.glimmer.service.GlimmerEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiPathConstant;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Environment extends BaseEnvironment implements ProfileEnvironment, AuthEnvironment, FacilityEnvironment, RemoteConfigEnvironment, CommonsEnvironment, PushEnvironment, PaymentMethodEnvironment, ACPEnvironment, GlimmerEnvironment, VideoTemplateEnvironment {
    private static final String COUNTRY_CN = "CN";
    private static final String LANGUAGE_ZH = "zh";
    private String ACPBaseUrl;
    private String androidDownloadLandingPageUrl;
    private String apimExpandServiceUrl;
    private String appApiGwUrl;
    private String arServiceBaseUrl;
    private String assemblyServiceUrl;
    private String authzClientid;
    private String authzServiceUrl;
    private String buyPassesHybridEntryUrl;
    private String dspLinkAnnualCardOrTicketsUrl;
    private String earlyEntryOrderLinkingPurchaseHybridEntryUrl;
    private String earlyEntryPurchaseHybridEntryUrl;
    private String editUserHybridUrl;
    private String fastPassBaseUrl;
    private String grxUrl;
    private String inAppMsgDailyParkReminderUrl;
    private String inAppMsgMakePlanLearnMoreNoticeUrl;
    private String inAppMsgSbpNoticeUrl;
    private String inAppMsgSmsNoticeUrl;
    private String languageCode;
    private String liveVideoHybridEntryUrl;
    private DisneyLocale locale;
    private String loginHybridUrl;
    private String notificationServiceBaseUrl;
    private String oneViewEnv;
    private String orderHistoryCheckoutUrl;
    private String orderHistoryOderDetailUrl;
    private String passRenewHybridEntryUrl;
    private String passUpgradeHybridEntryUrl;
    private String paymentMiddlewareUrl;
    private String profileServiceBaseUrl;
    private String remoteConfigurationUrl;
    private String sensorDataServerUrl;
    private String sensorPopupServerUrl;
    private String shoppingCartBaseUrl;
    private String themeParkContentUrl;
    private String ticketHybridEntryUrl;
    private String zBaseV1Service;
    private String zootopiaHomeUrl;

    public Environment() {
    }

    public Environment(Environment environment, DisneyLocale disneyLocale) {
        super(environment);
        this.languageCode = environment.getLanguageCode();
        this.authzClientid = environment.getAuthzClientId();
        this.profileServiceBaseUrl = getUrlByFormat(environment.getProfileServiceBaseUrl());
        this.apimExpandServiceUrl = environment.getApimExpandServiceUrl();
        this.assemblyServiceUrl = environment.getAssemblyServiceUrl();
        this.grxUrl = environment.getGrxUrl();
        this.authzServiceUrl = getUrlByFormat(environment.getAuthzServiceUrl());
        this.remoteConfigurationUrl = environment.getRemoteConfigurationUrl();
        this.notificationServiceBaseUrl = getUrlByFormat(environment.getNotificationServiceBaseUrl());
        this.locale = disneyLocale;
        this.oneViewEnv = environment.getOneViewEnv();
        this.ticketHybridEntryUrl = getUrlByRegExpression(environment.getTicketHybridEntryUrl(), getDomain());
        this.buyPassesHybridEntryUrl = getUrlByRegExpression(environment.getBuyPassesHybridEntryUrl(), getDomain());
        this.paymentMiddlewareUrl = getUrlByRegExpression(environment.getPaymentMiddlewareUrl(), getServiceBaseUrl());
        this.passUpgradeHybridEntryUrl = getUrlByRegExpression(environment.getPassUpgradeHybridEntryUrl(), getDomain());
        this.earlyEntryPurchaseHybridEntryUrl = getUrlByRegExpression(environment.getEarlyEntryPurchaseHybridEntryUrl(), getDomain());
        this.passRenewHybridEntryUrl = getUrlByRegExpression(environment.getPassRenewHybridEntryUrl(), getDomain());
        this.themeParkContentUrl = environment.getThemeParkContentUrl();
        this.dspLinkAnnualCardOrTicketsUrl = environment.getDspLinkAnnualCardOrTicketsUrl();
        this.earlyEntryOrderLinkingPurchaseHybridEntryUrl = getUrlByRegExpression(environment.getEarlyEntryOrderLinkingPurchaseHybridEntryUrl(), getDomain());
        this.liveVideoHybridEntryUrl = getUrlByRegExpression(environment.getLiveVideoHybridEntryUrl(), getDomain());
        this.ACPBaseUrl = getUrlByFormat(environment.getACPBaseUrl());
        this.androidDownloadLandingPageUrl = environment.getAndroidDownloadLandingPageUrl();
        this.orderHistoryCheckoutUrl = getUrlByRegExpression(environment.getOrderHistoryCheckoutUrl(), getDomain());
        this.orderHistoryOderDetailUrl = getUrlByRegExpression(environment.getOrderHistoryOderDetailUrl(), getDomain());
        this.shoppingCartBaseUrl = getUrlByFormat(environment.getShoppingCartBaseUrl());
        this.inAppMsgDailyParkReminderUrl = getUrlByFormat(environment.getInAppMsgDailyParkReminderUrl());
        this.inAppMsgSmsNoticeUrl = getUrlByFormat(environment.getInAppMsgSmsNoticeUrl());
        this.inAppMsgMakePlanLearnMoreNoticeUrl = getUrlByFormat(environment.getInAppMsgMakePlanLearnMoreNoticeUrl());
        this.inAppMsgSbpNoticeUrl = getUrlByFormat(environment.getInAppMsgSbpNoticeUrl());
        this.loginHybridUrl = getUrlByRegExpression(environment.getLoginHybridUrl(), getDomain());
        this.editUserHybridUrl = getUrlByRegExpression(environment.getEditUserHybridUrl(), getDomain());
        this.fastPassBaseUrl = getUrlByFormat(environment.getFastPassServiceUrl());
        this.sensorDataServerUrl = environment.getSensorDataServerUrl();
        this.zootopiaHomeUrl = getUrlByRegExpression(environment.getZootopiaHomeUrl(), getCentralDomain());
        this.appApiGwUrl = environment.getAppApiGwUrl();
        this.arServiceBaseUrl = environment.getArServiceBaseUrl();
        this.sensorPopupServerUrl = environment.getSensorPopupServerUrl();
        this.zBaseV1Service = getUrlByFormat(environment.getZBaseV1Service());
    }

    public static Settings createSettings(Context context, final DisneyLocale disneyLocale) {
        return new Settings<Environment>(context, disneyLocale) { // from class: com.disney.wdpro.park.settings.Environment.1
            @Override // com.disney.wdpro.park.settings.Settings
            protected Environment createNewEnvironment(Environment environment) {
                return new Environment(environment, disneyLocale);
            }

            @Override // com.disney.wdpro.park.settings.Settings
            protected Type getMapType() {
                return new TypeToken<HashMap<String, Environment>>() { // from class: com.disney.wdpro.park.settings.Environment.1.1
                }.getType();
            }
        };
    }

    @Override // com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getACPBaseUrl() {
        return this.ACPBaseUrl;
    }

    @Override // com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getACPUrl() {
        return this.ACPBaseUrl;
    }

    @Override // com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getAndroidDownloadLandingPageUrl() {
        return this.androidDownloadLandingPageUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getApimExpandServiceUrl() {
        return this.apimExpandServiceUrl;
    }

    @Override // com.disney.wdpro.facility.model.FacilityEnvironment
    public String getAppApiGwUrl() {
        return this.appApiGwUrl;
    }

    public String getArServiceBaseUrl() {
        return TextUtils.isEmpty(this.arServiceBaseUrl) ? "" : this.arServiceBaseUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getAssemblyServiceUrl() {
        return this.assemblyServiceUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment, com.disney.wdpro.httpclient.authentication.AuthEnvironment
    public String getAuthzClientId() {
        return this.authzClientid;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthEnvironment
    public String getAuthzServiceUrl() {
        return this.authzServiceUrl;
    }

    public String getBuyPassesHybridEntryUrl() {
        return this.buyPassesHybridEntryUrl;
    }

    @Override // com.disney.wdpro.commons.environment.BaseEnvironment, com.disney.wdpro.facility.model.FacilityEnvironment
    public String getCentralDomain() {
        return super.getCentralDomain();
    }

    @Override // com.disney.wdpro.commons.environment.BaseEnvironment, com.disney.wdpro.service.model.ProfileEnvironment, com.disney.wdpro.facility.model.FacilityEnvironment, com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getDomain() {
        return super.getDomain();
    }

    public String getDspLinkAnnualCardOrTicketsUrl() {
        return this.dspLinkAnnualCardOrTicketsUrl;
    }

    public String getEarlyEntryOrderLinkingPurchaseHybridEntryUrl() {
        return this.earlyEntryOrderLinkingPurchaseHybridEntryUrl;
    }

    public String getEarlyEntryPurchaseHybridEntryUrl() {
        return this.earlyEntryPurchaseHybridEntryUrl;
    }

    public String getEditUserHybridUrl() {
        return this.editUserHybridUrl;
    }

    @Override // com.disney.wdpro.facility.model.FacilityEnvironment
    public String getFastPassServiceUrl() {
        return this.fastPassBaseUrl;
    }

    @Override // com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getGlimmerAcpUrl() {
        return getServiceBaseUrl() + ZootopiaApiPathConstant.ASSEMBLER_SERVICE_PATH_PREFIX + "v1/glimmer/data/acp";
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getGrxUrl() {
        return this.grxUrl;
    }

    public String getInAppMsgDailyParkReminderUrl() {
        return this.inAppMsgDailyParkReminderUrl;
    }

    public String getInAppMsgMakePlanLearnMoreNoticeUrl() {
        return this.inAppMsgMakePlanLearnMoreNoticeUrl;
    }

    public String getInAppMsgSbpNoticeUrl() {
        return this.inAppMsgSbpNoticeUrl;
    }

    public String getInAppMsgSmsNoticeUrl() {
        return this.inAppMsgSmsNoticeUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getLanguageCode() {
        return this.languageCode;
    }

    public String getLiveVideoHybridEntryUrl() {
        return this.liveVideoHybridEntryUrl;
    }

    public String getLoginHybridUrl() {
        return this.loginHybridUrl;
    }

    @Override // com.disney.wdpro.commons.push.model.PushEnvironment
    public String getNotificationServiceBaseUrl() {
        return this.notificationServiceBaseUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getOneViewEnv() {
        return this.oneViewEnv;
    }

    public String getOrderHistoryCheckoutUrl() {
        return this.orderHistoryCheckoutUrl;
    }

    public String getOrderHistoryOderDetailUrl() {
        return this.orderHistoryOderDetailUrl;
    }

    public String getPassRenewHybridEntryUrl() {
        return this.passRenewHybridEntryUrl;
    }

    public String getPassUpgradeHybridEntryUrl() {
        return this.passUpgradeHybridEntryUrl;
    }

    @Override // com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodEnvironment
    public String getPaymentMiddlewareUrl() {
        return this.paymentMiddlewareUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment, com.disney.wdpro.httpclient.authentication.AuthEnvironment
    public String getProfileServiceBaseUrl() {
        return this.profileServiceBaseUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getRegion() {
        return this.locale.getRegion();
    }

    @Override // com.disney.wdpro.commons.config.model.RemoteConfigEnvironment
    public String getRemoteConfigurationUrl() {
        return this.remoteConfigurationUrl;
    }

    public String getSensorDataServerUrl() {
        return this.sensorDataServerUrl;
    }

    public String getSensorPopupServerUrl() {
        return this.sensorPopupServerUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment
    public String getShoppingCartBaseUrl() {
        return this.shoppingCartBaseUrl;
    }

    @Override // com.disney.wdpro.service.model.ProfileEnvironment, com.disney.wdpro.facility.model.FacilityEnvironment
    public String getSite() {
        return "dlr";
    }

    @Override // com.disney.wdpro.facility.model.FacilityEnvironment
    public String getThemeParkContentUrl() {
        return this.themeParkContentUrl;
    }

    public String getTicketHybridEntryUrl() {
        return this.ticketHybridEntryUrl;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerEnvironment, com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment
    public String getZBaseV1Service() {
        return getServiceBaseUrl() + ZootopiaApiPathConstant.ASSEMBLER_SERVICE_PATH_PREFIX + "v1";
    }

    @Override // com.disney.wdpro.support.dataservice.ACPEnvironment
    public String getZootopiaACPUrl() {
        return getServiceBaseUrl() + ZootopiaApiPathConstant.PATH_ACP_INFO;
    }

    public String getZootopiaHomeUrl() {
        return this.zootopiaHomeUrl;
    }

    public boolean isSimplifiedChinese() {
        return Locale.getDefault().getLanguage().equals("zh");
    }

    public void setAppApiGwUrl(String str) {
        this.appApiGwUrl = str;
    }

    public void setArServiceBaseUrl(String str) {
        this.arServiceBaseUrl = str;
    }

    public void setDspLinkAnnualCardOrTicketsUrl(String str) {
        this.dspLinkAnnualCardOrTicketsUrl = str;
    }

    public void setInAppMsgDailyParkReminderUrl(String str) {
        this.inAppMsgDailyParkReminderUrl = str;
    }

    public void setInAppMsgMakePlanLearnMoreNoticeUrl(String str) {
        this.inAppMsgMakePlanLearnMoreNoticeUrl = str;
    }

    public void setInAppMsgSbpNoticeUrl(String str) {
        this.inAppMsgSbpNoticeUrl = str;
    }

    public void setInAppMsgSmsNoticeUrl(String str) {
        this.inAppMsgSmsNoticeUrl = str;
    }

    public void setPassRenewHybridEntryUrl(String str) {
        this.passRenewHybridEntryUrl = str;
    }

    public void setPassUpgradeHybridEntryUrl(String str) {
        this.passUpgradeHybridEntryUrl = str;
    }

    public void setThemeParkContentUrl(String str) {
        this.themeParkContentUrl = str;
    }

    public void setZootopiaHomeUrl(String str) {
        this.zootopiaHomeUrl = str;
    }
}
