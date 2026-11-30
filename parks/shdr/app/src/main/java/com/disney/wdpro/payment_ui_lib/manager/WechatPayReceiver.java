package com.disney.wdpro.payment_ui_lib.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.payment_ui_lib.PaymentActionCallback;
import com.disney.wdpro.payment_ui_lib.model.WeChatPayResultModel;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/manager/WechatPayReceiver;", "Landroid/content/BroadcastReceiver;", "mCallback", "Lcom/disney/wdpro/payment_ui_lib/PaymentActionCallback;", "<init>", "(Lcom/disney/wdpro/payment_ui_lib/PaymentActionCallback;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WechatPayReceiver extends BroadcastReceiver {
    private final PaymentActionCallback mCallback;

    public WechatPayReceiver(PaymentActionCallback paymentActionCallback) {
        this.mCallback = paymentActionCallback;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(PaymentConstants.WECHAT_PAY_RECEIVER_ACTION, intent.getAction())) {
            Bundle extras = intent.getExtras();
            Intrinsics.checkNotNull(extras);
            int i = extras.getInt(PaymentConstants.WECHAT_PAY_RESULT_EXTRA);
            WeChatPayResultModel weChatPayResultModel = new WeChatPayResultModel();
            weChatPayResultModel.setPaymentResult(i);
            PaymentActionCallback paymentActionCallback = this.mCallback;
            if (paymentActionCallback != null) {
                paymentActionCallback.onPayResult(weChatPayResultModel);
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
