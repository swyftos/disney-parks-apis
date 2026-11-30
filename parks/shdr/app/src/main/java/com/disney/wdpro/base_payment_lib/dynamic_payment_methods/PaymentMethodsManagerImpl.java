package com.disney.wdpro.base_payment_lib.dynamic_payment_methods;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Strings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentMethodsManagerImpl implements PaymentMethodsManager {
    private static final String INCLUDE_INSTALLMENT_PARAM = "includeInstallment";
    private static final String OPERATION_TYPE_PARAM = "operationType";
    private static final String ORDER_SOURCR_DEFAULT_VALUE = "TICKETING";
    private static final String ORDER_SOURCR_PARAM = "orderSource";
    private static final String ORDER_TYPE_PARAM = "orderType";
    private static final String PAYMENT_OPTION_PATH = "pay-options";
    private static final String PAY_CHANNEL_PARAM = "payChannel";
    private static final String PAY_CHANNEL_VALUE = "APP";
    private static final String PERIODS_SPLIT = ",";
    private static final String PRODUCT_CATEGORY_PARAM = "productCategory";
    private static final String PRODUCT_TYPE_PARAM = "productType";
    private static final String SWID_VALUE = "X-Sw-Id";
    private AuthenticationManager authenticationManager;
    private PaymentMethodEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    public PaymentMethodsManagerImpl(OAuthApiClient oAuthApiClient, PaymentMethodEnvironment paymentMethodEnvironment, AuthenticationManager authenticationManager) {
        this.oAuthApiClient = oAuthApiClient;
        this.environment = paymentMethodEnvironment;
        this.authenticationManager = authenticationManager;
    }

    private ArrayList<PaymentType> getSupportedPaymentMethods(PaymentMethodsList paymentMethodsList) {
        ArrayList<PaymentType> arrayList = new ArrayList<>();
        for (PaymentMethod paymentMethod : paymentMethodsList) {
            if (paymentMethod.isEnabled() && !paymentMethod.isAgencySpecific()) {
                String name = paymentMethod.getName();
                name.getClass();
                switch (name) {
                    case "ALIPAY_HUABEI":
                        arrayList.add(getSupportedPaymentType(PaymentType.ALIPAY_HUABEI, paymentMethod));
                        break;
                    case "MOBILE_PAY":
                        arrayList.add(getSupportedPaymentType(PaymentType.MOBILE_PAY, paymentMethod));
                        break;
                    case "ICBC_DOMESTIC_CARD":
                        arrayList.add(getSupportedPaymentType(PaymentType.ICBC_DOMESTIC_CARD, paymentMethod));
                        break;
                    case "WECHATPAY":
                        arrayList.add(getSupportedPaymentType(PaymentType.WECHATPAY, paymentMethod));
                        break;
                    case "CUP_INSTALLMENT":
                        arrayList.add(getSupportedPaymentType(PaymentType.CUP_INSTALLMENT, paymentMethod));
                        break;
                    case "FOREIGN_CARD":
                        arrayList.add(getSupportedPaymentType(PaymentType.FOREIGN_CARD, paymentMethod));
                        break;
                    case "CUP_QUICKPASS":
                        arrayList.add(getSupportedPaymentType(PaymentType.CUP_QUICKPASS, paymentMethod));
                        break;
                    case "ALIPAY":
                        arrayList.add(getSupportedPaymentType(PaymentType.ALIPAY, paymentMethod));
                        break;
                    default:
                        paymentMethod.getName();
                        break;
                }
            }
        }
        return arrayList;
    }

    private PaymentType getSupportedPaymentType(PaymentType paymentType, PaymentMethod paymentMethod) {
        PaymentType supportedPeriods;
        paymentType.initInstallmentInfo();
        boolean zSupportInstallment = paymentMethod.supportInstallment();
        paymentType.setSupportInstallment(zSupportInstallment);
        if (zSupportInstallment) {
            supportedPeriods = setSupportedPeriods(paymentType, paymentMethod.getSupportedPeriods());
            Map<String, String> installmentFeeRatePerStage = paymentMethod.getInstallmentFeeRatePerStage();
            if (installmentFeeRatePerStage != null && installmentFeeRatePerStage.size() > 0) {
                paymentType.setInstallmentFeeRate(installmentFeeRatePerStage);
            }
        } else {
            supportedPeriods = paymentType;
        }
        String promotionContent = paymentMethod.getPromotionContent();
        if (!Strings.isNullOrEmpty(promotionContent)) {
            setPromotion(paymentType, promotionContent);
        }
        boolean zIsBlocked = paymentMethod.isBlocked();
        supportedPeriods.setBlocked(zIsBlocked);
        if (zIsBlocked) {
            supportedPeriods.setBlockReminder(paymentMethod.getBlockReminder());
        }
        boolean zIsRecommend = paymentMethod.isRecommend();
        supportedPeriods.setRecommend(zIsRecommend);
        if (zIsRecommend) {
            supportedPeriods.setRecommendContent(paymentMethod.getRecommendContent());
        }
        supportedPeriods.setTitle(paymentMethod.getTitle());
        supportedPeriods.setIcon(paymentMethod.getIcon());
        supportedPeriods.setLastSuccess(paymentMethod.isLastSuccess());
        return supportedPeriods;
    }

    private void setPromotion(PaymentType paymentType, String str) {
        paymentType.setPromotionContent(str);
    }

    private PaymentType setSupportedPeriods(PaymentType paymentType, String str) {
        String[] strArrSplit;
        if (str != null && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
            paymentType.setSupportedPeriods(strArrSplit);
        }
        return paymentType;
    }

    @Override // com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodsManager
    public PaymentMethodsManager.PaymentMethodsEvent fetchPaymentMethods() {
        return fetchPaymentMethods(false, "", "", "", ORDER_SOURCR_DEFAULT_VALUE, "");
    }

    @Override // com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodsManager
    public PaymentMethodsManager.PaymentMethodsEvent fetchPaymentMethods(boolean z, String str, String str2, String str3, String str4, String str5) {
        PaymentMethodsManager.PaymentMethodsEvent paymentMethodsEvent = new PaymentMethodsManager.PaymentMethodsEvent();
        try {
            paymentMethodsEvent.setResult(getSupportedPaymentMethods((PaymentMethodsList) this.oAuthApiClient.get(this.environment.getPaymentMiddlewareUrl(), PaymentMethodsList.class).withPublicAuthentication().withHeader(SWID_VALUE, this.authenticationManager.getUserSwid()).appendEncodedPath(PAYMENT_OPTION_PATH).withResponseDecoder(new Decoder.GsonDecoder()).withParam(ORDER_SOURCR_PARAM, str4).withParam(PAY_CHANNEL_PARAM, PAY_CHANNEL_VALUE).withParam(INCLUDE_INSTALLMENT_PARAM, Boolean.toString(z)).withParam(PRODUCT_CATEGORY_PARAM, str).withParam(PRODUCT_TYPE_PARAM, str2).withParam(OPERATION_TYPE_PARAM, str3).withParam(ORDER_TYPE_PARAM, str5).acceptsJson().setJsonContentType().execute().getPayload()));
            return paymentMethodsEvent;
        } catch (IOException e) {
            paymentMethodsEvent.setException(e);
            return paymentMethodsEvent;
        } catch (Exception e2) {
            e2.getMessage();
            paymentMethodsEvent.setException(e2);
            return paymentMethodsEvent;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public PaymentMethodsManager noCache() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public PaymentMethodsManager preload() {
        throw new UnsupportedOperationException();
    }
}
