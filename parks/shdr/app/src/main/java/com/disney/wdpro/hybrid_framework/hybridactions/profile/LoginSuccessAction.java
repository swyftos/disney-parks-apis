package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/LoginSuccessAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoginSuccessAction implements HybridAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/LoginSuccessAction$Companion;", "", "<init>", "()V", "getUserProfileModel", "Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", "data", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserProfileModel getUserProfileModel(String data) {
            UserProfileModel userProfileModel = null;
            try {
                Intrinsics.checkNotNull(data);
                String string = new JSONObject(data).getJSONObject("data").getJSONObject(FacialPassConstants.KEY_REQUEST_PROFILE).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                int i = new JSONObject(data).getJSONObject("data").getJSONObject(JThirdPlatFormInterface.KEY_TOKEN).getInt("refreshTtl");
                int i2 = new JSONObject(data).getJSONObject("data").getJSONObject(JThirdPlatFormInterface.KEY_TOKEN).getInt(HybridWebViewActivity.SP_TTL);
                UserProfileModel userProfileModel2 = (UserProfileModel) new Gson().fromJson(string, UserProfileModel.class);
                try {
                    userProfileModel2.setRefreshTtl(i);
                    userProfileModel2.setTtl(i2);
                    return userProfileModel2;
                } catch (Exception e) {
                    e = e;
                    userProfileModel = userProfileModel2;
                    ExceptionHandler.normal(e);
                    return userProfileModel;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        UserProfileModel userProfileModel = INSTANCE.getUserProfileModel(data);
        if (listener != null) {
            listener.loginSuccess((LoginResponse) new Gson().fromJson(data, LoginResponse.class), userProfileModel);
        }
        if (listener != null) {
            listener.addToFunctions(HybridActionConstants.ACTION_LOGIN_SUCCESS, function);
        }
    }
}
