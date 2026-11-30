package com.disney.wdpro.family_and_friends_ui.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedLaunch;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendLandingActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/FriendsDeepLinkNavigationProvider;", "Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "context", "Landroid/content/Context;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;)V", "createAddGuestNavigation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendsDeepLinkNavigationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsDeepLinkNavigationProvider.kt\ncom/disney/wdpro/family_and_friends_ui/di/FriendsDeepLinkNavigationProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class FriendsDeepLinkNavigationProvider extends ProfileDeepLinkNavigationProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final FnfEmbedIntentProvider flutterIntentProvider;

    @NotNull
    private final GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/FriendsDeepLinkNavigationProvider$Companion;", "", "<init>", "()V", "createQrScanResultNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", DeepLinkFamilyAndFriends.LINK_ID, "", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFriendsDeepLinkNavigationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsDeepLinkNavigationProvider.kt\ncom/disney/wdpro/family_and_friends_ui/di/FriendsDeepLinkNavigationProvider$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final IntentNavigationEntry createQrScanResultNavigationEntry(@NotNull Context context, @NotNull String linkId, @NotNull FnfEmbedIntentProvider flutterIntentProvider) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkId, DeepLinkFamilyAndFriends.LINK_ID);
            Intrinsics.checkNotNullParameter(flutterIntentProvider, "flutterIntentProvider");
            String string = StringsKt.trim((CharSequence) linkId).toString();
            if (string.length() <= 0) {
                throw new IllegalArgumentException("linkId must not be blank");
            }
            Intent intentCreateIntent = flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.QrScanResult(string, false, 2, null));
            if (intentCreateIntent == null) {
                return null;
            }
            return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendsDeepLinkNavigationProvider(@NotNull final Context context, @NotNull ProfileConfiguration profileConfiguration, @NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting, @NotNull FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        super(context, profileConfiguration);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "guestConnectionMethodsFlutterRouting");
        Intrinsics.checkNotNullParameter(fnfEmbedIntentProvider, "flutterIntentProvider");
        this.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
        this.flutterIntentProvider = fnfEmbedIntentProvider;
        profileConfiguration.getProfileNavEntriesBuilderProvider();
        ProfileTabViewActivity.Companion companion = ProfileTabViewActivity.INSTANCE;
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createTabIntent(context)).withLoginCheck().m();
        String link = i0.MY_ACCOUNT.getLink();
        Intrinsics.checkNotNull(intentNavigationEntryM);
        register(link, intentNavigationEntryM);
        register(i0.ROOT_MY_ACCOUNT.getLink(), intentNavigationEntryM);
        register(DeepLinkFamilyAndFriends.QR_CONNECT.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.a
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.h(this.a, context, (Uri) obj);
            }
        });
        String link2 = DeepLinkFamilyAndFriends.FAMILY_AND_FRIENDS_LIST.getLink();
        IntentNavigationEntry intentNavigationEntryM2 = new IntentNavigationEntry.b(companion.createFnfTabIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        register(link2, intentNavigationEntryM2);
        register(DeepLinkFamilyAndFriends.ADD_GUEST.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.b
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.c(this.a, context, (Uri) obj);
            }
        });
        register(DeepLinkFamilyAndFriends.GUEST_CONNECTION_METHODS.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.c
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.f(this.a, context, (Uri) obj);
            }
        });
        register(DeepLinkFamilyAndFriends.GUEST_CONNECTION_METHODS_INVITE.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.d
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.d(this.a, context, (Uri) obj);
            }
        });
        register(DeepLinkFamilyAndFriends.MY_PARTY.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.e
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.e(this.a, context, (Uri) obj);
            }
        });
        register(DeepLinkFamilyAndFriends.PARTY_INVITE.getLink(), new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.di.f
            public final Object invoke(Object obj) {
                return FriendsDeepLinkNavigationProvider.g(this.a, context, (Uri) obj);
            }
        });
    }

    public static IntentNavigationEntry c(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        if (!friendsDeepLinkNavigationProvider.guestConnectionMethodsFlutterRouting.shouldRouteToFlutterGuestConnection()) {
            return friendsDeepLinkNavigationProvider.createAddGuestNavigation(context);
        }
        Intent intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.Hub(FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.TRIP_ID, DeepLinkFamilyAndFriends.TRIP_ID_SNAKE), false, 2, null));
        if (intentCreateIntent == null) {
            return null;
        }
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
    }

    private final IntentNavigationEntry createAddGuestNavigation(Context context) {
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(AddGuestFragment.INSTANCE.newInstance(new ArrayList())).m().k();
        AddGuestActivity.Companion companion = AddGuestActivity.INSTANCE;
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createIntent(context, fragmentNavigationEntryK)).v(10000).withLoginCheck().withAnimations(new com.disney.wdpro.support.anim.f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @JvmStatic
    @Nullable
    public static final IntentNavigationEntry createQrScanResultNavigationEntry(@NotNull Context context, @NotNull String str, @NotNull FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        return INSTANCE.createQrScanResultNavigationEntry(context, str, fnfEmbedIntentProvider);
    }

    public static IntentNavigationEntry d(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        if (!friendsDeepLinkNavigationProvider.guestConnectionMethodsFlutterRouting.shouldRouteToFlutterGuestConnection()) {
            return new IntentNavigationEntry.b(FriendLandingActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        }
        String strNonBlankQuery = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.TRIP_ID, DeepLinkFamilyAndFriends.TRIP_ID_SNAKE);
        String strNonBlankQuery2 = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, "guid");
        String strNonBlankQuery3 = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.GUEST_ID_VALUE);
        String strNonBlankQuery4 = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.GUEST_ID_TYPE);
        if (strNonBlankQuery2 != null) {
            Intent intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.InviteById(strNonBlankQuery2, null, null, strNonBlankQuery, false, 16, null));
            if (intentCreateIntent != null) {
                return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
            }
        } else if (strNonBlankQuery3 != null) {
            Intent intentCreateIntent2 = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.InviteById(null, strNonBlankQuery4, strNonBlankQuery3, strNonBlankQuery, false, 16, null));
            if (intentCreateIntent2 != null) {
                return new IntentNavigationEntry.b(intentCreateIntent2).withLoginCheck().m();
            }
        } else {
            Intent intentCreateIntent3 = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.Hub(strNonBlankQuery, false, 2, null));
            if (intentCreateIntent3 != null) {
                return new IntentNavigationEntry.b(intentCreateIntent3).withLoginCheck().m();
            }
        }
        return null;
    }

    public static IntentNavigationEntry e(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        Intent intentCreateIntent;
        Intrinsics.checkNotNullParameter(uri, "it");
        if (!friendsDeepLinkNavigationProvider.guestConnectionMethodsFlutterRouting.shouldRouteToFlutterGuestConnection()) {
            return new IntentNavigationEntry.b(FriendLandingActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        }
        String strNonBlankQuery = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.TRIP_ID, DeepLinkFamilyAndFriends.TRIP_ID_SNAKE);
        if (strNonBlankQuery == null || (intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.Party.MyParty(strNonBlankQuery, false, 2, null))) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
    }

    public static IntentNavigationEntry f(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        if (!friendsDeepLinkNavigationProvider.guestConnectionMethodsFlutterRouting.shouldRouteToFlutterGuestConnection()) {
            return new IntentNavigationEntry.b(FriendLandingActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        }
        Intent intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.Hub(FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.TRIP_ID, DeepLinkFamilyAndFriends.TRIP_ID_SNAKE), false, 2, null));
        if (intentCreateIntent == null) {
            return null;
        }
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
    }

    public static IntentNavigationEntry g(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        Intent intentCreateIntent;
        Intrinsics.checkNotNullParameter(uri, "it");
        String strNonBlankQuery = FriendsDeepLinkNavigationProviderKt.nonBlankQuery(uri, DeepLinkFamilyAndFriends.LINK_ID, DeepLinkFamilyAndFriends.LINK_ID_LOWER, DeepLinkFamilyAndFriends.LINK_ID_ALT, DeepLinkFamilyAndFriends.LINK_ID_SNAKE);
        if (strNonBlankQuery == null || (intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.LinkResolution.Resolution(strNonBlankQuery, false, 2, null))) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
    }

    public static IntentNavigationEntry h(FriendsDeepLinkNavigationProvider friendsDeepLinkNavigationProvider, Context context, Uri uri) {
        String string;
        Intrinsics.checkNotNullParameter(uri, "it");
        String queryParameter = uri.getQueryParameter("id");
        if (queryParameter != null && (string = StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
            String str = string.length() > 0 ? string : null;
            if (str != null) {
                if (!friendsDeepLinkNavigationProvider.guestConnectionMethodsFlutterRouting.shouldRouteToFlutterGuestConnection()) {
                    return new IntentNavigationEntry.b(QRFindMatchActivity.Companion.createIntent$default(QRFindMatchActivity.INSTANCE, context, str, null, 4, null)).withLoginCheck().m();
                }
                Intent intentCreateIntent = friendsDeepLinkNavigationProvider.flutterIntentProvider.createIntent(context, new FnfEmbedLaunch.GuestConnection.QrScanResult(str, false, 2, null));
                if (intentCreateIntent != null) {
                    return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m();
                }
            }
        }
        return null;
    }
}
