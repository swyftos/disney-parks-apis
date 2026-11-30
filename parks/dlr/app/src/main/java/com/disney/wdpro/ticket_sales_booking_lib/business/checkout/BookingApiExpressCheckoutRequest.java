package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.SettablePersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentCard;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.IGuestEntry;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BookingApiExpressCheckoutRequest {
    private final String bookingTermsAndConditions;
    private final v0<EmailEntry> confirmationEmails;
    private final String geoLocationCountry;
    private final v0<IGuestEntry> guests;
    private final v0<PaymentEntry> payments;

    private static class BillingPhoneSerializer implements JsonSerializer<Phone> {
        private BillingPhoneSerializer() {
        }

        public JsonElement serialize(Phone phone, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonElement jsonTree = new Gson().toJsonTree(phone);
            jsonTree.getAsJsonObject().remove(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
            return jsonTree;
        }
    }

    private static class BookingPaymentReference {
        private static final String CANADA_BOOKING_SERVICE_COUNTRY_CODE = "CAN";
        private static final String CANADA_PROFILE_COUNTRY_CODE = "CA";
        private final BillingAddress billingAddress;
        private final PersonName billingName;
        private final String cardSubType;
        private final String cardholderName;
        private final String cvv2;
        private final String id;
        private final String key;
        private final boolean paymentCardScan;

        BookingPaymentReference(CardPaymentMethod cardPaymentMethod, PersonName personName, boolean z) {
            this.id = cardPaymentMethod.getPaymentReference().getId();
            this.key = cardPaymentMethod.getPaymentReference().getKey();
            this.cvv2 = cardPaymentMethod.getCard().getCvv2();
            this.cardSubType = cardPaymentMethod.getCard().getCardType();
            this.cardholderName = cardPaymentMethod.getCard().getCardHolderName();
            BillingAddress billingAddress = cardPaymentMethod.getCard().getBillingAddress();
            this.billingAddress = billingAddress != null ? processCanadaCountryCodeBillingAddress(billingAddress) : billingAddress;
            this.billingName = personName;
            this.paymentCardScan = z;
        }

        private BillingAddress processCanadaCountryCodeBillingAddress(BillingAddress billingAddress) {
            BillingAddress.BillingAddressBuilder billingAddressBuilder = new BillingAddress.BillingAddressBuilder();
            if (CANADA_PROFILE_COUNTRY_CODE.equals(billingAddress.getCountry())) {
                billingAddressBuilder.setCountry(CANADA_BOOKING_SERVICE_COUNTRY_CODE);
            } else {
                billingAddressBuilder.setCountry(billingAddress.getCountry());
            }
            billingAddressBuilder.setAddressLine1(billingAddress.getAddressLine1());
            billingAddressBuilder.setAddressLine2(billingAddress.getAddressLine2());
            billingAddressBuilder.setCity(billingAddress.getCity());
            billingAddressBuilder.setPostalCode(billingAddress.getPostalCode());
            billingAddressBuilder.setStateOrProvince(billingAddress.getState());
            return new BillingAddress(billingAddressBuilder);
        }
    }

    public static class Builder {
        private String bookingTermsAndConditions;
        private v0<EmailEntry> confirmationEmailList;
        private String geoLocationCountry;
        private v0<PaymentEntry> paymentList;
        private PersonName purchaserName;
        private final List<IGuestEntry> guestList = n1.i();
        private final List<Integer> nonPrimaryGuestIndexWithNoName = n1.i();
        private final v0.a<EmailEntry> confirmationEmailListBuilder = v0.m();
        private final v0.a<PaymentEntry> paymentListBuilder = v0.m();

        public Builder addEmail(String str, String str2) {
            s.e(!y.b(str), "email == null or empty");
            s.e(!y.b(str2), "confirmationEmail == null or empty");
            s.e(str.equals(str2), "email != confirmationEmail");
            this.confirmationEmailListBuilder.i(new EmailEntry(str, str2));
            return this;
        }

        public Builder addGuest(IGuestEntry iGuestEntry) {
            s.t(iGuestEntry, "guestEntry == null");
            if (!iGuestEntry.isPrimary() && !SettablePersonName.isProperName(iGuestEntry.getName())) {
                this.nonPrimaryGuestIndexWithNoName.add(Integer.valueOf(this.guestList.size()));
            }
            this.guestList.add(iGuestEntry);
            return this;
        }

        public Builder addPayment(PaymentCard paymentCard, CardPaymentMethod cardPaymentMethod, String str, Price price, Phone phone, boolean z) {
            s.e((cardPaymentMethod == null && paymentCard != null) || (cardPaymentMethod != null && paymentCard == null), "onlyPaymentCardPresent || cardCardPaymentMethod");
            s.e(!y.b(str), "billingEmail == null or empty");
            s.t(price, "totalPrice == null");
            this.paymentListBuilder.i(new PaymentEntry(paymentCard, cardPaymentMethod != null ? new BookingPaymentReference(cardPaymentMethod, this.purchaserName, z) : null, str, price, phone));
            return this;
        }

        public BookingApiExpressCheckoutRequest build() throws IllegalArgumentException {
            this.confirmationEmailList = this.confirmationEmailListBuilder.m();
            this.paymentList = this.paymentListBuilder.m();
            s.e(this.guestList.size() > 0, "guestList.size() == 0");
            s.e(this.confirmationEmailList.size() > 0, "confirmationEmailList.size() == 0");
            s.e(this.paymentList.size() > 0, "paymentList.size() == 0");
            if (this.guestList.size() == this.nonPrimaryGuestIndexWithNoName.size()) {
                Iterator<Integer> it = this.nonPrimaryGuestIndexWithNoName.iterator();
                while (it.hasNext()) {
                    this.guestList.get(it.next().intValue());
                }
            }
            return new BookingApiExpressCheckoutRequest(this);
        }

        public Builder setBookingTermsAndConditions(String str) {
            this.bookingTermsAndConditions = str;
            return this;
        }

        public Builder setGeoLocationCountry(String str) {
            this.geoLocationCountry = str;
            return this;
        }

        public Builder setPurchaserName(PersonName personName) {
            this.purchaserName = personName;
            SettablePersonName.isProperName(personName);
            return this;
        }
    }

    private static final class EmailEntry {
        private final String confirmEmail;
        private final String email;

        private EmailEntry(String str, String str2) {
            this.email = str;
            this.confirmEmail = str2;
        }
    }

    private static class PaymentCardSerializer implements JsonSerializer<PaymentCard> {
        private PaymentCardSerializer() {
        }

        public JsonElement serialize(PaymentCard paymentCard, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonElement jsonTree = new Gson().toJsonTree(paymentCard);
            jsonTree.getAsJsonObject().add("billingName", jsonSerializationContext.serialize(paymentCard.getBillingName(), PersonName.class));
            jsonTree.getAsJsonObject().addProperty("cardType", paymentCard.getPaymentMethodType());
            jsonTree.getAsJsonObject().addProperty("cardSubType", CreditCardUtils.CreditCardType.getFromName(paymentCard.getCardType()).getShortName());
            jsonTree.getAsJsonObject().addProperty("expirationYear", CreditCardUtils.ensureFourDigitYear(paymentCard.getExpirationYear()));
            return jsonTree;
        }
    }

    private static final class PaymentEntry {
        private final BigDecimal amount;
        private final String billingEmail;
        private final Phone billingPhone;
        private final String currency;
        private final PaymentCard paymentCard;
        private final BookingPaymentReference paymentReference;

        private PaymentEntry(PaymentCard paymentCard, BookingPaymentReference bookingPaymentReference, String str, Price price, Phone phone) {
            this.paymentCard = paymentCard;
            this.paymentReference = bookingPaymentReference;
            this.billingEmail = str;
            this.amount = price.getValue();
            this.currency = price.getCurrency().getCurrencyCode();
            this.billingPhone = phone;
        }
    }

    private static class PersonNameSerializer implements JsonSerializer<PersonName> {
        private PersonNameSerializer() {
        }

        public JsonElement serialize(PersonName personName, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            String str = (String) personName.getTitle().g("");
            String str2 = (String) personName.getFirstName().g("");
            String str3 = (String) personName.getMiddleName().g("");
            String str4 = (String) personName.getLastName().g("");
            String str5 = (String) personName.getSuffix().g("");
            if (y.b(str) && y.b(str2) && y.b(str3) && y.b(str4) && y.b(str5)) {
                return null;
            }
            jsonObject.addProperty("prefix", str);
            jsonObject.addProperty(CheckInServiceConstantsKt.PROPERTY_FIRST_NAME, str2);
            jsonObject.addProperty("middleName", str3);
            jsonObject.addProperty(CheckInServiceConstantsKt.PROPERTY_LAST_NAME, str4);
            jsonObject.addProperty("suffix", str5);
            return jsonObject;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static j getEncoder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(PaymentCard.class, new PaymentCardSerializer());
        gsonBuilder.registerTypeAdapter(PersonName.class, new PersonNameSerializer());
        gsonBuilder.registerTypeAdapter(Phone.class, new BillingPhoneSerializer());
        return new j.b(gsonBuilder);
    }

    private BookingApiExpressCheckoutRequest(Builder builder) {
        this.guests = v0.r(builder.guestList);
        this.payments = builder.paymentList;
        this.confirmationEmails = builder.confirmationEmailList;
        this.bookingTermsAndConditions = builder.bookingTermsAndConditions;
        this.geoLocationCountry = builder.geoLocationCountry;
    }
}
