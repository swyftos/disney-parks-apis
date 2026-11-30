package com.disney.wdpro.bookingservices.checkout;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Phone;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.e1;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class UserDataContainer implements Serializable {
    private static final Set<String> CANADA_COUNTRIES_UPPERCASE_NAMES = e1.C("CA", "CANADA", "CAN");
    private static final String US = "US";
    private static final long serialVersionUID = 1;
    private final String accountCountryCode;
    private List<Address> addresses;
    private final p<AffiliationType> affiliationType;
    private final AgeGroup ageGroup;
    private final String assignedEntitlementId;
    private Avatar avatar;
    private Calendar birthDate;
    private boolean canUseMasterData;
    private String email;
    private String gender;
    private final Map<IdType, String> idTypeToIdMap;
    private boolean isConnectedGuest;
    private boolean isMe;
    private final SettablePersonName personName;
    private List<Phone> phones;
    private boolean usingMasterData;

    public enum IdType {
        SWID(CheckoutConstants.SWID),
        GUID("guid"),
        XID("xid"),
        LOCAL_ID("guestLocalId");

        private static final Map<String, IdType> LOOKUP = q1.t();
        private final String id;

        static {
            for (IdType idType : EnumSet.allOf(IdType.class)) {
                s.z(LOOKUP.put(idType.getId(), idType) == null, "User Id type needs to be unique");
            }
        }

        IdType(String str) {
            this.id = str;
        }

        public static IdType findById(String str) {
            IdType idType = LOOKUP.get(str);
            if (idType == null) {
                return null;
            }
            return idType;
        }

        public String getId() {
            return this.id;
        }
    }

    public static class UserDataContainerBuilder {
        private String accountCountryCode;
        private List<Address> addresses;
        private AffiliationType affiliationType;
        private AgeGroup ageGroup;
        private String assignedEntitlementId;
        private Avatar avatar;
        private Calendar birthDate;
        private boolean canUseMasterData;
        private String email;
        private String gender;
        private Map<IdType, String> idTypeToIdMap = q1.t();
        private boolean isConnectedGuest;
        private boolean isMe;
        private SettablePersonName personName;
        private List<Phone> phones;
        private boolean usingMasterData;

        public UserDataContainer build() {
            SettablePersonName settablePersonName = this.personName;
            if (settablePersonName != null && !settablePersonName.getTitle().d()) {
                this.personName.setTitle(CheckoutConstants.GENERIC_TITLE);
            }
            return new UserDataContainer(this);
        }

        public UserDataContainerBuilder setAccountCountryCode(String str) {
            this.accountCountryCode = str;
            return this;
        }

        public UserDataContainerBuilder setAddresses(List<Address> list) {
            this.addresses = list;
            return this;
        }

        public UserDataContainerBuilder setAffiliationType(AffiliationType affiliationType) {
            this.affiliationType = affiliationType;
            return this;
        }

        public UserDataContainerBuilder setAgeGroup(AgeGroup ageGroup) {
            this.ageGroup = ageGroup;
            return this;
        }

        public UserDataContainerBuilder setAssignedEntitlementId(String str) {
            this.assignedEntitlementId = str;
            return this;
        }

        public UserDataContainerBuilder setAvatar(Avatar avatar) {
            this.avatar = avatar;
            return this;
        }

        public UserDataContainerBuilder setBirthDate(Calendar calendar) {
            this.birthDate = calendar;
            return this;
        }

        public UserDataContainerBuilder setCanUseMasterData(boolean z) {
            this.canUseMasterData = z;
            return this;
        }

        public UserDataContainerBuilder setDemographicData(DemographicData demographicData) {
            if (demographicData.getName() != null) {
                this.personName = SettablePersonName.fromPersonName(demographicData.getName());
            }
            setEmail(demographicData.getEmail());
            if (demographicData.getAddress() != null) {
                setAddresses(n1.l(new Address[]{demographicData.getAddress()}));
            }
            if (demographicData.getPhone() != null) {
                setPhones(n1.l(new Phone[]{demographicData.getPhone()}));
            }
            setBirthDate(demographicData.getBirthDate());
            return this;
        }

        public UserDataContainerBuilder setEmail(String str) {
            this.email = str;
            return this;
        }

        public UserDataContainerBuilder setGender(String str) {
            this.gender = str;
            return this;
        }

        public UserDataContainerBuilder setGuestLocalId(String str) {
            this.idTypeToIdMap.put(IdType.LOCAL_ID, y.e(str));
            return this;
        }

        public UserDataContainerBuilder setGuid(String str) {
            this.idTypeToIdMap.put(IdType.GUID, y.e(str));
            return this;
        }

        public UserDataContainerBuilder setIdWithType(IdType idType, String str) {
            this.idTypeToIdMap.put(idType, y.e(str));
            return this;
        }

        public UserDataContainerBuilder setIsConnectedGuest(boolean z) {
            this.isConnectedGuest = z;
            return this;
        }

        public UserDataContainerBuilder setIsMe(boolean z) {
            this.isMe = z;
            return this;
        }

        public UserDataContainerBuilder setPersonName(SettablePersonName settablePersonName) {
            this.personName = settablePersonName;
            return this;
        }

        public UserDataContainerBuilder setPhones(List<Phone> list) {
            this.phones = list;
            return this;
        }

        public UserDataContainerBuilder setSwid(String str) {
            this.idTypeToIdMap.put(IdType.SWID, y.e(str));
            return this;
        }

        public UserDataContainerBuilder setUsingMasterData(boolean z) {
            this.usingMasterData = z;
            return this;
        }

        public UserDataContainerBuilder setXid(String str) {
            this.idTypeToIdMap.put(IdType.XID, y.e(str));
            return this;
        }

        public UserDataContainerBuilder setIdWithType(IdWithType idWithType) {
            if (idWithType != null) {
                this.idTypeToIdMap.put(idWithType.getType(), y.e(idWithType.getId()));
            }
            return this;
        }
    }

    public UserDataContainer(UserDataContainerBuilder userDataContainerBuilder) {
        this.idTypeToIdMap = userDataContainerBuilder.idTypeToIdMap;
        this.email = y.e(userDataContainerBuilder.email);
        this.phones = userDataContainerBuilder.phones;
        this.isMe = userDataContainerBuilder.isMe;
        this.canUseMasterData = userDataContainerBuilder.canUseMasterData;
        this.accountCountryCode = y.e(userDataContainerBuilder.accountCountryCode);
        this.avatar = userDataContainerBuilder.avatar;
        this.birthDate = userDataContainerBuilder.birthDate;
        if (userDataContainerBuilder.personName != null) {
            this.personName = userDataContainerBuilder.personName;
        } else {
            this.personName = new SettablePersonName(null, null, null, null, null);
        }
        this.assignedEntitlementId = userDataContainerBuilder.assignedEntitlementId;
        this.gender = userDataContainerBuilder.gender;
        this.ageGroup = userDataContainerBuilder.ageGroup;
        this.usingMasterData = userDataContainerBuilder.usingMasterData;
        this.affiliationType = p.b(userDataContainerBuilder.affiliationType);
        if (userDataContainerBuilder.addresses == null) {
            this.addresses = n1.i();
        } else {
            this.addresses = n1.j(userDataContainerBuilder.addresses);
        }
        setAddress(this.addresses.isEmpty() ? null : this.addresses.get(0));
        this.isConnectedGuest = userDataContainerBuilder.isConnectedGuest;
    }

    private static boolean isCanadianAccount(UserDataContainer userDataContainer) {
        String accountCountryCode = userDataContainer.getAccountCountryCode();
        return !y.b(accountCountryCode) && CANADA_COUNTRIES_UPPERCASE_NAMES.contains(accountCountryCode.toUpperCase(Locale.US));
    }

    public static boolean isUserFromCanada(UserDataContainer userDataContainer) {
        if (userDataContainer == null) {
            return false;
        }
        return isUserWithCanadaAddress(userDataContainer) || isCanadianAccount(userDataContainer);
    }

    private static boolean isUserWithCanadaAddress(UserDataContainer userDataContainer) {
        for (Address address : userDataContainer.getAddresses()) {
            if (address != null) {
                String country = address.getCountry();
                if (!y.b(country) && CANADA_COUNTRIES_UPPERCASE_NAMES.contains(country.toUpperCase(Locale.US))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static UserDataContainerBuilder newBuilder() {
        return new UserDataContainerBuilder();
    }

    private Address setAddressWithAffiliation(Address address) {
        if (!isStateEnforcementApplied()) {
            return address;
        }
        Address.AddressBuilder addressBuilder = address != null ? new Address.AddressBuilder(address) : new Address.AddressBuilder();
        if (this.affiliationType.d()) {
            addressBuilder.setStateOrProvince(((AffiliationType) this.affiliationType.c()).getStateOrProvinceCode());
            if (AffiliationType.FL_RESIDENT.getId().equals(((AffiliationType) this.affiliationType.c()).getId()) || AffiliationType.SOCAL_RESIDENT.getId().equals(((AffiliationType) this.affiliationType.c()).getId()) || AffiliationType.CAL_RESIDENT.getId().equals(((AffiliationType) this.affiliationType.c()).getId())) {
                addressBuilder.setCountry(US);
            }
        }
        return addressBuilder.build();
    }

    public boolean canUseMasterData() {
        return this.canUseMasterData;
    }

    public boolean equals(Object obj) {
        if (obj instanceof UserDataContainer) {
            UserDataContainer userDataContainer = (UserDataContainer) obj;
            Map<IdType, String> map = this.idTypeToIdMap;
            IdType idType = IdType.SWID;
            String str = map.get(idType);
            String str2 = userDataContainer.idTypeToIdMap.get(idType);
            Map<IdType, String> map2 = this.idTypeToIdMap;
            IdType idType2 = IdType.GUID;
            String str3 = map2.get(idType2);
            String str4 = userDataContainer.idTypeToIdMap.get(idType2);
            Map<IdType, String> map3 = this.idTypeToIdMap;
            IdType idType3 = IdType.XID;
            String str5 = map3.get(idType3);
            String str6 = userDataContainer.idTypeToIdMap.get(idType3);
            if (y.b(str) && y.b(str2) && y.b(str3) && y.b(str4) && y.b(str5) && y.b(str6) && y.b(this.assignedEntitlementId) && y.b(userDataContainer.assignedEntitlementId)) {
                Map<IdType, String> map4 = this.idTypeToIdMap;
                IdType idType4 = IdType.LOCAL_ID;
                return o.a(map4.get(idType4), userDataContainer.idTypeToIdMap.get(idType4));
            }
            boolean zA = o.a(str, str2);
            boolean zA2 = o.a(str3, str4);
            boolean zA3 = o.a(str5, str6);
            boolean zA4 = o.a(this.assignedEntitlementId, userDataContainer.assignedEntitlementId);
            if (zA && zA2 && zA3 && zA4) {
                return true;
            }
        }
        return false;
    }

    public String getAccountCountryCode() {
        return this.accountCountryCode;
    }

    public List<Address> getAddresses() {
        ArrayList arrayListI = n1.i();
        List<Address> list = this.addresses;
        if (list != null) {
            arrayListI.addAll(list);
        }
        return arrayListI;
    }

    public p<AffiliationType> getAffiliationType() {
        return this.affiliationType;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public Avatar getAvatar() {
        return this.avatar;
    }

    public p<Calendar> getBirthDate() {
        return p.b(this.birthDate);
    }

    public String getEmail() {
        return this.email;
    }

    public SettablePersonName getPersonName() {
        return this.personName;
    }

    public List<Phone> getPhones() {
        ArrayList arrayListI = n1.i();
        List<Phone> list = this.phones;
        if (list != null) {
            arrayListI.addAll(list);
        }
        return arrayListI;
    }

    public String getSwid() {
        return this.idTypeToIdMap.get(IdType.SWID);
    }

    public UserData getUserDataFromContainer() {
        s.e(this.personName != null, "name == null");
        List<Address> list = this.addresses;
        Phone phone = null;
        Address address = (list == null || list.isEmpty()) ? null : this.addresses.get(0);
        List<Phone> list2 = this.phones;
        if (list2 != null && !list2.isEmpty()) {
            phone = this.phones.get(0);
        }
        return new UserData(this.idTypeToIdMap.get(IdType.SWID), this.personName, address, phone, this.email, this.idTypeToIdMap.get(IdType.LOCAL_ID), this.idTypeToIdMap.get(IdType.GUID), this.idTypeToIdMap.get(IdType.XID), this.birthDate, this.gender);
    }

    public String getXid() {
        return this.idTypeToIdMap.get(IdType.XID);
    }

    public String getassignedEntitlementId() {
        return this.assignedEntitlementId;
    }

    public int hashCode() {
        String str = this.idTypeToIdMap.get(IdType.SWID);
        String str2 = this.idTypeToIdMap.get(IdType.GUID);
        String str3 = this.idTypeToIdMap.get(IdType.XID);
        return (y.b(str) && y.b(str2) && y.b(str3) && y.b(this.assignedEntitlementId)) ? o.b(new Object[]{this.idTypeToIdMap.get(IdType.LOCAL_ID)}) : o.b(new Object[]{str, str2, str3, this.assignedEntitlementId});
    }

    public boolean isConnectedGuest() {
        return this.isConnectedGuest;
    }

    public boolean isMe() {
        return this.isMe;
    }

    public boolean isStateEnforcementApplied() {
        return this.affiliationType.d() && ((AffiliationType) this.affiliationType.c()).isRegionSpecificAffiliation();
    }

    public boolean isUsingMasterData() {
        return this.usingMasterData;
    }

    public void setAddress(Address address) {
        if (this.addresses == null) {
            this.addresses = n1.i();
        }
        this.addresses.add(0, setAddressWithAffiliation(address));
    }

    public void setBirthDate(Calendar calendar) {
        this.birthDate = calendar;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFirstName(String str) {
        this.personName.setFirstName(str);
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setLastName(String str) {
        this.personName.setLastName(str);
    }

    public void setMiddleName(String str) {
        this.personName.setMiddleName(str);
    }

    public void setPhone(Phone phone) {
        if (this.phones == null) {
            this.phones = n1.i();
        }
        this.phones.add(0, phone);
    }

    public void setSuffix(String str) {
        this.personName.setSuffix(str);
    }

    public void setTitle(String str) {
        this.personName.setTitle(str);
    }

    public void setUsingMasterData(boolean z) {
        this.usingMasterData = z;
    }
}
