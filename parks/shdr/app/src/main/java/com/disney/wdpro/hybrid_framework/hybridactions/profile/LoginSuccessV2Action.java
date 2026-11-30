package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.UserLoginData;
import com.disney.wdpro.hybrid_framework.model.UserLoginModel;
import com.disney.wdpro.hybrid_framework.model.UserLoginResponse;
import com.disney.wdpro.hybrid_framework.model.UserLoginResponseData;
import com.disney.wdpro.hybrid_framework.model.UserLoginToken;
import com.disney.wdpro.hybrid_framework.model.UserProfileData;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/LoginSuccessV2Action;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoginSuccessV2Action implements HybridAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/LoginSuccessV2Action$Companion;", "", "<init>", "()V", "initUserProfileModel", "Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "userLoginModel", "Lcom/disney/wdpro/hybrid_framework/model/UserLoginModel;", "getLoginResponseJsonString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getLoginResponseJsonString(UserLoginModel userLoginModel) {
            UserLoginResponse userLoginResponse = new UserLoginResponse(null, 1, null);
            userLoginResponse.setData(new UserLoginResponseData(null, null, 3, null));
            UserLoginResponseData data = userLoginResponse.getData();
            if (data != null) {
                UserLoginData data2 = userLoginModel.getData();
                data.setToken(data2 != null ? data2.getToken() : null);
            }
            UserProfileData userProfileData = new UserProfileData(null, 1, null);
            UserLoginData data3 = userLoginModel.getData();
            userProfileData.setSwid(data3 != null ? data3.getSwid() : null);
            UserLoginResponseData data4 = userLoginResponse.getData();
            if (data4 != null) {
                data4.setProfile(userProfileData);
            }
            String json = new Gson().toJson(userLoginResponse);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final UserProfileModel initUserProfileModel(UserLoginModel userLoginModel) {
            Integer ttl;
            Integer refreshTtl;
            UserProfileModel userProfileModel = new UserProfileModel(null, null, null, null, 0, 0, null, false, null, null, null, false, 1871, null);
            UserLoginData data = userLoginModel.getData();
            if (data != null) {
                UserLoginToken token = data.getToken();
                userProfileModel.setRefreshTtl((token == null || (refreshTtl = token.getRefreshTtl()) == null) ? 0 : refreshTtl.intValue());
                UserLoginToken token2 = data.getToken();
                userProfileModel.setTtl((token2 == null || (ttl = token2.getTtl()) == null) ? 0 : ttl.intValue());
                userProfileModel.setMember(data.isMember());
                Boolean keepLoginPage = data.getKeepLoginPage();
                userProfileModel.setRegisterCoupon(keepLoginPage != null ? keepLoginPage.booleanValue() : false);
            }
            return userProfileModel;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        UserLoginModel userLoginModel = (UserLoginModel) new Gson().fromJson(data, UserLoginModel.class);
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(userLoginModel);
        UserProfileModel userProfileModelInitUserProfileModel = companion.initUserProfileModel(userLoginModel);
        if (listener != null) {
            listener.loginSuccessV2((LoginResponse) new Gson().fromJson(companion.getLoginResponseJsonString(userLoginModel), LoginResponse.class), userProfileModelInitUserProfileModel);
        }
        if (listener != null) {
            listener.addToFunctions(HybridActionConstants.ACTION_LOGIN_SUCCESS_V2, function);
        }
    }
}
