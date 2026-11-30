package com.disney.wdpro.payment_ui_lib;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.payment_ui_lib.activity.AlipayActivity;
import com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity;
import com.disney.wdpro.payment_ui_lib.activity.CupQuickPassActivity;
import com.disney.wdpro.payment_ui_lib.activity.WeChatPayActivity;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentLauncher {
    private Context context;
    private String infoText;
    private Boolean needWechatPayResult = Boolean.FALSE;
    private PaymentType paymentType;

    /* JADX INFO: renamed from: com.disney.wdpro.payment_ui_lib.PaymentLauncher$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType;

        static {
            int[] iArr = new int[PaymentType.values().length];
            $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType = iArr;
            try {
                iArr[PaymentType.CUP_QUICKPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.MOBILE_PAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.ALIPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.ALIPAY_HUABEI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.WECHATPAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public PaymentLauncher(Context context) {
        this.context = context;
    }

    private Class<? extends BasePaymentActivity> getPaymentClass(PaymentType paymentType) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[paymentType.ordinal()];
        if (i == 1 || i == 2) {
            return CupQuickPassActivity.class;
        }
        if (i == 3 || i == 4) {
            return AlipayActivity.class;
        }
        if (i == 5) {
            return WeChatPayActivity.class;
        }
        throw new IllegalArgumentException("PaymentType launch activity does not exist.");
    }

    public Intent getIntent() {
        Preconditions.checkNotNull(this.context, "Context == null.");
        Intent intent = new Intent(this.context, getPaymentClass(this.paymentType));
        if (!Strings.isNullOrEmpty(this.infoText)) {
            intent.putExtra("info_extra", this.infoText);
        }
        if (PaymentType.WECHATPAY.equals(this.paymentType) && this.needWechatPayResult.booleanValue()) {
            intent.putExtra(PaymentConstants.NEED_WECHAT_PAY_RESULT_EXTRA, true);
        }
        if (MobilePayManager.isMobilePay(this.paymentType)) {
            intent.putExtra(PaymentConstants.IS_MOBILE_PAY_EXTRA, true);
        }
        return intent;
    }

    public PaymentLauncher withInfoText(String str) {
        this.infoText = str;
        return this;
    }

    public PaymentLauncher withNeedWechatPayResult(boolean z) {
        this.needWechatPayResult = Boolean.valueOf(z);
        return this;
    }

    public PaymentLauncher withPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
        return this;
    }
}
