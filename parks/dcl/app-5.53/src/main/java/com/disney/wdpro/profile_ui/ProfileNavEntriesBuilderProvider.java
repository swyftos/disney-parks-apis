package com.disney.wdpro.profile_ui;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProfileNavEntriesBuilderProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "", "Landroid/content/Context;", "activity", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getNavigationEntryForSecondarySignIn", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "linkPassActivity", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getNavigationEntryForProfileLanding", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getNavigationEntryForCharacterSelection", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getNavigationEntryForMembershipsAndPasses", "getNavigationEntryForMobileNotifications", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForMagicBandsAndMore", "getNavigationEntryForAccountSettings", "getNavigationEntryForCreateAccount", "getNavigationEntryForShowQR", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProfileNavEntriesBuilderProvider {
    LightBoxNavigationEntry.Builder getNavigationEntryForAccountSettings(Context activity);

    IntentNavigationEntry.Builder getNavigationEntryForCharacterSelection(Context activity);

    LightBoxNavigationEntry.Builder getNavigationEntryForCreateAccount(Context activity);

    NavigationEntry<?> getNavigationEntryForMagicBandsAndMore(Context activity);

    IntentNavigationEntry.Builder getNavigationEntryForMembershipsAndPasses(Context activity);

    NavigationEntry<?> getNavigationEntryForMobileNotifications(Context activity);

    IntentNavigationEntry.Builder getNavigationEntryForProfileLanding(Context activity, NavigationEntry<?> linkPassActivity);

    LightBoxNavigationEntry.Builder getNavigationEntryForSecondarySignIn(Context activity);

    IntentNavigationEntry.Builder getNavigationEntryForShowQR(Context activity);
}
