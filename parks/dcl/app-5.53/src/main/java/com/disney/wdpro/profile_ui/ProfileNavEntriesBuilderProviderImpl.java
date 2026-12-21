package com.disney.wdpro.profile_ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkProfile;
import com.disney.wdpro.commons.deeplink.DeepLinkUtils;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileNavEntriesBuilderProviderImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\"J\u001b\u0010$\u001a\u0006\u0012\u0002\b\u00030\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u0017\u0010(\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProviderImpl;", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Landroid/content/Context;", "activity", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "pendingNavigation", "Landroid/content/Intent;", "getProfileSecondLevelActivityIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)Landroid/content/Intent;", "", "showBottomBar", "getProfileFoundationActivityIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Landroid/content/Intent;", "fragmentNavigationEntry", "isFoundationActivity", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getProfileIntentNavigationEntry", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "", "requestCode", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;IZZ)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "getNavigationEntryForSecondarySignIn", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry$Builder;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "linkPassActivity", "getNavigationEntryForProfileLanding", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/NavigationEntry;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getNavigationEntryForCreateAccount", "getNavigationEntryForCharacterSelection", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "getNavigationEntryForMembershipsAndPasses", "getNavigationEntryForMobileNotifications", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForMagicBandsAndMore", "getNavigationEntryForAccountSettings", "getNavigationEntryForShowQR", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileNavEntriesBuilderProviderImpl implements ProfileNavEntriesBuilderProvider {
    private final ProfilePluginProvider profilePluginProvider;

    @JvmField
    public static final SlidingUpAnimation ANIMATIONS = new SlidingUpAnimation();

    /* JADX INFO: compiled from: ProfileNavEntriesBuilderProviderImpl.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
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
    public ProfileNavEntriesBuilderProviderImpl(ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "profilePluginProvider");
        this.profilePluginProvider = profilePluginProvider;
    }

    public final IntentNavigationEntry.Builder getProfileIntentNavigationEntry(Context activity, FragmentNavigationEntry fragmentNavigationEntry, boolean isFoundationActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentNavigationEntry, "fragmentNavigationEntry");
        return getProfileIntentNavigationEntry$default(this, activity, fragmentNavigationEntry, 123, isFoundationActivity, false, 16, null);
    }

    public static /* synthetic */ IntentNavigationEntry.Builder getProfileIntentNavigationEntry$default(ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl, Context context, FragmentNavigationEntry fragmentNavigationEntry, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProfileIntentNavigationEntry");
        }
        if ((i2 & 16) != 0) {
            z2 = true;
        }
        return profileNavEntriesBuilderProviderImpl.getProfileIntentNavigationEntry(context, fragmentNavigationEntry, i, z, z2);
    }

    public final IntentNavigationEntry.Builder getProfileIntentNavigationEntry(Context activity, FragmentNavigationEntry pendingNavigation, int requestCode, boolean isFoundationActivity, boolean showBottomBar) {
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
        IntentNavigationEntry.Builder builderWithAnimations = new IntentNavigationEntry.Builder(profileSecondLevelActivityIntent).withRequestCode(requestCode).withAnimations(ANIMATIONS);
        Intrinsics.checkNotNullExpressionValue(builderWithAnimations, "Builder(intent)\n        …ithAnimations(ANIMATIONS)");
        return builderWithAnimations;
    }

    private final Intent getProfileSecondLevelActivityIntent(Context activity, FragmentNavigationEntry pendingNavigation) {
        Intent intentCreateIntent = ProfileSecondLevelActivity.INSTANCE.createIntent(activity, pendingNavigation);
        intentCreateIntent.putExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey", ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN);
        return intentCreateIntent;
    }

    private final Intent getProfileFoundationActivityIntent(Context activity, FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
        Intent intentCreateDefaultIntent = ProfileFoundationActivity.INSTANCE.createDefaultIntent(activity, pendingNavigation, showBottomBar);
        intentCreateDefaultIntent.putExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey", ScreenBaymaxDesign.Type.BAYMAX_SCREEN);
        return intentCreateDefaultIntent;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public LightBoxNavigationEntry.Builder getNavigationEntryForSecondarySignIn(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LightBoxNavigationEntry.INSTANCE.getBuilderForSecondarySignIn(activity);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public IntentNavigationEntry.Builder getNavigationEntryForProfileLanding(Context activity, NavigationEntry<?> linkPassActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IntentNavigationEntry.Builder builderWithAnimations = new IntentNavigationEntry.Builder(ProfileViewActivity.INSTANCE.createLandingIntent(linkPassActivity instanceof IntentNavigationEntry ? (IntentNavigationEntry) linkPassActivity : null, true, activity)).withLoginCheck().withAnimations(ANIMATIONS);
        Intrinsics.checkNotNullExpressionValue(builderWithAnimations, "Builder(intent)\n        …ithAnimations(ANIMATIONS)");
        return builderWithAnimations;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public LightBoxNavigationEntry.Builder getNavigationEntryForCreateAccount(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LightBoxNavigationEntry.INSTANCE.getBuilderForCreateAccount(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.disney.wdpro.aligator.FragmentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public IntentNavigationEntry.Builder getNavigationEntryForCharacterSelection(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ?? Build2 = new FragmentNavigationEntry.Builder(AvatarSelectorFragment.INSTANCE.newInstance()).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "Builder(AvatarSelectorFr…nt.newInstance()).build()");
        IntentNavigationEntry.Builder builderWithLoginCheck = getProfileIntentNavigationEntry(activity, Build2, false).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(builderWithLoginCheck, "getProfileIntentNavigati…       ).withLoginCheck()");
        return builderWithLoginCheck;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.disney.wdpro.aligator.FragmentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public IntentNavigationEntry.Builder getNavigationEntryForMembershipsAndPasses(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ?? Build2 = new FragmentNavigationEntry.Builder(MembershipsAndPassesFragment.INSTANCE.newInstance()).noPush().build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "Builder(MembershipsAndPa…tance()).noPush().build()");
        IntentNavigationEntry.Builder builderWithLoginCheck = getProfileIntentNavigationEntry(activity, Build2, true).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(builderWithLoginCheck, "getProfileIntentNavigati…       ).withLoginCheck()");
        return builderWithLoginCheck;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public NavigationEntry<?> getNavigationEntryForMobileNotifications(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        NavigationEntry<Uri> navigationEntryBuild2 = new DeepLinkNavigationEntry.Builder(DeepLinkUtils.addDeepLinkSchema(activity, DeepLinkProfile.MOBILE_DEVICE_NOTIFICATIONS.getLink())).build2();
        Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "Builder(\n               …IFICATIONS.link)).build()");
        return navigationEntryBuild2;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public NavigationEntry<?> getNavigationEntryForMagicBandsAndMore(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.profilePluginProvider.getMagicBandsNavigationEntry(activity);
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public LightBoxNavigationEntry.Builder getNavigationEntryForAccountSettings(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LightBoxNavigationEntry.Builder builderWithLoginCheck = LightBoxNavigationEntry.INSTANCE.getBuilderForUpdateProfile(activity).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(builderWithLoginCheck, "LightBoxNavigationEntry.…ctivity).withLoginCheck()");
        return builderWithLoginCheck;
    }

    @Override // com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider
    public IntentNavigationEntry.Builder getNavigationEntryForShowQR(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IntentNavigationEntry.Builder builderWithLoginCheck = new IntentNavigationEntry.Builder(this.profilePluginProvider.getShowQRIntent(activity)).withRequestCode(125).withLoginCheck();
        Intrinsics.checkNotNullExpressionValue(builderWithLoginCheck, "Builder(intent)\n        …        .withLoginCheck()");
        return builderWithLoginCheck;
    }
}
