package com.disney.wdpro.secommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AuthenticationCTAItem implements g {
    private static final String SIGN_IN_KEYWORD = "[signIn]";
    protected int affiliationIcon;
    protected String affiliationResidence;
    protected String authenticationCTA;

    public int getAffiliationIcon() {
        return this.affiliationIcon;
    }

    public String getAffiliationResidence() {
        return this.affiliationResidence;
    }

    public String getAuthenticationCTA() {
        return this.authenticationCTA;
    }

    public int getViewType() {
        return 14;
    }

    public void setAffiliationIcon(int i) {
        this.affiliationIcon = i;
    }

    public void setAffiliationResidence(String str) {
        this.affiliationResidence = str;
    }

    public void setAuthenticationCTA(String str) {
        this.authenticationCTA = str;
    }

    public void setValues(SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, SpecialEventCommerceDataManager specialEventCommerceDataManager) {
        String strReplace;
        if (!specialEventCommerceDataManager.isResortAffiliationsAllowed()) {
            setAffiliationIcon(specialEventCommerceResourceProvider.provideAffiliationIcon(specialEventCommerceConfiguration));
        }
        String affiliationString = cBCommerceSpecialEventsManager.getAffiliationString(CBSpecialEventsConstants.SIGN_IN_LABEL);
        if (specialEventCommerceDataManager.isResortAffiliationsAllowed()) {
            strReplace = cBCommerceSpecialEventsManager.getAffiliationString(CBSpecialEventsConstants.RESORT_GUEST_LABEL).replace(SIGN_IN_KEYWORD, affiliationString);
        } else {
            strReplace = specialEventCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? cBCommerceSpecialEventsManager.getAffiliationString(CBSpecialEventsConstants.AP_OR_DVC_MEMBER_LABEL).replace(SIGN_IN_KEYWORD, affiliationString) : cBCommerceSpecialEventsManager.getAffiliationString(CBSpecialEventsConstants.AP_MEMBER_LABEL).replace(SIGN_IN_KEYWORD, affiliationString);
        }
        setAffiliationResidence(strReplace);
        setAuthenticationCTA(affiliationString);
    }
}
