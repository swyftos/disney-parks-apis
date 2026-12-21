package com.adobe.marketing.mobile.campaignclassic.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RegistrationManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002J(\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0002J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#J*\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010)\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/RegistrationManager;", "", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "deviceInfoService", "Lcom/adobe/marketing/mobile/services/DeviceInforming;", "dataStore", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "networkService", "Lcom/adobe/marketing/mobile/services/Networking;", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/services/DeviceInforming;Lcom/adobe/marketing/mobile/services/NamedCollection;Lcom/adobe/marketing/mobile/services/Networking;)V", "buildHeaders", "", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "clearRegistrationData", "", "dispatchRegistrationStatus", "registrationStatus", "", "formatLocale", AnalyticsConstants.EventDataKeys.Lifecycle.LOCALE, "Ljava/util/Locale;", "getSha256Hash", "input", "hasRegistrationInfoChanged", "registrationInfoHash", "prepareRegistrationParams", "registrationToken", "integrationKey", "userKey", "additionalParameters", "registerDevice", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "sendRegistrationRequest", "requestUrl", "requestTimeout", "", "registrationHash", "updateDataStoreWithRegistrationInfo", "Companion", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RegistrationManager {
    private static final String SELF_TAG = "RegistrationManager";
    private final NamedCollection dataStore;
    private final DeviceInforming deviceInfoService;
    private final ExtensionApi extensionApi;
    private final Networking networkService;

    public RegistrationManager(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        DataStoring dataStoreService = ServiceProvider.getInstance().getDataStoreService();
        this.dataStore = dataStoreService != null ? dataStoreService.getNamedCollection("ADOBEMOBILE_CAMPAIGNCLASSIC") : null;
        this.networkService = ServiceProvider.getInstance().getNetworkService();
    }

    public RegistrationManager(ExtensionApi extensionApi, DeviceInforming deviceInforming, NamedCollection namedCollection, Networking networking) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.deviceInfoService = deviceInforming;
        this.dataStore = namedCollection;
        this.networkService = networking;
    }

    public final void registerDevice(Event event) {
        int i;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        String deviceToken = EventExtensionsKt.getDeviceToken(event);
        if (deviceToken == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Failed to process device registration request,device token is not available.", new Object[0]);
            dispatchRegistrationStatus(false);
            return;
        }
        CampaignClassicConfiguration campaignClassicConfiguration = new CampaignClassicConfiguration(event, this.extensionApi);
        if (campaignClassicConfiguration.getPrivacyStatus() != MobilePrivacyStatus.OPT_IN) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Failed to process device registration request,MobilePrivacyStatus is not optedIn.", new Object[0]);
            dispatchRegistrationStatus(false);
            return;
        }
        String marketingServer = campaignClassicConfiguration.getMarketingServer();
        if (marketingServer == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Failed to process device registration request,Marketing server is not configured.", new Object[0]);
            dispatchRegistrationStatus(false);
            return;
        }
        String integrationKey = campaignClassicConfiguration.getIntegrationKey();
        if (integrationKey == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Failed to process device registration request,Integration key is not configured.", new Object[0]);
            dispatchRegistrationStatus(false);
            return;
        }
        String userKey = EventExtensionsKt.getUserKey(event);
        String string = "";
        if (userKey == null) {
            userKey = "";
        }
        String strSerializeMap = CampaignClassicMapSerializer.serializeMap(EventExtensionsKt.getAdditionalParameters(event));
        DeviceInforming deviceInforming = this.deviceInfoService;
        String sha256Hash = null;
        String deviceUniqueId = deviceInforming != null ? deviceInforming.getDeviceUniqueId() : null;
        if (deviceUniqueId != null) {
            string = new UUID(deviceUniqueId.hashCode(), deviceUniqueId.hashCode()).toString();
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (deviceUniqueId != nu…\n            \"\"\n        }");
        try {
            sha256Hash = getSha256Hash(deviceToken + userKey + strSerializeMap.hashCode() + string);
            i = 0;
        } catch (Exception e) {
            i = 0;
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Failed to process device registration request,Cannot create registration info hash. Error " + e + ".message", new Object[0]);
        }
        if (!hasRegistrationInfoChanged(sha256Hash)) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "registerDevice - Not sending device registration request,there is no change in registration info.", new Object[i]);
            dispatchRegistrationStatus(true);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(strSerializeMap, "additionalParametersString");
        String strPrepareRegistrationParams = prepareRegistrationParams(deviceToken, integrationKey, userKey, strSerializeMap);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("https://%s/nms/mobile/1/registerAndroid.jssp", Arrays.copyOf(new Object[]{marketingServer}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        sendRegistrationRequest(str, strPrepareRegistrationParams, campaignClassicConfiguration.getTimeout(), sha256Hash);
    }

    public final void clearRegistrationData() {
        updateDataStoreWithRegistrationInfo(null);
    }

    private final boolean hasRegistrationInfoChanged(String registrationInfoHash) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "hasRegistrationInfoChanged - Cannot get registration info, Data store is not available.", new Object[0]);
            return true;
        }
        if (!Intrinsics.areEqual(registrationInfoHash, namedCollection.getString("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH", null))) {
            return true;
        }
        Log.trace("CampaignClassicExtension", SELF_TAG, "hasRegistrationInfoChanged - Registration information has not changed in Data store.", new Object[0]);
        return false;
    }

    private final String prepareRegistrationParams(String registrationToken, String integrationKey, String userKey, String additionalParameters) {
        String strUrlEncode = UrlUtils.urlEncode(registrationToken);
        String strUrlEncode2 = UrlUtils.urlEncode(integrationKey);
        String strUrlEncode3 = UrlUtils.urlEncode(userKey);
        DeviceInforming deviceInforming = this.deviceInfoService;
        String deviceUniqueId = deviceInforming != null ? deviceInforming.getDeviceUniqueId() : null;
        if (deviceUniqueId == null) {
            deviceUniqueId = "";
        }
        String strUrlEncode4 = UrlUtils.urlEncode(deviceUniqueId);
        DeviceInforming deviceInforming2 = this.deviceInfoService;
        String device = deviceInforming2 != null ? deviceInforming2.getDevice() : null;
        if (device == null) {
            device = "";
        }
        String strUrlEncode5 = UrlUtils.urlEncode(device);
        DeviceInforming deviceInforming3 = this.deviceInfoService;
        String deviceName = deviceInforming3 != null ? deviceInforming3.getDeviceName() : null;
        if (deviceName == null) {
            deviceName = "";
        }
        String strUrlEncode6 = UrlUtils.urlEncode(deviceName);
        DeviceInforming deviceInforming4 = this.deviceInfoService;
        String deviceBrand = deviceInforming4 != null ? deviceInforming4.getDeviceBrand() : null;
        if (deviceBrand == null) {
            deviceBrand = "";
        }
        String strUrlEncode7 = UrlUtils.urlEncode(deviceBrand);
        DeviceInforming deviceInforming5 = this.deviceInfoService;
        String deviceManufacturer = deviceInforming5 != null ? deviceInforming5.getDeviceManufacturer() : null;
        String strUrlEncode8 = UrlUtils.urlEncode(deviceManufacturer != null ? deviceManufacturer : "");
        String strUrlEncode9 = UrlUtils.urlEncode("android");
        StringBuilder sb = new StringBuilder();
        DeviceInforming deviceInforming6 = this.deviceInfoService;
        sb.append(deviceInforming6 != null ? deviceInforming6.getOperatingSystemName() : null);
        sb.append(' ');
        DeviceInforming deviceInforming7 = this.deviceInfoService;
        sb.append(deviceInforming7 != null ? deviceInforming7.getOperatingSystemVersion() : null);
        String strUrlEncode10 = UrlUtils.urlEncode(sb.toString());
        DeviceInforming deviceInforming8 = this.deviceInfoService;
        String str = String.format("registrationToken=%s&mobileAppUuid=%s&userKey=%s&deviceImei=%s&deviceName=%s&deviceModel=%s&deviceBrand=%s&deviceManufacturer=%s&osName=%s&osVersion=%s&osLanguage=%s&additionalParams=%s", strUrlEncode, strUrlEncode2, strUrlEncode3, strUrlEncode4, strUrlEncode5, strUrlEncode6, strUrlEncode7, strUrlEncode8, strUrlEncode9, strUrlEncode10, UrlUtils.urlEncode(formatLocale(deviceInforming8 != null ? deviceInforming8.getActiveLocale() : null)), UrlUtils.urlEncode(additionalParameters));
        Intrinsics.checkNotNullExpressionValue(str, "format(\n            Camp…onalParameters)\n        )");
        return str;
    }

    private final void sendRegistrationRequest(String requestUrl, String payload, int requestTimeout, final String registrationHash) {
        if (this.networkService == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "sendRegistrationRequest - Cannot send request, Network service is not available.", new Object[0]);
            dispatchRegistrationStatus(false);
            return;
        }
        Map<String, String> mapBuildHeaders = buildHeaders(payload);
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = payload.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        NetworkRequest networkRequest = new NetworkRequest(requestUrl, HttpMethod.POST, bytes, mapBuildHeaders, requestTimeout, requestTimeout);
        Log.trace("CampaignClassicExtension", SELF_TAG, "sendRegistrationRequest - Registration request was sent with url " + requestUrl, new Object[0]);
        this.networkService.connectAsync(networkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.campaignclassic.internal.RegistrationManager$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                RegistrationManager.sendRegistrationRequest$lambda$3(this.f$0, registrationHash, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendRegistrationRequest$lambda$3(RegistrationManager registrationManager, String str, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(registrationManager, "this$0");
        if (httpConnecting == null) {
            Log.warning("CampaignClassicExtension", SELF_TAG, "sendRegistrationRequest - Internet connection is not available. Registration request failed.", new Object[0]);
            registrationManager.dispatchRegistrationStatus(false);
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "sendRegistrationRequest - Registration successful.", new Object[0]);
            registrationManager.dispatchRegistrationStatus(true);
            registrationManager.updateDataStoreWithRegistrationInfo(str);
        } else {
            Log.warning("CampaignClassicExtension", SELF_TAG, "sendRegistrationRequest - Unsuccessful Registration request with connection status " + httpConnecting.getResponseCode(), new Object[0]);
            registrationManager.dispatchRegistrationStatus(false);
        }
        httpConnecting.close();
    }

    private final void dispatchRegistrationStatus(boolean registrationStatus) {
        this.extensionApi.dispatch(new Event.Builder("Device Registration Status", EventType.CAMPAIGN, EventSource.RESPONSE_CONTENT).setEventData(MapsKt.mapOf(TuplesKt.to("registrationstatus", Boolean.valueOf(registrationStatus)))).build());
    }

    private final Map<String, String> buildHeaders(String payload) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"), TuplesKt.to(AssuranceConstants.BlobKeys.UPLOAD_HEADER_KEY_CONTENT_LENGTH, String.valueOf(payload.length()))});
    }

    private final void updateDataStoreWithRegistrationInfo(String registrationHash) {
        if (this.dataStore == null) {
            Log.debug("CampaignClassicExtension", SELF_TAG, "updateDataStoreWithRegistrationInfo - Cannot set registration info, data store is not available.", new Object[0]);
        } else if (registrationHash == null || StringsKt.isBlank(registrationHash)) {
            this.dataStore.remove("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH");
        } else {
            this.dataStore.setString("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH", registrationHash);
        }
    }

    private final String formatLocale(Locale locale) {
        String string;
        String strReplace$default;
        return (locale == null || (string = locale.toString()) == null || (strReplace$default = StringsKt.replace$default(string, '_', '-', false, 4, (Object) null)) == null) ? "" : strReplace$default;
    }

    private final String getSha256Hash(String input) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charsetForName = Charset.forName("iso-8859-1");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = input.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes, 0, bytes.length);
        StringBuilder sb = new StringBuilder();
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "md.digest()");
        for (byte b : bArrDigest) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
