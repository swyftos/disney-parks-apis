package com.disney.wdpro.family_and_friends_ui.flutter.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.FamilyAndFriendsEmbedFlutterFragment;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.FlutterFragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/activity/FamilyAndFriendsEmbedFlutterActivity;", "Lio/flutter/embedding/android/FlutterFragmentActivity;", "<init>", "()V", "createFlutterFragment", "Lio/flutter/embedding/android/FlutterFragment;", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FamilyAndFriendsEmbedFlutterActivity extends FlutterFragmentActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_GUEST_ID_TYPE = "fnf_guest_id_type";

    @NotNull
    public static final String EXTRA_GUEST_ID_VALUE = "fnf_guest_id_value";

    @NotNull
    public static final String EXTRA_GUEST_NAME = "fnf_guest_name";

    @NotNull
    public static final String EXTRA_GUID = "fnf_guid";

    @NotNull
    public static final String EXTRA_LAUNCH_KIND = "fnf_profile_launch_kind";

    @NotNull
    public static final String EXTRA_LINK_ID = "fnf_link_id";

    @NotNull
    public static final String EXTRA_TRIP_ID = "fnf_trip_id";

    @NotNull
    public static final String LAUNCH_HUB = "hub";

    @NotNull
    public static final String LAUNCH_INVITE_BY_ID = "invite_by_id";

    @NotNull
    public static final String LAUNCH_MY_PARTY = "my_party";

    @NotNull
    public static final String LAUNCH_QR_SCAN_RESULT = "qrScanResult";

    @NotNull
    public static final String LAUNCH_RESEND_INVITE = "resend_invite";

    @NotNull
    public static final String LAUNCH_RESOLUTION = "resolution";

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001c\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0007J8\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005H\u0007J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0005H\u0007J\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0005H\u0007J0\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005H\u0007J\u0017\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0002\b%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/activity/FamilyAndFriendsEmbedFlutterActivity$Companion;", "", "<init>", "()V", "EXTRA_LAUNCH_KIND", "", "LAUNCH_HUB", "LAUNCH_INVITE_BY_ID", "LAUNCH_MY_PARTY", "LAUNCH_QR_SCAN_RESULT", "LAUNCH_RESOLUTION", "LAUNCH_RESEND_INVITE", "EXTRA_TRIP_ID", "EXTRA_GUID", "EXTRA_GUEST_NAME", "EXTRA_GUEST_ID_TYPE", "EXTRA_GUEST_ID_VALUE", "EXTRA_LINK_ID", "baseIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createIntent", DeepLinkFamilyAndFriends.TRIP_ID, "createIntentInviteById", "guid", DeepLinkFamilyAndFriends.GUEST_ID_TYPE, DeepLinkFamilyAndFriends.GUEST_ID_VALUE, "createIntentMyParty", "createIntentQrScanResult", DeepLinkFamilyAndFriends.LINK_ID, "createIntentResolution", "createIntentResendInvite", "guestName", "bundleFromIntent", "Landroid/os/Bundle;", "intent", "bundleFromIntent$family_and_friends_flutter_release", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFamilyAndFriendsEmbedFlutterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FamilyAndFriendsEmbedFlutterActivity.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ui/activity/FamilyAndFriendsEmbedFlutterActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent baseIntent(Context context) {
            return new Intent(context, (Class<?>) FamilyAndFriendsEmbedFlutterActivity.class);
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.createIntent(context, str);
        }

        public static /* synthetic */ Intent createIntentResendInvite$default(Companion companion, Context context, String str, String str2, String str3, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            return companion.createIntentResendInvite(context, str, str2, str3);
        }

        @NotNull
        public final Bundle bundleFromIntent$family_and_friends_flutter_release(@Nullable Intent intent) {
            Bundle bundle;
            if (intent == null || (bundle = intent.getExtras()) == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bundle);
            if (!bundle2.containsKey(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND)) {
                bundle2.putString(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_HUB);
            }
            return bundle2;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, null, 2, null);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentInviteById(@NotNull Context context, @Nullable String guid, @Nullable String guestIdType, @Nullable String guestIdValue, @Nullable String tripId) {
            String string;
            String string2;
            String string3;
            String string4;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_INVITE_BY_ID);
            if (guid != null && (string4 = StringsKt.trim((CharSequence) guid).toString()) != null) {
                if (string4.length() <= 0) {
                    string4 = null;
                }
                if (string4 != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUID, string4);
                }
            }
            if (guestIdType != null && (string3 = StringsKt.trim((CharSequence) guestIdType).toString()) != null) {
                if (string3.length() <= 0) {
                    string3 = null;
                }
                if (string3 != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_ID_TYPE, string3);
                }
            }
            if (guestIdValue != null && (string2 = StringsKt.trim((CharSequence) guestIdValue).toString()) != null) {
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_ID_VALUE, string2);
                }
            }
            if (tripId != null && (string = StringsKt.trim((CharSequence) tripId).toString()) != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID, str);
                }
            }
            return intentBaseIntent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentMyParty(@NotNull Context context, @NotNull String tripId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tripId, DeepLinkFamilyAndFriends.TRIP_ID);
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_MY_PARTY);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID, StringsKt.trim((CharSequence) tripId).toString());
            return intentBaseIntent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentQrScanResult(@NotNull Context context, @NotNull String linkId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkId, DeepLinkFamilyAndFriends.LINK_ID);
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_QR_SCAN_RESULT);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LINK_ID, StringsKt.trim((CharSequence) linkId).toString());
            return intentBaseIntent;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntentResendInvite(@NotNull Context context, @NotNull String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "guid");
            return createIntentResendInvite$default(this, context, str, null, null, 12, null);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentResolution(@NotNull Context context, @NotNull String linkId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkId, DeepLinkFamilyAndFriends.LINK_ID);
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_RESOLUTION);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LINK_ID, StringsKt.trim((CharSequence) linkId).toString());
            return intentBaseIntent;
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String tripId) {
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_HUB);
            if (tripId != null && (string = StringsKt.trim((CharSequence) tripId).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID, string);
                }
            }
            return intentBaseIntent;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntentResendInvite(@NotNull Context context, @NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "guid");
            return createIntentResendInvite$default(this, context, str, str2, null, 8, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntentResendInvite(@NotNull Context context, @NotNull String guid, @Nullable String tripId, @Nullable String guestName) {
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(guid, "guid");
            Intent intentBaseIntent = baseIntent(context);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND, FamilyAndFriendsEmbedFlutterActivity.LAUNCH_RESEND_INVITE);
            intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUID, StringsKt.trim((CharSequence) guid).toString());
            if (tripId != null && (string2 = StringsKt.trim((CharSequence) tripId).toString()) != null) {
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID, string2);
                }
            }
            if (guestName != null && (string = StringsKt.trim((CharSequence) guestName).toString()) != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    intentBaseIntent.putExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_NAME, str);
                }
            }
            return intentBaseIntent;
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentInviteById(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return INSTANCE.createIntentInviteById(context, str, str2, str3, str4);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentMyParty(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntentMyParty(context, str);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentQrScanResult(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntentQrScanResult(context, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentResendInvite(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntentResendInvite(context, str);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentResolution(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntentResolution(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    protected FlutterFragment createFlutterFragment() {
        return FamilyAndFriendsEmbedFlutterFragment.INSTANCE.newInstanceForIntent(getIntent());
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentResendInvite(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        return INSTANCE.createIntentResendInvite(context, str, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentResendInvite(@NotNull Context context, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        return INSTANCE.createIntentResendInvite(context, str, str2, str3);
    }
}
