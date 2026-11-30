package com.disney.wdpro.payment_ui_lib;

import android.content.Context;
import android.os.Build;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentUtil {
    public static final String DEVICE_INFO_MOBILE_OS = "Android";
    public static final String DEVICE_INFO_SEPARATOR = "|";
    public static final String ENCODING_UTF_8 = "UTF-8";
    public static final String PAYMENT_FAILED_URL = "https://www.shanghaidisneyresort.com/appfailedurl";
    public static final String PAYMENT_RETURN_URL = "https://www.shanghaidisneyresort.com/appreturnurl";
    public static String WEB_PAYMENT_INTENT_EXTRA_PAYMENT_ORDER_DATA = "WEB_PAYMENT_INTENT_EXTRA_PAYMENT_ORDER_DATA";
    public static final String WEB_PAYMENT_INTENT_EXTRA_PAYMENT_URL = "WEB_PAYMENT_INTENT_EXTRA_PAYMENT_URL";
    public static String WEB_PAYMENT_INTENT_EXTRA_UPDATE_PAY_RESULT = "WEB_PAYMENT_INTENT_EXTRA_UPDATE_PAY_RESULT";

    public static PaymentType getDefaultPaymentMethod(ArrayList<PaymentType> arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (PaymentType paymentType : arrayList) {
            if ((paymentType.isLastSuccess() && !paymentType.supportInstallment() && !z) || (paymentType.isLastSuccess() && paymentType.supportInstallment() && z)) {
                return paymentType;
            }
        }
        return null;
    }

    public static String getDeviceInfo() {
        return "Android|Android " + Build.VERSION.RELEASE + "|" + Build.MODEL;
    }

    public static String getWebPaymentOrderData(WebPaymentSession webPaymentSession) {
        return preparePaymentOrderData(webPaymentSession.getParams());
    }

    public static boolean isWebPaymentType(PaymentType paymentType) {
        return PaymentType.ICBC_DOMESTIC_CARD.equals(paymentType) || PaymentType.CUP_INSTALLMENT.equals(paymentType) || PaymentType.FOREIGN_CARD.equals(paymentType);
    }

    public static boolean isWechatAppInstalled(Context context) {
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, null);
        iwxapiCreateWXAPI.registerApp(context.getString(R.string.wechat_app_id));
        return iwxapiCreateWXAPI.isWXAppInstalled();
    }

    private static String preparePaymentOrderData(HashMap<String, String> map) {
        String str = "";
        int i = 0;
        for (String str2 : map.keySet()) {
            try {
                str = str + str2 + "=" + URLEncoder.encode(map.get(str2), "UTF-8");
            } catch (Exception e) {
                str = str + str2 + "=" + map.get(str2);
                ExceptionHandler.normal(e).handleException();
            }
            i++;
            if (i != map.size()) {
                str = str + "&";
            }
        }
        return str;
    }
}
