package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.EmailVerificationResult;
import com.disney.id.android.model.NewslettersResult;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0001%B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\"\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0006\b\u0000\u0010\u0019\u0018\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0082\b¢\u0006\u0002\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/disney/id/android/bridge/BridgeResult;", "", UXProxyConstants.Telemetry.FLOW_KEY, "", PassesResourceConstants.AffiliationConstants.NAME, "data", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getFlow", "()Ljava/lang/String;", "getName", "getData", "()Lcom/google/gson/JsonObject;", "toFlowResult", "Lcom/disney/id/android/bridge/FlowResult;", "toFlowResult$IdentitySDK_release", "onEmailVerification", "onLogin", "onGetProfile", "onNewsLetters", "onReauth", "onRegister", "onError", "parseData", "T", "(Lcom/google/gson/JsonObject;)Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityBridge.kt\ncom/disney/id/android/bridge/BridgeResult\n*L\n1#1,772:1\n736#1,9:773\n736#1,9:782\n*S KotlinDebug\n*F\n+ 1 IdentityBridge.kt\ncom/disney/id/android/bridge/BridgeResult\n*L\n686#1:773,9\n709#1:782,9\n*E\n"})
public final /* data */ class BridgeResult {

    @NotNull
    public static final String COMPLETED = "completed";

    @NotNull
    public static final String EMAIL_VERIFICATION = "email-verification";

    @NotNull
    public static final String EMAIL_VERIFICATION_FAILURE = "email-verification-failure";

    @NotNull
    public static final String EMAIL_VERIFICATION_SUCCESS = "email-verification-success";

    @NotNull
    public static final String ERROR = "error";

    @NotNull
    public static final String ID_FLOW = "id-flow";

    @NotNull
    public static final String JSON_FAILURE = "json:failure";

    @NotNull
    public static final String LOGIN = "login";

    @NotNull
    public static final String LOGIN_FAILURE = "login-failure";

    @NotNull
    public static final String LOGIN_SUCCESS = "login-success";

    @NotNull
    public static final String NEWSLETTERS = "newsletters";

    @NotNull
    public static final String NEWSLETTERS_SUCCESS = "marketing-opt-in-success";

    @NotNull
    public static final String PPU = "ppu";

    @NotNull
    public static final String PROFILE = "profile";

    @NotNull
    public static final String PROFILE_FAILURE = "profile-failure";

    @NotNull
    public static final String PROFILE_SUCCESS = "profile-success";

    @NotNull
    public static final String REAUTH = "reauth";

    @NotNull
    public static final String REAUTH_FAILURE = "reauth-failure";

    @NotNull
    public static final String REAUTH_SUCCESS = "reauth-success";

    @NotNull
    public static final String REGISTER = "register";

    @NotNull
    public static final String REGISTER_FAILURE = "register-failure";

    @NotNull
    public static final String REGISTER_SUCCESS = "register-success";

    @NotNull
    public static final String TIMEOUT = "timeout";

    @NotNull
    public static final String USER_CANCELLED = "user-cancelled";

    @SerializedName("data")
    @Nullable
    private final JsonObject data;

    @SerializedName(UXProxyConstants.Telemetry.FLOW_KEY)
    @NotNull
    private final String flow;

    @SerializedName(PassesResourceConstants.AffiliationConstants.NAME)
    @NotNull
    private final String name;
    public static final int $stable = 8;

    public BridgeResult(@NotNull String str, @NotNull String str2, @Nullable JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, UXProxyConstants.Telemetry.FLOW_KEY);
        Intrinsics.checkNotNullParameter(str2, PassesResourceConstants.AffiliationConstants.NAME);
        this.flow = str;
        this.name = str2;
        this.data = jsonObject;
    }

    public static /* synthetic */ BridgeResult copy$default(BridgeResult bridgeResult, String str, String str2, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bridgeResult.flow;
        }
        if ((i & 2) != 0) {
            str2 = bridgeResult.name;
        }
        if ((i & 4) != 0) {
            jsonObject = bridgeResult.data;
        }
        return bridgeResult.copy(str, str2, jsonObject);
    }

    private final FlowResult onEmailVerification() {
        Object objFromJson;
        if (!Intrinsics.areEqual(this.name, EMAIL_VERIFICATION_SUCCESS)) {
            return new FlowResult.UserCancelled(this.flow);
        }
        JsonObject jsonObject = this.data;
        if (jsonObject == null) {
            objFromJson = null;
        } else {
            try {
                objFromJson = GsonInstrumentation.fromJson(new Gson(), jsonObject, EmailVerificationResult.class);
            } catch (Exception unused) {
                objFromJson = null;
            }
        }
        EmailVerificationResult emailVerificationResult = (EmailVerificationResult) objFromJson;
        if (Intrinsics.areEqual(emailVerificationResult != null ? emailVerificationResult.getStatus() : null, COMPLETED)) {
            return FlowResult.EmailVerificationSuccess.INSTANCE;
        }
        return new FlowResult.Error(TelemetryErrorCode.ERROR_CODE_INVALID_JSON, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, "data(" + this.data + ")");
    }

    private final FlowResult onError() {
        String str = this.name;
        if (Intrinsics.areEqual(str, JSON_FAILURE)) {
            return new FlowResult.Error(TelemetryErrorCode.ERROR_CODE_INVALID_JSON, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, "data(" + this.data + ")");
        }
        if (Intrinsics.areEqual(str, USER_CANCELLED)) {
            return new FlowResult.UserCancelled(this.flow);
        }
        return new FlowResult.Error(TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN, "data(" + this.data + ")");
    }

    private final FlowResult onGetProfile() {
        return Intrinsics.areEqual(this.name, PROFILE_SUCCESS) ? FlowResult.ProfileSuccess.INSTANCE : new FlowResult.UserCancelled(this.flow);
    }

    private final FlowResult onLogin() {
        return Intrinsics.areEqual(this.name, "login-success") ? FlowResult.LoginSuccess.INSTANCE : new FlowResult.UserCancelled(this.flow);
    }

    private final FlowResult onNewsLetters() {
        if (!Intrinsics.areEqual(this.name, "marketing-opt-in-success")) {
            return new FlowResult.UserCancelled(this.flow);
        }
        JsonObject jsonObject = this.data;
        Object objFromJson = null;
        if (jsonObject != null) {
            try {
                objFromJson = GsonInstrumentation.fromJson(new Gson(), jsonObject, NewslettersResult.class);
            } catch (Exception unused) {
            }
        }
        NewslettersResult newslettersResult = (NewslettersResult) objFromJson;
        if (newslettersResult != null) {
            return new FlowResult.NewslettersSuccess(newslettersResult);
        }
        return new FlowResult.Error(TelemetryErrorCode.ERROR_CODE_INVALID_JSON, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, "data(" + this.data + ")");
    }

    private final FlowResult onReauth() {
        return Intrinsics.areEqual(this.name, "reauth-success") ? FlowResult.ReauthSuccess.INSTANCE : new FlowResult.UserCancelled(this.flow);
    }

    private final FlowResult onRegister() {
        return Intrinsics.areEqual(this.name, "register-success") ? FlowResult.RegisterSuccess.INSTANCE : new FlowResult.UserCancelled(this.flow);
    }

    private final /* synthetic */ <T> T parseData(JsonObject data) {
        if (data == null) {
            return null;
        }
        try {
            Gson gson = new Gson();
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) GsonInstrumentation.fromJson(gson, data, Object.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    @NotNull
    public final BridgeResult copy(@NotNull String flow, @NotNull String name, @Nullable JsonObject data) {
        Intrinsics.checkNotNullParameter(flow, UXProxyConstants.Telemetry.FLOW_KEY);
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        return new BridgeResult(flow, name, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BridgeResult)) {
            return false;
        }
        BridgeResult bridgeResult = (BridgeResult) other;
        return Intrinsics.areEqual(this.flow, bridgeResult.flow) && Intrinsics.areEqual(this.name, bridgeResult.name) && Intrinsics.areEqual(this.data, bridgeResult.data);
    }

    @Nullable
    public final JsonObject getData() {
        return this.data;
    }

    @NotNull
    public final String getFlow() {
        return this.flow;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((this.flow.hashCode() * 31) + this.name.hashCode()) * 31;
        JsonObject jsonObject = this.data;
        return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final FlowResult toFlowResult$IdentitySDK_release() {
        String str = this.flow;
        switch (str.hashCode()) {
            case -934962597:
                if (str.equals(REAUTH)) {
                    return onReauth();
                }
                break;
            case -690213213:
                if (str.equals("register")) {
                    return onRegister();
                }
                break;
            case -309425751:
                if (str.equals("profile")) {
                    return onGetProfile();
                }
                break;
            case -179793190:
                if (str.equals(NEWSLETTERS)) {
                    return onNewsLetters();
                }
                break;
            case 103149417:
                if (str.equals(LOGIN)) {
                    return onLogin();
                }
                break;
            case 390360236:
                if (str.equals("email-verification")) {
                    return onEmailVerification();
                }
                break;
        }
        return onError();
    }

    @NotNull
    public String toString() {
        return "BridgeResult(flow=" + this.flow + ", name=" + this.name + ", data=" + this.data + ")";
    }
}
