package com.disney.wdpro.payment_ui_lib.activity;

import android.content.IntentFilter;
import android.os.Bundle;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.payment_ui_lib.manager.WechatPayReceiver;
import com.disney.wdpro.payment_ui_lib.model.WeChatPayResultModel;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.fort.andjni.JniLib0;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WeChatPayActivity extends BasePaymentActivity {
    private static final String APP_ID = "appid";
    private static final String NONCESTR = "noncestr";
    private static final String PACKAGE = "package";
    private static final String PARTNER_ID = "partnerid";
    private static final String PRE_PAY_ID = "prepayid";
    private static final String SIGN = "sign";
    private static final String TIME_STAMP = "timestamp";

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity
    protected void launchPayment() {
        try {
            JSONObject jSONObject = new JSONObject(this.orderInfo);
            PayReq payReq = new PayReq();
            payReq.appId = jSONObject.getString(APP_ID);
            payReq.partnerId = jSONObject.getString(PARTNER_ID);
            payReq.prepayId = jSONObject.getString(PRE_PAY_ID);
            payReq.nonceStr = jSONObject.getString(NONCESTR);
            payReq.timeStamp = jSONObject.getString("timestamp");
            payReq.packageValue = jSONObject.getString("package");
            payReq.sign = jSONObject.getString(SIGN);
            WXAPIFactory.createWXAPI(this, getString(R.string.wechat_app_id), false).sendReq(payReq);
            if (!(getIntent().hasExtra(PaymentConstants.NEED_WECHAT_PAY_RESULT_EXTRA) ? getIntent().getBooleanExtra(PaymentConstants.NEED_WECHAT_PAY_RESULT_EXTRA, false) : false)) {
                onPayResult(new WeChatPayResultModel());
                return;
            }
            IntentFilter intentFilter = new IntentFilter(PaymentConstants.WECHAT_PAY_RECEIVER_ACTION);
            if (AndroidVersionUtil.isTiramisuOrAbove()) {
                getApplicationContext().registerReceiver(new WechatPayReceiver(this), intentFilter, 2);
            } else {
                getApplicationContext().registerReceiver(new WechatPayReceiver(this), intentFilter);
            }
        } catch (JSONException e) {
            ExceptionHandler.normal(e).handleException();
            e.getMessage();
        }
    }

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(WeChatPayActivity.class, this, bundle, 49);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        finish();
    }
}
