package com.disney.wdpro.ticket_sales_base_lib.business.checkout;

import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentCard;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.google.common.base.p;
import com.google.common.collect.e1;
import com.google.common.collect.v0;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface TicketOrderForm extends Serializable {
    public static final int MAX_ASSIGNMENT_NAME_CHARS = 56;
    public static final int MIN_ASSIGNMENT_NAME_CHARS = 2;

    public enum ValidationReasons {
        TICKETS_NOT_ASSIGNED,
        GOV_ID_NOT_ASSIGNED,
        TERMS_AND_CONDITIONS_NOT_CONFIRMED,
        CREDIT_CARD_MISSING,
        ELECTRONIC_CONSENT_NOT_ACCEPTED,
        MONTHLY_CONTRACT_NOT_SIGNED,
        DEMOGRAPHIC_DATA_NOT_AVAILABLE_FOR_ALL_GUESTS,
        INVALID_SECURITY_CODE
    }

    void acceptElectronicSignatureConsent(boolean z);

    void acceptLocalTermsAndConditions(boolean z);

    void acceptServerTermsAndConditions(boolean z);

    void assignTicket(int i, UserDataContainer userDataContainer);

    void assignTicketWithTicketItemLocalId(int i, UserDataContainer userDataContainer);

    void clearPayments();

    p<CardPaymentMethod> getCardPaymentMethod();

    DestinationId getDestinationId();

    long getFormId();

    Phone getPaymentBillingPhone();

    p<PaymentCard> getPaymentCard();

    ProductCategoryType getProductCategoryType();

    p<UserDataContainer> getPurchaser();

    String getPurchaserSwid();

    p<Calendar> getSellableOnDate();

    String getSessionId();

    SupportedPaymentType getSupportedPaymentType();

    TicketItem getTicket(int i);

    int getTicketCount();

    int getTicketCountAssignedToUser(UserDataContainer userDataContainer);

    p<DisplayNames> getTicketDisplayNames();

    v0<TicketItem> getTicketsAssignedToUser(UserDataContainer userDataContainer);

    UserDataContainer getUserDataContainerForTicketIndex(int i);

    e1<UserDataContainer> getUsersWithAssignedTickets();

    WebStoreId getWebStoreId();

    boolean hasServerTermsAndConditionsBeenAccepted();

    boolean isCreditCardScanned();

    boolean isElectronicSignatureConsentAccepted();

    boolean isGuestOnPaymentPlan();

    boolean isMonthlyContractSigned();

    void markCreditCardScanned();

    void removeTicket(int i);

    void setDemographicDataAvailableForAllGuests(boolean z);

    void setPayment(CardPaymentMethod cardPaymentMethod, String str);

    void setPayment(PaymentCard paymentCard);

    void setPaymentBillingPhone(Phone phone);

    void setPurchaser(UserDataContainer userDataContainer);

    void setSupportedPaymentType(SupportedPaymentType supportedPaymentType);

    void signMonthlyContract(boolean z);

    Set<ValidationReasons> validateForContractGeneration(Set<SupportedPaymentType> set);

    Set<ValidationReasons> validateForPurchase(Set<SupportedPaymentType> set);
}
