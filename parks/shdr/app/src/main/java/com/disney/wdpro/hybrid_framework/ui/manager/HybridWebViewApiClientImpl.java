package com.disney.wdpro.hybrid_framework.ui.manager;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.hybrid_framework.model.AliAuthInfoModel;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentCoupon;
import com.disney.wdpro.hybrid_framework.model.response.AliAuthInfoResponse;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.sync.UserInfoCookieSetRequest;
import com.disney.wdpro.payment.PaymentSession;
import com.disney.wdpro.payment.TicketServerError;
import com.disney.wdpro.payment.httpclient.ConversationIdInterceptor;
import com.disney.wdpro.payment_ui_lib.PaymentUtil;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.service.model.GuestError;
import com.disney.wdpro.support.util.NetworkStateUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridWebViewApiClientImpl implements HybridWebViewApiClient {
    private static final String PARAM_AUTH_INFO = "api/v1/ext/third-party-authorization/alipay-auth-code-get/gene-signature";
    private static final String PARAM_CHECK_USER_INFO = "authentication/mobile/?apim=1";
    private static final String PAY_CHANNEL = "APP";
    private static final String REGION = "cn";
    private Context context;
    private HybridWebViewEnvironment environment;
    private OAuthApiClient httpApiClient;

    @Inject
    public HybridWebViewApiClientImpl(OAuthApiClient oAuthApiClient, HybridWebViewEnvironment hybridWebViewEnvironment, Context context) {
        this.httpApiClient = oAuthApiClient;
        this.environment = hybridWebViewEnvironment;
        this.context = context;
    }

    private boolean isHttpServerErrorCode(int i) {
        return i < 200 || i >= 300;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient
    public PaymentSession.RedirectInfo createPaymentTransactionWithPMW(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) throws IOException {
        PaymentDetail paymentDetail;
        String ipAddress = NetworkStateUtils.INSTANCE.getIpAddress(this.context);
        if (TextUtils.isEmpty(str2)) {
            paymentDetail = new PaymentDetail(REGION, PAY_CHANNEL, MobilePayManager.isMobilePay(paymentType) ? MobilePayManager.getMobilePayPaymentType(paymentType) : paymentType.name(), PaymentUtil.getDeviceInfo(), arrayList, map, ipAddress);
        } else {
            paymentDetail = new PaymentDetail(REGION, PAY_CHANNEL, MobilePayManager.isMobilePay(paymentType) ? MobilePayManager.getMobilePayPaymentType(paymentType) : paymentType.name(), PaymentUtil.getDeviceInfo(), str2, arrayList, map, ipAddress);
        }
        Response responseExecute = this.httpApiClient.post(String.format(this.environment.getTicketSalesPaymentMiddleWareNewTransactionUrl(), str), PaymentSession.RedirectInfo.class).withGuestAuthentication().setJsonContentType().withBody(paymentDetail).withErrorPayload(TicketServerError.class).withRequestInterceptor(new ConversationIdInterceptor(str)).withResponseDecoder(PaymentSession.RedirectInfo.getDecoder()).execute();
        int statusCode = responseExecute.getStatusCode();
        if (!isHttpServerErrorCode(statusCode)) {
            return (PaymentSession.RedirectInfo) responseExecute.getPayload();
        }
        Object payload = responseExecute.getPayload();
        throw new UnSuccessStatusException(statusCode, "HTTP " + statusCode, payload instanceof TicketServerError ? (TicketServerError) payload : null);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient
    public WebPaymentSession createWebPaymentTransactionWithPIS(String str, PaymentType paymentType, String str2, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map) throws IOException {
        String ipAddress = NetworkStateUtils.INSTANCE.getIpAddress(this.context);
        Response responseExecute = this.httpApiClient.post(String.format(this.environment.getTicketSalesPaymentMiddleWareNewTransactionUrl(), str), WebPaymentSession.class).withGuestAuthentication().setJsonContentType().withBody(TextUtils.isEmpty(str2) ? new PaymentDetail(REGION, PAY_CHANNEL, paymentType.name(), PaymentUtil.getDeviceInfo(), arrayList, map, ipAddress) : new PaymentDetail(REGION, PAY_CHANNEL, paymentType.name(), PaymentUtil.getDeviceInfo(), str2, arrayList, map, ipAddress)).withErrorPayload(TicketServerError.class).withRequestInterceptor(new ConversationIdInterceptor(str)).execute();
        int statusCode = responseExecute.getStatusCode();
        if (!isHttpServerErrorCode(statusCode)) {
            return (WebPaymentSession) responseExecute.getPayload();
        }
        Object payload = responseExecute.getPayload();
        throw new UnSuccessStatusException(statusCode, "HTTP " + statusCode, payload instanceof TicketServerError ? (TicketServerError) payload : null);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient
    public AliAuthInfoResponse fetchAliAuthInfo(AliAuthInfoModel aliAuthInfoModel) throws Exception {
        return (AliAuthInfoResponse) this.httpApiClient.post(this.environment.getProfileServiceBaseUrl(), AliAuthInfoResponse.class).withGuestAuthentication().appendEncodedPath(PARAM_AUTH_INFO).withErrorPayload(GuestError.class).withBody(aliAuthInfoModel).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient
    public Response syncAndCheckUserInfo(UserInfoCookieSetRequest userInfoCookieSetRequest) throws Exception {
        return this.httpApiClient.post(this.environment.getDomain(), Object.class).withGuestAuthentication().appendEncodedPath(PARAM_CHECK_USER_INFO).acceptsJson().setJsonContentType().withBody(userInfoCookieSetRequest).execute();
    }
}
