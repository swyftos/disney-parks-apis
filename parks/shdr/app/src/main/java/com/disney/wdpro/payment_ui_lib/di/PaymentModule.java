package com.disney.wdpro.payment_ui_lib.di;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.AlipayPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.CupInstallmentPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.CupQuickpassPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.ForeignCardPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.HuabeiPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.ICBCDomesticCardPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.MobilePayPaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.model.WechatPaymentTypeRes;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentModule {
    @PaymentResKey(PaymentType.CUP_QUICKPASS)
    PaymentTypeRes providCupQuickpassPaymentTypeRes() {
        return new CupQuickpassPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.ICBC_DOMESTIC_CARD)
    PaymentTypeRes providICBCDomesticCardPaymentTypeRes() {
        return new ICBCDomesticCardPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.ALIPAY)
    PaymentTypeRes provideAlipayPaymentTypeRes() {
        return new AlipayPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.CUP_INSTALLMENT)
    PaymentTypeRes provideCupInstallmentPaymentTypeRes() {
        return new CupInstallmentPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.FOREIGN_CARD)
    PaymentTypeRes provideForeignCardPaymentTypeRes() {
        return new ForeignCardPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.ALIPAY_HUABEI)
    PaymentTypeRes provideHuabeiPaymentTypeRes() {
        return new HuabeiPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.MOBILE_PAY)
    PaymentTypeRes provideMobilePayPaymentTypeRes() {
        return new MobilePayPaymentTypeRes();
    }

    @PaymentResKey(PaymentType.WECHATPAY)
    PaymentTypeRes provideWechatPaymentTypeRes() {
        return new WechatPaymentTypeRes();
    }
}
