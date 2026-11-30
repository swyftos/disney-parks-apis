package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commons/deeplink/c;", "deepLink", "", "toSource", "(Lcom/disney/wdpro/commons/deeplink/c;)Ljava/lang/String;", "path", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "", "register", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileDeepLinkNavigationProvider extends com.disney.wdpro.commons.deeplink.b {
    public ProfileDeepLinkNavigationProvider(@NotNull Context context, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = profileConfiguration.getProfileNavEntriesBuilderProvider();
        g0 g0Var = g0.LOGIN;
        register(g0Var.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(g0Var)).build());
        g0 g0Var2 = g0.CREATE_ACCOUNT;
        register(g0Var2.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(g0Var2)).build());
        g0 g0Var3 = g0.REGISTRATION;
        register(g0Var3.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(g0Var3)).build());
        String link = g0.MY_ACCOUNT.getLink();
        IntentNavigationEntry intentNavigationEntryM = profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, null).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        register(link, intentNavigationEntryM);
        register(g0.ACCOUNT_SETTINGS.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build());
        String link2 = g0.MEMBERSHIPS_AND_PASSES.getLink();
        IntentNavigationEntry intentNavigationEntryM2 = profileNavEntriesBuilderProvider.getNavigationEntryForMembershipsAndPasses(context).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        register(link2, intentNavigationEntryM2);
        String link3 = g0.PAYMENT_METHOD.getLink();
        IntentNavigationEntry intentNavigationEntryM3 = ProfileWalletIdActivity.INSTANCE.navigationEntryBuilder(context).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM3, "build(...)");
        register(link3, intentNavigationEntryM3);
        g0 g0Var4 = g0.PASSWORD_RESET;
        register(g0Var4.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(g0Var4)).build());
        g0 g0Var5 = g0.RESET_PASSWORD;
        register(g0Var5.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(context).withSource(toSource(g0Var5)).build());
        String link4 = g0.AVATAR_SELECTION.getLink();
        IntentNavigationEntry intentNavigationEntryM4 = profileNavEntriesBuilderProvider.getNavigationEntryForCharacterSelection(context).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM4, "build(...)");
        register(link4, intentNavigationEntryM4);
        g0 g0Var6 = g0.ROOT_CREATE_ACCOUNT;
        register(g0Var6.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(g0Var6)).build());
        g0 g0Var7 = g0.ROOT_REGISTRATION;
        register(g0Var7.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForCreateAccount(context).withSource(toSource(g0Var7)).build());
        register(g0.PERSONAL_INFO.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build());
        register(g0.CONTACT_INFORMATION.getLink(), profileNavEntriesBuilderProvider.getNavigationEntryForAccountSettings(context).build());
        String link5 = g0.ROOT_MY_ACCOUNT.getLink();
        IntentNavigationEntry intentNavigationEntryM5 = profileNavEntriesBuilderProvider.getNavigationEntryForProfileLanding(context, null).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM5, "build(...)");
        register(link5, intentNavigationEntryM5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry register$lambda$0(LightBoxNavigationEntry lightBoxNavigationEntry, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return lightBoxNavigationEntry;
    }

    private final String toSource(com.disney.wdpro.commons.deeplink.c deepLink) {
        return deepLink.getClass().getName() + "(" + deepLink.getLink() + ")";
    }

    public final void register(@NotNull String path, @NotNull final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        registerFunction(path, new Function1() { // from class: com.disney.wdpro.profile_ui.di.a
            public final Object invoke(Object obj) {
                return ProfileDeepLinkNavigationProvider.register$lambda$0(lightBoxNavigationEntry, (Uri) obj);
            }
        });
    }
}
