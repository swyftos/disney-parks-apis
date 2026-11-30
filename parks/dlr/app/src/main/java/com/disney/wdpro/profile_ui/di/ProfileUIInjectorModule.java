package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileUIInjectorModule;", "", "<init>", "()V", "contributeProfileStackActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity;", "contributeProfileFoundationActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity;", "contributeProfileSecondLevelActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity;", "contributeProfileViewActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "contributeResidencyVerificationActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "contributeProfileWalletIdActivity", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdActivity;", "contributeAvatarSelectorFragment", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "contributeMembershipsAndPassesFragment", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "contributeProfileViewFragment", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "contributeProfileWalletIdFragment", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileUIInjectorModule {
    @NotNull
    public abstract AvatarSelectorFragment contributeAvatarSelectorFragment();

    @NotNull
    public abstract MembershipsAndPassesFragment contributeMembershipsAndPassesFragment();

    @NotNull
    public abstract ProfileFoundationActivity contributeProfileFoundationActivity();

    @NotNull
    public abstract ProfileSecondLevelActivity contributeProfileSecondLevelActivity();

    @NotNull
    public abstract ProfileStackActivity contributeProfileStackActivity();

    @NotNull
    public abstract ProfileViewActivity contributeProfileViewActivity();

    @NotNull
    public abstract ProfileViewFragment contributeProfileViewFragment();

    @NotNull
    public abstract ProfileWalletIdActivity contributeProfileWalletIdActivity();

    @NotNull
    public abstract ProfileWalletIdFragment contributeProfileWalletIdFragment();

    @NotNull
    public abstract ResidencyVerificationActivity contributeResidencyVerificationActivity();
}
