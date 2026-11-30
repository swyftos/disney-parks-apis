package com.disney.wdpro.hybrid_framework.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.disney.wdpro.base_payment_lib.PaymentResult;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebView;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebViewClient;
import com.disney.wdpro.hybrid_framework.databinding.PaymentWebViewBinding;
import com.disney.wdpro.payment_ui_lib.PaymentUtil;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentResultModel;
import com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010#\u001a\u00020\u001eH\u0016J\b\u0010$\u001a\u00020\u001eH\u0016J\u0012\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010)\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\rH\u0016J\u0006\u0010*\u001a\u00020\u001eJ\u0006\u0010+\u001a\u00020\u001eJ\u000e\u0010+\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010,\u001a\u00020\u001eH\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020\u0016H\u0002J\u0010\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u001eH\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/activity/WebPaymentActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/hybrid_framework/bridge/BridgeWebViewClient$PaymentWebViewListener;", "Lcom/disney/wdpro/hybrid_framework/bridge/BridgeWebView$BridgeWebViewListener;", "<init>", "()V", "paymentWebView", "Lcom/disney/wdpro/hybrid_framework/bridge/BridgeWebView;", "getPaymentWebView", "()Lcom/disney/wdpro/hybrid_framework/bridge/BridgeWebView;", "setPaymentWebView", "(Lcom/disney/wdpro/hybrid_framework/bridge/BridgeWebView;)V", "paymentOrderData", "", "getPaymentOrderData", "()Ljava/lang/String;", "setPaymentOrderData", "(Ljava/lang/String;)V", "paymentUrl", "getPaymentUrl", "setPaymentUrl", "updatePayResult", "", "getUpdatePayResult", "()Z", "setUpdatePayResult", "(Z)V", "viewBinding", "Lcom/disney/wdpro/hybrid_framework/databinding/PaymentWebViewBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onPaymentReturnUrlPageStarted", "onWebPageStarted", "onWebPageFinished", "onWebPageLoadError", "failingUrl", "onPhoneCall", "url", "onMessageSend", "stopPaymentPageLoading", "backToPendingPage", "startFirstRequest", "initView", "startWebPaymentTransaction", "checkPaymentData", "onPayResult", "paymentResult", "Lcom/disney/wdpro/base_payment_lib/PaymentResult;", "displayExitConfirmDialog", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WebPaymentActivity extends BaseActivity implements BridgeWebViewClient.PaymentWebViewListener, BridgeWebView.BridgeWebViewListener {
    private String paymentOrderData;
    private String paymentUrl;
    public BridgeWebView paymentWebView;
    private boolean updatePayResult;
    private PaymentWebViewBinding viewBinding;

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean checkPaymentData() {
        try {
            this.paymentUrl = getIntent().getStringExtra(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_PAYMENT_URL);
            this.paymentOrderData = getIntent().getStringExtra(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_PAYMENT_ORDER_DATA);
            this.updatePayResult = getIntent().getBooleanExtra(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_UPDATE_PAY_RESULT, false);
            return true;
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayExitConfirmDialog() {
        String string = getString(R.string.exit_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.exit_dialog_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.exit_dialog_right_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.exit_dialog_left_button);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        new DisneyRoundedCornerAlertDialog.Builder(this).setTitle(string).setMessage(string2).setPositiveButton(string3).setNegativeButton(string4).setIsNotDismissDialogForNegativeButton(false).setButtonClickListener(new DisneyRoundedCornerAlertDialog.ClickButtonListener() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentActivity$displayExitConfirmDialog$builder$1
            @Override // com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                this.this$0.backToPendingPage();
            }
        }).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        PaymentWebViewBinding paymentWebViewBindingInflate = PaymentWebViewBinding.inflate(LayoutInflater.from(this));
        this.viewBinding = paymentWebViewBindingInflate;
        PaymentWebViewBinding paymentWebViewBinding = null;
        if (paymentWebViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            paymentWebViewBindingInflate = null;
        }
        setContentView(paymentWebViewBindingInflate.getRoot());
        setPaymentWebView(BridgeWebView.newInstance(this));
        getPaymentWebView().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        getPaymentWebView().setIsPaymentWebView(true);
        getPaymentWebView().setBridgeWebViewListener(this);
        getPaymentWebView().setPaymentWebViewListener(this);
        PaymentWebViewBinding paymentWebViewBinding2 = this.viewBinding;
        if (paymentWebViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            paymentWebViewBinding = paymentWebViewBinding2;
        }
        paymentWebViewBinding.webViewLayout.addView(getPaymentWebView());
        paymentWebViewBinding.titleBar.setCloseImageClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebPaymentActivity.initView$lambda$1$lambda$0(this.f$0, view);
            }
        });
        paymentWebViewBinding.titleBar.setTitle(R.string.dialog_payment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$1$lambda$0(WebPaymentActivity webPaymentActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        webPaymentActivity.displayExitConfirmDialog();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onPayResult(PaymentResult paymentResult) {
        WebPaymentResultModel webPaymentResultModel = new WebPaymentResultModel();
        webPaymentResultModel.setPaymentResult(paymentResult);
        if (DLog.isDebugEnabled()) {
            Toast.makeText((Context) this, (CharSequence) webPaymentResultModel.toString(), 1).show();
        }
        Intent intent = new Intent();
        intent.putExtra("result_extra", webPaymentResultModel.getPaymentResult());
        setResult(-1, intent);
    }

    private final void startFirstRequest() {
        if (checkPaymentData()) {
            startWebPaymentTransaction();
        } else {
            backToPendingPage();
        }
    }

    private final void startWebPaymentTransaction() {
        BridgeWebView paymentWebView = getPaymentWebView();
        String str = this.paymentUrl;
        if (str == null) {
            str = "";
        }
        String str2 = this.paymentOrderData;
        Intrinsics.checkNotNull(str2);
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        JSHookAop.postUrl(paymentWebView, str, bytes);
        paymentWebView.postUrl(str, bytes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void backToPendingPage() {
        if (this.updatePayResult) {
            onPayResult(PaymentResult.SUCCESS);
        }
        finish();
    }

    public final void backToPendingPage(boolean updatePayResult) {
        this.updatePayResult = updatePayResult;
        backToPendingPage();
    }

    public final String getPaymentOrderData() {
        return this.paymentOrderData;
    }

    public final String getPaymentUrl() {
        return this.paymentUrl;
    }

    public final BridgeWebView getPaymentWebView() {
        BridgeWebView bridgeWebView = this.paymentWebView;
        if (bridgeWebView != null) {
            return bridgeWebView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentWebView");
        return null;
    }

    public final boolean getUpdatePayResult() {
        return this.updatePayResult;
    }

    public void onBackPressed() {
        if (getPaymentWebView().canGoBack()) {
            getPaymentWebView().goBack();
        } else {
            displayExitConfirmDialog();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(WebPaymentActivity.class, this, savedInstanceState, 25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onMessageSend(String url) {
        startActivity(new Intent("android.intent.action.SENDTO", Uri.parse(url)));
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebViewClient.PaymentWebViewListener
    public /* bridge */ /* synthetic */ void onPaymentReturnUrlPageStarted(Boolean bool) {
        onPaymentReturnUrlPageStarted(bool.booleanValue());
    }

    public void onPaymentReturnUrlPageStarted(boolean updatePayResult) {
        this.updatePayResult = updatePayResult;
        backToPendingPage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onPhoneCall(String url) {
        startActivity(new Intent("android.intent.action.DIAL", Uri.parse(url)));
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageFinished() {
        stopPaymentPageLoading();
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageLoadError(String failingUrl) {
        stopPaymentPageLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageStarted() {
        if (getPaymentWebView() == null) {
            return;
        }
        getPaymentWebView().setVisibility(8);
        PaymentWebViewBinding paymentWebViewBinding = this.viewBinding;
        PaymentWebViewBinding paymentWebViewBinding2 = null;
        if (paymentWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            paymentWebViewBinding = null;
        }
        paymentWebViewBinding.webViewLoader.setVisibility(0);
        PaymentWebViewBinding paymentWebViewBinding3 = this.viewBinding;
        if (paymentWebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            paymentWebViewBinding2 = paymentWebViewBinding3;
        }
        paymentWebViewBinding2.webViewLoader.setMessage(getString(com.disney.wdpro.support.R.string.loader_msg));
    }

    public final void setPaymentOrderData(String str) {
        this.paymentOrderData = str;
    }

    public final void setPaymentUrl(String str) {
        this.paymentUrl = str;
    }

    public final void setPaymentWebView(BridgeWebView bridgeWebView) {
        Intrinsics.checkNotNullParameter(bridgeWebView, "<set-?>");
        this.paymentWebView = bridgeWebView;
    }

    public final void setUpdatePayResult(boolean z) {
        this.updatePayResult = z;
    }

    public final void stopPaymentPageLoading() {
        getPaymentWebView().setVisibility(0);
        PaymentWebViewBinding paymentWebViewBinding = this.viewBinding;
        if (paymentWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            paymentWebViewBinding = null;
        }
        paymentWebViewBinding.webViewLoader.setVisibility(8);
    }
}
