package com.disney.wdpro.photopass_plus.activities;

import android.content.Intent;
import android.view.View;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.photopass_plus.PhotoPassPlusConstants;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.utils.StringProviderDLR;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.common.collect.v0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassPlusActivityDLR extends PhotoPassPlusActivityWDW {
    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.utils.StringsProvider
    public int getCustomResId(int i) {
        return StringProviderDLR.getCustomResId(i);
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW
    protected GuestGroup getGuestGroup() {
        return GuestGroup.DLR;
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public v0<TicketProductParameters> getTicketProducts() {
        TicketProductType ticketProductType = new TicketProductType(TicketProductType.ProductId.PHOTO_PASS_PLUS.getId());
        v0.a aVarM = v0.m();
        Boolean bool = (Boolean) ((SalesActivity) this).remoteConfiguration.getAsType(PhotoPassPlusConstants.ENABLE_PHOTOPASS_PREARRIVAL_1DAY_ANDROID_KEY, Boolean.class);
        if (bool != null ? bool.booleanValue() : false) {
            aVarM.i(getTicketForAllAges(1, ticketProductType));
        }
        CapturedMediaInfo capturedMediaInfo = this.mediaInfo;
        if (capturedMediaInfo != null && capturedMediaInfo.isPicture()) {
            aVarM.i(getTicketForAllAges(0, ticketProductType));
        }
        return aVarM.m();
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 32435 && i2 == -1 && getExitNavigation() != null) {
            setConfirmationExitNavigationDataForLinkingFlow();
            ((d) this).navigator.e("key_confirmation_exit_navigation_entry");
        }
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment.PayWallActions
    public void setLinkItToYourPhotosButtonVisibility(View view) {
        view.setVisibility(0);
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.abtesting.ExperienceActions
    public void trackOrderConfirmationAction(String str, String str2, String str3) {
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.abtesting.ExperienceActions
    public void trackOrderSummaryAction() {
    }

    @Override // com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW, com.disney.wdpro.photopass_plus.abtesting.ExperienceActions
    public void trackPaywallAction() {
    }
}
