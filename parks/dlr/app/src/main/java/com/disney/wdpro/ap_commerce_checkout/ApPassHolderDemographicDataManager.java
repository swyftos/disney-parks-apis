package com.disney.wdpro.ap_commerce_checkout;

import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticket_sales_base_lib.business.SettablePersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserData;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.disney.wdpro.ticket_sales_base_lib.utils.SerializablePair;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.d2;
import com.google.common.collect.o0;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ApPassHolderDemographicDataManager implements APDemographicInfoFragment.DemographicDataResultHandler {
    private final APCommerceCheckoutManager apCommerceCheckoutManager;
    private HashMap<String, UserDataContainer> assignedEntitlementIdToUserDataContainerMap;
    private Set<String> assignedEntitlementIdsUsingMasterData;
    private UserDataContainer masterUser;
    private o0<NameFields, String> nameFieldsToAssignedEntitlementIdsNotEditable;
    private ArrayList<SerializablePair<UserDataContainer, p<String>>> passholderItemList;
    private Profile profile;
    private String purchaseSwid;
    private p<HashMap<String, AgeGroup>> ticketItemsEntitlementIdToAgeGroupMap;
    private Map<String, String> titleToGenderMap;
    private Map<UserDataContainer, Integer> userDataContainerToGuestNumberMap;
    private WebStoreId webStoreId;

    /* JADX INFO: renamed from: com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId;

        static {
            int[] iArr = new int[WebStoreId.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId = iArr;
            try {
                iArr[WebStoreId.WDW_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId[WebStoreId.DLR_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class DemographicBasicInfo {
        final String birthDate;
        final String categoryType;
        final SettablePersonName name;

        DemographicBasicInfo(String str, SettablePersonName settablePersonName, String str2) {
            this.categoryType = str;
            this.name = settablePersonName;
            this.birthDate = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && DemographicBasicInfo.class == obj.getClass()) {
                DemographicBasicInfo demographicBasicInfo = (DemographicBasicInfo) obj;
                if (this.categoryType.equals(demographicBasicInfo.categoryType) && this.name.equals(demographicBasicInfo.name) && this.birthDate.equals(demographicBasicInfo.birthDate)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.categoryType.hashCode() + this.name.hashCode() + this.birthDate.hashCode();
        }
    }

    public enum NameFields {
        TITLE,
        FIRST_NAME,
        LAST_NAME
    }

    public ApPassHolderDemographicDataManager(APCommerceCheckoutManager aPCommerceCheckoutManager) {
        this.apCommerceCheckoutManager = aPCommerceCheckoutManager;
    }

    private void addNamesFromTicketItems(HashMap<String, PersonName> map) {
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : this.passholderItemList) {
            PersonName personName = map.get(((UserDataContainer) serializablePair.first).getassignedEntitlementId());
            if (personName != null) {
                EnumMap<NameFields, Boolean> enumMapFillName = fillName((UserDataContainer) serializablePair.first, personName);
                NameFields nameFields = NameFields.TITLE;
                if (enumMapFillName.get(nameFields).booleanValue()) {
                    this.nameFieldsToAssignedEntitlementIdsNotEditable.put(nameFields, ((UserDataContainer) serializablePair.first).getassignedEntitlementId());
                }
                NameFields nameFields2 = NameFields.FIRST_NAME;
                if (enumMapFillName.get(nameFields2).booleanValue()) {
                    this.nameFieldsToAssignedEntitlementIdsNotEditable.put(nameFields2, ((UserDataContainer) serializablePair.first).getassignedEntitlementId());
                }
                NameFields nameFields3 = NameFields.LAST_NAME;
                if (enumMapFillName.get(nameFields3).booleanValue()) {
                    this.nameFieldsToAssignedEntitlementIdsNotEditable.put(nameFields3, ((UserDataContainer) serializablePair.first).getassignedEntitlementId());
                }
            }
        }
    }

    private void fillAddress(UserDataContainer userDataContainer, Profile profile) {
        if (profile.getAddresses().isEmpty() || profile.getShippingAddress() == null) {
            return;
        }
        Address shippingAddress = profile.getShippingAddress();
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        addressBuilder.setLine1(shippingAddress.getLine1());
        addressBuilder.setLine2(shippingAddress.getLine2());
        addressBuilder.setLine3(shippingAddress.getLine3());
        addressBuilder.setCity(shippingAddress.getCity());
        addressBuilder.setStateOrProvince(shippingAddress.getStateOrProvince());
        addressBuilder.setCountry(shippingAddress.getCountry());
        addressBuilder.setPostalCode(shippingAddress.getPostalCode());
        userDataContainer.setAddress(addressBuilder.build());
    }

    private void fillBirthDate(UserDataContainer userDataContainer, Profile profile) {
        if (profile == null || profile.getDateOfBirth() == null) {
            return;
        }
        userDataContainer.setBirthDate(StringUtils.getCalendarFromStringDate(profile.getDateOfBirth()));
    }

    private EnumMap<NameFields, Boolean> fillName(UserDataContainer userDataContainer, PersonName personName) {
        EnumMap<NameFields, Boolean> enumMapS = q1.s(NameFields.class);
        NameFields nameFields = NameFields.TITLE;
        Boolean bool = Boolean.FALSE;
        enumMapS.put(nameFields, bool);
        NameFields nameFields2 = NameFields.FIRST_NAME;
        enumMapS.put(nameFields2, bool);
        NameFields nameFields3 = NameFields.LAST_NAME;
        enumMapS.put(nameFields3, bool);
        if (personName != null) {
            if (personName.getTitle().d() && !y.b((String) personName.getTitle().c())) {
                userDataContainer.setTitle((String) personName.getTitle().c());
                enumMapS.put(nameFields, Boolean.TRUE);
            }
            if (personName.getFirstName().d() && !y.b((String) personName.getFirstName().c())) {
                userDataContainer.setFirstName((String) personName.getFirstName().c());
                enumMapS.put(nameFields2, Boolean.TRUE);
            }
            if (personName.getLastName().d() && !y.b((String) personName.getLastName().c())) {
                userDataContainer.setLastName((String) personName.getLastName().c());
                enumMapS.put(nameFields3, Boolean.TRUE);
            }
        }
        return enumMapS;
    }

    private UserDataContainer getMasterUser() {
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId[this.webStoreId.ordinal()];
        if (i == 1) {
            UserDataContainer userDataContainerFromSWID = getUserDataContainerFromSWID(this.purchaseSwid);
            return userDataContainerFromSWID == null ? (UserDataContainer) this.passholderItemList.get(0).first : userDataContainerFromSWID;
        }
        if (i == 2) {
            return (UserDataContainer) this.passholderItemList.get(0).first;
        }
        throw new UnsupportedOperationException("Ap functionality not supported in WDW and DLR Parks only.");
    }

    private UserDataContainer getUserDataContainerFromSWID(String str) {
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : this.passholderItemList) {
            String swid = ((UserDataContainer) serializablePair.first).getSwid();
            if (swid != null && swid.equals(str)) {
                return (UserDataContainer) serializablePair.first;
            }
        }
        return null;
    }

    private void sortPassHolderItems() {
        Collections.sort(this.passholderItemList, d2.allEqual().nullsLast().compound(new Comparator<SerializablePair<UserDataContainer, p<String>>>() { // from class: com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager.1
            @Override // java.util.Comparator
            public int compare(SerializablePair<UserDataContainer, p<String>> serializablePair, SerializablePair<UserDataContainer, p<String>> serializablePair2) {
                int iCompare = d2.allEqual().nullsLast().compare(((UserDataContainer) serializablePair.first).getSwid(), ((UserDataContainer) serializablePair2.first).getSwid());
                if (iCompare != 0) {
                    return iCompare;
                }
                boolean zA = o.a(ApPassHolderDemographicDataManager.this.purchaseSwid, ((UserDataContainer) serializablePair.first).getSwid());
                boolean zA2 = o.a(ApPassHolderDemographicDataManager.this.purchaseSwid, ((UserDataContainer) serializablePair2.first).getSwid());
                int i = 0;
                if (zA) {
                    if (!zA2) {
                        i = -1;
                    }
                } else if (zA2) {
                    i = 1;
                }
                if (i != 0) {
                    return i;
                }
                return d2.natural().nullsLast().compare(ApUtils.buildStringName(((UserDataContainer) serializablePair.first).getPersonName()), ApUtils.buildStringName(((UserDataContainer) serializablePair2.first).getPersonName()));
            }
        }));
    }

    public int getGuestNumber(String str) {
        return this.userDataContainerToGuestNumberMap.get(getUserDataContainerFromAssignedEntitlementId(str)).intValue();
    }

    public UserData getMasterUserData() {
        return this.masterUser.getUserDataFromContainer();
    }

    public ArrayList<SerializablePair<UserDataContainer, p<String>>> getPassholderItemList() {
        return this.passholderItemList;
    }

    public UserDataContainer getUserDataContainerFromAssignedEntitlementId(String str) {
        return this.assignedEntitlementIdToUserDataContainerMap.get(str);
    }

    public UserData getUserDataFromProfileData() {
        UserDataContainer userDataContainerBuild = new UserDataContainer.UserDataContainerBuilder().build();
        Profile profile = this.profile;
        if (profile != null) {
            fillName(userDataContainerBuild, profile.getName());
            fillAddress(userDataContainerBuild, this.profile);
            fillBirthDate(userDataContainerBuild, this.profile);
            userDataContainerBuild.setPhone(this.profile.getMobilePhone() != null ? this.profile.getMobilePhone() : this.profile.getHomePhone());
            userDataContainerBuild.setEmail(this.profile.getEmail());
        }
        return userDataContainerBuild.getUserDataFromContainer();
    }

    public WebStoreId getWebStoreId() {
        return this.webStoreId;
    }

    public boolean hasDemographicDataForAllGuests() {
        ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList = this.passholderItemList;
        if (arrayList == null) {
            return false;
        }
        Iterator<SerializablePair<UserDataContainer, p<String>>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((UserDataContainer) it.next().first).getUserDataFromContainer().isUserDemographicDataAvailable()) {
                return false;
            }
        }
        return true;
    }

    public boolean hasDuplicateDemographicBasicInfo() {
        ArrayList<SerializablePair<UserDataContainer, p<String>>> passholderItemList = getPassholderItemList();
        if (passholderItemList == null) {
            return false;
        }
        HashSet hashSetG = t2.g();
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : passholderItemList) {
            UserDataContainer userDataContainer = (UserDataContainer) serializablePair.first;
            String str = (String) ((p) serializablePair.second).g("");
            if (!userDataContainer.getUserDataFromContainer().isUserDemographicDataAvailable()) {
                return false;
            }
            if (!hashSetG.add(new DemographicBasicInfo(str, userDataContainer.getPersonName(), ApUtils.buildStringBirthDate(userDataContainer.getBirthDate())))) {
                return true;
            }
        }
        return false;
    }

    public boolean isMasterUser(String str) {
        return str.equals(this.masterUser.getassignedEntitlementId());
    }

    public boolean isNameFieldNotEditable(NameFields nameFields, String str) {
        return this.nameFieldsToAssignedEntitlementIdsNotEditable.f(nameFields, str);
    }

    public boolean isUsingMasterData(String str) {
        return this.assignedEntitlementIdsUsingMasterData.contains(str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataResultHandler
    public void onDataCaptured(DemographicData demographicData, String str) {
        UserDataContainer userDataContainerFromAssignedEntitlementId = getUserDataContainerFromAssignedEntitlementId(str);
        s.t(userDataContainerFromAssignedEntitlementId, "No user data container found corresponding to entitlementId: " + str);
        userDataContainerFromAssignedEntitlementId.setTitle((String) demographicData.getName().getTitle().c());
        userDataContainerFromAssignedEntitlementId.setFirstName((String) demographicData.getName().getFirstName().c());
        userDataContainerFromAssignedEntitlementId.setLastName((String) demographicData.getName().getLastName().c());
        String str2 = this.titleToGenderMap.get(demographicData.getName().getTitle().c());
        s.t(str2, "No Gender found corresponding to title: " + demographicData.getName().getTitle());
        userDataContainerFromAssignedEntitlementId.setGender(str2);
        userDataContainerFromAssignedEntitlementId.setBirthDate(demographicData.getBirthDate());
        userDataContainerFromAssignedEntitlementId.setAddress(demographicData.getAddress());
        Phone phone = userDataContainerFromAssignedEntitlementId.getUserDataFromContainer().getPhone();
        userDataContainerFromAssignedEntitlementId.setPhone(phone == null ? new Phone(demographicData.getPhone().getId(), demographicData.getPhone().getNumber(), demographicData.getPhone().getType(), demographicData.getPhone().isPreferred()) : new Phone(phone.getId(), demographicData.getPhone().getNumber(), phone.getType(), phone.isPreferred()));
        userDataContainerFromAssignedEntitlementId.setEmail(demographicData.getEmail());
        if (isMasterUser(str)) {
            onMasterUserDataUpdated();
        } else {
            setUseMasterData(str, demographicData.isUsingMasterData());
        }
    }

    public void onMasterUserDataUpdated() {
        Iterator<String> it = this.assignedEntitlementIdsUsingMasterData.iterator();
        while (it.hasNext()) {
            UserDataContainer userDataContainerFromAssignedEntitlementId = getUserDataContainerFromAssignedEntitlementId(it.next());
            userDataContainerFromAssignedEntitlementId.setAddress((Address) this.masterUser.getAddresses().get(0));
            userDataContainerFromAssignedEntitlementId.setPhone((Phone) this.masterUser.getPhones().get(0));
            userDataContainerFromAssignedEntitlementId.setEmail(this.masterUser.getEmail());
        }
    }

    public void setPassholderItemList(ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList, String str, WebStoreId webStoreId, Map<String, String> map, p<HashMap<String, PersonName>> pVar) {
        this.passholderItemList = arrayList;
        this.purchaseSwid = str;
        this.webStoreId = webStoreId;
        this.titleToGenderMap = map;
        this.assignedEntitlementIdsUsingMasterData = t2.g();
        this.nameFieldsToAssignedEntitlementIdsNotEditable = o0.O();
        if (pVar.d()) {
            addNamesFromTicketItems((HashMap) pVar.c());
        }
        sortPassHolderItems();
        this.assignedEntitlementIdToUserDataContainerMap = q1.t();
        this.userDataContainerToGuestNumberMap = q1.t();
        int i = 0;
        while (i < arrayList.size()) {
            SerializablePair<UserDataContainer, p<String>> serializablePair = arrayList.get(i);
            this.assignedEntitlementIdToUserDataContainerMap.put(((UserDataContainer) serializablePair.first).getassignedEntitlementId(), (UserDataContainer) serializablePair.first);
            i++;
            this.userDataContainerToGuestNumberMap.put((UserDataContainer) serializablePair.first, Integer.valueOf(i));
        }
        this.masterUser = getMasterUser();
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public void setUseMasterData(String str, boolean z) {
        if (z) {
            this.assignedEntitlementIdsUsingMasterData.add(str);
        } else {
            this.assignedEntitlementIdsUsingMasterData.remove(str);
        }
    }
}
