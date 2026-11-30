package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentAccount;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.google.common.base.o;
import com.google.common.base.s;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class CardPaymentMethodUtils {
    private static final int DEFAULT_EXPIRATION_MONTH_INT = 1;

    public static class CardBuilder {
        private BillingAddress passedBillingAddress;
        private Card passedCard;
        private String passedCardNumber;
        private String passedCardType;
        private String passedCardholderName;
        private String passedCvv;
        private String passedExpirationMonth;
        private String passedExpirationYear;
        private String passedPaymentMethodType;

        public Card build() {
            if (this.passedCard == null) {
                return new Card(this.passedCardholderName, this.passedBillingAddress, this.passedCvv, this.passedCardNumber, this.passedExpirationMonth, this.passedExpirationYear, this.passedPaymentMethodType, this.passedCardType);
            }
            String cardHolderName = this.passedCardholderName;
            if (cardHolderName == null) {
                cardHolderName = this.passedCard.getCardHolderName();
            }
            String str = cardHolderName;
            BillingAddress billingAddress = this.passedBillingAddress;
            if (billingAddress == null) {
                billingAddress = this.passedCard.getBillingAddress();
            }
            BillingAddress billingAddress2 = billingAddress;
            String cvv2 = this.passedCvv;
            if (cvv2 == null) {
                cvv2 = this.passedCard.getCvv2();
            }
            String str2 = cvv2;
            String cardNumber = this.passedCardNumber;
            if (cardNumber == null) {
                cardNumber = this.passedCard.getCardNumber();
            }
            String str3 = cardNumber;
            String expirationMonth = this.passedExpirationMonth;
            if (expirationMonth == null) {
                expirationMonth = this.passedCard.getExpirationMonth();
            }
            String str4 = expirationMonth;
            String expirationYear = this.passedExpirationYear;
            if (expirationYear == null) {
                expirationYear = this.passedCard.getExpirationYear();
            }
            String str5 = expirationYear;
            String paymentMethodType = this.passedPaymentMethodType;
            if (paymentMethodType == null) {
                paymentMethodType = this.passedCard.getPaymentMethodType();
            }
            String str6 = paymentMethodType;
            String cardType = this.passedCardType;
            if (cardType == null) {
                cardType = this.passedCard.getCardType();
            }
            return new Card(str, billingAddress2, str2, str3, str4, str5, str6, cardType);
        }

        public CardBuilder withBillingAddress(BillingAddress billingAddress) {
            this.passedBillingAddress = billingAddress;
            return this;
        }

        public CardBuilder withCard(Card card) {
            this.passedCard = card;
            return this;
        }

        public CardBuilder withCardNumber(String str) {
            this.passedCardNumber = str;
            return this;
        }

        public CardBuilder withCardType(String str) {
            this.passedCardType = str;
            return this;
        }

        public CardBuilder withCardholderName(String str) {
            this.passedCardholderName = str;
            return this;
        }

        public CardBuilder withCvv(String str) {
            this.passedCvv = str;
            return this;
        }

        public CardBuilder withExpirationMonth(String str) {
            this.passedExpirationMonth = str;
            return this;
        }

        public CardBuilder withExpirationYear(String str) {
            this.passedExpirationYear = str;
            return this;
        }

        public CardBuilder withPaymentMethodType(String str) {
            this.passedPaymentMethodType = str;
            return this;
        }
    }

    public static class CardPaymentMethodBuilder {
        private Card passedCard;
        private CardPaymentMethod passedCardPaymentMethod;
        private String passedPaymentMethodId;
        private String passedRetrievalReferenceKey;
        private String passedRetrievalReferenceNumber;

        public CardPaymentMethod build() {
            CardPaymentMethod cardPaymentMethod = this.passedCardPaymentMethod;
            if (cardPaymentMethod == null) {
                return new CardPaymentMethod(this.passedCard, this.passedPaymentMethodId, this.passedRetrievalReferenceKey, this.passedRetrievalReferenceNumber);
            }
            Card card = this.passedCard;
            if (card == null) {
                card = cardPaymentMethod.getCard();
            }
            String paymentMethodId = this.passedPaymentMethodId;
            if (paymentMethodId == null) {
                paymentMethodId = this.passedCardPaymentMethod.getPaymentMethodId();
            }
            String key = this.passedRetrievalReferenceKey;
            if (key == null) {
                key = this.passedCardPaymentMethod.getPaymentReference().getKey();
            }
            String id = this.passedRetrievalReferenceNumber;
            if (id == null) {
                id = this.passedCardPaymentMethod.getPaymentReference().getId();
            }
            return new CardPaymentMethod(card, paymentMethodId, key, id);
        }

        public CardPaymentMethodBuilder withCard(Card card) {
            this.passedCard = card;
            return this;
        }

        public CardPaymentMethodBuilder withCardPaymentMethod(CardPaymentMethod cardPaymentMethod) {
            this.passedCardPaymentMethod = cardPaymentMethod;
            return this;
        }

        public CardPaymentMethodBuilder withPaymentMethodId(String str) {
            this.passedPaymentMethodId = str;
            return this;
        }

        public CardPaymentMethodBuilder withRetrievalReferenceKey(String str) {
            this.passedRetrievalReferenceKey = str;
            return this;
        }

        public CardPaymentMethodBuilder withRetrievalReferenceNumber(String str) {
            this.passedRetrievalReferenceNumber = str;
            return this;
        }
    }

    private CardPaymentMethodUtils() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    private static boolean areSameCards(Card card, Card card2) {
        if (card == card2) {
            return true;
        }
        CreditCardUtils.CreditCardType fromName = CreditCardUtils.CreditCardType.getFromName(card.getCardType());
        if (fromName == null) {
            fromName = CreditCardUtils.CreditCardType.getFromShortName(card.getCardType());
        }
        CreditCardUtils.CreditCardType fromName2 = CreditCardUtils.CreditCardType.getFromName(card2.getCardType());
        if (fromName2 == null) {
            fromName2 = CreditCardUtils.CreditCardType.getFromShortName(card2.getCardType());
        }
        return o.a(card.getBillingAddress(), card2.getBillingAddress()) && o.a(card.getCardNumber(), card2.getCardNumber()) && o.a(card.getCardHolderName(), card2.getCardHolderName()) && o.a(card.getPaymentMethodType(), card2.getPaymentMethodType()) && o.a(fromName, fromName2);
    }

    public static CardBuilder cardBuilder() {
        return new CardBuilder();
    }

    public static CardPaymentMethodBuilder cardPaymentMethodBuilder() {
        return new CardPaymentMethodBuilder();
    }

    public static CardPaymentMethod findPaymentMethodForCard(Card card, CardPaymentMethod cardPaymentMethod) {
        s.s(card);
        s.s(cardPaymentMethod);
        if (areSameCards(card, cardPaymentMethod.getCard())) {
            return cardPaymentMethod;
        }
        return null;
    }

    public static int getCardValidExpirationMonth(String str) {
        try {
            int i = Integer.parseInt(str);
            if (DateUtils.isValidMonthIndex(i - 1)) {
                return i;
            }
            throw new NumberFormatException("Invalid expirationMonthIndex int value");
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public static String getFirstChargeAccountId(PaymentAccountsResult paymentAccountsResult) {
        List paymentAccounts = paymentAccountsResult.getPaymentAccounts();
        if (paymentAccounts == null || paymentAccounts.isEmpty()) {
            return null;
        }
        return ((PaymentAccount) paymentAccounts.get(0)).getChargeAccountId();
    }

    public static CardPaymentMethod getFirstPaymentMethod(PaymentAccountsResult paymentAccountsResult) {
        List chargeMethods;
        List paymentAccounts = paymentAccountsResult.getPaymentAccounts();
        if (paymentAccounts == null || paymentAccounts.isEmpty() || (chargeMethods = ((PaymentAccount) paymentAccounts.get(0)).getChargeMethods()) == null || chargeMethods.isEmpty()) {
            return null;
        }
        return (CardPaymentMethod) chargeMethods.get(0);
    }
}
