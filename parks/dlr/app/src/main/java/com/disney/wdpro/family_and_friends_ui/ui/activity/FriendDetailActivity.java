package com.disney.wdpro.family_and_friends_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedLaunch;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendNavigatorImpl;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarTaxonomySelectorFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestEditFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.ResultsForActivityResult;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import m4.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001LB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u0010/\u001a\u00020)2\u0006\u00100\u001a\u000201H\u0016J\u0018\u00102\u001a\u00020)2\u0006\u0010-\u001a\u00020.2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u00106\u001a\u00020)2\u0006\u0010-\u001a\u00020.2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00107\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0016J\n\u00108\u001a\u0004\u0018\u00010!H\u0016J\u0010\u00109\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010:\u001a\u00020)H\u0016J\u0010\u0010;\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010<\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010=\u001a\u00020)H\u0016J\u0012\u0010>\u001a\u00020)2\b\u0010?\u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010@\u001a\u00020)2\b\u0010?\u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0016J \u0010F\u001a\u00020)2\u0006\u0010B\u001a\u00020C2\u0006\u0010G\u001a\u00020!2\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020.H\u0016J\b\u0010J\u001a\u00020)H\u0016J\b\u0010K\u001a\u00020)H\u0002R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006M"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendDetailActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendSecondLevelActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment$OnGuestRemovedListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment$OnSharingPermissionChangedListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$ChangeFriendAvatarListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment$PendingInvitationListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment$UpdateFriendListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$OnSendInvitationListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment$OnInvitationSentListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$QRLinkConfirmationListener;", "<init>", "()V", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "getGuestConnectionMethodsFlutterRouting", "()Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "setGuestConnectionMethodsFlutterRouting", "(Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;)V", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "getFlutterIntentProvider", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "setFlutterIntentProvider", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;)V", "fnfEmbedCompletionHandler", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "getFnfEmbedCompletionHandler$annotations", "getFnfEmbedCompletionHandler", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "setFnfEmbedCompletionHandler", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;)V", "updatedMangedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "verticalPadding", "", "getVerticalPadding", "()I", "setVerticalPadding", "(I)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onGuestRemoved", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "onSharingPermissionChanged", "uiRegisterFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "onChangeFriendAvatarListener", "listenerFragment", "Landroidx/fragment/app/Fragment;", "onUpdatedFriendAvatarListener", "onChangeFriendListener", "onUpdatedFriendListener", "getUpdatedManagedFriend", "invitationCanceled", "invitationResent", "onResendInviteFlutterTxpFlow", "onSendInvitation", "invitationSent", "onAddFriendByQRCode", "uiManagedFriend", "friendAddedByQRCode", "onNewFriendAddedByQRCode", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE, "", "onManagedGuestAddedByQRCode", "managedGuest", "onGuestLinked", "friend", "onGoBack", "clearSnowballHeader", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendDetailActivity.kt\ncom/disney/wdpro/family_and_friends_ui/ui/activity/FriendDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n"})
public final class FriendDetailActivity extends FriendSecondLevelActivity implements BaseGuestDetailFragment.OnGuestRemovedListener, RegisteredGuestDetailFragment.OnSharingPermissionChangedListener, OwnedGuestFragment.ChangeFriendAvatarListener, PendingInvitationFragment.PendingInvitationListener, OwnedGuestEditFragment.UpdateFriendListener, OwnedGuestFragment.OnSendInvitationListener, SendInvitationFragment.OnInvitationSentListener, AddFriendByQRCodeFragment.AddFriendByQRCodeListener, QRGuestConfirmationFragment.QRLinkConfirmationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public FnfEmbedIntentProvider flutterIntentProvider;

    @Inject
    public FnfEmbedCompletionHandler fnfEmbedCompletionHandler;

    @Inject
    public GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting;

    @Nullable
    private UIManagedFriend updatedMangedFriend;
    private int verticalPadding;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendDetailActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pendingNavigation, "pendingNavigation");
            Intent intentCreateIntent = FriendSecondLevelActivity.INSTANCE.createIntent(context, pendingNavigation);
            intentCreateIntent.setClass(context, FriendDetailActivity.class);
            return intentCreateIntent;
        }

        private Companion() {
        }
    }

    private final void clearSnowballHeader() {
        getSnowballHeader().getRightViewContainer().removeAllViews();
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createIntent(context, fragmentNavigationEntry);
    }

    public static /* synthetic */ void getFnfEmbedCompletionHandler$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 onCreate$lambda$0(FriendDetailActivity friendDetailActivity, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.j());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        friendDetailActivity.verticalPadding = eVarG.b + eVarG.d;
        return l1.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void friendAddedByQRCode(@Nullable UIManagedFriend uiManagedFriend) {
        setResult(10005, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_UPDATED_RESULT, uiManagedFriend));
        this.updatedMangedFriend = uiManagedFriend;
        onDismiss();
    }

    @NotNull
    public final FnfEmbedIntentProvider getFlutterIntentProvider() {
        FnfEmbedIntentProvider fnfEmbedIntentProvider = this.flutterIntentProvider;
        if (fnfEmbedIntentProvider != null) {
            return fnfEmbedIntentProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterIntentProvider");
        return null;
    }

    @NotNull
    public final FnfEmbedCompletionHandler getFnfEmbedCompletionHandler() {
        FnfEmbedCompletionHandler fnfEmbedCompletionHandler = this.fnfEmbedCompletionHandler;
        if (fnfEmbedCompletionHandler != null) {
            return fnfEmbedCompletionHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fnfEmbedCompletionHandler");
        return null;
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

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener
    @Nullable
    /* JADX INFO: renamed from: getUpdatedManagedFriend, reason: from getter */
    public UIManagedFriend getUpdatedMangedFriend() {
        return this.updatedMangedFriend;
    }

    public final int getVerticalPadding() {
        return this.verticalPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment.PendingInvitationListener
    public void invitationCanceled(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        uiFriend.setStatus(FriendConnectionStatus.ALREADY_CONNECTED);
        setResult(10000, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.INVITATION_CANCELED, uiFriend));
        onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment.PendingInvitationListener
    public void invitationResent() {
        setResult(10001);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment.OnInvitationSentListener
    public void invitationSent() {
        setResult(10004);
        onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onAddFriendByQRCode(@Nullable UIManagedFriend uiManagedFriend) {
        Intrinsics.checkNotNull(uiManagedFriend);
        Map mapR = ((d) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        mapR.put(AnalyticsConstants.FNF_SCREEN_VARIANT, AnalyticsConstants.SCREEN_VARIANT_CHILD);
        if (uiManagedFriend.getIsAdult()) {
            mapR.put(AnalyticsConstants.FNF_SCREEN_VARIANT, AnalyticsConstants.SCREEN_VARIANT_ADULT);
        }
        ((d) this).analyticsHelper.b(AnalyticsConstants.ACTION_ADD_FRIEND_BY_QR, mapR);
        if (!getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
            ((d) this).navigator.v(AddFriendByQRCodeFragment.INSTANCE.newInstance(uiManagedFriend)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
            return;
        }
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(AddFriendByQRCodeFragment.INSTANCE.newInstance(uiManagedFriend)).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        FriendNavigatorImpl.NavigationInformation navigationInformation = new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK);
        Intent intentCreateIntent = getFlutterIntentProvider().createIntent(this, new FnfEmbedLaunch.GuestConnection.Hub(null, false, 3, null));
        if (intentCreateIntent == null) {
            return;
        }
        openFriendPanelActivity(this, navigationInformation.withIntent(intentCreateIntent).setStackActivity(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener
    public void onChangeFriendAvatarListener(@NotNull UIFriend uiFriend, @NotNull Fragment listenerFragment) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        Intrinsics.checkNotNullParameter(listenerFragment, "listenerFragment");
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(FriendAvatarTaxonomySelectorFragment.INSTANCE.newInstance(uiFriend)).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withListenerFragment(listenerFragment).withIntent(FriendAvatarSelectorActivity.INSTANCE.createIntent(this, fragmentNavigationEntryK)).withRequestCode(10005));
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener
    public void onChangeFriendListener(@NotNull UIFriend uiFriend, @NotNull Fragment listenerFragment) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        Intrinsics.checkNotNullParameter(listenerFragment, "listenerFragment");
        clearSnowballHeader();
        ((d) this).navigator.v(OwnedGuestEditFragment.INSTANCE.newInstance((UIManagedFriend) uiFriend)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity, com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r0.A0(getFragmentContainer(), new d0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.activity.b
            public final l1 a(View view, l1 l1Var) {
                return FriendDetailActivity.onCreate$lambda$0(this.a, view, l1Var);
            }
        });
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment.QRLinkConfirmationListener
    public void onGoBack() {
        ((d) this).navigator.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment.QRLinkConfirmationListener
    public void onGuestLinked(@NotNull UIFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        setResult(10005, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_UPDATED_RESULT, friend));
        onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment.OnGuestRemovedListener
    public void onGuestRemoved(@Nullable UIFriend uiFriend) {
        setResult(-1, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.REMOVED_GUEST, uiFriend));
        onDismiss();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onManagedGuestAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull UIManagedFriend managedGuest, @NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(qrCodeProfile, QRFindMatchActivity.QR_CODE_PROFILE);
        Intrinsics.checkNotNullParameter(managedGuest, "managedGuest");
        Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
        ((d) this).navigator.v(QRGuestConfirmationFragment.INSTANCE.newInstance(qrCodeProfile, managedGuest, qrCode)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onNewFriendAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(qrCodeProfile, QRFindMatchActivity.QR_CODE_PROFILE);
        Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
        ((d) this).navigator.v(QRGuestConfirmationFragment.INSTANCE.newInstance(qrCodeProfile, null, qrCode)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment.PendingInvitationListener
    public void onResendInviteFlutterTxpFlow(@NotNull UIFriend uiFriend) {
        String guid;
        String string;
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        if (getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
            UIManagedFriend uIManagedFriend = uiFriend instanceof UIManagedFriend ? (UIManagedFriend) uiFriend : null;
            if (uIManagedFriend == null || (guid = uIManagedFriend.getGuid()) == null || (string = StringsKt.trim(guid).toString()) == null) {
                return;
            }
            String string2 = StringsKt.trim(uIManagedFriend.getFullName()).toString();
            Intent intentCreateIntent = getFlutterIntentProvider().createIntent(this, new FnfEmbedLaunch.GuestConnection.ResendInvite(string, null, string2.length() > 0 ? string2 : null, false, 8, null));
            if (intentCreateIntent != null) {
                startActivity(intentCreateIntent);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.OnSendInvitationListener
    public void onSendInvitation(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        if (!getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
            ((d) this).navigator.v(SendInvitationFragment.INSTANCE.newInstance(uiFriend)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
            return;
        }
        UIManagedFriend uIManagedFriend = uiFriend instanceof UIManagedFriend ? (UIManagedFriend) uiFriend : null;
        Intent intentCreateIntent = getFlutterIntentProvider().createIntent(this, new FnfEmbedLaunch.GuestConnection.InviteById(uIManagedFriend != null ? uIManagedFriend.getGuid() : null, null, null, null, false, 16, null));
        if (intentCreateIntent != null) {
            startActivity(intentCreateIntent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment.OnSharingPermissionChangedListener
    public void onSharingPermissionChanged(@NotNull UIRegisterFriend uiRegisterFriend) {
        Intrinsics.checkNotNullParameter(uiRegisterFriend, "uiRegisterFriend");
        setResult(-1, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.REGISTERED_GUEST_UPDATED_KEY, uiRegisterFriend));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener
    public void onUpdatedFriendAvatarListener(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        setResult(10002, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_CHANGED_AVATAR_RESULT, uiFriend));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener, com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestEditFragment.UpdateFriendListener
    public void onUpdatedFriendListener(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        setResult(10003, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_UPDATED_RESULT, uiFriend));
        this.updatedMangedFriend = (UIManagedFriend) uiFriend;
        ((d) this).navigator.j();
    }

    public final void setFlutterIntentProvider(@NotNull FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        Intrinsics.checkNotNullParameter(fnfEmbedIntentProvider, "<set-?>");
        this.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    public final void setFnfEmbedCompletionHandler(@NotNull FnfEmbedCompletionHandler fnfEmbedCompletionHandler) {
        Intrinsics.checkNotNullParameter(fnfEmbedCompletionHandler, "<set-?>");
        this.fnfEmbedCompletionHandler = fnfEmbedCompletionHandler;
    }

    public final void setGuestConnectionMethodsFlutterRouting(@NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "<set-?>");
        this.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public final void setVerticalPadding(int i) {
        this.verticalPadding = i;
    }
}
