package com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment;

import android.os.Bundle;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedFlutterApi;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedGuestId;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedGuestIdType;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.activity.FamilyAndFriendsEmbedFlutterActivity;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfFlutterLog;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\f*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\fH\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FnfEmbedFlowDispatcher;", "", "api", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedFlutterApi;", "onResult", "Lkotlin/Function1;", "Lkotlin/Result;", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedFlutterApi;Lkotlin/jvm/functions/Function1;)V", "dispatch", "kind", "", "args", "Landroid/os/Bundle;", "dispatchHub", "dispatchInviteById", "dispatchMyParty", "dispatchQrScanResult", "dispatchResolution", "dispatchResendInvite", "nonBlank", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "guestIdTypeFrom", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestIdType;", "raw", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnfEmbedFlowDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnfEmbedFlowDispatcher.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FnfEmbedFlowDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class FnfEmbedFlowDispatcher {

    @NotNull
    private final ProfileEmbedFlutterApi api;

    @NotNull
    private final Function1<Result<Unit>, Unit> onResult;

    public FnfEmbedFlowDispatcher(@NotNull ProfileEmbedFlutterApi profileEmbedFlutterApi, @NotNull Function1<? super Result<Unit>, Unit> function1) {
        Intrinsics.checkNotNullParameter(profileEmbedFlutterApi, "api");
        Intrinsics.checkNotNullParameter(function1, "onResult");
        this.api = profileEmbedFlutterApi;
        this.onResult = function1;
    }

    private final void dispatchHub(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID);
        FnfFlutterLog.INSTANCE.d("launchGuestConnectionMethodsInvite tripId=" + strNonBlank);
        this.api.launchGuestConnectionMethodsInvite(strNonBlank, this.onResult);
    }

    private final void dispatchInviteById(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUID);
        String strNonBlank2 = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_ID_VALUE);
        String string = args.getString(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_ID_TYPE);
        String strNonBlank3 = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID);
        ProfileEmbedGuestId profileEmbedGuestId = (strNonBlank != null || strNonBlank2 == null) ? null : new ProfileEmbedGuestId(guestIdTypeFrom(string), strNonBlank2);
        FnfFlutterLog.INSTANCE.d("launchGuestConnectionMethodsInviteById guid=" + (strNonBlank != null) + " tripId=" + strNonBlank3);
        this.api.launchGuestConnectionMethodsInviteById(strNonBlank, profileEmbedGuestId, strNonBlank3, this.onResult);
    }

    private final void dispatchMyParty(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID);
        if (strNonBlank == null) {
            strNonBlank = "";
        }
        FnfFlutterLog.INSTANCE.d("launchMyParty tripId=" + strNonBlank);
        this.api.launchMyParty(strNonBlank, this.onResult);
    }

    private final void dispatchQrScanResult(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_LINK_ID);
        if (strNonBlank == null) {
            strNonBlank = "";
        }
        String strNonBlank2 = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUID);
        FnfFlutterLog.INSTANCE.d("launchQrScanResult linkId=" + strNonBlank);
        this.api.launchQrScanResult(strNonBlank, strNonBlank2, this.onResult);
    }

    private final void dispatchResendInvite(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUID);
        if (strNonBlank == null) {
            strNonBlank = "";
        }
        String strNonBlank2 = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_TRIP_ID);
        FnfFlutterLog.INSTANCE.d("launchResendInvite guid=" + strNonBlank + " tripId=" + strNonBlank2);
        this.api.launchResendInvite(strNonBlank, strNonBlank2, this.onResult);
    }

    private final void dispatchResolution(Bundle args) {
        String strNonBlank = nonBlank(args, FamilyAndFriendsEmbedFlutterActivity.EXTRA_LINK_ID);
        if (strNonBlank == null) {
            strNonBlank = "";
        }
        FnfFlutterLog.INSTANCE.d("launchResolution linkId=" + strNonBlank);
        this.api.launchResolution(strNonBlank, null, this.onResult);
    }

    private final ProfileEmbedGuestIdType guestIdTypeFrom(String raw) {
        String lowerCase;
        String string;
        if (raw == null || (string = StringsKt.trim(raw).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "xid")) {
            return ProfileEmbedGuestIdType.XID;
        }
        return Intrinsics.areEqual(lowerCase, "swid") ? ProfileEmbedGuestIdType.SWID : ProfileEmbedGuestIdType.GUID;
    }

    private final String nonBlank(Bundle bundle, String str) {
        String string;
        String string2 = bundle.getString(str);
        if (string2 == null || (string = StringsKt.trim(string2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void dispatch(@NotNull String kind, @NotNull Bundle args) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(args, "args");
        switch (kind.hashCode()) {
            case -1600030548:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_RESOLUTION)) {
                    dispatchResolution(args);
                    return;
                }
                break;
            case -467232109:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_MY_PARTY)) {
                    dispatchMyParty(args);
                    return;
                }
                break;
            case -428188165:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_QR_SCAN_RESULT)) {
                    dispatchQrScanResult(args);
                    return;
                }
                break;
            case 103669:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_HUB)) {
                    dispatchHub(args);
                    return;
                }
                break;
            case 614783309:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_INVITE_BY_ID)) {
                    dispatchInviteById(args);
                    return;
                }
                break;
            case 660895629:
                if (kind.equals(FamilyAndFriendsEmbedFlutterActivity.LAUNCH_RESEND_INVITE)) {
                    dispatchResendInvite(args);
                    return;
                }
                break;
        }
        FnfFlutterLog.INSTANCE.d("Unknown launch kind '" + kind + "'; falling back to hub");
        dispatchHub(args);
    }
}
