package com.disney.wdpro.profile_ui.manager;

import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;
import com.disney.wdpro.profile_ui.config.BaseUIConfig;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import com.disney.wdpro.profile_ui.model.OneKeyLoginBody;
import com.disney.wdpro.profile_ui.utils.ProfileUIUtil;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.TokenResultListener;
import com.mobile.auth.gatewayauth.model.TokenRet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\tJ<\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bJ(\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0010J\u0010\u0010'\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager;", "", "<init>", "()V", "mUIConfig", "Lcom/disney/wdpro/profile_ui/config/BaseUIConfig;", "mPhoneNumberAuthHelper", "Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;", "oneKeyLoginListener", "Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$OneKeyLoginListener;", "loginSIMAuthAPI", "", "launchedOneKeyLoginPage", "", "authServiceLimit", "oneKeyLogin", "", "context", "Landroidx/fragment/app/FragmentActivity;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "secretInfo", "listener", "handleLoginAuthCheckSuccess", "fragmentActivity", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "businessCode", "simAuthCode", "captureParams", "callLoginSIMAuthService", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse;", "oneKeyLoginBody", "Lcom/disney/wdpro/profile_ui/model/OneKeyLoginBody;", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/model/OneKeyLoginBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quitOneKeyLoginPage", "resetLaunchedOneKeyLoginPageStatus", "captureCallback", "OneKeyLoginListener", "Companion", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OneKeyLoginManager {
    private static final String CANCEL_LOGIN_CODE = "700001";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int SERVICE_LIMIT_CODE = 429;
    private static final int TOTAL_TIME_OUT = 5000;
    private static OneKeyLoginManager instance;
    private boolean authServiceLimit;
    private boolean launchedOneKeyLoginPage;
    private final String loginSIMAuthAPI = "/api/v1/ext/guest/login-sim-auth";
    private PhoneNumberAuthHelper mPhoneNumberAuthHelper;
    private BaseUIConfig mUIConfig;
    private OneKeyLoginListener oneKeyLoginListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager;", "SERVICE_LIMIT_CODE", "", "TOTAL_TIME_OUT", "CANCEL_LOGIN_CODE", "", "getInstance", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OneKeyLoginManager getInstance() {
            if (OneKeyLoginManager.instance == null) {
                synchronized (OneKeyLoginManager.class) {
                    try {
                        if (OneKeyLoginManager.instance == null) {
                            OneKeyLoginManager.instance = new OneKeyLoginManager();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            OneKeyLoginManager oneKeyLoginManager = OneKeyLoginManager.instance;
            Intrinsics.checkNotNull(oneKeyLoginManager);
            return oneKeyLoginManager;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001c\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$OneKeyLoginListener;", "", "startAuthPageSuccess", "", "goOtherLoginType", "quitLoginPage", "easyLoginSuccess", "loginSimAuth", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "easyLoginFailed", "response", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse;", "showProfileErrorToast", "", "onTokenFailed", "launchedOneKeyLoginPage", "onTokenSuccess", JThirdPlatFormInterface.KEY_TOKEN, "", "onCaptureCallback", "captureParams", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OneKeyLoginListener {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void easyLoginFailed$default(OneKeyLoginListener oneKeyLoginListener, LoginSIMAuthResponse loginSIMAuthResponse, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: easyLoginFailed");
                }
                if ((i & 1) != 0) {
                    loginSIMAuthResponse = null;
                }
                oneKeyLoginListener.easyLoginFailed(loginSIMAuthResponse, z);
            }
        }

        void easyLoginFailed(LoginSIMAuthResponse response, boolean showProfileErrorToast);

        void easyLoginSuccess(LoginSIMAuthResponse.LoginSIMAuth loginSimAuth);

        void goOtherLoginType();

        void onCaptureCallback(String captureParams);

        void onTokenFailed(boolean launchedOneKeyLoginPage);

        void onTokenSuccess(String token);

        void quitLoginPage();

        void startAuthPageSuccess();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.manager.OneKeyLoginManager$callLoginSIMAuthService$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.manager.OneKeyLoginManager$callLoginSIMAuthService$2", f = "OneKeyLoginManager.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProfileEnvironment $environment;
        final /* synthetic */ OAuthApiClient $oAuthApiClient;
        final /* synthetic */ OneKeyLoginBody $oneKeyLoginBody;
        int label;
        final /* synthetic */ OneKeyLoginManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ProfileEnvironment profileEnvironment, OneKeyLoginManager oneKeyLoginManager, OAuthApiClient oAuthApiClient, OneKeyLoginBody oneKeyLoginBody, Continuation continuation) {
            super(2, continuation);
            this.$environment = profileEnvironment;
            this.this$0 = oneKeyLoginManager;
            this.$oAuthApiClient = oAuthApiClient;
            this.$oneKeyLoginBody = oneKeyLoginBody;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$environment, this.this$0, this.$oAuthApiClient, this.$oneKeyLoginBody, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.$oAuthApiClient.post(this.$environment.getProfileServiceBaseUrl() + this.this$0.loginSIMAuthAPI, LoginSIMAuthResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder());
            final OneKeyLoginManager oneKeyLoginManager = this.this$0;
            try {
                return (LoginSIMAuthResponse) requestBuilderWithResponseDecoder.withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.profile_ui.manager.OneKeyLoginManager$callLoginSIMAuthService$2$builder$1
                    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                    public void intercept(Response response) {
                    }

                    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                    public boolean interceptResponse(int statusCode) {
                        oneKeyLoginManager.authServiceLimit = statusCode == 429;
                        return false;
                    }

                    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                    public boolean shouldRetryRequest() {
                        return false;
                    }
                }).withBody(this.$oneKeyLoginBody).acceptsJson().setJsonContentType().execute().getPayload();
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.manager.OneKeyLoginManager$handleLoginAuthCheckSuccess$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.manager.OneKeyLoginManager$handleLoginAuthCheckSuccess$1", f = "OneKeyLoginManager.kt", l = {170}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProfileEnvironment $environment;
        final /* synthetic */ OAuthApiClient $oAuthApiClient;
        final /* synthetic */ OneKeyLoginBody $oneKeyLoginBody;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OAuthApiClient oAuthApiClient, ProfileEnvironment profileEnvironment, OneKeyLoginBody oneKeyLoginBody, Continuation continuation) {
            super(2, continuation);
            this.$oAuthApiClient = oAuthApiClient;
            this.$environment = profileEnvironment;
            this.$oneKeyLoginBody = oneKeyLoginBody;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OneKeyLoginManager.this.new AnonymousClass1(this.$oAuthApiClient, this.$environment, this.$oneKeyLoginBody, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            OneKeyLoginListener oneKeyLoginListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OneKeyLoginManager oneKeyLoginManager = OneKeyLoginManager.this;
                OAuthApiClient oAuthApiClient = this.$oAuthApiClient;
                ProfileEnvironment profileEnvironment = this.$environment;
                OneKeyLoginBody oneKeyLoginBody = this.$oneKeyLoginBody;
                this.label = 1;
                obj = oneKeyLoginManager.callLoginSIMAuthService(oAuthApiClient, profileEnvironment, oneKeyLoginBody, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LoginSIMAuthResponse loginSIMAuthResponse = (LoginSIMAuthResponse) obj;
            if (loginSIMAuthResponse == null || !StringsKt.equals$default(loginSIMAuthResponse.getCode(), "0", false, 2, null) || loginSIMAuthResponse.getData() == null) {
                OneKeyLoginListener oneKeyLoginListener2 = OneKeyLoginManager.this.oneKeyLoginListener;
                if (oneKeyLoginListener2 != null) {
                    oneKeyLoginListener2.easyLoginFailed(loginSIMAuthResponse, true ^ OneKeyLoginManager.this.authServiceLimit);
                }
                OneKeyLoginManager.this.authServiceLimit = false;
                OneKeyLoginManager.this.quitOneKeyLoginPage();
            } else {
                LoginSIMAuthResponse.LoginSIMAuth data = loginSIMAuthResponse.getData();
                if (data != null && (oneKeyLoginListener = OneKeyLoginManager.this.oneKeyLoginListener) != null) {
                    oneKeyLoginListener.easyLoginSuccess(data);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object callLoginSIMAuthService(OAuthApiClient oAuthApiClient, ProfileEnvironment profileEnvironment, OneKeyLoginBody oneKeyLoginBody, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(profileEnvironment, this, oAuthApiClient, oneKeyLoginBody, null), continuation);
    }

    public final void captureCallback(String captureParams) {
        OneKeyLoginListener oneKeyLoginListener = this.oneKeyLoginListener;
        if (oneKeyLoginListener != null) {
            oneKeyLoginListener.onCaptureCallback(captureParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleLoginAuthCheckSuccess(FragmentActivity fragmentActivity, OAuthApiClient oAuthApiClient, ProfileEnvironment environment, String businessCode, String simAuthCode, String captureParams) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        String string = SharedPreferenceUtility.getString(fragmentActivity, JPushConstant.DEVICE_ID, "");
        String str = (businessCode == null || businessCode.length() == 0) ? "API_GW" : businessCode;
        Boolean bool = Boolean.TRUE;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new AnonymousClass1(oAuthApiClient, environment, new OneKeyLoginBody("SHDR_APP_Android", str, bool, string, ProfileUIUtil.INSTANCE.getMarketName(), Build.BRAND, Build.VERSION.RELEASE, bool, simAuthCode, captureParams), null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void oneKeyLogin(FragmentActivity context, ACPUtils acpUtils, String secretInfo, final OneKeyLoginListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.oneKeyLoginListener = listener;
        PhoneNumberAuthHelper phoneNumberAuthHelper = PhoneNumberAuthHelper.getInstance(context, new TokenResultListener() { // from class: com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.oneKeyLogin.1
            @Override // com.mobile.auth.gatewayauth.TokenResultListener
            public void onTokenFailed(String failedJson) {
                if (failedJson == null || failedJson.length() == 0) {
                    OneKeyLoginListener oneKeyLoginListener = OneKeyLoginManager.this.oneKeyLoginListener;
                    if (oneKeyLoginListener != null) {
                        oneKeyLoginListener.goOtherLoginType();
                    }
                    OneKeyLoginManager.this.quitOneKeyLoginPage();
                    return;
                }
                try {
                    if (Intrinsics.areEqual("700001", new JSONObject(failedJson).getString("code"))) {
                        OneKeyLoginListener oneKeyLoginListener2 = OneKeyLoginManager.this.oneKeyLoginListener;
                        if (oneKeyLoginListener2 != null) {
                            oneKeyLoginListener2.goOtherLoginType();
                        }
                    } else {
                        OneKeyLoginListener oneKeyLoginListener3 = OneKeyLoginManager.this.oneKeyLoginListener;
                        if (oneKeyLoginListener3 != null) {
                            oneKeyLoginListener3.onTokenFailed(OneKeyLoginManager.this.launchedOneKeyLoginPage);
                        }
                        OneKeyLoginManager.this.launchedOneKeyLoginPage = false;
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e);
                    OneKeyLoginListener oneKeyLoginListener4 = OneKeyLoginManager.this.oneKeyLoginListener;
                    if (oneKeyLoginListener4 != null) {
                        oneKeyLoginListener4.goOtherLoginType();
                    }
                }
                OneKeyLoginManager.this.quitOneKeyLoginPage();
            }

            @Override // com.mobile.auth.gatewayauth.TokenResultListener
            public void onTokenSuccess(String s) {
                try {
                    TokenRet tokenRetFromJson = TokenRet.fromJson(s);
                    if (Intrinsics.areEqual("600000", tokenRetFromJson.getCode())) {
                        PhoneNumberAuthHelper phoneNumberAuthHelper2 = OneKeyLoginManager.this.mPhoneNumberAuthHelper;
                        if (phoneNumberAuthHelper2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
                            phoneNumberAuthHelper2 = null;
                        }
                        phoneNumberAuthHelper2.hideLoginLoading();
                        listener.onTokenSuccess(tokenRetFromJson.getToken());
                        return;
                    }
                    if (!Intrinsics.areEqual(ResultCode.CODE_START_AUTHPAGE_SUCCESS, tokenRetFromJson.getCode())) {
                        OneKeyLoginManager.this.quitOneKeyLoginPage();
                        OneKeyLoginListener oneKeyLoginListener = OneKeyLoginManager.this.oneKeyLoginListener;
                        if (oneKeyLoginListener != null) {
                            oneKeyLoginListener.goOtherLoginType();
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(ResultCode.CODE_START_AUTHPAGE_SUCCESS, tokenRetFromJson.getCode())) {
                        OneKeyLoginManager.this.launchedOneKeyLoginPage = true;
                        OneKeyLoginListener oneKeyLoginListener2 = OneKeyLoginManager.this.oneKeyLoginListener;
                        if (oneKeyLoginListener2 != null) {
                            oneKeyLoginListener2.startAuthPageSuccess();
                        }
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                    OneKeyLoginManager.this.quitOneKeyLoginPage();
                    OneKeyLoginListener oneKeyLoginListener3 = OneKeyLoginManager.this.oneKeyLoginListener;
                    if (oneKeyLoginListener3 != null) {
                        oneKeyLoginListener3.goOtherLoginType();
                    }
                }
            }
        });
        this.mPhoneNumberAuthHelper = phoneNumberAuthHelper;
        BaseUIConfig.Companion companion = BaseUIConfig.INSTANCE;
        BaseUIConfig baseUIConfig = null;
        if (phoneNumberAuthHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
            phoneNumberAuthHelper = null;
        }
        this.mUIConfig = companion.init(context, acpUtils, phoneNumberAuthHelper, listener);
        PhoneNumberAuthHelper phoneNumberAuthHelper2 = this.mPhoneNumberAuthHelper;
        if (phoneNumberAuthHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
            phoneNumberAuthHelper2 = null;
        }
        phoneNumberAuthHelper2.checkEnvAvailable();
        BaseUIConfig baseUIConfig2 = this.mUIConfig;
        if (baseUIConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUIConfig");
        } else {
            baseUIConfig = baseUIConfig2;
        }
        baseUIConfig.configAuthPage();
        phoneNumberAuthHelper2.userControlAuthPageCancel();
        phoneNumberAuthHelper2.setAuthPageUseDayLight(false);
        phoneNumberAuthHelper2.keepAuthPageLandscapeFullSreen(true);
        phoneNumberAuthHelper2.getReporter().setLoggerEnable(false);
        phoneNumberAuthHelper2.setAuthSDKInfo(secretInfo);
        phoneNumberAuthHelper2.getLoginToken(context, 5000);
    }

    public final void quitOneKeyLoginPage() {
        PhoneNumberAuthHelper phoneNumberAuthHelper = this.mPhoneNumberAuthHelper;
        if (phoneNumberAuthHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
            phoneNumberAuthHelper = null;
        }
        phoneNumberAuthHelper.hideLoginLoading();
        PhoneNumberAuthHelper phoneNumberAuthHelper2 = this.mPhoneNumberAuthHelper;
        if (phoneNumberAuthHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
            phoneNumberAuthHelper2 = null;
        }
        phoneNumberAuthHelper2.quitLoginPage();
        PhoneNumberAuthHelper phoneNumberAuthHelper3 = this.mPhoneNumberAuthHelper;
        if (phoneNumberAuthHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberAuthHelper");
            phoneNumberAuthHelper3 = null;
        }
        phoneNumberAuthHelper3.setAuthListener(null);
    }

    public final void resetLaunchedOneKeyLoginPageStatus() {
        this.launchedOneKeyLoginPage = false;
    }
}
