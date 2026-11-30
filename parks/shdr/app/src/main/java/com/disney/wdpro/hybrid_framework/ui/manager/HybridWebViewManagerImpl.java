package com.disney.wdpro.hybrid_framework.ui.manager;

import android.accounts.AuthenticatorException;
import android.content.Context;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentCoupon;
import com.disney.wdpro.hybrid_framework.model.TokenModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.ZootopiaTokenModel;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.hybrid_framework.ui.sync.SyncAndCheckUserInfoTask;
import com.disney.wdpro.hybrid_framework.ui.sync.Token;
import com.disney.wdpro.hybrid_framework.ui.sync.UserInfoCookieSetEvent;
import com.disney.wdpro.hybrid_framework.ui.sync.UserInfoCookieSetRequest;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.google.gson.JsonParseException;
import com.squareup.otto.Bus;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridWebViewManagerImpl implements HybridWebViewManager {
    private AuthenticationManager authenticationManager;
    private Bus bus;
    private Context context;
    private HybridWebViewApiClient webViewApiClient;

    @Inject
    public HybridWebViewManagerImpl(AuthenticationManager authenticationManager, HybridWebViewApiClient hybridWebViewApiClient, Bus bus, Context context) {
        this.authenticationManager = authenticationManager;
        this.webViewApiClient = hybridWebViewApiClient;
        this.bus = bus;
        this.context = context;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.PaymentResultEvent callPaymentMiddlewareForTransaction(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) {
        HybridWebViewManager.PaymentResultEvent paymentResultEvent = new HybridWebViewManager.PaymentResultEvent();
        try {
            paymentResultEvent.setResult(this.webViewApiClient.createPaymentTransactionWithPMW(str, paymentType, str2, arrayList, map));
            return paymentResultEvent;
        } catch (JsonParseException e) {
            paymentResultEvent.setException(e);
            paymentResultEvent.setResult(false);
            return paymentResultEvent;
        } catch (IOException e2) {
            paymentResultEvent.setException(e2);
            paymentResultEvent.setResult(false);
            return paymentResultEvent;
        } catch (Exception e3) {
            paymentResultEvent.setException(e3);
            paymentResultEvent.setResult(false);
            return paymentResultEvent;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.WebPaymentResultEvent callWebPaymentMiddlewareForTransaction(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) {
        HybridWebViewManager.WebPaymentResultEvent webPaymentResultEvent = new HybridWebViewManager.WebPaymentResultEvent();
        try {
            webPaymentResultEvent.setResult(this.webViewApiClient.createWebPaymentTransactionWithPIS(str, paymentType, str2, arrayList, map));
            return webPaymentResultEvent;
        } catch (JsonParseException e) {
            webPaymentResultEvent.setException(e);
            webPaymentResultEvent.setResult(false);
            return webPaymentResultEvent;
        } catch (IOException e2) {
            webPaymentResultEvent.setException(e2);
            webPaymentResultEvent.setResult(false);
            return webPaymentResultEvent;
        } catch (Exception e3) {
            webPaymentResultEvent.setException(e3);
            webPaymentResultEvent.setResult(false);
            return webPaymentResultEvent;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public String getGuestToken(String str) {
        try {
            if (!HybridLoginManager.INSTANCE.getInstance().shouldRefreshNativeToken(this.context)) {
                return SharedPreferenceUtility.getString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
            }
            String authToken = this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", str, false);
            SharedPreferenceUtility.putString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, authToken);
            return authToken;
        } catch (AuthenticatorException e) {
            ExceptionHandler.authenticator(e).handleException();
            return "";
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.TokenEvent getToken(String str, String str2) {
        String authToken;
        HybridWebViewManager.TokenEvent tokenEvent = new HybridWebViewManager.TokenEvent();
        TokenModel tokenModel = new TokenModel();
        tokenModel.setTokenType(str);
        try {
            String str3 = "";
            if (!str.equals("com.disney.wdpro.android.mdx.guest")) {
                authToken = this.authenticationManager.getAuthToken(str, str2, false);
            } else if (HybridLoginManager.INSTANCE.getInstance().shouldRefreshNativeToken(this.context)) {
                authToken = this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", str2, false);
                SharedPreferenceUtility.putString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, authToken);
            } else {
                authToken = SharedPreferenceUtility.getString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
            }
            if (!str.equals("com.disney.wdpro.android.mdx.guest")) {
                throw new UnsupportedOperationException("Not supported Token Type");
            }
            if (authToken == null) {
                tokenEvent.setResult(false);
            } else {
                str3 = authToken;
            }
            tokenModel.setGuestToken(str3);
            tokenEvent.setResult(tokenModel);
            return tokenEvent;
        } catch (AuthenticatorException e) {
            e.printStackTrace();
            tokenEvent.setResult(false);
            return tokenEvent;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.TokenEvent getTokens(String str) {
        String str2 = "";
        HybridWebViewManager.TokenEvent tokenEvent = new HybridWebViewManager.TokenEvent();
        TokenModel tokenModel = new TokenModel();
        String string = null;
        try {
            boolean z = SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false);
            if (this.authenticationManager.isUserAuthenticated() && z) {
                if (HybridLoginManager.INSTANCE.getInstance().shouldRefreshNativeToken(this.context)) {
                    string = this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", str, false);
                    SharedPreferenceUtility.putString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, string);
                } else {
                    string = SharedPreferenceUtility.getString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
                }
            }
        } catch (AuthenticatorException e) {
            tokenModel.setTokenExpire(true);
            ExceptionHandler.authenticator(e).handleException();
        }
        if (string == null) {
            tokenEvent.setResult(false);
        } else {
            str2 = string;
        }
        tokenModel.setGuestToken(str2);
        tokenEvent.setResult(tokenModel);
        return tokenEvent;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.ZootopiaTokenEvent getZootopiaTokens() {
        String userSwid = this.authenticationManager.getUserSwid();
        HybridWebViewManager.ZootopiaTokenEvent zootopiaTokenEvent = new HybridWebViewManager.ZootopiaTokenEvent();
        ZootopiaTokenModel zootopiaTokenModel = new ZootopiaTokenModel();
        String authToken = null;
        try {
            if (this.authenticationManager.isUserAuthenticated()) {
                authToken = this.authenticationManager.getAuthToken("com.disney.wdpro.android.mdx.guest", userSwid, false);
            }
        } catch (AuthenticatorException e) {
            ExceptionHandler.authenticator(e).handleException();
        }
        zootopiaTokenModel.setGuestToken(authToken);
        zootopiaTokenEvent.setResult(zootopiaTokenModel);
        return zootopiaTokenEvent;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.HandleLoginResponseEvent handleLoginResponse(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        HybridWebViewManager.HandleLoginResponseEvent handleLoginResponseEvent = new HybridWebViewManager.HandleLoginResponseEvent();
        try {
            this.authenticationManager.storeCredentials(loginResponse);
            handleLoginResponseEvent.setResult(userProfileModel);
            return handleLoginResponseEvent;
        } catch (IOException e) {
            e.printStackTrace();
            handleLoginResponseEvent.setResult(false);
            return handleLoginResponseEvent;
        } catch (JSONException e2) {
            e2.printStackTrace();
            handleLoginResponseEvent.setResult(false);
            return handleLoginResponseEvent;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public HybridWebViewManager.HandleLogoutEvent handleLogout() {
        return new HybridWebViewManager.HandleLogoutEvent();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager
    public void syncAndCheckUserInfo(String str) {
        if (this.authenticationManager.isUserAuthenticated()) {
            new UserInfoCookieSetEvent();
            new Thread(new SyncAndCheckUserInfoTask(new UserInfoCookieSetRequest(new UserInfoCookieSetRequest.Data(new Token(str, this.authenticationManager.getUserSwid()))), this.webViewApiClient, this.bus)).start();
        }
    }
}
