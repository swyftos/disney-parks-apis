package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.detail.PetPolicyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditAddressFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditArrivalFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditMagicBandsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditNotificationsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditRequestsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.PinsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.RequiredFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ReviewFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ServiceYourWayFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.TermsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0010H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/component/ResortOlciComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity;", "fragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditArrivalFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ServiceYourWayFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditAddressFragment;", "editRequestsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/TermsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditNotificationsFragment;", "editMagicBandsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditMagicBandsFragment;", "olciVMBaseFragment", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyFragment;", "resortCheckInFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortOlciComponent {
    void inject(@NotNull PetPolicyFragment olciVMBaseFragment);

    void inject(@NotNull ResortCheckInActivity activity);

    void inject(@NotNull EditAddressFragment fragment);

    void inject(@NotNull EditArrivalFragment fragment);

    void inject(@NotNull EditMagicBandsFragment editMagicBandsFragment);

    void inject(@NotNull EditNotificationsFragment fragment);

    void inject(@NotNull EditRequestsFragment editRequestsFragment);

    void inject(@NotNull PinsFragment fragment);

    void inject(@NotNull RequiredFragment fragment);

    void inject(@NotNull ResortCheckInFragment resortCheckInFragment);

    void inject(@NotNull ReviewFragment fragment);

    void inject(@NotNull ServiceYourWayFragment fragment);

    void inject(@NotNull TermsFragment fragment);
}
