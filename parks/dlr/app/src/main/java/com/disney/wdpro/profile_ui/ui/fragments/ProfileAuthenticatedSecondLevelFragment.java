package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.util.d0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileAuthenticatedSecondLevelFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "<init>", "()V", "", "registerViewsToClean", "populatePersonalInformation", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "event", "processFetchProfileResponse", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;)V", "cleanPersonalInformation", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Profile;", "Lcom/disney/wdpro/support/util/d0;", "viewCleanerUtil", "Lcom/disney/wdpro/support/util/d0;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileAuthenticatedSecondLevelFragment extends ProfileBaseSecondLevelFragment {

    @JvmField
    @Nullable
    protected Profile profile;

    @JvmField
    @NotNull
    protected d0 viewCleanerUtil = new d0();

    public final void cleanPersonalInformation() {
        this.viewCleanerUtil.a();
        this.viewCleanerUtil.b().clear();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onPause() {
        cleanPersonalInformation();
        super.onPause();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment, com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onResume() {
        super.onResume();
        showProgress();
        String userSwid = ((f) this).authenticationManager.getUserSwid();
        if (userSwid != null) {
            getProfileManager().fetchProfile(userSwid);
        }
    }

    public abstract void populatePersonalInformation();

    protected final void processFetchProfileResponse(@NotNull ProfileManager.ProfileDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideProgress();
        if (!event.isSuccess()) {
            requireActivity().finish();
        } else {
            this.profile = (Profile) event.getPayload();
            populatePersonalInformation();
        }
    }

    public abstract void registerViewsToClean();
}
