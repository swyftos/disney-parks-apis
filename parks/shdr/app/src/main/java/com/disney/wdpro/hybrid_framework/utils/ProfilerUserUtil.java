package com.disney.wdpro.hybrid_framework.utils;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.UserLoginResponse;
import com.disney.wdpro.hybrid_framework.model.UserLoginResponseData;
import com.disney.wdpro.hybrid_framework.model.UserLoginToken;
import com.disney.wdpro.hybrid_framework.model.UserProfileData;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.EasyLoginUserInfo;
import com.disney.wdpro.hybrid_framework.model.response.GetLoginInfoResponse;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.google.gson.Gson;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017J<\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017J<\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017J\u0016\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015J5\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J \u0010,\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020!H\u0002J'\u0010/\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0002\u00100J.\u00101\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\f\u00102\u001a\b\u0018\u000103R\u000204H\u0002J\u0010\u00105\u001a\u0002062\u0006\u0010\u001f\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/utils/ProfilerUserUtil;", "", "<init>", "()V", "EASY_LOGIN_SAVE_USER_INFO_KEY", "", "oneKeyLoginSaveUserInfo", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "loginAccountManager", "Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "zootopiaProvider", "Lcom/disney/wdpro/hybrid_framework/di/HybridZootopiaProvider;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "loginSimAuth", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "onSaveSuccess", "Lkotlin/Function0;", "updateUserTokenInfo", "saveUserTokenSuccess", "updateUserInfo", "saveUserInfoSuccess", "easyLoginSaveInfo", "context", "Landroid/content/Context;", "loginSIMAuth", "buildUserProfileModel", "Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "refreshTtl", "", HybridWebViewActivity.SP_TTL, "isMember", "", "registerDuringLogin", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "buildLoginResponse", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "getLoginResponseJsonString", "saveTokenInfo", "loginResponse", "userProfileModel", "onLoginResponseEvent", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;Ljava/lang/Boolean;)V", "onUserBaseInfo", ConfigurationName.PING_PAYLOAD, "Lcom/disney/wdpro/service/model/UserBaseInfoResponse$UserBaseInfoData;", "Lcom/disney/wdpro/service/model/UserBaseInfoResponse;", "buildGetLoginInfoResponse", "Lcom/disney/wdpro/hybrid_framework/model/response/GetLoginInfoResponse;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProfilerUserUtil {
    public static final String EASY_LOGIN_SAVE_USER_INFO_KEY = "easy_login_save_user_info_key";
    public static final ProfilerUserUtil INSTANCE = new ProfilerUserUtil();

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserInfo$1", f = "ProfilerUserUtil.kt", l = {105}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AuthenticationManager $authenticationManager;
        final /* synthetic */ LoginAccountManager $loginAccountManager;
        final /* synthetic */ ProfileManager $profileManager;
        final /* synthetic */ Function0 $saveUserInfoSuccess;
        final /* synthetic */ UserApiClient $userApiClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LoginAccountManager loginAccountManager, ProfileManager profileManager, AuthenticationManager authenticationManager, Function0 function0, UserApiClient userApiClient, Continuation continuation) {
            super(2, continuation);
            this.$loginAccountManager = loginAccountManager;
            this.$profileManager = profileManager;
            this.$authenticationManager = authenticationManager;
            this.$saveUserInfoSuccess = function0;
            this.$userApiClient = userApiClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$loginAccountManager, this.$profileManager, this.$authenticationManager, this.$saveUserInfoSuccess, this.$userApiClient, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1 profilerUserUtil$updateUserInfo$1$userBaseInfoData$1 = new ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1(this.$userApiClient, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, profilerUserUtil$updateUserInfo$1$userBaseInfoData$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProfilerUserUtil.INSTANCE.onUserBaseInfo(this.$loginAccountManager, this.$profileManager, this.$authenticationManager, (UserBaseInfoResponse.UserBaseInfoData) obj);
            this.$saveUserInfoSuccess.mo3339invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserTokenInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserTokenInfo$1", f = "ProfilerUserUtil.kt", l = {91}, m = "invokeSuspend")
    static final class C03731 extends SuspendLambda implements Function2 {
        final /* synthetic */ AuthenticationManager $authenticationManager;
        final /* synthetic */ FragmentActivity $fragmentActivity;
        final /* synthetic */ LoginAccountManager $loginAccountManager;
        final /* synthetic */ LoginResponse $loginResponse;
        final /* synthetic */ Function0 $saveUserTokenSuccess;
        final /* synthetic */ UserProfileModel $userProfileModel;
        final /* synthetic */ HybridZootopiaProvider $zootopiaProvider;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserTokenInfo$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserTokenInfo$1$1", f = "ProfilerUserUtil.kt", l = {}, m = "invokeSuspend")
        static final class C01511 extends SuspendLambda implements Function2 {
            final /* synthetic */ AuthenticationManager $authenticationManager;
            final /* synthetic */ LoginResponse $loginResponse;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01511(AuthenticationManager authenticationManager, LoginResponse loginResponse, Continuation continuation) {
                super(2, continuation);
                this.$authenticationManager = authenticationManager;
                this.$loginResponse = loginResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01511(this.$authenticationManager, this.$loginResponse, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C01511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$authenticationManager.storeCredentials(this.$loginResponse);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03731(FragmentActivity fragmentActivity, LoginAccountManager loginAccountManager, UserProfileModel userProfileModel, HybridZootopiaProvider hybridZootopiaProvider, Function0 function0, AuthenticationManager authenticationManager, LoginResponse loginResponse, Continuation continuation) {
            super(2, continuation);
            this.$fragmentActivity = fragmentActivity;
            this.$loginAccountManager = loginAccountManager;
            this.$userProfileModel = userProfileModel;
            this.$zootopiaProvider = hybridZootopiaProvider;
            this.$saveUserTokenSuccess = function0;
            this.$authenticationManager = authenticationManager;
            this.$loginResponse = loginResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C03731(this.$fragmentActivity, this.$loginAccountManager, this.$userProfileModel, this.$zootopiaProvider, this.$saveUserTokenSuccess, this.$authenticationManager, this.$loginResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C01511 c01511 = new C01511(this.$authenticationManager, this.$loginResponse, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c01511, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProfilerUserUtil.INSTANCE.onLoginResponseEvent(this.$fragmentActivity, this.$loginAccountManager, this.$userProfileModel.isMember());
            this.$zootopiaProvider.loginSuccess();
            this.$saveUserTokenSuccess.mo3339invoke();
            return Unit.INSTANCE;
        }
    }

    private ProfilerUserUtil() {
    }

    private final GetLoginInfoResponse buildGetLoginInfoResponse(LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth) {
        GetLoginInfoResponse getLoginInfoResponse = new GetLoginInfoResponse(new EasyLoginUserInfo(Boolean.valueOf(loginSIMAuth.isMember()), Boolean.valueOf(loginSIMAuth.getCountrySet()), Boolean.valueOf(loginSIMAuth.getDateOfBirthSet()), loginSIMAuth.getSwid(), loginSIMAuth.getCouponData()));
        getLoginInfoResponse.setResultCode(0);
        getLoginInfoResponse.setMessage("");
        return getLoginInfoResponse;
    }

    private final LoginResponse buildLoginResponse(LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth) {
        Object objFromJson = new Gson().fromJson(getLoginResponseJsonString(loginSIMAuth), LoginResponse.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (LoginResponse) objFromJson;
    }

    private final UserProfileModel buildUserProfileModel(Integer refreshTtl, Integer ttl, Boolean isMember, Boolean registerDuringLogin) {
        UserProfileModel userProfileModel = new UserProfileModel(null, null, null, null, 0, 0, null, false, null, null, null, false, 1871, null);
        userProfileModel.setRefreshTtl(refreshTtl != null ? refreshTtl.intValue() : 0);
        userProfileModel.setTtl(ttl != null ? ttl.intValue() : 0);
        userProfileModel.setMember(isMember);
        userProfileModel.setRegisterCoupon(registerDuringLogin != null ? registerDuringLogin.booleanValue() : false);
        return userProfileModel;
    }

    private final String getLoginResponseJsonString(LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth) {
        UserLoginResponse userLoginResponse = new UserLoginResponse(null, 1, null);
        userLoginResponse.setData(new UserLoginResponseData(null, null, 3, null));
        UserLoginToken userLoginToken = new UserLoginToken(null, null, null, null, 15, null);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token = loginSIMAuth.getToken();
        userLoginToken.setRefreshTtl(token != null ? Integer.valueOf(token.getTtl()) : null);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token2 = loginSIMAuth.getToken();
        userLoginToken.setTtl(token2 != null ? Integer.valueOf(token2.getTtl()) : null);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token3 = loginSIMAuth.getToken();
        userLoginToken.setAccessToken(token3 != null ? token3.getAccessToken() : null);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token4 = loginSIMAuth.getToken();
        userLoginToken.setRefreshToken(token4 != null ? token4.getRefreshToken() : null);
        UserLoginResponseData data = userLoginResponse.getData();
        if (data != null) {
            data.setToken(userLoginToken);
        }
        UserProfileData userProfileData = new UserProfileData(null, 1, null);
        userProfileData.setSwid(loginSIMAuth.getSwid());
        UserLoginResponseData data2 = userLoginResponse.getData();
        if (data2 != null) {
            data2.setProfile(userProfileData);
        }
        String json = new Gson().toJson(userLoginResponse);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onLoginResponseEvent(FragmentActivity fragmentActivity, LoginAccountManager loginAccountManager, Boolean isMember) {
        loginAccountManager.updateMemberStatus(isMember);
        SharedPreferenceUtility.putBoolean(fragmentActivity, HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGIN, true);
        SharedPreferenceUtility.putBoolean(fragmentActivity, HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGOUT, false);
        SharedPreferenceUtility.putBoolean(fragmentActivity, HybridActionConstants.CLEAR_DATA_STATUS, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserBaseInfo(LoginAccountManager loginAccountManager, ProfileManager profileManager, AuthenticationManager authenticationManager, UserBaseInfoResponse.UserBaseInfoData payload) {
        if (payload == null) {
            return;
        }
        String mobile = payload.getMobile();
        String areaNumber = payload.getAreaNumber();
        loginAccountManager.updateIsoCountryCode2(payload.getMobileCountryISO2());
        loginAccountManager.updateCountryCode(payload.getMobileCountryISO2());
        loginAccountManager.updatePhoneNumber(payload.getMobile());
        loginAccountManager.updatePhoneNumberPrefix(areaNumber);
        loginAccountManager.updateFirstName(payload.getFirstName());
        loginAccountManager.updateLastName(payload.getLastName());
        loginAccountManager.updateRecommendToggleStatus(Boolean.valueOf(payload.isPersonalizedOptIn()));
        loginAccountManager.updateShdrMktOptInStatus(Integer.valueOf(payload.getShdrMktOptIn()));
        loginAccountManager.updateShdrMktFamilyOptInStatus(Integer.valueOf(payload.getShdrMktFamilyOptIn()));
        loginAccountManager.updateDateOfBirth(payload.getDateOfBirth());
        profileManager.bindDeviceWithProfile(authenticationManager.getUserSwid(), mobile, areaNumber, payload.getEmail(), "login");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit oneKeyLoginSaveUserInfo$lambda$1(FragmentActivity fragmentActivity, LoginAccountManager loginAccountManager, AuthenticationManager authenticationManager, UserApiClient userApiClient, ProfileManager profileManager, final Function0 function0) {
        INSTANCE.updateUserInfo(fragmentActivity, loginAccountManager, authenticationManager, userApiClient, profileManager, new Function0() { // from class: com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ProfilerUserUtil.oneKeyLoginSaveUserInfo$lambda$1$lambda$0(function0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit oneKeyLoginSaveUserInfo$lambda$1$lambda$0(Function0 function0) {
        function0.mo3339invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void saveTokenInfo(FragmentActivity fragmentActivity, LoginResponse loginResponse, UserProfileModel userProfileModel) {
        SharedPreferenceUtility.putLong(fragmentActivity, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, System.currentTimeMillis());
        SharedPreferenceUtility.putInt(fragmentActivity, HybridWebViewActivity.SP_REFRESH_TTL, userProfileModel.getRefreshTtl());
        SharedPreferenceUtility.putInt(fragmentActivity, HybridWebViewActivity.SP_TTL, userProfileModel.getTtl());
        SharedPreferenceUtility.putString(fragmentActivity, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, loginResponse.getAccessToken());
        loginResponse.setSaveInfoStatus(userProfileModel.isSaveUserInfo());
    }

    public final void easyLoginSaveInfo(Context context, LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loginSIMAuth, "loginSIMAuth");
        SharedPreferenceUtility.putObject(context, EASY_LOGIN_SAVE_USER_INFO_KEY, buildGetLoginInfoResponse(loginSIMAuth), GetLoginInfoResponse.class);
    }

    public final void oneKeyLoginSaveUserInfo(final FragmentActivity fragmentActivity, final LoginAccountManager loginAccountManager, final AuthenticationManager authenticationManager, HybridZootopiaProvider zootopiaProvider, final UserApiClient userApiClient, final ProfileManager profileManager, LoginSIMAuthResponse.LoginSIMAuth loginSimAuth, final Function0 onSaveSuccess) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(loginAccountManager, "loginAccountManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(zootopiaProvider, "zootopiaProvider");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(loginSimAuth, "loginSimAuth");
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        LoginResponse loginResponseBuildLoginResponse = buildLoginResponse(loginSimAuth);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token = loginSimAuth.getToken();
        Integer numValueOf = token != null ? Integer.valueOf(token.getRefreshTtl()) : null;
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token2 = loginSimAuth.getToken();
        saveTokenInfo(fragmentActivity, loginResponseBuildLoginResponse, buildUserProfileModel(numValueOf, token2 != null ? Integer.valueOf(token2.getTtl()) : null, Boolean.valueOf(loginSimAuth.isMember()), Boolean.valueOf(loginSimAuth.getRegisterDuringLogin())));
        updateUserTokenInfo(fragmentActivity, loginAccountManager, authenticationManager, zootopiaProvider, loginSimAuth, new Function0() { // from class: com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ProfilerUserUtil.oneKeyLoginSaveUserInfo$lambda$1(fragmentActivity, loginAccountManager, authenticationManager, userApiClient, profileManager, onSaveSuccess);
            }
        });
    }

    public final void updateUserInfo(FragmentActivity fragmentActivity, LoginAccountManager loginAccountManager, AuthenticationManager authenticationManager, UserApiClient userApiClient, ProfileManager profileManager, Function0 saveUserInfoSuccess) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(loginAccountManager, "loginAccountManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(saveUserInfoSuccess, "saveUserInfoSuccess");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new AnonymousClass1(loginAccountManager, profileManager, authenticationManager, saveUserInfoSuccess, userApiClient, null), 3, null);
    }

    public final void updateUserTokenInfo(FragmentActivity fragmentActivity, LoginAccountManager loginAccountManager, AuthenticationManager authenticationManager, HybridZootopiaProvider zootopiaProvider, LoginSIMAuthResponse.LoginSIMAuth loginSimAuth, Function0 saveUserTokenSuccess) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(loginAccountManager, "loginAccountManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(zootopiaProvider, "zootopiaProvider");
        Intrinsics.checkNotNullParameter(loginSimAuth, "loginSimAuth");
        Intrinsics.checkNotNullParameter(saveUserTokenSuccess, "saveUserTokenSuccess");
        LoginResponse loginResponseBuildLoginResponse = buildLoginResponse(loginSimAuth);
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token = loginSimAuth.getToken();
        Integer numValueOf = token != null ? Integer.valueOf(token.getRefreshTtl()) : null;
        LoginSIMAuthResponse.LoginSIMAuth.TokenInfo token2 = loginSimAuth.getToken();
        UserProfileModel userProfileModelBuildUserProfileModel = buildUserProfileModel(numValueOf, token2 != null ? Integer.valueOf(token2.getTtl()) : null, Boolean.valueOf(loginSimAuth.isMember()), Boolean.valueOf(loginSimAuth.getRegisterDuringLogin()));
        saveTokenInfo(fragmentActivity, loginResponseBuildLoginResponse, userProfileModelBuildUserProfileModel);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new C03731(fragmentActivity, loginAccountManager, userProfileModelBuildUserProfileModel, zootopiaProvider, saveUserTokenSuccess, authenticationManager, loginResponseBuildLoginResponse, null), 3, null);
    }
}
