package com.disney.wdpro.hybrid_framework.ui.manager;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.hybrid_framework.model.AliAuthInfoModel;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentCoupon;
import com.disney.wdpro.hybrid_framework.model.response.AliAuthInfoResponse;
import com.disney.wdpro.hybrid_framework.ui.sync.UserInfoCookieSetRequest;
import com.disney.wdpro.payment.PaymentSession;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridWebViewApiClient {
    PaymentSession.RedirectInfo createPaymentTransactionWithPMW(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) throws IOException;

    WebPaymentSession createWebPaymentTransactionWithPIS(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) throws IOException;

    AliAuthInfoResponse fetchAliAuthInfo(AliAuthInfoModel aliAuthInfoModel) throws Exception;

    Response syncAndCheckUserInfo(UserInfoCookieSetRequest userInfoCookieSetRequest) throws Exception;
}
