package com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory;

import android.util.Pair;
import com.disney.wdpro.bookingservices.checkout.UserData;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.utils.DateUtils;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassesDelegateUtils;
import com.disney.wdpro.commercecheckout.util.SerializablePair;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class AnnualPassesGuestListFactory {
    private ArrayList<ExpressCheckoutRequest.Guest> guestList;
    private String guestXid;
    private Map<String, String> nameTitles;
    private List<CreateOrderModel.OrderItem> orderItems;
    private List<Pair<String, String>> productInstanceIdItemIdList = n1.i();
    private ProfileEnvironment profileEnvironment;
    private List<SerializablePair<UserDataContainer, p<String>>> userDataContainerList;

    @Inject
    public AnnualPassesGuestListFactory(ProfileEnvironment profileEnvironment) {
        this.profileEnvironment = profileEnvironment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createGuestList() {
        ExpressCheckoutRequest.Address address;
        ExpressCheckoutRequest.Guest.GuestPhone guestPhone;
        String strValueOf;
        int i;
        this.guestList = n1.i();
        createProductInstanceIdItemIdList();
        Iterator<SerializablePair<UserDataContainer, p<String>>> it = this.userDataContainerList.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            SerializablePair<UserDataContainer, p<String>> next = it.next();
            String str = next.first.getPersonName().getTitle().d() ? (String) next.first.getPersonName().getTitle().c() : "";
            ExpressCheckoutRequest.Guest.Name name = new ExpressCheckoutRequest.Guest.Name(str, (String) next.first.getPersonName().getFirstName().c(), (String) next.first.getPersonName().getLastName().c());
            String str2 = null;
            if (next.first.getAddresses().isEmpty()) {
                address = null;
            } else {
                Address address2 = (Address) next.first.getAddresses().get(i2);
                address = new ExpressCheckoutRequest.Address(address2.getCity(), address2.getCountry(), address2.getLine1(), address2.getPostalCode(), address2.getStateOrProvince());
            }
            if (next.first.getPhones().isEmpty()) {
                guestPhone = null;
            } else {
                Phone phone = (Phone) next.first.getPhones().get(i2);
                guestPhone = new ExpressCheckoutRequest.Guest.GuestPhone(phone.getNumber() != null ? phone.getNumber() : "", phone.getPhoneGuid() != null ? phone.getPhoneGuid() : "", phone.isPreferred() != null ? phone.isPreferred().booleanValue() : i2, phone.getType() != null ? phone.getType() : "");
            }
            UserData userDataFromContainer = next.first.getUserDataFromContainer();
            String str3 = (userDataFromContainer == null || !userDataFromContainer.getGuid().d()) ? null : (String) userDataFromContainer.getGuid().c();
            if (userDataFromContainer != null && userDataFromContainer.getXid().d()) {
                str2 = (String) userDataFromContainer.getXid().c();
            }
            if (userDataFromContainer == null || !userDataFromContainer.getGuestLocalId().d()) {
                strValueOf = String.valueOf(i3);
                i3++;
            } else {
                strValueOf = (String) userDataFromContainer.getGuestLocalId().c();
            }
            int i4 = (AgeGroup.CHILD == next.first.getAgeGroup() || ((!next.first.getBirthDate().d() || next.first.getBirthDate().c() == null || !DateUtils.isRequiredAge((Calendar) next.first.getBirthDate().c(), 18)) ? i2 : 1) == 0) ? i2 : 1;
            int age = AnnualPassesDelegateUtils.getAge((Calendar) next.first.getBirthDate().c());
            Iterator<SerializablePair<UserDataContainer, p<String>>> it2 = it;
            int i5 = i3;
            String strG = l.j(' ').g(name.getFirstName(), name.getLastName(), new Object[i2]);
            List<String> itemsAssigned = getItemsAssigned(next.first.getassignedEntitlementId());
            boolean zIsMe = next.first.isMe();
            String str4 = next.first.isMe() ? this.guestXid : str2;
            String swid = next.first.getSwid();
            String str5 = TimeUtility.format(((Calendar) next.first.getBirthDate().c()).getTime());
            String str6 = this.nameTitles.get(str);
            String email = i4 != 0 ? next.first.getEmail() : "";
            if (i4 != 0) {
                i = 0;
            } else {
                i = 0;
                guestPhone = new ExpressCheckoutRequest.Guest.GuestPhone("", "", false, "");
            }
            this.guestList.add(new ExpressCheckoutRequest.Guest(age, strG, str3, itemsAssigned, name, strValueOf, zIsMe, str4, swid, address, str5, str6, email, guestPhone, StringUtils.getProfileLink(next.first.getSwid(), str2, str3, this.profileEnvironment)));
            i2 = i;
            it = it2;
            i3 = i5;
        }
    }

    private void createProductInstanceIdItemIdList() {
        this.productInstanceIdItemIdList.clear();
        for (CreateOrderModel.OrderItem orderItem : this.orderItems) {
            AnnualPass annualPass = orderItem.getAnnualPass();
            if (annualPass != null) {
                for (int i = 0; i < annualPass.getQuantity(); i++) {
                    this.productInstanceIdItemIdList.add(new Pair<>(annualPass.getProductInstanceId(), orderItem.getId()));
                }
            }
        }
    }

    private List<String> getItemsAssigned(final String str) {
        ArrayList arrayListI = n1.i();
        Pair pair = (Pair) h1.g(this.productInstanceIdItemIdList, new t() { // from class: bm.a
            public final boolean apply(Object obj) {
                return str.equals(((Pair) obj).first);
            }
        }, (Object) null);
        if (pair != null) {
            arrayListI.add((String) pair.second);
            this.productInstanceIdItemIdList.remove(pair);
        }
        return arrayListI;
    }

    public List<String> getGuestFirstNames() {
        ArrayList arrayListI = n1.i();
        Iterator<ExpressCheckoutRequest.Guest> it = getGuestList().iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getName().getFirstName());
        }
        return arrayListI;
    }

    public List<String> getGuestLastNames() {
        ArrayList arrayListI = n1.i();
        Iterator<ExpressCheckoutRequest.Guest> it = getGuestList().iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getName().getLastName());
        }
        return arrayListI;
    }

    public List<ExpressCheckoutRequest.Guest> getGuestList() {
        if (this.guestList == null) {
            createGuestList();
        }
        return this.guestList;
    }

    public List<ExpressCheckoutRequest.Guest> getGuestListForPaymentValidation() {
        createGuestList();
        return this.guestList;
    }

    public void init(List<CreateOrderModel.OrderItem> list, List<SerializablePair<UserDataContainer, p<String>>> list2, String str, Map<String, String> map) {
        this.orderItems = list;
        this.userDataContainerList = list2;
        this.guestXid = str;
        this.nameTitles = map;
    }
}
