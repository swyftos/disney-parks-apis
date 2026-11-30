package com.disney.wdpro.base_sales_ui_lib.checkout.manager;

import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentReference;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderFormBuilder;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentCard;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.e1;
import com.google.common.collect.m;
import com.google.common.collect.r1;
import com.google.common.collect.v0;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketOrderFormImpl implements TicketOrderForm {
    private static final int CVV_MAX_LENGTH = 4;
    private static final int CVV_MIN_LENGTH = 3;
    private static final long serialVersionUID = 1;
    private Phone billingPhone;
    private CardPaymentMethod cardPaymentMethod;
    private boolean demographicDataAvailableForAllGuests;
    private final DestinationId destinationId;
    private boolean electronicSignatureConsentAccepted;
    private Long formId;
    private boolean monthlyContractSigned;
    private PaymentCard paymentCard;
    private boolean paymentPlan;
    private SupportedPaymentType paymentType;
    private final ProductCategoryType productCategoryType;
    private UserDataContainer purchaser;
    private final String purchaserSwid;
    private final Calendar sellableOnDate;
    private boolean serverTermsAndConditionsAccepted;
    private final String sessionId;
    private UserDataContainer[] ticketAssignOrderArray;
    private p<DisplayNames> ticketDisplayNames;
    private Map<TicketItem, UserDataContainer> ticketToUserDataMap;
    private final List<TicketItem> tickets;
    private r1<UserDataContainer, TicketItem> userDataToAssignedTicketsMultimap;
    private final WebStoreId webStoreId;
    private p<Boolean> localTermsAndConditionsAccepted = p.a();
    private boolean isCardScanned = false;

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketOrderFormImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.ANNUAL_PASS_RENEWALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_SALES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_UPGRADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class Builder implements TicketOrderFormBuilder {
        private DestinationId destinationId;
        private final v0.a<TicketItem> listBuilder = new v0.a<>();
        private TicketOrderFormImpl oldForm;
        private boolean paymentPlan;
        private final ProductCategoryType productCategoryType;
        private String purchaserSwid;
        private Calendar sellableOnDate;
        private String sessionId;
        private p<DisplayNames> ticketDisplayNames;
        private final WebStoreId webStoreId;

        public Builder(WebStoreId webStoreId, ProductCategoryType productCategoryType) {
            s.t(webStoreId, "Web Store id cannot be null");
            s.t(productCategoryType, "Product category type cannot be null");
            this.webStoreId = webStoreId;
            this.productCategoryType = productCategoryType;
        }

        public TicketOrderFormBuilder addTickets(List<TicketItem> list) {
            s.t(list, "Ticket Items == null");
            this.listBuilder.k(list);
            return this;
        }

        public TicketOrderForm build() {
            return new TicketOrderFormImpl(this);
        }

        public TicketOrderFormBuilder setDestinationId(DestinationId destinationId) {
            this.destinationId = destinationId;
            return this;
        }

        public TicketOrderFormBuilder setPaymentPlan(boolean z) {
            this.paymentPlan = z;
            return this;
        }

        public TicketOrderFormBuilder setPurchaserSwid(String str) {
            this.purchaserSwid = str;
            return this;
        }

        public TicketOrderFormBuilder setSellableOnDate(Calendar calendar) {
            this.sellableOnDate = calendar;
            return this;
        }

        public TicketOrderFormBuilder setSessionId(String str) {
            this.sessionId = str;
            return this;
        }

        public TicketOrderFormBuilder setTicketDisplayName(DisplayNames displayNames) {
            this.ticketDisplayNames = p.b(displayNames);
            return this;
        }

        public Builder withOldTicketOrderForm(TicketOrderFormImpl ticketOrderFormImpl) {
            s.z(ticketOrderFormImpl.getTicketCount() == 0, "We cannot use the order form if a ticket is already attached to the form.");
            this.oldForm = ticketOrderFormImpl;
            return this;
        }
    }

    protected TicketOrderFormImpl(Builder builder) {
        v0 v0VarM = builder.listBuilder.m();
        this.tickets = v0VarM;
        this.ticketAssignOrderArray = new UserDataContainer[v0VarM.size()];
        if (builder.oldForm == null) {
            this.formId = Long.valueOf(System.currentTimeMillis());
            this.userDataToAssignedTicketsMultimap = m.M();
            this.ticketToUserDataMap = new HashMap();
            this.webStoreId = builder.webStoreId;
            this.sessionId = builder.sessionId;
            this.destinationId = builder.destinationId;
            this.sellableOnDate = builder.sellableOnDate;
            this.purchaserSwid = builder.purchaserSwid;
            this.productCategoryType = builder.productCategoryType;
            this.ticketDisplayNames = builder.ticketDisplayNames;
            this.paymentPlan = builder.paymentPlan;
            return;
        }
        this.formId = (Long) s.t(builder.oldForm.formId, "Existing form should have a valid formId.");
        this.userDataToAssignedTicketsMultimap = builder.oldForm.userDataToAssignedTicketsMultimap;
        this.ticketToUserDataMap = builder.oldForm.ticketToUserDataMap;
        this.webStoreId = builder.oldForm.webStoreId;
        this.sessionId = builder.oldForm.sessionId;
        this.destinationId = builder.oldForm.destinationId;
        this.sellableOnDate = builder.oldForm.sellableOnDate;
        this.purchaserSwid = builder.oldForm.purchaserSwid;
        this.productCategoryType = builder.productCategoryType != null ? builder.productCategoryType : builder.oldForm.productCategoryType;
        this.ticketDisplayNames = builder.ticketDisplayNames != null ? builder.ticketDisplayNames : builder.oldForm.ticketDisplayNames;
        this.paymentPlan = builder.oldForm.paymentPlan;
    }

    private void checkForMinimumValidations(e1.a<TicketOrderForm.ValidationReasons> aVar, Set<SupportedPaymentType> set) {
        if (this.userDataToAssignedTicketsMultimap.size() != getTicketCount()) {
            aVar.i(TicketOrderForm.ValidationReasons.TICKETS_NOT_ASSIGNED);
        }
        Iterator<SupportedPaymentType> it = set.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().isValidationRequiredBeforeBooking()) {
                if (set.contains(SupportedPaymentType.CREDIT_CARD) && !getPaymentCard().d() && !getCardPaymentMethod().d()) {
                    aVar.i(TicketOrderForm.ValidationReasons.CREDIT_CARD_MISSING);
                    z = true;
                }
                if (getCardPaymentMethod().d()) {
                    String cvv2 = ((CardPaymentMethod) getCardPaymentMethod().c()).getCard().getCvv2();
                    if (y.b(cvv2)) {
                        aVar.i(TicketOrderForm.ValidationReasons.INVALID_SECURITY_CODE);
                    } else if (cvv2.length() < 3 || cvv2.length() > 4) {
                        aVar.i(TicketOrderForm.ValidationReasons.INVALID_SECURITY_CODE);
                    }
                    z = true;
                }
            }
        }
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[this.productCategoryType.ordinal()];
        if (i == 1) {
            if (!this.paymentPlan || this.electronicSignatureConsentAccepted || z) {
                return;
            }
            aVar.i(TicketOrderForm.ValidationReasons.ELECTRONIC_CONSENT_NOT_ACCEPTED);
            return;
        }
        if (i == 2 || i == 3) {
            if (!this.demographicDataAvailableForAllGuests) {
                aVar.i(TicketOrderForm.ValidationReasons.DEMOGRAPHIC_DATA_NOT_AVAILABLE_FOR_ALL_GUESTS);
            }
            if (!this.paymentPlan || this.electronicSignatureConsentAccepted || z) {
                return;
            }
            aVar.i(TicketOrderForm.ValidationReasons.ELECTRONIC_CONSENT_NOT_ACCEPTED);
        }
    }

    private CardPaymentMethod createNewCardPaymentMethodWithCvv(CardPaymentMethod cardPaymentMethod, String str) {
        Card card = cardPaymentMethod.getCard();
        PaymentReference paymentReference = cardPaymentMethod.getPaymentReference();
        return new CardPaymentMethod(new Card(card.getCardHolderName(), card.getBillingAddress(), str, card.getCardNumber(), card.getExpirationMonth(), card.getExpirationYear(), card.getPaymentMethodType(), card.getCardType()), cardPaymentMethod.getPaymentMethodId(), paymentReference.getKey(), paymentReference.getId());
    }

    public void acceptElectronicSignatureConsent(boolean z) {
        this.electronicSignatureConsentAccepted = z;
    }

    public void acceptLocalTermsAndConditions(boolean z) {
        this.localTermsAndConditionsAccepted = p.e(Boolean.valueOf(z));
    }

    public void acceptServerTermsAndConditions(boolean z) {
        this.serverTermsAndConditionsAccepted = z;
    }

    public void assignTicket(int i, UserDataContainer userDataContainer) {
        s.w(i, this.tickets.size(), "Ticket index does not exist");
        TicketItem ticketItem = this.tickets.get(i);
        this.userDataToAssignedTicketsMultimap.values().remove(ticketItem);
        this.ticketToUserDataMap.remove(ticketItem);
        this.userDataToAssignedTicketsMultimap.put(userDataContainer, ticketItem);
        this.ticketToUserDataMap.put(ticketItem, userDataContainer);
        this.ticketAssignOrderArray[i] = userDataContainer;
    }

    public void assignTicketWithTicketItemLocalId(int i, UserDataContainer userDataContainer) {
        for (TicketItem ticketItem : this.tickets) {
            if (userDataContainer.getTicketItemLocalId() == ticketItem.getLocalId()) {
                s.t(ticketItem, "No ticket item found for the userDataContainer. The container must set ticketLocalIDusing userDataContainerBuilder.setTicketItemLocalId to be able to identify the ticketItem it was created for.");
                this.userDataToAssignedTicketsMultimap.values().remove(ticketItem);
                this.ticketToUserDataMap.remove(ticketItem);
                this.userDataToAssignedTicketsMultimap.put(userDataContainer, ticketItem);
                this.ticketToUserDataMap.put(ticketItem, userDataContainer);
                this.ticketAssignOrderArray[i] = userDataContainer;
            }
        }
        ticketItem = null;
        s.t(ticketItem, "No ticket item found for the userDataContainer. The container must set ticketLocalIDusing userDataContainerBuilder.setTicketItemLocalId to be able to identify the ticketItem it was created for.");
        this.userDataToAssignedTicketsMultimap.values().remove(ticketItem);
        this.ticketToUserDataMap.remove(ticketItem);
        this.userDataToAssignedTicketsMultimap.put(userDataContainer, ticketItem);
        this.ticketToUserDataMap.put(ticketItem, userDataContainer);
        this.ticketAssignOrderArray[i] = userDataContainer;
    }

    public void clearPayments() {
        this.paymentCard = null;
        this.cardPaymentMethod = null;
    }

    public p<CardPaymentMethod> getCardPaymentMethod() {
        return p.b(this.cardPaymentMethod);
    }

    public DestinationId getDestinationId() {
        return this.destinationId;
    }

    public long getFormId() {
        return this.formId.longValue();
    }

    public Phone getPaymentBillingPhone() {
        return this.billingPhone;
    }

    public p<PaymentCard> getPaymentCard() {
        return p.b(this.paymentCard);
    }

    public ProductCategoryType getProductCategoryType() {
        return this.productCategoryType;
    }

    public p<UserDataContainer> getPurchaser() {
        return p.b(this.purchaser);
    }

    public String getPurchaserSwid() {
        return this.purchaserSwid;
    }

    public p<Calendar> getSellableOnDate() {
        return p.b(this.sellableOnDate);
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public SupportedPaymentType getSupportedPaymentType() {
        return this.paymentType;
    }

    public TicketItem getTicket(int i) {
        return this.tickets.get(i);
    }

    public int getTicketCount() {
        return this.tickets.size();
    }

    public int getTicketCountAssignedToUser(UserDataContainer userDataContainer) {
        Collection collection = this.userDataToAssignedTicketsMultimap.get(userDataContainer);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public p<DisplayNames> getTicketDisplayNames() {
        return this.ticketDisplayNames;
    }

    public v0<TicketItem> getTicketsAssignedToUser(UserDataContainer userDataContainer) {
        Collection collection = this.userDataToAssignedTicketsMultimap.get(userDataContainer);
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        return v0.r(collection);
    }

    public UserDataContainer getUserDataContainerForTicketIndex(int i) {
        return this.ticketToUserDataMap.get(this.tickets.get(i));
    }

    public e1<UserDataContainer> getUsersWithAssignedTickets() {
        return e1.v(this.ticketAssignOrderArray);
    }

    public WebStoreId getWebStoreId() {
        return this.webStoreId;
    }

    public boolean hasServerTermsAndConditionsBeenAccepted() {
        return this.serverTermsAndConditionsAccepted;
    }

    public boolean isCreditCardScanned() {
        return this.isCardScanned;
    }

    public boolean isElectronicSignatureConsentAccepted() {
        return this.electronicSignatureConsentAccepted;
    }

    public boolean isGuestOnPaymentPlan() {
        return this.paymentPlan;
    }

    public boolean isMonthlyContractSigned() {
        return this.monthlyContractSigned;
    }

    public void markCreditCardScanned() {
        this.isCardScanned = true;
    }

    public void removeTicket(int i) {
        s.w(i, this.tickets.size(), "Ticket index does not exist");
        TicketItem ticketItem = this.tickets.get(i);
        this.userDataToAssignedTicketsMultimap.values().remove(ticketItem);
        this.ticketToUserDataMap.remove(ticketItem);
    }

    public void setDemographicDataAvailableForAllGuests(boolean z) {
        this.demographicDataAvailableForAllGuests = z;
    }

    public void setPayment(CardPaymentMethod cardPaymentMethod, String str) {
        s.t(cardPaymentMethod, "missing cardPaymentMethod");
        clearPayments();
        if (str != null) {
            cardPaymentMethod = createNewCardPaymentMethodWithCvv(cardPaymentMethod, str);
        }
        this.cardPaymentMethod = cardPaymentMethod;
    }

    public void setPaymentBillingPhone(Phone phone) {
        s.t(phone, "missing billingPhone");
        this.billingPhone = phone;
    }

    public void setPurchaser(UserDataContainer userDataContainer) {
        this.purchaser = userDataContainer;
    }

    public void setSupportedPaymentType(SupportedPaymentType supportedPaymentType) {
        s.t(supportedPaymentType, "missing paymentType");
        this.paymentType = supportedPaymentType;
    }

    public void signMonthlyContract(boolean z) {
        this.monthlyContractSigned = z;
    }

    public Set<TicketOrderForm.ValidationReasons> validateForContractGeneration(Set<SupportedPaymentType> set) {
        e1.a<TicketOrderForm.ValidationReasons> aVarM = e1.m();
        checkForMinimumValidations(aVarM, set);
        return aVarM.n();
    }

    protected void validateForPurchase(e1.a<TicketOrderForm.ValidationReasons> aVar, Set<SupportedPaymentType> set) {
    }

    public final Set<TicketOrderForm.ValidationReasons> validateForPurchase(Set<SupportedPaymentType> set) {
        e1.a<TicketOrderForm.ValidationReasons> aVarM = e1.m();
        checkForMinimumValidations(aVarM, set);
        if (!this.serverTermsAndConditionsAccepted || !((Boolean) this.localTermsAndConditionsAccepted.g(Boolean.TRUE)).booleanValue()) {
            aVarM.i(TicketOrderForm.ValidationReasons.TERMS_AND_CONDITIONS_NOT_CONFIRMED);
        }
        if (this.paymentPlan && !this.monthlyContractSigned) {
            aVarM.i(TicketOrderForm.ValidationReasons.MONTHLY_CONTRACT_NOT_SIGNED);
        }
        validateForPurchase(aVarM, set);
        return aVarM.n();
    }

    public void setPayment(PaymentCard paymentCard) {
        s.t(paymentCard, "missing paymentCard");
        clearPayments();
        this.paymentCard = paymentCard;
    }
}
