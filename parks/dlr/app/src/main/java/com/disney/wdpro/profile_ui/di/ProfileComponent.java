package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.httpclient.authentication.f;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0005\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0011H&¢\u0006\u0004\b\u0005\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0013H&¢\u0006\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileComponent;", "", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "baymaxActivity", "", "inject", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;)V", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "fragment", "(Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;)V", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;", "(Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorFragment;)V", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "(Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "activity", "(Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "(Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;)V", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "(Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics;", "getLoginAnalytics", "()Lcom/disney/wdpro/profile_ui/utils/LoginAnalytics;", "loginAnalytics", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "getCastAsGuestManager", "()Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "castAsGuestManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileComponent {
    @NotNull
    f getAuthenticationManager();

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
