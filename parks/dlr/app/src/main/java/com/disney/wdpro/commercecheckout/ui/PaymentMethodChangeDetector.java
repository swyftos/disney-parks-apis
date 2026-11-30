package com.disney.wdpro.commercecheckout.ui;

import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J$\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/PaymentMethodChangeDetector;", "", "<init>", "()V", "currentBasicCardDetailsList", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "hasPaymentChanged", "", "basicCardDetailsList", "listEqualsIgnoreOrder", "list1", "list2", "compareByCard", "card1", "card2", "compareByAddress", "compareByPhone", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentMethodChangeDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodChangeDetector.kt\ncom/disney/wdpro/commercecheckout/ui/PaymentMethodChangeDetector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1740#2,2:65\n1761#2,3:67\n1742#2:70\n*S KotlinDebug\n*F\n+ 1 PaymentMethodChangeDetector.kt\ncom/disney/wdpro/commercecheckout/ui/PaymentMethodChangeDetector\n*L\n27#1:65,2\n28#1:67,3\n27#1:70\n*E\n"})
public final class PaymentMethodChangeDetector {

    @NotNull
    private List<BasicCardDetails> currentBasicCardDetailsList;

    public PaymentMethodChangeDetector() {
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.currentBasicCardDetailsList = arrayListI;
    }

    private final boolean compareByAddress(BasicCardDetails card1, BasicCardDetails card2) {
        Address billingAddress = card1.getBillingAddress();
        String addressLine1 = billingAddress != null ? billingAddress.getAddressLine1() : null;
        Address billingAddress2 = card2.getBillingAddress();
        if (!Intrinsics.areEqual(addressLine1, billingAddress2 != null ? billingAddress2.getAddressLine1() : null)) {
            return false;
        }
        Address billingAddress3 = card1.getBillingAddress();
        String addressLine2 = billingAddress3 != null ? billingAddress3.getAddressLine2() : null;
        Address billingAddress4 = card2.getBillingAddress();
        if (!Intrinsics.areEqual(addressLine2, billingAddress4 != null ? billingAddress4.getAddressLine2() : null)) {
            return false;
        }
        Address billingAddress5 = card1.getBillingAddress();
        String postalCode = billingAddress5 != null ? billingAddress5.getPostalCode() : null;
        Address billingAddress6 = card2.getBillingAddress();
        if (!Intrinsics.areEqual(postalCode, billingAddress6 != null ? billingAddress6.getPostalCode() : null)) {
            return false;
        }
        Address billingAddress7 = card1.getBillingAddress();
        String stateProvince = billingAddress7 != null ? billingAddress7.getStateProvince() : null;
        Address billingAddress8 = card2.getBillingAddress();
        if (!Intrinsics.areEqual(stateProvince, billingAddress8 != null ? billingAddress8.getStateProvince() : null)) {
            return false;
        }
        Address billingAddress9 = card1.getBillingAddress();
        String country = billingAddress9 != null ? billingAddress9.getCountry() : null;
        Address billingAddress10 = card2.getBillingAddress();
        if (!Intrinsics.areEqual(country, billingAddress10 != null ? billingAddress10.getCountry() : null)) {
            return false;
        }
        Address billingAddress11 = card1.getBillingAddress();
        String city = billingAddress11 != null ? billingAddress11.getCity() : null;
        Address billingAddress12 = card2.getBillingAddress();
        return Intrinsics.areEqual(city, billingAddress12 != null ? billingAddress12.getCity() : null);
    }

    private final boolean compareByCard(BasicCardDetails card1, BasicCardDetails card2) {
        return card1.getIssuer() == card2.getIssuer() && card1.getCardType() == card2.getCardType() && Intrinsics.areEqual(card1.getCardHolderName(), card2.getCardHolderName()) && Intrinsics.areEqual(card1.getMaskedCardNumber(), card2.getMaskedCardNumber()) && Intrinsics.areEqual(card1.getExpirationDate(), card2.getExpirationDate()) && Intrinsics.areEqual(card1.getMaskedCardNumber(), card2.getMaskedCardNumber()) && compareByAddress(card1, card2) && compareByPhone(card1, card2);
    }

    private final boolean compareByPhone(BasicCardDetails card1, BasicCardDetails card2) {
        Phone phoneNumber = card1.getPhoneNumber();
        String countryCode = phoneNumber != null ? phoneNumber.getCountryCode() : null;
        Phone phoneNumber2 = card2.getPhoneNumber();
        if (!Intrinsics.areEqual(countryCode, phoneNumber2 != null ? phoneNumber2.getCountryCode() : null)) {
            return false;
        }
        Phone phoneNumber3 = card1.getPhoneNumber();
        String phoneNumber4 = phoneNumber3 != null ? phoneNumber3.getPhoneNumber() : null;
        Phone phoneNumber5 = card2.getPhoneNumber();
        return Intrinsics.areEqual(phoneNumber4, phoneNumber5 != null ? phoneNumber5.getPhoneNumber() : null);
    }

    private final boolean listEqualsIgnoreOrder(List<BasicCardDetails> list1, List<BasicCardDetails> list2) {
        List<BasicCardDetails> list = list2;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (BasicCardDetails basicCardDetails : list) {
            List<BasicCardDetails> list3 = list1;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                return false;
            }
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (compareByCard(basicCardDetails, (BasicCardDetails) it.next())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean hasPaymentChanged(@Nullable List<BasicCardDetails> basicCardDetailsList) {
        if (basicCardDetailsList == null) {
            return false;
        }
        boolean z = !listEqualsIgnoreOrder(this.currentBasicCardDetailsList, basicCardDetailsList);
        this.currentBasicCardDetailsList = basicCardDetailsList;
        return z;
    }
}
