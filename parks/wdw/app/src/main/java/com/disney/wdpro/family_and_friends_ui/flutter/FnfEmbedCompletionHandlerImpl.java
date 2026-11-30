package com.disney.wdpro.family_and_friends_ui.flutter;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.r;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendLandingActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.util.NativeShareSheetLauncher;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.dialog.Banner;
import com.newrelic.agent.android.logging.AgentLog;
import com.squareup.otto.StickyEventBus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedCompletionHandlerImpl;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "<init>", "()V", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "result", "", "showBanner", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;)V", "", AlertDialogFragment.TITLE, "message", "presentBanner", "(Landroidx/fragment/app/r;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Activity;", "", "onFlowCompletedPreDismiss", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;)Z", "onFlowCompletedPostDismiss", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnfEmbedCompletionHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnfEmbedCompletionHandlerImpl.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedCompletionHandlerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class FnfEmbedCompletionHandlerImpl implements FnfEmbedCompletionHandler {

    @Deprecated
    @NotNull
    public static final String BANNER_TAG = "fnf_embed_flow";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedCompletionHandlerImpl$Companion;", "", "<init>", "()V", "BANNER_TAG", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileEmbedBannerKind.values().length];
            try {
                iArr[ProfileEmbedBannerKind.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileEmbedBannerKind.PROFILE_CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileEmbedBannerKind.INVITE_SENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileEmbedBannerKind.GUEST_HUB_QR_LINK_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProfileEmbedBannerKind.QR_SCAN_RESULT_INVALID_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProfileEmbedBannerKind.QR_SCAN_RESULT_LINK_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void presentBanner(r activity, String title, String message) {
        Banner.from(message, BANNER_TAG, activity).C(title).w(Banner.a.MESSAGE).g().y();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showBanner(r activity, PartyFlowResultPayload result) throws NoWhenBranchMatchedException {
        String guestName = result.getGuestName();
        String string = guestName != null ? StringsKt.trim((CharSequence) guestName).toString() : null;
        if (string == null) {
            string = "";
        }
        Context applicationContext = activity.getApplicationContext();
        ProfileEmbedBannerKind bannerKind = result.getBannerKind();
        if (bannerKind == null) {
            bannerKind = ProfileEmbedBannerKind.NONE;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[bannerKind.ordinal()]) {
            case 1:
                return;
            case 2:
                presentBanner(activity, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_ric_managedguestadded_success_title, new String[0]), string.length() == 0 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_ric_success_link, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.banner_friend_linked_message, string));
                return;
            case 3:
                presentBanner(activity, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_invitation_resent, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_ric_invitesent_success_text, string));
                return;
            case 4:
                presentBanner(activity, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.banner_friend_linked_title, new String[0]), string.length() == 0 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_ric_success_link, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.banner_friend_linked_message, string));
                return;
            case AgentLog.DEBUG /* 5 */:
                presentBanner(activity, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_scan_a_code_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_scan_a_code_invalid_code_error_msg_txt, new String[0]));
                return;
            case 6:
                presentBanner(activity, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.banner_friend_linked_title, new String[0]), string.length() == 0 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.fnf_ric_success_link, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(applicationContext, com.disney.wdpro.family_and_friends_ui.R.array.banner_friend_linked_message, string));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler
    public void onFlowCompletedPostDismiss(@NotNull Activity activity, @NotNull PartyFlowResultPayload result) throws NoWhenBranchMatchedException {
        StickyEventBus stickyEventBus;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        com.disney.wdpro.commons.d dVar = activity instanceof com.disney.wdpro.commons.d ? (com.disney.wdpro.commons.d) activity : null;
        if (dVar != null && (stickyEventBus = dVar.bus) != null) {
            stickyEventBus.post(new FriendLandingFragment.UpdateFriendLandingEvent());
        }
        r rVar = activity instanceof r ? (r) activity : null;
        if (rVar == null) {
            return;
        }
        showBanner(rVar, result);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler
    public boolean onFlowCompletedPreDismiss(@NotNull Activity activity, @NotNull PartyFlowResultPayload result) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result.getOpenFnfListFirst(), Boolean.TRUE)) {
            activity.startActivity(FriendLandingActivity.INSTANCE.createIntent(activity).addFlags(603979776));
        }
        String shareUrl = result.getShareUrl();
        String str = null;
        if (shareUrl != null && (string = StringsKt.trim((CharSequence) shareUrl).toString()) != null && string.length() > 0) {
            str = string;
        }
        if (str == null) {
            return false;
        }
        NativeShareSheetLauncher.INSTANCE.presentShareSheet(activity, str, result.getShareTitle());
        return true;
    }
}
