package com.disney.wdpro.profile_ui.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProfileComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Subcomponent
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0005\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileComponent;", "", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "fragment", "", "inject", "(Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;)V", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "(Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;)V", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "(Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "activity", "(Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "(Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;)V", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "(Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProfileComponent {
    ProfileConfiguration getProfileConfiguration();

    ProfileManager getProfileManager();

    ProfilePluginProvider getProfilePluginProvider();

    void inject(AvatarSelectorFragment fragment);

    void inject(ProfileViewActivity activity);

    void inject(ResidencyVerificationActivity activity);

    void inject(MembershipsAndPassesFragment fragment);

    void inject(ProfileViewFragment fragment);

    void inject(ProfileWalletIdFragment fragment);
}
