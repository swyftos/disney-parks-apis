package com.disney.wdpro.profile_ui;

import android.content.Context;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "", "Landroid/content/Context;", "activity", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getNavigationEntryForSecondarySignIn", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "linkPassActivity", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getNavigationEntryForProfileLanding", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getNavigationEntryForCharacterSelection", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getNavigationEntryForMembershipsAndPasses", "getNavigationEntryForMobileNotifications", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForMagicBandsAndMore", "getNavigationEntryForAccountSettings", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "fragmentNavigationEntry", "getNavigationEntryForContactInformation", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getResidencyVerificationNavigationEntry", "getNavigationEntryForCreateAccount", "getNavigationEntryForShowQR", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileNavEntriesBuilderProvider {
    @NotNull
    LightBoxNavigationEntry.Builder getNavigationEntryForAccountSettings(@NotNull Context activity);

    @NotNull
    IntentNavigationEntry.b getNavigationEntryForCharacterSelection(@NotNull Context activity);

    @NotNull
    IntentNavigationEntry.b getNavigationEntryForContactInformation(@NotNull Context activity, @NotNull FragmentNavigationEntry fragmentNavigationEntry);

    @NotNull
    LightBoxNavigationEntry.Builder getNavigationEntryForCreateAccount(@NotNull Context activity);

    @Nullable
    NavigationEntry<?> getNavigationEntryForMagicBandsAndMore(@NotNull Context activity);

    @NotNull
    IntentNavigationEntry.b getNavigationEntryForMembershipsAndPasses(@NotNull Context activity);

    @NotNull
    NavigationEntry<?> getNavigationEntryForMobileNotifications(@NotNull Context activity);

    @NotNull
    IntentNavigationEntry.b getNavigationEntryForProfileLanding(@NotNull Context activity, @Nullable NavigationEntry<?> linkPassActivity);

    @NotNull
    LightBoxNavigationEntry.Builder getNavigationEntryForSecondarySignIn(@NotNull Context activity);

    @NotNull
    IntentNavigationEntry.b getNavigationEntryForShowQR(@NotNull Context activity);

    @NotNull
    NavigationEntry<?> getResidencyVerificationNavigationEntry(@NotNull Context activity);
}
