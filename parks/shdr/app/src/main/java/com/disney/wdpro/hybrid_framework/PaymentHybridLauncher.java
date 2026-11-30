package com.disney.wdpro.hybrid_framework;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentActivity;
import com.disney.wdpro.hybrid_framework.ui.activity.WebPaymentHybridActivity;
import com.disney.wdpro.payment_ui_lib.PaymentUtil;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/PaymentHybridLauncher;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "webPaymentSession", "Lcom/disney/wdpro/payment_ui_lib/model/WebPaymentSession;", "withWebPaymentSession", "getWebPaymentIntent", "Landroid/content/Intent;", "updatePayResult", "", "type", "Lcom/disney/wdpro/base_payment_lib/PaymentType;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentHybridLauncher {
    private final Context context;
    private WebPaymentSession webPaymentSession;

    public PaymentHybridLauncher(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Intent getWebPaymentIntent(boolean updatePayResult, PaymentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        WebPaymentSession webPaymentSession = this.webPaymentSession;
        Intrinsics.checkNotNull(webPaymentSession);
        String webPaymentOrderData = PaymentUtil.getWebPaymentOrderData(webPaymentSession);
        Intent intent = new Intent(this.context, (Class<?>) (type == PaymentType.FOREIGN_CARD ? WebPaymentHybridActivity.class : WebPaymentActivity.class));
        Bundle bundle = new Bundle();
        WebPaymentSession webPaymentSession2 = this.webPaymentSession;
        Intrinsics.checkNotNull(webPaymentSession2);
        bundle.putString(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_PAYMENT_URL, webPaymentSession2.getHref());
        bundle.putString(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_PAYMENT_ORDER_DATA, webPaymentOrderData);
        bundle.putBoolean(PaymentUtil.WEB_PAYMENT_INTENT_EXTRA_UPDATE_PAY_RESULT, updatePayResult);
        intent.putExtras(bundle);
        return intent;
    }

    public final PaymentHybridLauncher withWebPaymentSession(WebPaymentSession webPaymentSession) {
        Intrinsics.checkNotNullParameter(webPaymentSession, "webPaymentSession");
        this.webPaymentSession = webPaymentSession;
        return this;
    }
}
