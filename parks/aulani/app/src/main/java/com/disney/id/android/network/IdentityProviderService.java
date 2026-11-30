package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.model.ReportingHeaders;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: compiled from: IdentityProviderService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\\\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\fJ\\\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/IdentityProviderService;", "", "refreshToken", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/core/token/TokenResponse;", "Lcom/disney/id/android/network/NetworkErrorResponse;", "transactionId", "", "conversationId", "reportingBase64", "clientId", "grantType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeToken", "", "token", "tokenTypeHint", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface IdentityProviderService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @FormUrlEncoded
    @POST("token")
    Object refreshToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("grant_type") String str5, @Field("refresh_token") String str6, Continuation<? super NetworkResponse<TokenResponse, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("revoke")
    Object revokeToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("token") String str5, @Field("token_type_hint") String str6, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation);

    /* JADX INFO: compiled from: IdentityProviderService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/network/IdentityProviderService$Companion;", "", "<init>", "()V", "TOKEN", "", "REVOKE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String REVOKE = "revoke";
        private static final String TOKEN = "token";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: IdentityProviderService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object refreshToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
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
        return identityProviderService.refreshToken(str, str2, str3, str4, str5, str6, continuation);
    }

    static /* synthetic */ Object revokeToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokeToken");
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
        return identityProviderService.revokeToken(str, str2, str3, str4, str5, str6, continuation);
    }
}
