package com.disney.wdpro.service.model.dining;

import com.disney.wdpro.service.model.PaymentSession;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DiningOrder implements Serializable {
    private static final long serialVersionUID = 1;
    private String bookingTermsAndConditions;
    private boolean diningPlanEligible;
    private boolean insuranceSellable;
    private DiningOrderItem item;
    private Map links;
    private boolean prepayAnyway;
    private Pricing pricing;
    private String status;
    private boolean supportsInsurance;
    private TermsAndContidions termsAndConditions;
    private String totalNumberOfItems;
    private p<PaymentSession> paymentSession = p.a();
    private p<DiningPlanInformation> diningPlanInformation = p.a();

    public String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    public DiningPlanInformation getDiningPlanInformation() {
        return (DiningPlanInformation) this.diningPlanInformation.h();
    }

    public DiningOrderItem getItem() {
        return this.item;
    }

    public Map getLinks() {
        return this.links;
    }

    public PaymentSession getPaymentSession() {
        return (PaymentSession) this.paymentSession.h();
    }

    public Pricing getPricing() {
        return this.pricing;
    }

    public String getStatus() {
        return this.status;
    }

    public TermsAndContidions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    public boolean isDiningPlanEligible() {
        return this.diningPlanEligible;
    }

    public boolean isInsuranceSellable() {
        return this.insuranceSellable;
    }

    public boolean isPrepayAnyway() {
        return this.prepayAnyway;
    }

    public boolean isSupportsInsurance() {
        return this.supportsInsurance;
    }
}
