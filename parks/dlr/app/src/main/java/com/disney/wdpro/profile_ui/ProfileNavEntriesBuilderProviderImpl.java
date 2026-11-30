package com.disney.wdpro.profile_ui;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 52\u00020\u0001:\u00015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u001bJ7\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010!J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010(J\u001b\u0010*\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010!J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010+J\u0017\u00101\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProviderImpl;", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Landroid/content/Context;", "activity", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "pendingNavigation", "Landroid/content/Intent;", "getProfileSecondLevelActivityIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)Landroid/content/Intent;", "", "showBottomBar", "getProfileFoundationActivityIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getIntentNavigationEntryBuilder", "(Landroid/content/Intent;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "fragmentNavigationEntry", "isFoundationActivity", "getProfileIntentNavigationEntry", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroid/content/Context;Landroidx/fragment/app/Fragment;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "", "requestCode", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;IZZ)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getNavigationEntryForSecondarySignIn", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "linkPassActivity", "getNavigationEntryForProfileLanding", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getNavigationEntryForCreateAccount", "getNavigationEntryForCharacterSelection", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getNavigationEntryForMembershipsAndPasses", "getNavigationEntryForMobileNotifications", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForMagicBandsAndMore", "getNavigationEntryForAccountSettings", "getNavigationEntryForContactInformation", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getResidencyVerificationNavigationEntry", "getNavigationEntryForShowQR", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileNavEntriesBuilderProviderImpl implements ProfileNavEntriesBuilderProvider {

    @NotNull
    private final ProfilePluginProvider profilePluginProvider;

    @JvmField
    @NotNull
    public static final SlidingUpAnimation ANIMATIONS = new SlidingUpAnimation();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenBaymaxDesign.Type.values().length];
            try {
                iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenBaymaxDesign.Type.NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ProfileNavEntriesBuilderProviderImpl(@NotNull ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "profilePluginProvider");
        this.profilePluginProvider = profilePluginProvider;
    }

    private final Intent getProfileFoundationActivityIntent(Context activity, FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
        Intent intentCreateDefaultIntent = ProfileFoundationActivity.INSTANCE.createDefaultIntent(activity, pendingNavigation, showBottomBar);
        intentCreateDefaultIntent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, ScreenBaymaxDesign.Type.BAYMAX_SCREEN);
        return intentCreateDefaultIntent;
    }

    static /* synthetic */ Intent getProfileFoundationActivityIntent$default(ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl, Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileFoundationActivityIntent");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return profileNavEntriesBuilderProviderImpl.getProfileFoundationActivityIntent(context, fragmentNavigationEntry, z);
    }

    public static /* synthetic */ IntentNavigationEntry.b getProfileIntentNavigationEntry$default(ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl, Context context, FragmentNavigationEntry fragmentNavigationEntry, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileIntentNavigationEntry");
        }
        if ((i2 & 16) != 0) {
            z2 = true;
        }
        return profileNavEntriesBuilderProviderImpl.getProfileIntentNavigationEntry(context, fragmentNavigationEntry, i, z, z2);
    }

    private final Intent getProfileSecondLevelActivityIntent(Context activity, FragmentNavigationEntry pendingNavigation) {
        Intent intentCreateIntent = ProfileSecondLevelActivity.INSTANCE.createIntent(activity, pendingNavigation);
        intentCreateIntent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN);
        return intentCreateIntent;
    }

    @NotNull
    public final IntentNavigationEntry.b getIntentNavigationEntryBuilder(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(intent).withAnimations(ANIMATIONS);
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public LightBoxNavigationEntry.Builder getNavigationEntryForAccountSettings(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        NavigationEntry.a aVarWithLoginCheck = LightBoxNavigationEntry.INSTANCE.getBuilderForUpdateProfile(activity).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(aVarWithLoginCheck, "withLoginCheck(...)");
        return (LightBoxNavigationEntry.Builder) aVarWithLoginCheck;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public IntentNavigationEntry.b getNavigationEntryForCharacterSelection(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(AvatarSelectorFragment.INSTANCE.newInstance()).k();
        Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
        IntentNavigationEntry.b bVarWithLoginCheck = getProfileIntentNavigationEntry(activity, fragmentNavigationEntryK, false).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(bVarWithLoginCheck, "withLoginCheck(...)");
        return bVarWithLoginCheck;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public IntentNavigationEntry.b getNavigationEntryForContactInformation(@NotNull Context activity, @NotNull FragmentNavigationEntry fragmentNavigationEntry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentNavigationEntry, "fragmentNavigationEntry");
        return getProfileIntentNavigationEntry$default(this, activity, fragmentNavigationEntry, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, false, false, 16, null);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public LightBoxNavigationEntry.Builder getNavigationEntryForCreateAccount(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LightBoxNavigationEntry.INSTANCE.getBuilderForCreateAccount(activity);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @Nullable
    public NavigationEntry<?> getNavigationEntryForMagicBandsAndMore(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.profilePluginProvider.getMagicBandsNavigationEntry(activity);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public IntentNavigationEntry.b getNavigationEntryForMembershipsAndPasses(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(MembershipsAndPassesFragment.INSTANCE.newInstance()).m().k();
        Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
        IntentNavigationEntry.b bVarWithLoginCheck = getProfileIntentNavigationEntry(activity, fragmentNavigationEntryK, true).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(bVarWithLoginCheck, "withLoginCheck(...)");
        return bVarWithLoginCheck;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public NavigationEntry<?> getNavigationEntryForMobileNotifications(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(o0.a(activity, g0.MOBILE_DEVICE_NOTIFICATIONS.getLink())).k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public IntentNavigationEntry.b getNavigationEntryForProfileLanding(@NotNull Context activity, @Nullable NavigationEntry<?> linkPassActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(ProfileViewActivity.INSTANCE.createLandingIntent(linkPassActivity instanceof IntentNavigationEntry ? (IntentNavigationEntry) linkPassActivity : null, true, activity)).withLoginCheck().withAnimations(ANIMATIONS);
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public LightBoxNavigationEntry.Builder getNavigationEntryForSecondarySignIn(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LightBoxNavigationEntry.INSTANCE.getBuilderForSecondarySignIn(activity);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public IntentNavigationEntry.b getNavigationEntryForShowQR(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IntentNavigationEntry.b bVarWithLoginCheck = new IntentNavigationEntry.b(this.profilePluginProvider.getShowQRIntent(activity)).v(ProfilePreference.SHOW_QR_REQUEST_CODE).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(bVarWithLoginCheck, "withLoginCheck(...)");
        return bVarWithLoginCheck;
    }

    @NotNull
    public final IntentNavigationEntry.b getProfileIntentNavigationEntry(@NotNull Context activity, @NotNull FragmentNavigationEntry fragmentNavigationEntry, boolean isFoundationActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentNavigationEntry, "fragmentNavigationEntry");
        return getProfileIntentNavigationEntry$default(this, activity, fragmentNavigationEntry, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, isFoundationActivity, false, 16, null);
    }

    @NotNull
    public final ProfilePluginProvider getProfilePluginProvider() {
        return this.profilePluginProvider;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    @NotNull
    public NavigationEntry<?> getResidencyVerificationNavigationEntry(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ResidencyVerificationActivity.INSTANCE.createNavigationEntry(activity);
    }

    @NotNull
    public final IntentNavigationEntry.b getProfileIntentNavigationEntry(@NotNull Context activity, @NotNull Fragment fragment, boolean isFoundationActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(fragment).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        return getProfileIntentNavigationEntry$default(this, activity, fragmentNavigationEntryK, -1, isFoundationActivity, false, 16, null);
    }

    @NotNull
    public final IntentNavigationEntry.b getProfileIntentNavigationEntry(@NotNull Context activity, @NotNull FragmentNavigationEntry pendingNavigation, int requestCode, boolean isFoundationActivity, boolean showBottomBar) {
        Intent profileSecondLevelActivityIntent;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pendingNavigation, "pendingNavigation");
        int i = WhenMappings.$EnumSwitchMapping$0[HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(activity).ordinal()];
        if (i == 1 || i == 2) {
            profileSecondLevelActivityIntent = getProfileSecondLevelActivityIntent(activity, pendingNavigation);
        } else if (isFoundationActivity) {
            profileSecondLevelActivityIntent = getProfileFoundationActivityIntent(activity, pendingNavigation, showBottomBar);
        } else {
            profileSecondLevelActivityIntent = ProfileStackActivity.INSTANCE.createDefaultIntent(activity, pendingNavigation);
        }
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(profileSecondLevelActivityIntent).v(requestCode).withAnimations(ANIMATIONS);
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }
}
