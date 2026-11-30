package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.util.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseAuthenticatedFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "", "registerViewsToClean", "populatePersonalInformation", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "event", "processFetchProfileResponse", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;)V", "cleanPersonalInformation", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "Lcom/disney/wdpro/support/util/d0;", "viewCleanerUtil", "Lcom/disney/wdpro/support/util/d0;", "getViewCleanerUtil", "()Lcom/disney/wdpro/support/util/d0;", "setViewCleanerUtil", "(Lcom/disney/wdpro/support/util/d0;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileBaseAuthenticatedFragment extends ProfileBaseFragment {

    @Nullable
    private Profile profile;

    @NotNull
    private d0 viewCleanerUtil = new d0();

    public final void cleanPersonalInformation() {
        this.viewCleanerUtil.a();
        this.viewCleanerUtil.b().clear();
    }

    @Nullable
    protected final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    protected final d0 getViewCleanerUtil() {
        return this.viewCleanerUtil;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onPause() {
        cleanPersonalInformation();
        super.onPause();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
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
            ProfileBaseFragment.showProfileErrorLoadingBanner$default(this, false, 1, null);
        } else {
            this.profile = (Profile) event.getPayload();
            populatePersonalInformation();
        }
    }

    public abstract void registerViewsToClean();

    protected final void setProfile(@Nullable Profile profile) {
        this.profile = profile;
    }

    protected final void setViewCleanerUtil(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<set-?>");
        this.viewCleanerUtil = d0Var;
    }
}
