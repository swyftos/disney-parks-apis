package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry;

import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserData;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ApUpgradeGuestAddress;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ApUpgradesGuestEntry extends BasicGuestEntry {
    private final ApUpgradeGuestAddress address;
    private final int age;
    private final String birthDate;
    private final String emailAddress;
    private final String gender;
    private final Phone phoneNumber;
    private final String profileLink;

    public ApUpgradesGuestEntry(UserData userData, boolean z, String str, List<String> list) {
        super(userData, z, str, list);
        this.address = ApUpgradeGuestAddress.fromAddress(userData.getAddress());
        this.phoneNumber = userData.getPhone();
        this.emailAddress = (String) userData.getEmail().h();
        this.profileLink = "";
        this.birthDate = getBirthDate(userData);
        this.age = getAge(userData);
        this.gender = (String) userData.getGender().c();
    }

    private int getAge(UserData userData) {
        if (!userData.getBirthdate().d()) {
            return -1;
        }
        Calendar calendar = (Calendar) userData.getBirthdate().c();
        Calendar calendar2 = Calendar.getInstance();
        int i = calendar2.get(1) - calendar.get(1);
        return calendar2.get(6) < calendar.get(6) ? i - 1 : i;
    }

    private String getBirthDate(UserData userData) {
        return userData.getBirthdate().d() ? new SimpleDateFormat("yyyy-MM-dd").format(((Calendar) userData.getBirthdate().c()).getTime()) : "";
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.BasicGuestEntry, com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.IGuestEntry
    public /* bridge */ /* synthetic */ PersonName getName() {
        return super.getName();
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.BasicGuestEntry, com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.GuestEntry.IGuestEntry
    public /* bridge */ /* synthetic */ boolean isPrimary() {
        return super.isPrimary();
    }
}
