package com.disney.wdpro.ap_commerce_checkout;

import android.content.Context;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserData;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.google.common.base.p;
import com.google.common.base.s;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class DemographicDataFragmentConfiguratorImpl implements APDemographicInfoFragment.DemographicDataFragmentConfigurator {
    private final ApPassHolderDemographicDataManager apPassHolderDemographicDataManager;
    private final Context context;
    private final x time;

    public DemographicDataFragmentConfiguratorImpl(Context context, ApPassHolderDemographicDataManager apPassHolderDemographicDataManager, x xVar) {
        this.apPassHolderDemographicDataManager = apPassHolderDemographicDataManager;
        this.time = xVar;
        this.context = context;
    }

    private UserDataContainer getUserDataContainer(String str) {
        UserDataContainer userDataContainerFromAssignedEntitlementId = this.apPassHolderDemographicDataManager.getUserDataContainerFromAssignedEntitlementId(str);
        s.z(userDataContainerFromAssignedEntitlementId != null, "Guest in memory id doest not correspond to any user.");
        return userDataContainerFromAssignedEntitlementId;
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<AffiliationType> getAffiliationType(String str) {
        return getUserDataContainer(str).getAffiliationType();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public DemographicData getMasterData() {
        UserData masterUserData = this.apPassHolderDemographicDataManager.getMasterUserData();
        DemographicData.DemographicDataBuilder demographicDataBuilderWithAddress = DemographicData.DemographicDataBuilder.getInstance().withName(masterUserData.getName()).withPhone(masterUserData.getPhone()).withAddress(masterUserData.getAddress());
        if (masterUserData.getEmail().d()) {
            demographicDataBuilderWithAddress.withEmail((String) masterUserData.getEmail().c());
        }
        return demographicDataBuilderWithAddress.build();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public DemographicData getPrePopulateDemographicData(String str) {
        UserData userDataFromContainer = getUserDataContainer(str).getUserDataFromContainer();
        DemographicData.DemographicDataBuilder demographicDataBuilder = DemographicData.DemographicDataBuilder.getInstance();
        demographicDataBuilder.withName(userDataFromContainer.getName());
        if (userDataFromContainer.getBirthdate().d()) {
            demographicDataBuilder.withBirthdate((Calendar) userDataFromContainer.getBirthdate().c());
        }
        if (this.apPassHolderDemographicDataManager.isMasterUser(str) && !userDataFromContainer.isUserDemographicDataAvailable()) {
            userDataFromContainer = this.apPassHolderDemographicDataManager.getUserDataFromProfileData();
        }
        demographicDataBuilder.withAddress(userDataFromContainer.getAddress());
        demographicDataBuilder.withPhone(userDataFromContainer.getPhone());
        if (userDataFromContainer.getEmail().d()) {
            demographicDataBuilder.withEmail((String) userDataFromContainer.getEmail().c());
        }
        demographicDataBuilder.withShouldUseMasterData(this.apPassHolderDemographicDataManager.isUsingMasterData(str));
        return demographicDataBuilder.build();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<String> getRegionRestrictedStateCode(String str) {
        UserDataContainer userDataContainer = getUserDataContainer(str);
        return !userDataContainer.isStateEnforcementApplied() ? p.a() : p.e(((AffiliationType) userDataContainer.getAffiliationType().c()).getStateOrProvinceCode());
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<String> getSubTitle(String str) {
        return p.e(String.format(this.context.getString(R.string.subtitle), Integer.valueOf(this.apPassHolderDemographicDataManager.getGuestNumber(str)), getUserDataContainer(str).getAgeGroup() == AgeGroup.CHILD ? this.context.getString(R.string.child_subtitle) : this.context.getString(R.string.adult_subtitle)));
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public WebStoreId getWebStoreId() {
        return this.apPassHolderDemographicDataManager.getWebStoreId();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isFirstNameEditable(String str) {
        return !this.apPassHolderDemographicDataManager.isNameFieldNotEditable(ApPassHolderDemographicDataManager.NameFields.FIRST_NAME, str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isLastNameEditable(String str) {
        return !this.apPassHolderDemographicDataManager.isNameFieldNotEditable(ApPassHolderDemographicDataManager.NameFields.LAST_NAME, str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isPhoneEmailApplicable(Calendar calendar, String str) {
        if (calendar == null) {
            return false;
        }
        return DateUtils.isRequiredAge(calendar, 18);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isSyncMaster(String str) {
        return this.apPassHolderDemographicDataManager.isUsingMasterData(str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isTitleEditable(String str) {
        return !this.apPassHolderDemographicDataManager.isNameFieldNotEditable(ApPassHolderDemographicDataManager.NameFields.TITLE, str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public void setUserDataContainer(UserDataContainer userDataContainer) {
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean showSyncMasterCheckbox(String str) {
        if (this.apPassHolderDemographicDataManager.isMasterUser(str)) {
            return false;
        }
        return this.apPassHolderDemographicDataManager.getMasterUserData().isUserDemographicDataAvailable();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean validateAge(Calendar calendar, String str) {
        if (calendar == null) {
            return false;
        }
        UserDataContainer userDataContainer = getUserDataContainer(str);
        Calendar calendarI = this.time.i();
        int i = calendarI.get(1) - calendar.get(1);
        if (calendarI.get(6) < calendar.get(6)) {
            i--;
        }
        AgeGroup ageGroup = userDataContainer.getAgeGroup();
        return i >= ageGroup.getMinAge().intValue() && i <= ageGroup.getMaxAge().intValue();
    }
}
