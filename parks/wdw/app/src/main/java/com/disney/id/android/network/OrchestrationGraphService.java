package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.consenttoken.ConsentTokenResponse;
import com.disney.id.android.core.deviceregistration.RegisterIdentityDeviceResponse;
import com.disney.id.android.model.CheckAuthorizationQuery;
import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.model.CreateConsentTokenMutation;
import com.disney.id.android.model.ExchangeLegacyTokenMutation;
import com.disney.id.android.model.ExchangeLegacyTokenResponse;
import com.disney.id.android.model.GenerateMagicLinkMutation;
import com.disney.id.android.model.GenerateMagicLinkResponse;
import com.disney.id.android.model.GetGuestQuery;
import com.disney.id.android.model.GetGuestResponse;
import com.disney.id.android.model.GetSiteConfigResponse;
import com.disney.id.android.model.GetUserResponse;
import com.disney.id.android.model.GraphMutation;
import com.disney.id.android.model.GraphQuery;
import com.disney.id.android.model.LoginMutation;
import com.disney.id.android.model.LoginResponse;
import com.disney.id.android.model.RedeemAuthenticatedOtpMutation;
import com.disney.id.android.model.RedeemAuthenticatedOtpResponse;
import com.disney.id.android.model.RedeemSmsOtpForVerifyMobileMutation;
import com.disney.id.android.model.RedeemSmsOtpForVerifyMobileResponse;
import com.disney.id.android.model.RedeemUnauthenticatedOtpMutation;
import com.disney.id.android.model.RedeemUnauthenticatedOtpResponse;
import com.disney.id.android.model.RegisterDeviceMutation;
import com.disney.id.android.model.RegisterMutation;
import com.disney.id.android.model.RegisterResponse;
import com.disney.id.android.model.ReportingHeaders;
import com.disney.id.android.model.UpdateGuestMutation;
import com.disney.id.android.model.UpdateGuestResponse;
import com.disney.id.android.model.UpdateMarketingMutation;
import com.disney.id.android.model.UpdateMarketingResponse;
import com.disney.id.android.model.UpdatePasswordMutation;
import com.disney.id.android.model.UpdatePasswordResponse;
import com.disney.id.android.network.interceptors.SessionProviderHeaderOverride;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Tag;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 N2\u00020\u0001:\u0001NJj\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0003\u0010\u000e\u001a\u00020\bH§@¢\u0006\u0002\u0010\u000fJ^\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H§@¢\u0006\u0002\u0010\u0015Jt\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0018\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013H§@¢\u0006\u0002\u0010\u001bJj\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH§@¢\u0006\u0002\u0010 Jj\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH§@¢\u0006\u0002\u0010 J\\\u0010#\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020%0\u00132\b\b\u0003\u0010\u000e\u001a\u00020\bH§@¢\u0006\u0002\u0010&J^\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020)0\u0013H§@¢\u0006\u0002\u0010\u0015J^\u0010*\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020,0\u0013H§@¢\u0006\u0002\u0010\u0015J\\\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010/\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u0002000\u0013H§@¢\u0006\u0002\u0010\u0015J~\u00101\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0001\u00103\u001a\u0004\u0018\u00010\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u0002040\u00132\b\b\u0003\u0010\u000e\u001a\u00020\b2\b\b\u0003\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J~\u00108\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0001\u00103\u001a\u0004\u0018\u00010\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020:0\u00132\b\b\u0003\u0010\u000e\u001a\u00020\b2\b\b\u0003\u00105\u001a\u000206H§@¢\u0006\u0002\u00107Jj\u0010;\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020=0\u001eH§@¢\u0006\u0002\u0010 Jr\u0010>\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010@\u001a\u00020A2\b\b\u0001\u0010\u0018\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020B0\u0013H§@¢\u0006\u0002\u0010CJh\u0010D\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010@\u001a\u00020A2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020F0\u0013H§@¢\u0006\u0002\u0010GJr\u0010H\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010@\u001a\u00020A2\b\b\u0001\u0010\u0018\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020J0\u0013H§@¢\u0006\u0002\u0010CJr\u0010K\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u0004\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010@\u001a\u00020A2\b\b\u0001\u0010\u0018\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020M0\u0013H§@¢\u0006\u0002\u0010C¨\u0006OÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/OrchestrationGraphService;", C4Constants.LogDomain.DEFAULT, "getSiteConfig", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/GetSiteConfigResponse;", "Lcom/disney/id/android/network/GraphNetworkError;", "transactionId", C4Constants.LogDomain.DEFAULT, IdentityBridge.CONVERSATION_ID, "clientId", "preferredLanguage", "query", "variables", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConsentToken", "Lcom/disney/id/android/core/consenttoken/ConsentTokenResponse;", "reportingBase64", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/CreateConsentTokenMutation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphMutation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateMagicLink", "Lcom/disney/id/android/model/GenerateMagicLinkResponse;", "authorization", "orchestrationDebug", "Lcom/disney/id/android/model/GenerateMagicLinkMutation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphMutation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuest", "Lcom/disney/id/android/model/GetGuestResponse;", "Lcom/disney/id/android/model/GraphQuery;", "Lcom/disney/id/android/model/GetGuestQuery;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "Lcom/disney/id/android/model/GetUserResponse;", "registerDevice", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", "Lcom/disney/id/android/model/RegisterDeviceMutation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphMutation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGuest", "Lcom/disney/id/android/model/UpdateGuestResponse;", "Lcom/disney/id/android/model/UpdateGuestMutation;", "updateMarketing", "Lcom/disney/id/android/model/UpdateMarketingResponse;", "Lcom/disney/id/android/model/UpdateMarketingMutation;", "migrateToken", "Lcom/disney/id/android/model/ExchangeLegacyTokenResponse;", "accessToken", "Lcom/disney/id/android/model/ExchangeLegacyTokenMutation;", "performLoginRequest", "Lcom/disney/id/android/model/LoginResponse;", "recaptchaToken", "Lcom/disney/id/android/model/LoginMutation;", "sessionProviderHeaders", "Lcom/disney/id/android/network/interceptors/SessionProviderHeaderOverride;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphMutation;Ljava/lang/String;Lcom/disney/id/android/network/interceptors/SessionProviderHeaderOverride;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRegisterRequest", "Lcom/disney/id/android/model/RegisterResponse;", "Lcom/disney/id/android/model/RegisterMutation;", "checkAuthorization", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationQuery;", UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, "Lcom/disney/id/android/model/RedeemAuthenticatedOtpResponse;", "passwordlessSupport", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/RedeemAuthenticatedOtpMutation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/disney/id/android/model/GraphMutation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP, "Lcom/disney/id/android/model/RedeemUnauthenticatedOtpResponse;", "Lcom/disney/id/android/model/RedeemUnauthenticatedOtpMutation;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/id/android/model/GraphMutation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, "Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileResponse;", "Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileMutation;", UXProxyConstants.SemanticAction.UPDATE_PASSWORD, "Lcom/disney/id/android/model/UpdatePasswordResponse;", "Lcom/disney/id/android/model/UpdatePasswordMutation;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface OrchestrationGraphService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String TAG_OIDC_LOGIN = "OIDC_LOGIN";

    @NotNull
    public static final String TAG_OIDC_REGISTER = "OIDC_REGISTER";

    @NotNull
    public static final String TAG_REGISTER_DEVICE = "REGISTER_DEVICE";

    @NotNull
    public static final String TAG_SITE_CONFIG = "SITE_CONFIG";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/network/OrchestrationGraphService$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "AUTHORIZATION_HEADER", C4Constants.LogDomain.DEFAULT, "CLIENT_ID_HEADER", "LANGUAGE_HEADER", "ORCHESTRATION_DEBUG_HEADER", "PASSWORDLESS_SUPPORT_HEADER", "CONTENT_TYPE_HEADER", "RECAPTCHA_HEADER", "GRAPH_PATH", "TAG_OIDC_LOGIN", "TAG_OIDC_REGISTER", "TAG_REGISTER_DEVICE", "TAG_SITE_CONFIG", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String AUTHORIZATION_HEADER = "Authorization";

        @NotNull
        private static final String CLIENT_ID_HEADER = "x-disney-identity-client-id";

        @NotNull
        private static final String CONTENT_TYPE_HEADER = "Content-Type: application/json";

        @NotNull
        private static final String GRAPH_PATH = "/api/graphql/";

        @NotNull
        private static final String LANGUAGE_HEADER = "x-disney-identity-language-preference";

        @NotNull
        private static final String ORCHESTRATION_DEBUG_HEADER = "X-Disney-Identity-Orchestration-Debug";

        @NotNull
        private static final String PASSWORDLESS_SUPPORT_HEADER = "X-Disney-Identity-Passwordless-Support";

        @NotNull
        private static final String RECAPTCHA_HEADER = "g-recaptcha-token";

        @NotNull
        public static final String TAG_OIDC_LOGIN = "OIDC_LOGIN";

        @NotNull
        public static final String TAG_OIDC_REGISTER = "OIDC_REGISTER";

        @NotNull
        public static final String TAG_REGISTER_DEVICE = "REGISTER_DEVICE";

        @NotNull
        public static final String TAG_SITE_CONFIG = "SITE_CONFIG";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object checkAuthorization$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, GraphQuery graphQuery, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAuthorization");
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
        if ((i & 8) != 0) {
            str4 = null;
        }
        return orchestrationGraphService.checkAuthorization(str, str2, str3, str4, str5, graphQuery, continuation);
    }

    static /* synthetic */ Object createConsentToken$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createConsentToken");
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
        return orchestrationGraphService.createConsentToken(str, str2, str3, str4, graphMutation, continuation);
    }

    static /* synthetic */ Object generateMagicLink$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, String str6, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateMagicLink");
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
        if ((i & 32) != 0) {
            str6 = null;
        }
        return orchestrationGraphService.generateMagicLink(str, str2, str3, str4, str5, str6, graphMutation, continuation);
    }

    static /* synthetic */ Object getGuest$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, GraphQuery graphQuery, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuest");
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
        if ((i & 8) != 0) {
            str4 = null;
        }
        return orchestrationGraphService.getGuest(str, str2, str3, str4, str5, graphQuery, continuation);
    }

    static /* synthetic */ Object getSiteConfig$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSiteConfig");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str7 = "SITE_CONFIG";
        }
        return orchestrationGraphService.getSiteConfig(str, str2, str3, str4, str5, str6, str7, continuation);
    }

    static /* synthetic */ Object getUser$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, GraphQuery graphQuery, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUser");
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
        if ((i & 8) != 0) {
            str4 = null;
        }
        return orchestrationGraphService.getUser(str, str2, str3, str4, str5, graphQuery, continuation);
    }

    static /* synthetic */ Object migrateToken$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: migrateToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return orchestrationGraphService.migrateToken(str, str2, str3, str4, graphMutation, continuation);
    }

    static /* synthetic */ Object performLoginRequest$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, GraphMutation graphMutation, String str6, SessionProviderHeaderOverride sessionProviderHeaderOverride, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performLoginRequest");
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
        if ((i & 64) != 0) {
            str6 = "OIDC_LOGIN";
        }
        if ((i & 128) != 0) {
            sessionProviderHeaderOverride = new SessionProviderHeaderOverride(MapsKt.emptyMap());
        }
        return orchestrationGraphService.performLoginRequest(str, str2, str3, str4, str5, graphMutation, str6, sessionProviderHeaderOverride, continuation);
    }

    static /* synthetic */ Object performRegisterRequest$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, String str5, GraphMutation graphMutation, String str6, SessionProviderHeaderOverride sessionProviderHeaderOverride, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performRegisterRequest");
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
        if ((i & 64) != 0) {
            str6 = "OIDC_REGISTER";
        }
        if ((i & 128) != 0) {
            sessionProviderHeaderOverride = new SessionProviderHeaderOverride(MapsKt.emptyMap());
        }
        return orchestrationGraphService.performRegisterRequest(str, str2, str3, str4, str5, graphMutation, str6, sessionProviderHeaderOverride, continuation);
    }

    static /* synthetic */ Object redeemAuthenticatedOtp$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, boolean z, String str4, String str5, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemAuthenticatedOtp");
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
        return orchestrationGraphService.redeemAuthenticatedOtp(str, str2, str3, z, str4, str5, graphMutation, continuation);
    }

    static /* synthetic */ Object redeemSmsOtpForVerifyMobile$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, boolean z, String str4, String str5, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemSmsOtpForVerifyMobile");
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
        return orchestrationGraphService.redeemSmsOtpForVerifyMobile(str, str2, str3, z, str4, str5, graphMutation, continuation);
    }

    static /* synthetic */ Object redeemUnauthenticatedOtp$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, boolean z, String str4, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemUnauthenticatedOtp");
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
        return orchestrationGraphService.redeemUnauthenticatedOtp(str, str2, str3, z, str4, graphMutation, continuation);
    }

    static /* synthetic */ Object registerDevice$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, GraphMutation graphMutation, String str4, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDevice");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str4 = "REGISTER_DEVICE";
        }
        return orchestrationGraphService.registerDevice(str, str2, str3, graphMutation, str4, continuation);
    }

    static /* synthetic */ Object updateGuest$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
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
        return orchestrationGraphService.updateGuest(str, str2, str3, str4, graphMutation, continuation);
    }

    static /* synthetic */ Object updateMarketing$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, String str4, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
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
        return orchestrationGraphService.updateMarketing(str, str2, str3, str4, graphMutation, continuation);
    }

    static /* synthetic */ Object updatePassword$default(OrchestrationGraphService orchestrationGraphService, String str, String str2, String str3, boolean z, String str4, String str5, GraphMutation graphMutation, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePassword");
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
        return orchestrationGraphService.updatePassword(str, str2, str3, z, str4, str5, graphMutation, continuation);
    }

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object checkAuthorization(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("Authorization") @Nullable String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphQuery<CheckAuthorizationQuery> graphQuery, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<CheckAuthorizationResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object createConsentToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Body @NotNull GraphMutation<CreateConsentTokenMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<ConsentTokenResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object generateMagicLink(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("Authorization") @NotNull String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Header("X-Disney-Identity-Orchestration-Debug") @Nullable String str6, @Body @NotNull GraphMutation<GenerateMagicLinkMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<GenerateMagicLinkResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object getGuest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("Authorization") @Nullable String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphQuery<GetGuestQuery> graphQuery, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<GetGuestResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @GET("/api/graphql/")
    @Nullable
    Object getSiteConfig(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header("x-disney-identity-client-id") @NotNull String str3, @Header("x-disney-identity-language-preference") @NotNull String str4, @NotNull @Query("query") String str5, @NotNull @Query("variables") String str6, @Tag @NotNull String str7, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<GetSiteConfigResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object getUser(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("Authorization") @Nullable String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphQuery<GetGuestQuery> graphQuery, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<GetUserResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object migrateToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header("Authorization") @NotNull String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Body @NotNull GraphMutation<ExchangeLegacyTokenMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<ExchangeLegacyTokenResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object performLoginRequest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Header("g-recaptcha-token") @Nullable String str5, @Body @NotNull GraphMutation<LoginMutation> graphMutation, @Tag @NotNull String str6, @Tag @NotNull SessionProviderHeaderOverride sessionProviderHeaderOverride, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<LoginResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object performRegisterRequest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Header("g-recaptcha-token") @Nullable String str5, @Body @NotNull GraphMutation<RegisterMutation> graphMutation, @Tag @NotNull String str6, @Tag @NotNull SessionProviderHeaderOverride sessionProviderHeaderOverride, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<RegisterResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object redeemAuthenticatedOtp(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("X-Disney-Identity-Passwordless-Support") boolean z, @Header("Authorization") @NotNull String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphMutation<RedeemAuthenticatedOtpMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<RedeemAuthenticatedOtpResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object redeemSmsOtpForVerifyMobile(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("X-Disney-Identity-Passwordless-Support") boolean z, @Header("Authorization") @NotNull String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphMutation<RedeemSmsOtpForVerifyMobileMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<RedeemSmsOtpForVerifyMobileResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object redeemUnauthenticatedOtp(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("X-Disney-Identity-Passwordless-Support") boolean z, @Header("x-disney-identity-client-id") @NotNull String str4, @Body @NotNull GraphMutation<RedeemUnauthenticatedOtpMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<RedeemUnauthenticatedOtpResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object registerDevice(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header("x-disney-identity-client-id") @NotNull String str3, @Body @NotNull GraphMutation<RegisterDeviceMutation> graphMutation, @Tag @NotNull String str4, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<RegisterIdentityDeviceResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object updateGuest(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Body @NotNull GraphMutation<UpdateGuestMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<UpdateGuestResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object updateMarketing(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("x-disney-identity-client-id") @NotNull String str4, @Body @NotNull GraphMutation<UpdateMarketingMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<UpdateMarketingResponse>, GraphNetworkError>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/api/graphql/")
    @Nullable
    Object updatePassword(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header("X-Disney-Identity-Passwordless-Support") boolean z, @Header("Authorization") @NotNull String str4, @Header("x-disney-identity-client-id") @NotNull String str5, @Body @NotNull GraphMutation<UpdatePasswordMutation> graphMutation, @NotNull Continuation<? super NetworkResponse<OrchestrationResponse<UpdatePasswordResponse>, GraphNetworkError>> continuation);
}
