package com.disney.wdpro.ticketcommerce.mvp.views;

import android.content.pm.PackageInfo;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface PartySelectView extends BaseView {
    PackageInfo getPackageInfo();

    void hideLoader();

    void navigateToBrowser(String str, boolean z);

    void navigateToHub(List<PartyMemberItem> list, ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str);

    void navigateToModsDownScreen(boolean z);

    void navigateToUpdateAppScreen(boolean z);

    void setContinueButtonEnable(boolean z);

    void setContinueButtonText(String str);

    void setPartySelectTicketNameAndValidDate(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

    void setScreenTitleText();

    void setTicketDisclaimerDescription(String str, String str2);

    void showErrorBanner(Throwable th);

    void showErrorBannerCloseActivity(Throwable th);

    void showGuests(List<SelectableGuestItem> list, List<SelectableGuestItem> list2);

    void showLoader();
}
