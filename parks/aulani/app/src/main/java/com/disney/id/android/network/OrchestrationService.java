package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.consenttoken.ConsentTokenResponse;
import com.disney.id.android.core.deviceregistration.Fingerprint;
import com.disney.id.android.core.deviceregistration.RegisterIdentityDeviceResponse;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.model.ReportingHeaders;
import com.disney.id.android.session.IdentitySession;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: OrchestrationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \"2\u00020\u0001:\u0001\"JX\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0002\u0010\rJX\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\u0004\u0012\u00020\u00100\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\bH§@¢\u0006\u0002\u0010\rJX\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\bH§@¢\u0006\u0002\u0010\rJb\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u0018JX\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u001aJb\u0010\u001b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0012\u0004\u0012\u00020\u00100\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJR\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020 H§@¢\u0006\u0002\u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/OrchestrationService;", "", "getSiteConfig", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/google/gson/JsonElement;", "Lcom/disney/id/android/network/NetworkError;", "transactionId", "", "conversationId", "reportingBase64", "clientId", "langPref", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshGuest", "Lcom/disney/id/android/core/guest/GuestWrapper;", "Lcom/disney/id/android/network/NetworkErrorResponse;", "swid", "getConsentToken", "Lcom/disney/id/android/core/consenttoken/ConsentTokenResponse;", "registerDevice", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", IdentitySession.FINGERPRINT_KEY, "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/deviceregistration/Fingerprint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDeviceNoSwid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/deviceregistration/Fingerprint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGuest", "updateMarketing", "Lcom/disney/id/android/network/UpdateGuestRequestBody;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/network/UpdateGuestRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/id/android/network/UpdateMarketingRequestBody;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/network/UpdateMarketingRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface OrchestrationService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @GET("{clientId}/one-trust-token/swid/{swid}")
    Object getConsentToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Path("swid") String str5, Continuation<? super NetworkResponse<OrchestrationResponse<ConsentTokenResponse>, NetworkError>> continuation);

    @GET("{clientId}/configuration/site")
    Object getSiteConfig(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Query("langPref") String str5, Continuation<? super NetworkResponse<OrchestrationResponse<JsonElement>, NetworkError>> continuation);

    @GET("{clientId}/user/swid/{swid}")
    Object refreshGuest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Path("swid") String str5, Continuation<? super NetworkResponse<OrchestrationResponse<GuestWrapper>, NetworkErrorResponse>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("{clientId}/device/swid/{swid}")
    Object registerDevice(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Path("swid") String str5, @Body Fingerprint fingerprint, Continuation<? super NetworkResponse<OrchestrationResponse<RegisterIdentityDeviceResponse>, NetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("{clientId}/device")
    Object registerDeviceNoSwid(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Body Fingerprint fingerprint, Continuation<? super NetworkResponse<OrchestrationResponse<RegisterIdentityDeviceResponse>, NetworkError>> continuation);

    @POST("{clientId}/user/swid/{swid}")
    Object updateGuest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Path("swid") String str5, @Body UpdateGuestRequestBody updateGuestRequestBody, Continuation<? super NetworkResponse<OrchestrationResponse<GuestWrapper>, NetworkErrorResponse>> continuation);

    @POST("{clientId}/user/marketing-assertions")
    Object updateMarketing(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Path("clientId") String str4, @Body UpdateMarketingRequestBody updateMarketingRequestBody, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation);

    /* JADX INFO: compiled from: OrchestrationService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/network/OrchestrationService$Companion;", "", "<init>", "()V", "CLIENT_ID", "", "CONTENT_TYPE_HEADER", "SWID", "LANG_PREF", "GUEST_PATH", "SITE_CONFIG_PATH", "CONSENT_TOKEN_PATH", "MARKETING_PATH", "REGISTER_DEVICE_PATH", "REGISTER_DEVICE_PATH_SWID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String CLIENT_ID = "clientId";
        private static final String CONSENT_TOKEN_PATH = "{clientId}/one-trust-token/swid/{swid}";
        private static final String CONTENT_TYPE_HEADER = "Content-Type: application/json";
        private static final String GUEST_PATH = "{clientId}/user/swid/{swid}";
        private static final String LANG_PREF = "langPref";
        private static final String MARKETING_PATH = "{clientId}/user/marketing-assertions";
        private static final String REGISTER_DEVICE_PATH = "{clientId}/device";
        private static final String REGISTER_DEVICE_PATH_SWID = "{clientId}/device/swid/{swid}";
        private static final String SITE_CONFIG_PATH = "{clientId}/configuration/site";
        private static final String SWID = "swid";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OrchestrationService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getSiteConfig$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSiteConfig");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.getSiteConfig(str, str2, str3, str4, str5, continuation);
    }

    static /* synthetic */ Object refreshGuest$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshGuest");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.refreshGuest(str, str2, str3, str4, str5, continuation);
    }

    static /* synthetic */ Object getConsentToken$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConsentToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.getConsentToken(str, str2, str3, str4, str5, continuation);
    }

    static /* synthetic */ Object registerDevice$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, String str5, Fingerprint fingerprint, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDevice");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.registerDevice(str, str2, str3, str4, str5, fingerprint, continuation);
    }

    static /* synthetic */ Object registerDeviceNoSwid$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, Fingerprint fingerprint, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDeviceNoSwid");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.registerDeviceNoSwid(str, str2, str3, str4, fingerprint, continuation);
    }

    static /* synthetic */ Object updateGuest$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, String str5, UpdateGuestRequestBody updateGuestRequestBody, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateGuest");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.updateGuest(str, str2, str3, str4, str5, updateGuestRequestBody, continuation);
    }

    static /* synthetic */ Object updateMarketing$default(OrchestrationService orchestrationService, String str, String str2, String str3, String str4, UpdateMarketingRequestBody updateMarketingRequestBody, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMarketing");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return orchestrationService.updateMarketing(str, str2, str3, str4, updateMarketingRequestBody, continuation);
    }
}
