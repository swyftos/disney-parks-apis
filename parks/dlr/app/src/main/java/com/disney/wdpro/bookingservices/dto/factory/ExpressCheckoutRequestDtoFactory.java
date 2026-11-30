package com.disney.wdpro.bookingservices.dto.factory;

import com.disney.wdpro.bookingservices.dto.request.ExpressCheckoutRequestDto;
import com.disney.wdpro.bookingservices.model.annualpass.BillingDetails;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory;", "", "<init>", "()V", "getExpressCheckoutRequestDto", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto;", "model", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;", "getBillingDetails", "", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$BillingDetails;", "billingDetailsList", "Lcom/disney/wdpro/bookingservices/model/annualpass/BillingDetails;", "getBillingPhoneDto", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$Guest$GuestPhone;", "phone", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$Payment$BillingPhone;", "payment", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment;", "getPaymentReferenceDto", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$Payment$PaymentReference;", "getAddressDto", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$Address;", "address", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "getAddressDtoNullable", "getBillingNameDto", "Lcom/disney/wdpro/bookingservices/dto/request/ExpressCheckoutRequestDto$Payment$PaymentReference$BillingName;", "billingName", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Payment$PaymentReference$BillingName;", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpressCheckoutRequestDtoFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressCheckoutRequestDtoFactory.kt\ncom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1563#2:141\n1634#2,3:142\n1563#2:145\n1634#2,3:146\n*S KotlinDebug\n*F\n+ 1 ExpressCheckoutRequestDtoFactory.kt\ncom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory\n*L\n19#1:141\n19#1:142,3\n64#1:145\n64#1:146,3\n*E\n"})
public final class ExpressCheckoutRequestDtoFactory {
    @Inject
    public ExpressCheckoutRequestDtoFactory() {
    }

    private final ExpressCheckoutRequestDto.Address getAddressDto(ExpressCheckoutRequest.Address address) {
        return new ExpressCheckoutRequestDto.Address(address.getCity(), address.getCountry(), address.getLine1(), address.getPostalCode(), address.getStateOrProvince());
    }

    private final ExpressCheckoutRequestDto.Address getAddressDtoNullable(ExpressCheckoutRequest.Address address) {
        if (address != null) {
            return new ExpressCheckoutRequestDto.Address(address.getCity(), address.getCountry(), address.getLine1(), address.getPostalCode(), address.getStateOrProvince());
        }
        return null;
    }

    private final List<ExpressCheckoutRequestDto.BillingDetails> getBillingDetails(List<BillingDetails> billingDetailsList) {
        if (billingDetailsList == null) {
            return new ArrayList();
        }
        List<BillingDetails> list = billingDetailsList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BillingDetails billingDetails : list) {
            arrayList.add(new ExpressCheckoutRequestDto.BillingDetails(billingDetails.getBillingPhone(), billingDetails.getCardNumber(), billingDetails.getExpirationDate(), billingDetails.getIssuerName(), billingDetails.getCardholderName(), new ExpressCheckoutRequestDto.Address(billingDetails.getBillingAddress().getCity(), billingDetails.getBillingAddress().getCountry(), billingDetails.getBillingAddress().getAddressLine(), billingDetails.getBillingAddress().getPostalCode(), billingDetails.getBillingAddress().getStateOrProvince())));
        }
        return arrayList;
    }

    private final ExpressCheckoutRequestDto.Payment.PaymentReference.BillingName getBillingNameDto(ExpressCheckoutRequest.Payment.PaymentReference.BillingName billingName) {
        return new ExpressCheckoutRequestDto.Payment.PaymentReference.BillingName(billingName.getFirstName(), billingName.getLastName(), billingName.getTitle());
    }

    private final ExpressCheckoutRequestDto.Guest.GuestPhone getBillingPhoneDto(ExpressCheckoutRequest.Guest.GuestPhone phone) {
        if (phone == null) {
            return null;
        }
        return new ExpressCheckoutRequestDto.Guest.GuestPhone(phone.getNumber(), phone.getPhoneGuid(), phone.getPreferred(), phone.getType());
    }

    private final ExpressCheckoutRequestDto.Payment.PaymentReference getPaymentReferenceDto(ExpressCheckoutRequest.Payment payment) {
        return new ExpressCheckoutRequestDto.Payment.PaymentReference(getAddressDto(payment.getPaymentReference().getBillingAddress()), getBillingNameDto(payment.getPaymentReference().getBillingName()), payment.getPaymentReference().getCardSubType(), payment.getPaymentReference().getCardholderName(), payment.getPaymentReference().getCvv2(), payment.getPaymentReference().getId(), payment.getPaymentReference().getKey(), payment.getPaymentReference().getPaymentCardScan());
    }

    @NotNull
    public final ExpressCheckoutRequestDto getExpressCheckoutRequestDto(@NotNull ExpressCheckoutRequest model) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(model, "model");
        List listListOf = CollectionsKt.listOf(new ExpressCheckoutRequestDto.ConfirmationEmail(model.getConfirmationEmail(), model.getConfirmationEmail()));
        List<ExpressCheckoutRequest.Guest> guests = model.getGuests();
        if (guests != null) {
            List<ExpressCheckoutRequest.Guest> list = guests;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ExpressCheckoutRequest.Guest guest : list) {
                arrayList2.add(new ExpressCheckoutRequestDto.Guest(guest.getAge(), guest.getGuestName(), guest.getGuid(), guest.getItemsAssigned(), new ExpressCheckoutRequestDto.Guest.Name(guest.getName().getPrefix(), guest.getName().getFirstName(), guest.getName().getLastName()), guest.getParticipantId(), guest.getPrimary(), guest.getXid(), guest.getSwid(), getAddressDtoNullable(guest.getAddress()), guest.getBirthDate(), guest.getGender(), guest.getEmailAddress(), getBillingPhoneDto(guest.getPhoneNumber()), guest.getProfileLink()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ExpressCheckoutRequest.Payment payment = model.getPayment();
        return new ExpressCheckoutRequestDto(model.getBookingTermsAndConditions(), listListOf, model.getGeoLocationCountry(), arrayList, payment != null ? CollectionsKt.listOf(new ExpressCheckoutRequestDto.Payment(payment.getAmount(), payment.getBillingEmail(), getBillingPhoneDto(payment), payment.getCurrency(), getPaymentReferenceDto(payment))) : null, model.getPaymentSessionToken(), getBillingDetails(model.getBillingDetails()));
    }

    private final ExpressCheckoutRequestDto.Payment.BillingPhone getBillingPhoneDto(ExpressCheckoutRequest.Payment payment) {
        return new ExpressCheckoutRequestDto.Payment.BillingPhone(payment.getBillingPhone().getInternationalPrefix(), payment.getBillingPhone().getNumber(), payment.getBillingPhone().getPreferred(), payment.getBillingPhone().getType());
    }
}
