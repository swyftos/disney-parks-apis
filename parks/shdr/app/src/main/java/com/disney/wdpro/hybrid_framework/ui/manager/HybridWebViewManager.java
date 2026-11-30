package com.disney.wdpro.hybrid_framework.ui.manager;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentCoupon;
import com.disney.wdpro.hybrid_framework.model.TokenModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.ZootopiaTokenModel;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.payment.PaymentSession;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridWebViewManager {

    public static class HandleLoginResponseEvent extends ResponseEvent<UserProfileModel> {
    }

    public static class HandleLogoutEvent {
    }

    public static class PaymentResultEvent extends ResponseEvent<PaymentSession.RedirectInfo> {
    }

    public static class TokenEvent extends ResponseEvent<TokenModel> {
    }

    public static class WebPaymentResultEvent extends ResponseEvent<WebPaymentSession> {
    }

    public static class ZootopiaTokenEvent extends ResponseEvent<ZootopiaTokenModel> {
    }

    @UIEvent
    PaymentResultEvent callPaymentMiddlewareForTransaction(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map);

    @UIEvent
    WebPaymentResultEvent callWebPaymentMiddlewareForTransaction(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map);

    String getGuestToken(String str);

    @UIEvent
    TokenEvent getToken(String str, String str2);

    @UIEvent
    TokenEvent getTokens(String str);

    @UIEvent
    ZootopiaTokenEvent getZootopiaTokens();

    @UIEvent
    HandleLoginResponseEvent handleLoginResponse(LoginResponse loginResponse, UserProfileModel userProfileModel);

    @UIEvent
    HandleLogoutEvent handleLogout();

    @UIEvent
    void syncAndCheckUserInfo(String str);
}
