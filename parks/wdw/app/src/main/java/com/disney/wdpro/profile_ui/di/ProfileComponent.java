package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.utils.LoginAnalytics;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020 H&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020!H&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020$H&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020%H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileComponent;", "", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "loginAnalytics", "Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics;", "getLoginAnalytics", "()Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "castAsGuestManager", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "getCastAsGuestManager", "()Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "inject", "", "baymaxActivity", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "fragment", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "activity", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileComponent {
    @NotNull
    AuthenticationManager getAuthenticationManager();

    @NotNull
    CastAsGuestManager getCastAsGuestManager();

    @NotNull
    LoginAnalytics getLoginAnalytics();

    @NotNull
    ProfileConfiguration getProfileConfiguration();

    @NotNull
    ProfileManager getProfileManager();

    @NotNull
    ProfilePluginProvider getProfilePluginProvider();

    void inject(@NotNull AvatarSelectorFragment fragment);

    void inject(@NotNull ProfileViewActivity activity);

    void inject(@NotNull ResidencyVerificationActivity activity);

    void inject(@NotNull ProfileFoundationBaseConfig baymaxActivity);

    void inject(@NotNull MembershipsAndPassesFragment fragment);

    void inject(@NotNull ProfileViewFragment fragment);

    void inject(@NotNull ProfileWalletIdFragment fragment);
}
