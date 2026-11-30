package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.animation.Animator;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.ui.view.SuccessLoader;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.DateUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.SentInvitationMatcher;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.squareup.otto.Subscribe;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ]2\u00020\u00012\u00020\u0002:\u0002^]B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010BR\u0014\u0010N\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u001cR\u0014\u0010P\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u001cR\u0014\u0010R\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u001cR\u0014\u0010V\u001a\u00020S8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020S8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0014\u0010\\\u001a\u00020Y8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "<init>", "()V", "", "fetchInvitationType", "initializeScanLinkingCodeSection", "revokeInvite", "resendInvite", "", "invitationType", "", "shouldResendViaFlutter", "(Ljava/lang/String;)Z", "msg", "showLoading", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "getAnalyticsPageName", "()Ljava/lang/String;", "initializeOnCreateViewComponents", "initializeRemoveButton", "onPositiveButtonClicked", "onNegativeButtonClicked", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;", "event", "onRevokeInviteEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;", "onResendInvite", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;", "onRetrievePendingSentInvites", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "getGuestConnectionMethodsFlutterRouting", "()Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "setGuestConnectionMethodsFlutterRouting", "(Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment$PendingInvitationListener;", "pendingInvitationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment$PendingInvitationListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "addFriendByQrCodeListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "withPlans", "Z", "pendingActions", "Landroid/view/View;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "confirmationView", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SuccessLoader;", "successLoader", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/SuccessLoader;", "Landroid/widget/TextView;", "pendingInvitationDate", "Landroid/widget/TextView;", "resendInvitation", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "getScreenName", "screenName", "", "getLayoutResId", "()I", "layoutResId", "getRemoveGuestButtonText", "removeGuestButtonText", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "removeButtonOnClickListener", "Companion", "PendingInvitationListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PendingInvitationFragment extends BaseGuestDetailFragment implements CallToActionView.OnConfirmActionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int POSITION_DELETE_INVITE_ACTION = 1;
    private static final int POSITION_RESEND_INVITATION_ACTION = 2;
    private static final int TOTAL_PENDING_INVITATION_ACTIONS = 2;

    @NotNull
    private static final String WITH_PLANS_KEY = "WITH_PLANS_KEY";
    private AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQrCodeListener;
    private CallToActionView confirmationView;

    @Inject
    public GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting;
    private View pendingActions;
    private TextView pendingInvitationDate;
    private PendingInvitationListener pendingInvitationListener;
    private View resendInvitation;
    private SuccessLoader successLoader;

    @Inject
    public com.disney.wdpro.commons.x time;
    private boolean withPlans;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment$Companion;", "", "<init>", "()V", PendingInvitationFragment.WITH_PLANS_KEY, "", "TOTAL_PENDING_INVITATION_ACTIONS", "", "POSITION_DELETE_INVITE_ACTION", "POSITION_RESEND_INVITATION_ACTION", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment;", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "withPlans", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PendingInvitationFragment newInstance(@Nullable UIFriend uiFriend, boolean withPlans) {
            PendingInvitationFragment pendingInvitationFragment = new PendingInvitationFragment();
            pendingInvitationFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(BaseGuestDetailFragment.SELECT_USER_KEY, uiFriend), TuplesKt.to(PendingInvitationFragment.WITH_PLANS_KEY, Boolean.valueOf(withPlans))}));
            return pendingInvitationFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment$PendingInvitationListener;", "", "invitationCanceled", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "invitationResent", "onResendInviteFlutterTxpFlow", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PendingInvitationListener {
        void invitationCanceled(@NotNull UIFriend uiFriend);

        void invitationResent();

        void onResendInviteFlutterTxpFlow(@NotNull UIFriend uiFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_removeButtonOnClickListener_$lambda$0(PendingInvitationFragment pendingInvitationFragment, View view) {
        ((com.disney.wdpro.commons.f) pendingInvitationFragment).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_INVITE, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        View view2 = pendingInvitationFragment.pendingActions;
        CallToActionView callToActionView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
            view2 = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(view2, null, 2, null);
        CallToActionView callToActionView2 = pendingInvitationFragment.confirmationView;
        if (callToActionView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationView");
        } else {
            callToActionView = callToActionView2;
        }
        callToActionView.show();
    }

    private final void fetchInvitationType() {
        getFriendManager().retrievePendingSentInvites();
    }

    private final void initializeScanLinkingCodeSection() {
        getRootView().findViewById(R.id.btn_add_friend_by_qr).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PendingInvitationFragment.initializeScanLinkingCodeSection$lambda$0(this.a, view);
            }
        });
        View viewFindViewById = getRootView().findViewById(R.id.txt_add_friend_by_qr_notification_text);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_notification_pending_txt, new String[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeScanLinkingCodeSection$lambda$0(PendingInvitationFragment pendingInvitationFragment, View view) {
        AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQRCodeListener = pendingInvitationFragment.addFriendByQrCodeListener;
        if (addFriendByQRCodeListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addFriendByQrCodeListener");
            addFriendByQRCodeListener = null;
        }
        UIFriend uiFriend = pendingInvitationFragment.getUiFriend();
        Intrinsics.checkNotNull(uiFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        addFriendByQRCodeListener.onAddFriendByQRCode((UIManagedFriend) uiFriend);
    }

    @JvmStatic
    @NotNull
    public static final PendingInvitationFragment newInstance(@Nullable UIFriend uIFriend, boolean z) {
        return INSTANCE.newInstance(uIFriend, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResendInvite$lambda$1(PendingInvitationFragment pendingInvitationFragment) {
        pendingInvitationFragment.resendInvite();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRevokeInviteEvent$lambda$0(PendingInvitationFragment pendingInvitationFragment) {
        pendingInvitationFragment.revokeInvite();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resendInvite() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_RESEND_INVITE, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        if (!shouldResendViaFlutter(getUiFriend().getInvitationType())) {
            showLoading(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_resending_invite, new String[0]));
            FriendManager friendManager = getFriendManager();
            String invitationId = getUiFriend().getInvitationId();
            Intrinsics.checkNotNull(invitationId);
            friendManager.resendInvitation(invitationId);
            return;
        }
        if (getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
            PendingInvitationListener pendingInvitationListener = this.pendingInvitationListener;
            if (pendingInvitationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingInvitationListener");
                pendingInvitationListener = null;
            }
            pendingInvitationListener.onResendInviteFlutterTxpFlow(getUiFriend());
        }
    }

    private final void revokeInvite() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_INVITE_CONFIRM, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        showLoading(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_cancelling_invitation, new String[0]));
        FriendManager friendManager = getFriendManager();
        String invitationId = getUiFriend().getInvitationId();
        Intrinsics.checkNotNull(invitationId);
        friendManager.revokeInvite(invitationId);
    }

    private final boolean shouldResendViaFlutter(String invitationType) {
        return invitationType == null || StringsKt.isBlank(invitationType) || Intrinsics.areEqual(invitationType, Constants.INVITATION_TYPE_LINK);
    }

    private final void showLoading(String msg) {
        SuccessLoader successLoader = this.successLoader;
        if (successLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("successLoader");
            successLoader = null;
        }
        successLoader.showLoadingView(msg);
        View view = this.pendingActions;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
            view = null;
        }
        if (view.getVisibility() == 0) {
            View view2 = this.pendingActions;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
                view2 = null;
            }
            FriendUIViewUtils.hideViewWithFade$default(view2, null, 2, null);
        }
        SuccessLoader successLoader2 = this.successLoader;
        if (successLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("successLoader");
            successLoader2 = null;
        }
        FriendUIViewUtils.showViewWithFade$default(successLoader2, null, 2, null);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final GuestConnectionMethodsFlutterRouting getGuestConnectionMethodsFlutterRouting() {
        GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting = this.guestConnectionMethodsFlutterRouting;
        if (guestConnectionMethodsFlutterRouting != null) {
            return guestConnectionMethodsFlutterRouting;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestConnectionMethodsFlutterRouting");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_pending_invite_fragment_title, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_pending_invite_fragment_title, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getLayoutResId() {
        return R.layout.fragment_pending_invitation_detail;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected View.OnClickListener getRemoveButtonOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PendingInvitationFragment._get_removeButtonOnClickListener_$lambda$0(this.a, view);
            }
        };
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getRemoveGuestButtonText() {
        return R.array.fnf_delete_invite_btn_txt;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected String getScreenName() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_pending_invite_fragment_screen, new String[0]);
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeOnCreateViewComponents() {
        getChangeCharacter().setVisibility(8);
        getManagedByText().setVisibility(0);
        getManagedByText().setText(getUiFriend().isInvitationPending() ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]));
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_pending_invitation_date, String.valueOf(getUiFriend().getInvitationDate()));
        View viewFindViewById = getRootView().findViewById(R.id.tv_pending_invitation_date);
        TextView textView = (TextView) viewFindViewById;
        textView.setText(strResolveGlueTextFromRes);
        textView.setContentDescription(strResolveGlueTextFromRes);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.pendingInvitationDate = textView;
        View viewFindViewById2 = getRootView().findViewById(R.id.btn_resend_invite);
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.resendInvite();
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.resendInvitation = viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R.id.container_pending_invite_actions);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.pendingActions = viewFindViewById3;
        final View viewFindViewById4 = getRootView().findViewById(R.id.container_cta_actions);
        viewFindViewById4.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment$initializeOnCreateViewComponents$3$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                viewFindViewById4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                View view = viewFindViewById4;
                view.setMinimumHeight(view.getHeight());
            }
        });
        View viewFindViewById5 = getRootView().findViewById(R.id.confirmation_view);
        CallToActionView callToActionView = (CallToActionView) viewFindViewById5;
        callToActionView.setOnConfirmActionListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "apply(...)");
        this.confirmationView = callToActionView;
        View viewFindViewById6 = getRootView().findViewById(R.id.success_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.successLoader = (SuccessLoader) viewFindViewById6;
        getRootView().findViewById(R.id.tv_not_cancelable_disclaimer).setVisibility(this.withPlans ? 0 : 8);
        initializeScanLinkingCodeSection();
        fetchInvitationType();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeRemoveButton() {
        super.initializeRemoveButton();
        getDisconnectButton().setEnabled(!this.withPlans);
        if (this.withPlans) {
            ProfileUIViewUtils.setTextAppearance(getDisconnectButton(), R.style.TWDCFont_Heavy_C1_L);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof PendingInvitationListener)) {
            throw new ClassCastException(getActivity() + " must implement PendingInvitationListener");
        }
        PendingInvitationListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment.PendingInvitationListener");
        this.pendingInvitationListener = activity;
        if (getActivity() instanceof AddFriendByQRCodeFragment.AddFriendByQRCodeListener) {
            AddFriendByQRCodeFragment.AddFriendByQRCodeListener activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener");
            this.addFriendByQrCodeListener = activity2;
            this.withPlans = requireArguments().getBoolean(WITH_PLANS_KEY);
            return;
        }
        throw new ClassCastException(getActivity() + " must implement AddFriendByQRCodeListener");
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView.OnConfirmActionListener
    public void onNegativeButtonClicked() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_INVITE_BACK, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        View view = this.pendingActions;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
            view = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view, null, 2, null);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView.OnConfirmActionListener
    public void onPositiveButtonClicked() {
        revokeInvite();
    }

    @Subscribe
    public final void onResendInvite(@NotNull FriendManager.ResendInvitationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = null;
        SuccessLoader successLoader = null;
        if (!event.isSuccess()) {
            SuccessLoader successLoader2 = this.successLoader;
            if (successLoader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("successLoader");
                successLoader2 = null;
            }
            View view2 = this.pendingActions;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
            } else {
                view = view2;
            }
            FriendUIViewUtils.fadeOutFadeInViewsSequentially(successLoader2, view);
            showErrorBanner(R.array.banner_error_general_error, FriendBannerConstants.INVITATION_RESEND, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.r0
                public final Object invoke() {
                    return PendingInvitationFragment.onResendInvite$lambda$1(this.a);
                }
            });
            return;
        }
        PendingInvitationListener pendingInvitationListener = this.pendingInvitationListener;
        if (pendingInvitationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingInvitationListener");
            pendingInvitationListener = null;
        }
        pendingInvitationListener.invitationResent();
        String strH = new com.disney.wdpro.commons.x().h(new Date(), DateUtils.PENDING_INVITATION_DATE_PATTERN);
        TextView textView = this.pendingInvitationDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingInvitationDate");
            textView = null;
        }
        Context context = textView.getContext();
        int i = R.array.fnf_pending_invitation_date;
        Intrinsics.checkNotNull(strH);
        textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, strH));
        textView.setContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(textView.getContext(), R.array.fnf_pending_invitation_date, strH));
        SuccessLoader successLoader3 = this.successLoader;
        if (successLoader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("successLoader");
        } else {
            successLoader = successLoader3;
        }
        successLoader.showSuccessView(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_invitation_resent, new String[0]), new SuccessLoader.OnShowSuccessMessageFinished() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment.onResendInvite.2
            @Override // com.disney.wdpro.family_and_friends_ui.ui.view.SuccessLoader.OnShowSuccessMessageFinished
            public void onAnimationFinished() {
                SuccessLoader successLoader4 = PendingInvitationFragment.this.successLoader;
                if (successLoader4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("successLoader");
                    successLoader4 = null;
                }
                final PendingInvitationFragment pendingInvitationFragment = PendingInvitationFragment.this;
                FriendUIViewUtils.hideViewWithFade(successLoader4, new FriendUIViewUtils.DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment$onResendInvite$2$onAnimationFinished$1
                    @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        SuccessLoader successLoader5 = pendingInvitationFragment.successLoader;
                        if (successLoader5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("successLoader");
                            successLoader5 = null;
                        }
                        successLoader5.hideSuccessView();
                        View view3 = pendingInvitationFragment.pendingActions;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
                            view3 = null;
                        }
                        FriendUIViewUtils.showViewWithFade$default(view3, null, 2, null);
                    }
                });
            }
        });
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        super.onResume();
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsConstants.STATE_PENDING_INVITE, PendingInvitationFragment.class.getSimpleName(), mapR);
    }

    @Subscribe
    public final void onRetrievePendingSentInvites(@NotNull FriendManager.RetrievePendingSentInvitesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            List<? extends Invite> list = (List) event.getPayload();
            SentInvitationMatcher sentInvitationMatcher = SentInvitationMatcher.INSTANCE;
            UIFriend uiFriend = getUiFriend();
            Intrinsics.checkNotNull(list);
            sentInvitationMatcher.enrichFriend(uiFriend, list);
        }
    }

    @Subscribe
    public final void onRevokeInviteEvent(@NotNull FriendManager.RevokeInviteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PendingInvitationListener pendingInvitationListener = null;
        if (event.isSuccess()) {
            PendingInvitationListener pendingInvitationListener2 = this.pendingInvitationListener;
            if (pendingInvitationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingInvitationListener");
            } else {
                pendingInvitationListener = pendingInvitationListener2;
            }
            pendingInvitationListener.invitationCanceled(getUiFriend());
            return;
        }
        SuccessLoader successLoader = this.successLoader;
        if (successLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("successLoader");
            successLoader = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(successLoader, null, 2, null);
        View view = this.pendingActions;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingActions");
            view = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view, null, 2, null);
        showErrorBanner(R.array.banner_error_removing_guest, FriendBannerConstants.INVITATION_REVOKE, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.p0
            public final Object invoke() {
                return PendingInvitationFragment.onRevokeInviteEvent$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        String invitationDate = getUiFriend().getInvitationDate();
        TextView textView = this.pendingInvitationDate;
        View view2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingInvitationDate");
            textView = null;
        }
        textView.setContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_pending_invitation_date, String.valueOf(invitationDate)));
        getDisconnectButton().setContentDescription(AccessibilityUtils.getContentPositionInSection(getContext(), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_delete_invite_btn_txt, new String[0]), 1, 2, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.accessibility_button_suffix, new String[0])));
        View view3 = this.resendInvitation;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resendInvitation");
        } else {
            view2 = view3;
        }
        view2.setContentDescription(AccessibilityUtils.getContentPositionInSection(getContext(), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_resend_invite_btn_txt, new String[0]), 2, 2, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.accessibility_button_suffix, new String[0])));
    }

    public final void setGuestConnectionMethodsFlutterRouting(@NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "<set-?>");
        this.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
