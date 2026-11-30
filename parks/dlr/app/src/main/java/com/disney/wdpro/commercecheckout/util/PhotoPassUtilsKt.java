package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002\u001a\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001aH\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"ADULT_DEFAULT", "", "PARTICIPANT_ID", "", "getAddress", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Address;", "address", "Lcom/disney/wdpro/service/model/Address;", "getPhone", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest$GuestPhone;", "phone", "", "Lcom/disney/wdpro/service/model/Phone;", "buildGuestList", "", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest$Guest;", "guid", "xid", "swid", "profile", "Lcom/disney/wdpro/service/model/Profile;", "createOrderResponseEvent", "Lcom/disney/wdpro/commercecheckout/ui/managers/CommerceCheckoutDataManager$CreateOrderResponseEvent;", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "commerce-checkout-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassUtils.kt\ncom/disney/wdpro/commercecheckout/util/PhotoPassUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1869#2,2:80\n1563#2:82\n1634#2,3:83\n*S KotlinDebug\n*F\n+ 1 PhotoPassUtils.kt\ncom/disney/wdpro/commercecheckout/util/PhotoPassUtilsKt\n*L\n34#1:80,2\n59#1:82\n59#1:83,3\n*E\n"})
public final class PhotoPassUtilsKt {
    public static final int ADULT_DEFAULT = 18;

    @NotNull
    public static final String PARTICIPANT_ID = "0";

    @NotNull
    public static final List<ExpressCheckoutRequest.Guest> buildGuestList(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Profile profile, @Nullable CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent, @Nullable ProfileEnvironment profileEnvironment) {
        String str4;
        ArrayList arrayList;
        CreateOrderModel payload;
        List orderItems;
        p lastName;
        String str5;
        p firstName;
        if (profile != null) {
            PersonName name = profile.getName();
            String str6 = "";
            if (name == null || (firstName = name.getFirstName()) == null || (str4 = (String) firstName.c()) == null) {
                str4 = "";
            }
            PersonName name2 = profile.getName();
            if (name2 != null && (lastName = name2.getLastName()) != null && (str5 = (String) lastName.c()) != null) {
                str6 = str5;
            }
            ExpressCheckoutRequest.Guest.Name name3 = new ExpressCheckoutRequest.Guest.Name(str4, str6);
            String str7 = name3.getFirstName() + " " + name3.getLastName();
            if (createOrderResponseEvent == null || (payload = createOrderResponseEvent.getPayload()) == null || (orderItems = payload.getOrderItems()) == null) {
                arrayList = new ArrayList();
            } else {
                List list = orderItems;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CreateOrderModel.OrderItem) it.next()).getId());
                }
            }
            List<ExpressCheckoutRequest.Guest> listMutableListOf = CollectionsKt.mutableListOf(new ExpressCheckoutRequest.Guest[]{new ExpressCheckoutRequest.Guest(18, str7, str, arrayList, name3, PARTICIPANT_ID, true, str2, str3, getAddress(profile.getShippingAddress()), profile.getDateOfBirth(), profile.getGender(), profile.getEmail(), getPhone(profile.getPhones()), StringUtils.getProfileLink(str3, str2, str, profileEnvironment))});
            if (listMutableListOf != null) {
                return listMutableListOf;
            }
        }
        return new ArrayList();
    }

    private static final ExpressCheckoutRequest.Address getAddress(Address address) {
        if (address == null) {
            return null;
        }
        String city = address.getCity();
        Intrinsics.checkNotNull(city);
        String country = address.getCountry();
        Intrinsics.checkNotNull(country);
        String stateOrProvince = address.getStateOrProvince();
        String postalCode = address.getPostalCode();
        Intrinsics.checkNotNull(postalCode);
        String line1 = address.getLine1();
        Intrinsics.checkNotNull(line1);
        return new ExpressCheckoutRequest.Address(city, country, line1, postalCode, stateOrProvince);
    }

    private static final ExpressCheckoutRequest.Guest.GuestPhone getPhone(List<Phone> list) {
        for (Phone phone : list) {
            if (phone.getId() != null) {
                String number = phone.getNumber();
                if (number == null) {
                    number = "";
                }
                String id = phone.getId();
                boolean zAreEqual = Intrinsics.areEqual(phone.isPreferred(), Boolean.TRUE);
                String type = phone.getType();
                return new ExpressCheckoutRequest.Guest.GuestPhone(number, id, zAreEqual, type != null ? type : "");
            }
        }
        return null;
    }
}
