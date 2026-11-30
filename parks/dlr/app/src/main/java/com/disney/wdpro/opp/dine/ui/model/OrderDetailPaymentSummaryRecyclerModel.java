package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.common.PaymentMethodUtils;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import com.disney.wdpro.service.util.CreditCardUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OrderDetailPaymentSummaryRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final TotalWithPayments ccPayment;
    private final OrderDetailPaymentCopyModel copyModel;
    private final Boolean isDisneyVisaComplianceArtUpdateEnabled;
    private final String orderDate;
    private final List<TotalWithPayments> svcPayments;

    public static class Builder {
        private TotalWithPayments ccPayment;
        private OrderDetailPaymentCopyModel copyModel;
        private Boolean isDisneyVisaComplianceArtUpdateEnabled;
        private String orderDate;
        private List<TotalWithPayments> svcPayments;

        public OrderDetailPaymentSummaryRecyclerModel build() {
            return new OrderDetailPaymentSummaryRecyclerModel(this);
        }

        public Builder setCcPayment(TotalWithPayments totalWithPayments) {
            this.ccPayment = totalWithPayments;
            return this;
        }

        public Builder setDisneyVisaComplianceArt(Boolean bool) {
            this.isDisneyVisaComplianceArtUpdateEnabled = bool;
            return this;
        }

        public Builder setOrderDate(String str) {
            this.orderDate = str;
            return this;
        }

        public Builder setOrderDetailPaymentCopyModel(OrderDetailPaymentCopyModel orderDetailPaymentCopyModel) {
            this.copyModel = orderDetailPaymentCopyModel;
            return this;
        }

        public Builder setSvcPayments(List<TotalWithPayments> list) {
            this.svcPayments = list;
            return this;
        }
    }

    public CreditCardUtils.BrandName getCardBrandName() {
        String cardType;
        String cardBrandName;
        if (!hasCreditCardPayment()) {
            return null;
        }
        PaymentCard paymentCard = this.ccPayment.getPaymentCard();
        if (paymentCard != null) {
            cardType = paymentCard.getCardType();
            cardBrandName = paymentCard.getCardBrandName();
        } else {
            cardType = OppStringUtils.EMPTY_STRING;
            cardBrandName = OppStringUtils.EMPTY_STRING;
        }
        return CreditCardUtils.BrandName.getBrandNameFromCCType(PaymentMethodUtils.mapIssuerNameToCardType(cardType, cardBrandName));
    }

    public int getCcPaymentTotal() {
        TotalWithPayments totalWithPayments = this.ccPayment;
        if (totalWithPayments != null) {
            return totalWithPayments.getTotalAmountInCents();
        }
        return 0;
    }

    public OrderDetailPaymentCopyModel getCopyModel() {
        return this.copyModel;
    }

    public String getCreditCardLastFourDigit() {
        String lastFourDigits = hasCreditCardPayment() ? this.ccPayment.getPaymentCard().getLastFourDigits() : OppStringUtils.EMPTY_STRING;
        return lastFourDigits == null ? OppStringUtils.EMPTY_STRING : lastFourDigits.replaceAll("[-|*]", OppStringUtils.EMPTY_STRING);
    }

    public String getCreditCardType() {
        return hasCreditCardPayment() ? this.ccPayment.getPaymentCard().getCardType() : OppStringUtils.EMPTY_STRING;
    }

    public String getOrderDate() {
        return this.orderDate;
    }

    public List<TotalWithPayments> getSvcPayments() {
        return this.svcPayments;
    }

    public int getViewType() {
        return OPPAdapterConstants.ORDER_DETAIL_PAYMENT_METHOD_VIEW_TYPE;
    }

    public boolean hasCreditCardPayment() {
        return this.ccPayment != null;
    }

    public Boolean hasSvcPayment() {
        return Boolean.valueOf(!this.svcPayments.isEmpty());
    }

    public boolean isCreditCardApplePay() {
        return hasCreditCardPayment() && this.ccPayment.getPaymentCard().isApplePay();
    }

    public Boolean isDisneyVisaComplianceArtUpdateEnabled() {
        return this.isDisneyVisaComplianceArtUpdateEnabled;
    }

    private OrderDetailPaymentSummaryRecyclerModel(Builder builder) {
        this.orderDate = builder.orderDate;
        this.ccPayment = builder.ccPayment;
        this.isDisneyVisaComplianceArtUpdateEnabled = builder.isDisneyVisaComplianceArtUpdateEnabled;
        this.svcPayments = builder.svcPayments;
        this.copyModel = builder.copyModel;
    }
}
