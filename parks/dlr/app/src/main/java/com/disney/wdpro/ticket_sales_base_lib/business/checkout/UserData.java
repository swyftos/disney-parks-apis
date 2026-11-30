package com.disney.wdpro.ticket_sales_base_lib.business.checkout;

import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.y;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_NULL_PARAM_DEREF"})
public class UserData implements Serializable {
    public static final int MINIMUM_AGE_FOR_EMAIL_PHONE_DEMOGRAPHIC_INFORMATION = 18;
    private static final long serialVersionUID = 1;
    private final Address address;
    private final Calendar birthdate;
    private final String email;
    private final String gender;
    private final String guestLocalId;
    private final String guid;
    private final PersonName name;
    private final Phone phone;
    private final String swid;
    private final String xid;

    UserData(String str, PersonName personName, Address address, Phone phone, String str2, String str3, String str4, String str5, Calendar calendar, String str6) {
        this.name = personName;
        this.swid = str;
        this.address = address;
        this.phone = phone;
        this.email = str2;
        this.guestLocalId = str3;
        this.guid = str4;
        this.xid = str5;
        this.birthdate = calendar;
        this.gender = str6;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof UserData)) {
            UserData userData = (UserData) obj;
            boolean zA = o.a(this.swid, userData.swid);
            boolean zA2 = o.a(this.guestLocalId, userData.guestLocalId);
            boolean zA3 = o.a(this.guid, userData.guid);
            if (zA2 && zA && zA3) {
                return true;
            }
        }
        return false;
    }

    public Address getAddress() {
        return this.address;
    }

    public p<Calendar> getBirthdate() {
        return p.b(this.birthdate);
    }

    public p<String> getEmail() {
        return p.b(this.email);
    }

    public p<String> getGender() {
        return p.b(this.gender);
    }

    public p<String> getGuid() {
        return p.b(this.guid);
    }

    public PersonName getName() {
        return this.name;
    }

    public Phone getPhone() {
        return this.phone;
    }

    public p<String> getSwid() {
        return p.b(this.swid);
    }

    public p<String> getXid() {
        return p.b(this.xid);
    }

    public int hashCode() {
        return o.b(new Object[]{this.swid, this.guestLocalId, this.guid});
    }

    public boolean isUserDemographicDataAvailable() {
        Address address;
        Calendar calendar;
        if (!y.b(this.name.getTitle().d() ? (String) this.name.getTitle().c() : null)) {
            if (!y.b(this.name.getFirstName().d() ? (String) this.name.getFirstName().c() : null)) {
                if (!y.b(this.name.getLastName().d() ? (String) this.name.getLastName().c() : null) && (address = this.address) != null && !y.b(address.getCountry()) && !y.b(this.address.getLine1()) && !y.b(this.address.getCity()) && !y.b(this.address.getStateOrProvince()) && !y.b(this.address.getPostalCode()) && (calendar = this.birthdate) != null && this.gender != null) {
                    if (!DateUtils.isRequiredAge(calendar, 18)) {
                        return true;
                    }
                    Phone phone = this.phone;
                    if (phone != null && !y.b(phone.getNumber()) && !y.b(this.email)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
