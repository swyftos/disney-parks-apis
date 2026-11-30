package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.base.TermsBaseFragment;
import com.disney.wdpro.eservices_ui.olci.detail.PetPolicyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditAddressFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditArrivalFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditMagicBandsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditNotificationsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditRequestsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.PinsFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.RequiredFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ReviewFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ServiceYourWayFragment;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.TermsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/component/ResortCheckInUIModule;", "", "<init>", "()V", "contributeTermsBaseFragment", "Lcom/disney/wdpro/eservices_ui/olci/base/TermsBaseFragment;", "contributePetPolicyFragment", "Lcom/disney/wdpro/eservices_ui/olci/detail/PetPolicyFragment;", "contributeCheckInActivity", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity;", "contributeEditAddressFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditAddressFragment;", "contributeEditArrivalFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditArrivalFragment;", "contributeEditMagicBandsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditMagicBandsFragment;", "contributeEditNotificationsFragments", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditNotificationsFragment;", "contributeEditRequestsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditRequestsFragment;", "contributeOlciBaseFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "contributePinsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment;", "contributeRequiredFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment;", "contributeReviewFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment;", "contributeServiceYourWayFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ServiceYourWayFragment;", "contributeTermsFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/TermsFragment;", "contributeResortCheckInFragment", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResortCheckInUIModule {
    public static final int $stable = 0;

    @NotNull
    public abstract ResortCheckInActivity contributeCheckInActivity();

    @NotNull
    public abstract EditAddressFragment contributeEditAddressFragment();

    @NotNull
    public abstract EditArrivalFragment contributeEditArrivalFragment();

    @NotNull
    public abstract EditMagicBandsFragment contributeEditMagicBandsFragment();

    @NotNull
    public abstract EditNotificationsFragment contributeEditNotificationsFragments();

    @NotNull
    public abstract EditRequestsFragment contributeEditRequestsFragment();

    @NotNull
    public abstract OlciBaseFragment contributeOlciBaseFragment();

    @NotNull
    public abstract PetPolicyFragment contributePetPolicyFragment();

    @NotNull
    public abstract PinsFragment contributePinsFragment();

    @NotNull
    public abstract RequiredFragment contributeRequiredFragment();

    @NotNull
    public abstract ResortCheckInFragment contributeResortCheckInFragment();

    @NotNull
    public abstract ReviewFragment contributeReviewFragment();

    @NotNull
    public abstract ServiceYourWayFragment contributeServiceYourWayFragment();

    @NotNull
    public abstract TermsBaseFragment contributeTermsBaseFragment();

    @NotNull
    public abstract TermsFragment contributeTermsFragment();
}
