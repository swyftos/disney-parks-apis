package com.disney.wdpro.commercecheckout.ui.managers;

import android.content.Context;
import com.disney.wdpro.bookingservices.checkout.UserData;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.bookingservices.utils.DateUtils;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.util.ModalConstantsKt;
import com.disney.wdpro.commons.x;
import com.google.common.base.p;
import com.google.common.base.y;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DemographicDataFragmentConfiguratorImpl implements CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator {
    public static final int MINIMUM_AGE_FOR_EMAIL_PHONE_DEMOGRAPHIC_INFORMATION = 18;
    private AnnualPassDemographicsHandler annualPassDemographicsHandler;
    private CheckoutResourceManager checkoutResourceManager;
    private final Context context;
    private final x time;
    private UserDataContainer userDataContainer;

    public DemographicDataFragmentConfiguratorImpl(Context context, x xVar, AnnualPassDemographicsHandler annualPassDemographicsHandler, CheckoutResourceManager checkoutResourceManager) {
        this.time = xVar;
        this.context = context;
        this.annualPassDemographicsHandler = annualPassDemographicsHandler;
        this.checkoutResourceManager = checkoutResourceManager;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean canUseMasterData() {
        UserDataContainer userDataContainer = this.userDataContainer;
        return userDataContainer != null && userDataContainer.canUseMasterData();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<AffiliationType> getAffiliationType(String str) {
        return this.userDataContainer.getAffiliationType();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public DemographicData getPrePopulateDemographicData(String str) {
        UserData userDataFromContainer = this.userDataContainer.getUserDataFromContainer();
        DemographicData.DemographicDataBuilder demographicDataBuilder = DemographicData.DemographicDataBuilder.getInstance();
        demographicDataBuilder.withName(userDataFromContainer.getName());
        if (userDataFromContainer.getBirthdate().d()) {
            demographicDataBuilder.withBirthdate((Calendar) userDataFromContainer.getBirthdate().c());
        }
        demographicDataBuilder.withAddress(userDataFromContainer.getAddress());
        demographicDataBuilder.withPhone(userDataFromContainer.getPhone());
        if (userDataFromContainer.getEmail().d()) {
            demographicDataBuilder.withEmail((String) userDataFromContainer.getEmail().c());
        }
        return demographicDataBuilder.build();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<String> getRegionRestrictedStateCode(String str) {
        return !this.userDataContainer.isStateEnforcementApplied() ? p.a() : p.e(((AffiliationType) this.userDataContainer.getAffiliationType().c()).getStateOrProvinceCode());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public p<String> getSubTitle(String str) {
        String string = this.annualPassDemographicsHandler.getIndex() != -1 ? Integer.toString(this.annualPassDemographicsHandler.getIndex()) : "";
        String annualPasses = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ADULT_LABEL);
        if (this.userDataContainer.getAgeGroup() == AgeGroup.CHILD) {
            annualPasses = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CHILD_LABEL);
        } else if (this.userDataContainer.getAgeGroup() == AgeGroup.ALL_AGES) {
            annualPasses = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ALL_AGES_LABEL);
        }
        return p.e(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ADD_GUEST_SUBTITLE).replace("[number]", string).replace(ModalConstantsKt.AGE_GROUP_VARIABLE, annualPasses));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isFirstNameEditable(String str) {
        UserData userDataFromContainer = this.userDataContainer.getUserDataFromContainer();
        if (!this.annualPassDemographicsHandler.isDisallowEditFirstName()) {
            return true;
        }
        if (this.annualPassDemographicsHandler.getMasterData() == null) {
            return userDataFromContainer == null || !userDataFromContainer.getName().getFirstName().d() || y.b((String) userDataFromContainer.getName().getFirstName().c());
        }
        return false;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isLastNameEditable(String str) {
        UserData userDataFromContainer = this.userDataContainer.getUserDataFromContainer();
        if (!this.annualPassDemographicsHandler.isDisallowEditLastName()) {
            return true;
        }
        if (this.annualPassDemographicsHandler.getMasterData() == null) {
            return userDataFromContainer == null || !userDataFromContainer.getName().getLastName().d() || y.b((String) userDataFromContainer.getName().getLastName().c());
        }
        return false;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isPhoneEmailApplicable(Calendar calendar, String str) {
        if (calendar == null) {
            return false;
        }
        return DateUtils.isRequiredAge(calendar, 18);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean isTitleEditable(String str) {
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public void setUserDataContainer(UserDataContainer userDataContainer) {
        this.userDataContainer = userDataContainer;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator
    public boolean validateAge(Calendar calendar, String str) {
        if (calendar == null) {
            return false;
        }
        Calendar calendarI = this.time.i();
        int i = calendarI.get(1) - calendar.get(1);
        if (calendarI.get(6) < calendar.get(6)) {
            i--;
        }
        AgeGroup ageGroup = this.userDataContainer.getAgeGroup();
        return i >= ageGroup.getMinAge().intValue() && i <= ageGroup.getMaxAge().intValue();
    }
}
