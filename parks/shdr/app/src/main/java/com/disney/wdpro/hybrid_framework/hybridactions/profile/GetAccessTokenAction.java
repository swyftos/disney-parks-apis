package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import androidx.lifecycle.LifecycleObserver;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.GetAccessTokenModel;
import com.disney.wdpro.hybrid_framework.model.response.GetPrivateTokenResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.google.gson.Gson;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetAccessTokenAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "Landroidx/lifecycle/LifecycleObserver;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "hybridWebViewManager", "Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewManager;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewManager;)V", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "getHybridWebViewManager", "()Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewManager;", "setHybridWebViewManager", "(Lcom/disney/wdpro/hybrid_framework/ui/manager/HybridWebViewManager;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetAccessTokenAction implements HybridAction, LifecycleObserver {
    private AuthenticationManager authenticationManager;
    private HybridWebViewManager hybridWebViewManager;
    private final CoroutineScope scope;

    @Inject
    public GetAccessTokenAction(AuthenticationManager authenticationManager, HybridWebViewManager hybridWebViewManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(hybridWebViewManager, "hybridWebViewManager");
        this.authenticationManager = authenticationManager;
        this.hybridWebViewManager = hybridWebViewManager;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
    }

    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    public final HybridWebViewManager getHybridWebViewManager() {
        return this.hybridWebViewManager;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        if (listener != null) {
            GetAccessTokenModel getAccessTokenModel = (GetAccessTokenModel) new Gson().fromJson(data, GetAccessTokenModel.class);
            if (this.authenticationManager.isUserAuthenticated()) {
                listener.transferAccessTokenModel(getAccessTokenModel);
                this.authenticationManager.invalidateAuthToken("com.disney.wdpro.android.mdx.guest");
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new GetAccessTokenAction$onAction$1$2(this, getAccessTokenModel, listener, function, null), 3, null);
                return;
            }
            Boolean goLoginPage = getAccessTokenModel.getGoLoginPage();
            if (goLoginPage != null) {
                if (goLoginPage.booleanValue()) {
                    listener.addToFunctions(HybridActionConstants.ACTION_GET_ACCESS_TOKEN, function);
                    if (HybridLoginManager.INSTANCE.isLogoutReminderShow()) {
                        return;
                    }
                    listener.navigateToLoginPageWithBusinessCode("", getAccessTokenModel.getBusinessCode());
                    return;
                }
                GetPrivateTokenResponse getPrivateTokenResponse = new GetPrivateTokenResponse("");
                getPrivateTokenResponse.setResultCode(1001);
                if (function != null) {
                    function.onCallBack(new Gson().toJson(getPrivateTokenResponse));
                }
            }
        }
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setHybridWebViewManager(HybridWebViewManager hybridWebViewManager) {
        Intrinsics.checkNotNullParameter(hybridWebViewManager, "<set-?>");
        this.hybridWebViewManager = hybridWebViewManager;
    }
}
