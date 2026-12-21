package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.BaseDeepLinkNavigationProvider;
import com.disney.wdpro.commons.deeplink.DeepLink;
import com.disney.wdpro.commons.deeplink.DeepLinkProfile;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileDeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "Lcom/disney/wdpro/commons/deeplink/BaseDeepLinkNavigationProvider;", "context", "Landroid/content/Context;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "register", "", "path", "", "lightBoxNavigationEntry", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "toSource", "deepLink", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileDeepLinkNavigationProvider extends BaseDeepLinkNavigationProvider {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v35, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v39, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    public ProfileDeepLinkNavigationProvider(Context context, ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = profileConfiguration.getProfileNavEntriesBuilderProvider();
        DeepLinkProfile deepLinkProfile = DeepLinkProfile.LOGIN;
        register(deepLinkProfile.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(deepLinkProfile)).build2());
        DeepLinkProfile deepLinkProfile2 = DeepLinkProfile.CREATE_ACCOUNT;
        register(deepLinkProfile2.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(deepLinkProfile2)).build2());
        DeepLinkProfile deepLinkProfile3 = DeepLinkProfile.REGISTRATION;
        register(deepLinkProfile3.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(deepLinkProfile3)).build2());
        String link = DeepLinkProfile.MY_ACCOUNT.getLink();
        ?? Build2 = profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, null).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "it.getNavigationEntryFor…ng(context, null).build()");
        register(link, (IntentNavigationEntry) Build2);
        register(DeepLinkProfile.ACCOUNT_SETTINGS.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build2());
        String link2 = DeepLinkProfile.MEMBERSHIPS_AND_PASSES.getLink();
        ?? Build3 = profileNavEntriesBuilderProvider.getNavigationEntryForMembershipsAndPasses(context).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build3, "it.getNavigationEntryFor…ndPasses(context).build()");
        register(link2, (IntentNavigationEntry) Build3);
        String link3 = DeepLinkProfile.PAYMENT_METHOD.getLink();
        ?? Build4 = ProfileWalletIdActivity.INSTANCE.navigationEntryBuilder(context).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build4, "ProfileWalletIdActivity.…yBuilder(context).build()");
        register(link3, (IntentNavigationEntry) Build4);
        DeepLinkProfile deepLinkProfile4 = DeepLinkProfile.PASSWORD_RESET;
        register(deepLinkProfile4.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(deepLinkProfile4)).build2());
        DeepLinkProfile deepLinkProfile5 = DeepLinkProfile.RESET_PASSWORD;
        register(deepLinkProfile5.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(deepLinkProfile5)).build2());
        String link4 = DeepLinkProfile.AVATAR_SELECTION.getLink();
        ?? Build5 = profileNavEntriesBuilderProvider.getNavigationEntryForCharacterSelection(context).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build5, "it.getNavigationEntryFor…election(context).build()");
        register(link4, (IntentNavigationEntry) Build5);
        DeepLinkProfile deepLinkProfile6 = DeepLinkProfile.ROOT_CREATE_ACCOUNT;
        register(deepLinkProfile6.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(deepLinkProfile6)).build2());
        DeepLinkProfile deepLinkProfile7 = DeepLinkProfile.ROOT_REGISTRATION;
        register(deepLinkProfile7.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(deepLinkProfile7)).build2());
        register(DeepLinkProfile.PERSONAL_INFO.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build2());
        register(DeepLinkProfile.CONTACT_INFORMATION.getLink(), (LightBoxNavigationEntry) profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build2());
        String link5 = DeepLinkProfile.ROOT_MY_ACCOUNT.getLink();
        ?? Build6 = profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, null).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build6, "it.getNavigationEntryFor…ng(context, null).build()");
        register(link5, (IntentNavigationEntry) Build6);
    }

    private final String toSource(DeepLink deepLink) {
        return deepLink.getClass().getName() + "(" + deepLink.getLink() + ")";
    }

    public final void register(String path, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        registerFunction(path, new Function1<Uri, NavigationEntry<?>>() { // from class: com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider.register.1
            {
                super(1);
            }

            public final NavigationEntry<?> invoke(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "it");
                return lightBoxNavigationEntry;
            }
        });
    }
}
