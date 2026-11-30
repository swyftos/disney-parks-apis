package com.disney.wdpro.hybrid_framework.ui.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.bridge.BridgeHandler;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebView;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.bridge.DefaultHandler;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.payment.ReturnBackHybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.payment.ReturnToMerchantHybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.GetDynamicClientIdAction;
import com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart.NavigationToMyPlanAction;
import com.disney.wdpro.hybrid_framework.model.CaptchaData;
import com.disney.wdpro.hybrid_framework.model.GetAccessTokenModel;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.OpenWXMiniProgramModel;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.ShareEnableResponse;
import com.disney.wdpro.hybrid_framework.model.response.ShareResponse;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.fort.andjni.JniLib0;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u0012\u0010$\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010%\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010&\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\fH\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u001aH\u0016J\u0012\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00100\u001a\u00020\f2\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\u001aH\u0016J\u0010\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\u001aH\u0016J\u0010\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020\u001aH\u0016J\u0012\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0012\u0010=\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u00020@H\u0016J\u001c\u0010A\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010B\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010C\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\u001c\u0010H\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\u0010\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\u0007H\u0016J\b\u0010K\u001a\u00020\fH\u0016J\b\u0010L\u001a\u00020\fH\u0016J\u0012\u0010M\u001a\u00020\f2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u001a\u0010P\u001a\u00020\f2\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u001aH\u0016J\u0012\u0010S\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010U\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010VH\u0016J\u0012\u0010W\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u00010YH\u0016J\b\u0010Z\u001a\u00020\fH\u0016J\u0010\u0010[\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\u001aH\u0016J\b\u0010]\u001a\u00020\fH\u0016J\u0010\u0010^\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010_\u001a\u00020\fH\u0016J\b\u0010`\u001a\u00020\fH\u0016J\u001c\u0010a\u001a\u00020\f2\b\u0010b\u001a\u0004\u0018\u00010\u00072\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0012\u0010c\u001a\u00020\f2\b\u0010b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010d\u001a\u00020\u0007H\u0016J\u0012\u0010e\u001a\u00020\f2\b\u0010b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010f\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J\u0012\u0010i\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010jH\u0016J\u0012\u0010k\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010jH\u0016J\u0012\u0010m\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010nH\u0016J\b\u0010o\u001a\u00020\fH\u0002J\b\u0010p\u001a\u00020\fH\u0002RP\u0010\u0005\u001aB\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t \b* \u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006q"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/activity/WebPaymentHybridActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/activity/WebPaymentActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "<init>", "()V", "actionHashMap", "Ljava/util/HashMap;", "", "kotlin.jvm.PlatformType", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "Ljava/util/HashMap;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", HybridActionConstants.ACTION_RETURN_TO_MERCHANT, HybridActionConstants.ACTION_RETURN_BACK, "navigateLandingToSmed", "modelJson", "navigatePartyToSmed", "memberModels", "navigatePartyToDSP", HybridActionConstants.ACTION_NAVIGATION_H5_TO_PASS_ACTIVE, "confirmationId", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "webNeedsDismiss", "", HybridActionConstants.ACTION_NAVIGATION_H5_TO_OPT_IN_OR_OUT, "navigateToWXMiniProgramPage", "model", "Lcom/disney/wdpro/hybrid_framework/model/OpenWXMiniProgramModel;", HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_TICKET_LINKING, "data", HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_SHARE_PAGE, "shareData", HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_MAILBOX, HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_AR_CAMERA, HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_AR_GAME, "dataIntegration", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetDynamicClientIdAction$DynamicClientData;", "transferAccessTokenModel", "accessTokenModel", "Lcom/disney/wdpro/hybrid_framework/model/GetAccessTokenModel;", "showAccessibilityPopup", "setMediaPlaybackRequiresUserGestureStatus", "status", HybridActionConstants.ACTION_NAVIGATION_TO_IDENTITY_SCAN, "documentType", "checkIncognitoMode", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", HybridActionConstants.ACTION_SAVE_IMAGE, "url", "changeHomeTabShowStatus", "isShow", "changeCloseButtonStatus", "hidden", "changeShareButtonStatus", "handleShareResponse", "shareResponse", "Lcom/disney/wdpro/hybrid_framework/model/response/ShareResponse;", "handleShareEnableResponse", "Lcom/disney/wdpro/hybrid_framework/model/response/ShareEnableResponse;", "getHybridActivity", "Landroidx/fragment/app/FragmentActivity;", "navigateToLoginPageWithBusinessCode", "businessCode", HybridActionConstants.ACTION_LOGIN_SUCCESS, "response", "Lcom/disney/wdpro/httpclient/authentication/model/LoginResponse;", "userProfileModel", "Lcom/disney/wdpro/hybrid_framework/model/UserProfileModel;", HybridActionConstants.ACTION_LOGIN_SUCCESS_V2, "saveUserSwid", "swId", HybridActionConstants.ACTION_LOGOUT_SUCCESS, HybridActionConstants.ACTION_SIGN_OUT, "navigateToPayPage", "hybridPaymentModel", "Lcom/disney/wdpro/hybrid_framework/model/HybridPaymentModel;", "navigateToMyPlanPage", "type", "isForceUpgrade", "showToast", "message", "setMyPlanModel", "Lcom/disney/wdpro/hybrid_framework/hybridactions/shoppingcart/NavigationToMyPlanAction$NavigationToMyPlanModel;", HybridActionConstants.ACTION_SET_PRODUCT_INFO, "productInfo", "Lcom/disney/wdpro/hybrid_framework/model/ProductInfoModel;", "setIsCheckout", "closeActivity", "isTopHybridView", "navigateToDashboard", "navigateToScanView", "getProfileContactResponse", "getIsInLand", "addToFunctions", ConfigurationName.KEY, "removeToFunctions", "getForceUpgradeUrl", HybridActionConstants.ACTION_BRIDGE_IS_READY, "navigateToMapPage", "showMapViewModel", "Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel;", "handleCompleteInfoH5Callback", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "handleEasyLoginInfo", "hybridResponse", "handleCaptchaInfo", "Lcom/disney/wdpro/hybrid_framework/model/CaptchaData;", "initActionHashMap", "initWebview", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebPaymentHybridActivity extends WebPaymentActivity implements HybridListener {
    private HashMap<String, HybridAction> actionHashMap = Maps.newHashMap();

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentHybridActivity$initWebview$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J0\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\u0018\u0010\u0015\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u0016"}, d2 = {"com/disney/wdpro/hybrid_framework/ui/activity/WebPaymentHybridActivity$initWebview$1", "Landroid/webkit/WebChromeClient;", "onJsAlert", "", "view", "Landroid/webkit/WebView;", "url", "", "message", "result", "Landroid/webkit/JsResult;", "onJsConfirm", "onJsPrompt", "defaultValue", "Landroid/webkit/JsPromptResult;", "onShowCustomView", "", "Landroid/view/View;", "callback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onHideCustomView", "showNativeDialog", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 extends WebChromeClient {
        AnonymousClass1() {
        }

        private final void showNativeDialog(String message, final JsResult result) {
            AlertDialog.Builder builder = new AlertDialog.Builder(WebPaymentHybridActivity.this);
            builder.setMessage(message);
            builder.setCancelable(true);
            builder.setPositiveButton("confirm", new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentHybridActivity$initWebview$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WebPaymentHybridActivity.AnonymousClass1.showNativeDialog$lambda$0(result, dialogInterface, i);
                }
            });
            builder.create().show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void showNativeDialog$lambda$0(JsResult jsResult, DialogInterface dialogInterface, int i) {
            jsResult.confirm();
            SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            WebPaymentHybridActivity.this.setRequestedOrientation(1);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(result, "result");
            showNativeDialog(message, result);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(result, "result");
            showNativeDialog(message, result);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            Intrinsics.checkNotNullParameter(result, "result");
            showNativeDialog(message, result);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(callback, "callback");
            super.onShowCustomView(view, callback);
            WebPaymentHybridActivity.this.setRequestedOrientation(4);
        }
    }

    private final void initActionHashMap() {
        HashMap<String, HybridAction> actionHashMap = this.actionHashMap;
        Intrinsics.checkNotNullExpressionValue(actionHashMap, "actionHashMap");
        actionHashMap.put(HybridActionConstants.ACTION_RETURN_TO_MERCHANT, new ReturnToMerchantHybridAction());
        HashMap<String, HybridAction> actionHashMap2 = this.actionHashMap;
        Intrinsics.checkNotNullExpressionValue(actionHashMap2, "actionHashMap");
        actionHashMap2.put(HybridActionConstants.ACTION_RETURN_BACK, new ReturnBackHybridAction());
    }

    private final void initWebview() {
        BridgeWebView paymentWebView = getPaymentWebView();
        Intrinsics.checkNotNull(paymentWebView);
        paymentWebView.setDefaultHandler(new DefaultHandler());
        BridgeWebView paymentWebView2 = getPaymentWebView();
        Intrinsics.checkNotNull(paymentWebView2);
        paymentWebView2.setWebChromeClient(new AnonymousClass1());
        for (final String str : this.actionHashMap.keySet()) {
            BridgeHandler bridgeHandler = new BridgeHandler() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentHybridActivity$initWebview$bridgeHandler$1
                @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeHandler
                public void handler(String data, CallBackFunction function) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(function, "function");
                    Object obj = this.this$0.actionHashMap.get(str);
                    Intrinsics.checkNotNull(obj);
                    ((HybridAction) obj).onAction(this.this$0, data, function);
                }
            };
            BridgeWebView paymentWebView3 = getPaymentWebView();
            Intrinsics.checkNotNull(paymentWebView3);
            paymentWebView3.registerHandler(str, bridgeHandler);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void addToFunctions(String key, CallBackFunction function) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeCloseButtonStatus(boolean hidden) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeHomeTabShowStatus(boolean isShow) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeShareButtonStatus(boolean hidden) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void checkIncognitoMode(CallBackFunction function) {
        Intrinsics.checkNotNullParameter(function, "function");
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void closeActivity(boolean isTopHybridView) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void dataIntegration(GetDynamicClientIdAction.DynamicClientData data) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void disneyBridgeIsReady(String key) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public String getForceUpgradeUrl() {
        return "";
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public FragmentActivity getHybridActivity() {
        return this;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getIsInLand() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getProfileContactResponse() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleCaptchaInfo(CaptchaData data) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleCompleteInfoH5Callback(HybridResponse shareResponse) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleEasyLoginInfo(HybridResponse hybridResponse) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleShareEnableResponse(ShareEnableResponse shareResponse) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleShareResponse(ShareResponse shareResponse) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void loginSuccess(LoginResponse response, UserProfileModel userProfileModel) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void loginSuccessV2(LoginResponse response, UserProfileModel userProfileModel) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void logoutSuccess() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateLandingToSmed(String modelJson) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigatePartyToDSP(String modelJson) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigatePartyToSmed(String memberModels) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToDashboard() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToIdentityScan(String documentType) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToLoginPageWithBusinessCode(String data, String businessCode) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToMapPage(ShowMapViewModel showMapViewModel) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToMyPlanPage(String type, boolean isForceUpgrade) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToOptInOrOut(String modelJson) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToPassActive(String confirmationId, String visualId, boolean webNeedsDismiss) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToPayPage(HybridPaymentModel hybridPaymentModel) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToScanView(String modelJson) {
        Intrinsics.checkNotNullParameter(modelJson, "modelJson");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToWXMiniProgramPage(OpenWXMiniProgramModel model) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaARCamera(String data) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaARGame(String data) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaMailBox() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaSharePage(String shareData) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaTicketLinking(String data) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(WebPaymentHybridActivity.class, this, savedInstanceState, 26);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void removeToFunctions(String key) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void returnBack() {
        backToPendingPage(false);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void returnToMerchant() {
        backToPendingPage(true);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveImage(String url) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveUserSwid(String swId) {
        Intrinsics.checkNotNullParameter(swId, "swId");
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setIsCheckout() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setMediaPlaybackRequiresUserGestureStatus(boolean status) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setMyPlanModel(NavigationToMyPlanAction.NavigationToMyPlanModel model) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setProductInfo(ProductInfoModel productInfo) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void showAccessibilityPopup() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void showToast(String message) {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void signout() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void transferAccessTokenModel(GetAccessTokenModel accessTokenModel) {
    }
}
