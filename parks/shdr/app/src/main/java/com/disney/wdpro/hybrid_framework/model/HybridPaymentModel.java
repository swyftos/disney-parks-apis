package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.hybrid_framework.ui.analytics.PaymentAnalyticsConstants;
import com.disney.wdpro.payment.Price;
import com.google.common.base.Strings;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridPaymentModel implements Serializable {
    private static final long serialVersionUID = 1;
    private String analyticsActionNameConfirmPay;
    private String analyticsCategory;
    private String analyticsPageNamePayMethod;
    private String analyticsProductString;

    @SerializedName(PaymentAnalyticsConstants.CART_ORDER_ID)
    private String cartOrderId;

    @SerializedName(PaymentAnalyticsConstants.COMMERCE_ID)
    private String commerceId;
    private ArrayList<HybridPaymentCoupon> coupons;
    private String customCountDownMsg;
    private List<ErrorCodeMessage> errorCodeTable;

    @SerializedName(PaymentAnalyticsConstants.IF_USE_COUPON)
    private String ifUseCoupon;
    private String internationalCardNotice;
    private boolean isSupportInternationalCard;
    private boolean needWechatPayResult;

    @SerializedName(PaymentAnalyticsConstants.ORDER_GROSSREV)
    private double orderGrossrev;

    @SerializedName(FacialPassConstants.KEY_REQUEST_ORDER_ID)
    private String orderId;
    private Map<String, String> policies;
    private double price;

    @SerializedName("product_category")
    private String productCategory;

    @SerializedName(PaymentAnalyticsConstants.PRODUCT_GROUP)
    private String productGroup;

    @SerializedName(PaymentAnalyticsConstants.PRODUCT_QUANTITY)
    private int productQuantity;

    @SerializedName(PaymentAnalyticsConstants.PRODUCT_SUBCATEGORY)
    private String productSubcategory;

    @SerializedName("product_type")
    private String productType;
    private String sessionId;
    private Map<String, String> transExtendParams;

    public String getAnalyticsActionNameConfirmPay() {
        return this.analyticsActionNameConfirmPay;
    }

    public String getAnalyticsCategory() {
        return this.analyticsCategory;
    }

    public String getAnalyticsPageNamePayMethod() {
        return this.analyticsPageNamePayMethod;
    }

    public String getAnalyticsProductString() {
        return Strings.nullToEmpty(this.analyticsProductString);
    }

    public String getCartOrderId() {
        return this.cartOrderId;
    }

    public String getCommerceId() {
        return this.commerceId;
    }

    public ArrayList<HybridPaymentCoupon> getCoupons() {
        return this.coupons;
    }

    public String getCustomCountDownMsg() {
        return this.customCountDownMsg;
    }

    public List<ErrorCodeMessage> getErrorCodeTable() {
        return this.errorCodeTable;
    }

    public String getIfUseCoupon() {
        return this.ifUseCoupon;
    }

    public String getInternationalCardNotice() {
        return this.internationalCardNotice;
    }

    public boolean getIsSupportInternationalCard() {
        return this.isSupportInternationalCard;
    }

    public boolean getNeedWechatPayResult() {
        return this.needWechatPayResult;
    }

    public double getOrderGrossrev() {
        return this.orderGrossrev;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public Map<String, String> getPolicies() {
        return this.policies;
    }

    public Price getPrice() {
        return Price.priceFromCurrencyCode(PaymentAnalyticsConstants.CURRENCY_SYMBOL, BigDecimal.valueOf(this.price));
    }

    public String getProductCategory() {
        return this.productCategory;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public int getProductQuantity() {
        return this.productQuantity;
    }

    public String getProductSubcategory() {
        return this.productSubcategory;
    }

    public String getProductType() {
        return this.productType;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Map<String, String> getTransExtendParams() {
        return this.transExtendParams;
    }
}
