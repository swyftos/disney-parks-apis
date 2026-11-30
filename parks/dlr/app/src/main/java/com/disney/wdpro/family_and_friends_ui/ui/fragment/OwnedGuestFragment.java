package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.ResultsForActivityResult;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.TimerClickListener;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 w2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003xywB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J)\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\u0006J\r\u0010+\u001a\u00020\u0007¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0014¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010-\u001a\u00020&H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u0017\u00105\u001a\u00020\r2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010VR\u0016\u0010X\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010VR\u0016\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010VR\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010VR\u0018\u0010d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010VR\u0018\u0010e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010VR\u0018\u0010f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010VR\u0018\u0010g\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010VR\u0018\u0010h\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010VR\u0018\u0010i\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010VR\u0014\u0010m\u001a\u00020j8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010p\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bq\u0010oR\u0014\u0010v\u001a\u00020s8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006z"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "Landroid/os/Handler$Callback;", "<init>", "()V", "", "initializeSectionsByGuestAge", "initializeTxpInviteSection", "initializeSharePlanningSection", "initializeAddFriendByQrSection", "initializeSendInvitationSection", "", "enable", "enableRemoveButton", "(Z)V", "setOnClickListeners", "checkUpdatedManagedFriend", "disconnectManagedGuest", "showLoadingScreen", "hideLoadingScreen", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "initializeOnCreateViewComponents", "initializeRemoveButton", "configureLoader", "setGuestDetailDescription", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "onPositiveButtonClicked", "onNegativeButtonClicked", "Landroid/os/Message;", "msg", "handleMessage", "(Landroid/os/Message;)Z", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;", "event", "onDisconnectManagedGuest", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "getGuestConnectionMethodsFlutterRouting", "()Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "setGuestConnectionMethodsFlutterRouting", "(Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$ChangeFriendAvatarListener;", "changeFriendAvatarListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$ChangeFriendAvatarListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$OnSendInvitationListener;", "onSendInvitationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$OnSendInvitationListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "addFriendByQrCodeListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "Landroid/os/Handler;", "loaderHandler", "Landroid/os/Handler;", "updateInfoButton", "Landroid/view/View;", "sectionGuestAvatar", "removeUpdateSection", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "hoverViewTop", "hoverViewBottom", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "callToActionView", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "friendWithPlans", "Z", "addFriendByQRSection", "addFriendByQRBtn", "sendInvitationSection", "sendInvitationBtn", "sharePlanningSection", "txpInviteSection", "txpInviteBtn", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "getUiManagedFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "uiManagedFriend", "getLayoutResId", "()I", "layoutResId", "getRemoveGuestButtonText", "removeGuestButtonText", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "removeButtonOnClickListener", "Companion", "ChangeFriendAvatarListener", "OnSendInvitationListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OwnedGuestFragment extends BaseGuestDetailFragment implements ErrorBannerFragment.d, CallToActionView.OnConfirmActionListener, Handler.Callback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HAS_FRIENDS_WITH_PLANS = "HAS_FRIENDS_WITH_PLANS";
    private static final int HIDE_LOADING_NUMBER = 1100;
    private static final int SHOW_LOADING_NUMBER = 1000;

    @Nullable
    private View addFriendByQRBtn;

    @Nullable
    private View addFriendByQRSection;
    private AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQrCodeListener;
    private CallToActionView callToActionView;
    private ChangeFriendAvatarListener changeFriendAvatarListener;
    private boolean friendWithPlans;

    @Inject
    public GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting;
    private View hoverViewBottom;
    private View hoverViewTop;
    private VistaRadialLoader loader;
    private Handler loaderHandler;
    private OnSendInvitationListener onSendInvitationListener;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private View removeUpdateSection;
    private View sectionGuestAvatar;

    @Nullable
    private View sendInvitationBtn;

    @Nullable
    private View sendInvitationSection;

    @Nullable
    private View sharePlanningSection;

    @Nullable
    private View txpInviteBtn;

    @Nullable
    private View txpInviteSection;
    private View updateInfoButton;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$ChangeFriendAvatarListener;", "", "onChangeFriendAvatarListener", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "listenerFragment", "Landroidx/fragment/app/Fragment;", "onUpdatedFriendAvatarListener", "onChangeFriendListener", "onUpdatedFriendListener", "getUpdatedManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ChangeFriendAvatarListener {
        @Nullable
        /* JADX INFO: renamed from: getUpdatedManagedFriend */
        UIManagedFriend getUpdatedMangedFriend();

        void onChangeFriendAvatarListener(@NotNull UIFriend uiFriend, @NotNull Fragment listenerFragment);

        void onChangeFriendListener(@NotNull UIFriend uiFriend, @NotNull Fragment listenerFragment);

        void onUpdatedFriendAvatarListener(@NotNull UIFriend uiFriend);

        void onUpdatedFriendListener(@NotNull UIFriend uiFriend);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$Companion;", "", "<init>", "()V", "SHOW_LOADING_NUMBER", "", "HIDE_LOADING_NUMBER", OwnedGuestFragment.HAS_FRIENDS_WITH_PLANS, "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "withPlans", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OwnedGuestFragment newInstance(@NotNull UIManagedFriend uiManagedFriend, boolean withPlans) {
            Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
            OwnedGuestFragment ownedGuestFragment = new OwnedGuestFragment();
            ownedGuestFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(BaseGuestDetailFragment.SELECT_USER_KEY, uiManagedFriend), TuplesKt.to(OwnedGuestFragment.HAS_FRIENDS_WITH_PLANS, Boolean.valueOf(withPlans))}));
            return ownedGuestFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment$OnSendInvitationListener;", "", "onSendInvitation", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnSendInvitationListener {
        void onSendInvitation(@NotNull UIFriend uiFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_removeButtonOnClickListener_$lambda$0(OwnedGuestFragment ownedGuestFragment, View view) {
        CallToActionView callToActionView = ownedGuestFragment.callToActionView;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        callToActionView.show();
        View view2 = ownedGuestFragment.removeUpdateSection;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeUpdateSection");
            view2 = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(view2, null, 2, null);
        ((com.disney.wdpro.commons.f) ownedGuestFragment).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_GUEST, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    private final void checkUpdatedManagedFriend() {
        ChangeFriendAvatarListener changeFriendAvatarListener = this.changeFriendAvatarListener;
        ChangeFriendAvatarListener changeFriendAvatarListener2 = null;
        if (changeFriendAvatarListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeFriendAvatarListener");
            changeFriendAvatarListener = null;
        }
        UIManagedFriend updatedMangedFriend = changeFriendAvatarListener.getUpdatedMangedFriend();
        if (updatedMangedFriend != null) {
            getGuestName().setText(updatedMangedFriend.getFullName());
            TextView guestAge = getGuestAge();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            guestAge.setText(FriendUtils.getAgeText(contextRequireContext, updatedMangedFriend.getAge()));
            updatedMangedFriend.setAvatarId(getUiFriend().getAvatarId());
            updatedMangedFriend.setAvatarURL(getUiFriend().getAvatarURL());
            setUiFriend(updatedMangedFriend);
            updatedMangedFriend.setQrCodeEligible(getUiFriend().getIsQrCodeEligible());
            ChangeFriendAvatarListener changeFriendAvatarListener3 = this.changeFriendAvatarListener;
            if (changeFriendAvatarListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeFriendAvatarListener");
            } else {
                changeFriendAvatarListener2 = changeFriendAvatarListener3;
            }
            changeFriendAvatarListener2.onUpdatedFriendListener(updatedMangedFriend);
        }
    }

    private final void disconnectManagedGuest() {
        Handler handler = this.loaderHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderHandler");
            handler = null;
        }
        handler.sendEmptyMessageAtTime(1000, 200L);
        getFriendManager().disconnectManagedFriend(getUiManagedFriend());
    }

    private final void enableRemoveButton(boolean enable) {
        getDisconnectButton().setEnabled(enable);
        int color = getResources().getColor(enable ? R.color.fnf_text_blue : R.color.fnf_text_disabled, null);
        ((TextView) getDisconnectButton().findViewById(R.id.btn_detail_remove_icon)).setTextColor(color);
        ((TextView) getDisconnectButton().findViewById(R.id.btn_detail_remove_text)).setTextColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIManagedFriend getUiManagedFriend() {
        UIFriend uiFriend = getUiFriend();
        Intrinsics.checkNotNull(uiFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        return (UIManagedFriend) uiFriend;
    }

    private final void hideLoadingScreen() {
        setOnClickListeners();
        View view = this.hoverViewTop;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewTop");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.hoverViewBottom;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewBottom");
            view2 = null;
        }
        view2.setVisibility(8);
        View view3 = this.loader;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view3 = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(view3, null, 2, null);
        View view4 = this.removeUpdateSection;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeUpdateSection");
            view4 = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view4, null, 2, null);
    }

    private final void initializeAddFriendByQrSection() {
        View viewFindViewById = getRootView().findViewById(R.id.add_friend_by_qr_section);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            this.addFriendByQRBtn = viewFindViewById.findViewById(R.id.btn_add_friend_by_qr);
        } else {
            viewFindViewById = null;
        }
        this.addFriendByQRSection = viewFindViewById;
    }

    private final void initializeSectionsByGuestAge() {
        boolean zIsQRCodeLinkingEnabled = getProfileConfiguration().getQrCodeLinkingConfig().isQRCodeLinkingEnabled();
        boolean z = getUiFriend().getAge() >= 13;
        boolean zShouldRouteToFlutterGuestConnection = getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection();
        if (z && zShouldRouteToFlutterGuestConnection) {
            initializeTxpInviteSection();
        } else if (zIsQRCodeLinkingEnabled && getUiManagedFriend().getIsQrCodeEligible()) {
            if (z) {
                initializeSharePlanningSection();
            } else {
                initializeAddFriendByQrSection();
            }
        } else if (z) {
            initializeSendInvitationSection();
        }
        setOnClickListeners();
    }

    private final void initializeSendInvitationSection() {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String sharePlansButtonText = FriendUtils.getSharePlansButtonText(resources, getUiFriend().getFirstName());
        View viewFindViewById = getRootView().findViewById(R.id.send_invitation_section);
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.btn_send_invite);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(viewFindViewById2.getContext());
        dVar.f(sharePlansButtonText);
        dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(viewFindViewById2.getContext(), R.array.accessibility_button_suffix, new String[0]));
        viewFindViewById2.setContentDescription(dVar.toString());
        if (viewFindViewById2 instanceof TextView) {
            ((TextView) viewFindViewById2).setText(sharePlansButtonText);
        }
        this.sendInvitationBtn = viewFindViewById2;
        this.sendInvitationSection = viewFindViewById;
    }

    private final void initializeSharePlanningSection() {
        View viewFindViewById = getRootView().findViewById(R.id.share_planning_section);
        viewFindViewById.setVisibility(0);
        this.addFriendByQRBtn = viewFindViewById.findViewById(R.id.btn_add_friend_by_qr);
        this.sendInvitationBtn = viewFindViewById.findViewById(R.id.btn_send_invite);
        this.sharePlanningSection = viewFindViewById;
    }

    private final void initializeTxpInviteSection() {
        View viewFindViewById = getRootView().findViewById(R.id.txp_invite_section);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            this.txpInviteBtn = viewFindViewById.findViewById(R.id.btn_invite_to_sign_in);
            TextView textView = (TextView) viewFindViewById.findViewById(R.id.txt_invite_to_sign_in_description);
            if (textView != null) {
                textView.setText(viewFindViewById.getResources().getString(R.string.fnf_txp_invite_to_sign_in_description, getUiFriend().getFirstName(), getUiFriend().getFirstName()));
            }
        } else {
            viewFindViewById = null;
        }
        this.txpInviteSection = viewFindViewById;
    }

    @JvmStatic
    @NotNull
    public static final OwnedGuestFragment newInstance(@NotNull UIManagedFriend uIManagedFriend, boolean z) {
        return INSTANCE.newInstance(uIManagedFriend, z);
    }

    private final void setOnClickListeners() {
        long integer = getResources().getInteger(R.integer.short_time_in_millis_to_enable_click);
        View view = this.sectionGuestAvatar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionGuestAvatar");
            view = null;
        }
        view.setOnClickListener(new TimerClickListener(integer) { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.setOnClickListeners.1
            @Override // com.disney.wdpro.family_and_friends_ui.util.TimerClickListener
            public void onClickWithTimer(View view3) {
                Intrinsics.checkNotNullParameter(view3, "view");
                ChangeFriendAvatarListener changeFriendAvatarListener = this.changeFriendAvatarListener;
                if (changeFriendAvatarListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("changeFriendAvatarListener");
                    changeFriendAvatarListener = null;
                }
                changeFriendAvatarListener.onChangeFriendAvatarListener(this.getUiManagedFriend(), this);
                ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_CHANGE_CHARACTER_FRIEND, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
            }
        });
        View view3 = this.updateInfoButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateInfoButton");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                OwnedGuestFragment.setOnClickListeners$lambda$0(this.a, view4);
            }
        });
        View view4 = this.sendInvitationBtn;
        if (view4 != null) {
            view4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    OwnedGuestFragment.setOnClickListeners$lambda$1(this.a, view5);
                }
            });
        }
        View view5 = this.txpInviteBtn;
        if (view5 != null) {
            view5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    OwnedGuestFragment.setOnClickListeners$lambda$2(this.a, view6);
                }
            });
        }
        View view6 = this.addFriendByQRBtn;
        if (view6 != null) {
            view6.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    OwnedGuestFragment.setOnClickListeners$lambda$3(this.a, view7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$0(OwnedGuestFragment ownedGuestFragment, View view) {
        ((com.disney.wdpro.commons.f) ownedGuestFragment).analyticsHelper.e(AnalyticsConstants.ACTION_EDIT_GUEST_INFO, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        ChangeFriendAvatarListener changeFriendAvatarListener = ownedGuestFragment.changeFriendAvatarListener;
        if (changeFriendAvatarListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeFriendAvatarListener");
            changeFriendAvatarListener = null;
        }
        changeFriendAvatarListener.onChangeFriendListener(ownedGuestFragment.getUiFriend(), ownedGuestFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$1(OwnedGuestFragment ownedGuestFragment, View view) {
        ((com.disney.wdpro.commons.f) ownedGuestFragment).analyticsHelper.e(AnalyticsConstants.ACTION_INVITE_TO_CONNECT, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        OnSendInvitationListener onSendInvitationListener = ownedGuestFragment.onSendInvitationListener;
        if (onSendInvitationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onSendInvitationListener");
            onSendInvitationListener = null;
        }
        onSendInvitationListener.onSendInvitation(ownedGuestFragment.getUiFriend());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$2(OwnedGuestFragment ownedGuestFragment, View view) {
        ((com.disney.wdpro.commons.f) ownedGuestFragment).analyticsHelper.e(AnalyticsConstants.ACTION_INVITE_TO_CONNECT, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        OnSendInvitationListener onSendInvitationListener = ownedGuestFragment.onSendInvitationListener;
        if (onSendInvitationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onSendInvitationListener");
            onSendInvitationListener = null;
        }
        onSendInvitationListener.onSendInvitation(ownedGuestFragment.getUiFriend());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$3(OwnedGuestFragment ownedGuestFragment, View view) {
        AddFriendByQRCodeFragment.AddFriendByQRCodeListener addFriendByQRCodeListener = ownedGuestFragment.addFriendByQrCodeListener;
        if (addFriendByQRCodeListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addFriendByQrCodeListener");
            addFriendByQRCodeListener = null;
        }
        addFriendByQRCodeListener.onAddFriendByQRCode(ownedGuestFragment.getUiManagedFriend());
    }

    private final void showLoadingScreen() {
        View view = this.sectionGuestAvatar;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionGuestAvatar");
            view = null;
        }
        view.setOnClickListener(null);
        View view2 = this.updateInfoButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateInfoButton");
            view2 = null;
        }
        view2.setOnClickListener(null);
        View view3 = this.sendInvitationBtn;
        if (view3 != null) {
            view3.setOnClickListener(null);
        }
        View view4 = this.txpInviteBtn;
        if (view4 != null) {
            view4.setOnClickListener(null);
        }
        View view5 = this.addFriendByQRBtn;
        if (view5 != null) {
            view5.setOnClickListener(null);
        }
        View view6 = this.hoverViewTop;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewTop");
            view6 = null;
        }
        view6.setVisibility(0);
        View view7 = this.hoverViewBottom;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewBottom");
            view7 = null;
        }
        view7.setVisibility(0);
        View view8 = this.loader;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view8 = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view8, null, 2, null);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_guest_removing_loader_msg);
        String simpleName = OwnedGuestFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("EditOwnedManagedGuestLoader", simpleName);
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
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

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getLayoutResId() {
        return R.layout.fragment_owned_guest;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected View.OnClickListener getRemoveButtonOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OwnedGuestFragment._get_removeButtonOnClickListener_$lambda$0(this.a, view);
            }
        };
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getRemoveGuestButtonText() {
        return R.array.fnf_owned_guest_delete_btn_txt;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 1000) {
            showLoadingScreen();
            return true;
        }
        if (i != HIDE_LOADING_NUMBER) {
            return true;
        }
        hideLoadingScreen();
        return true;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeOnCreateViewComponents() {
        getChangeCharacter().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_owned_guest_change_character_txt, new String[0]));
        ImageView imageAvatar = getImageAvatar();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.owned_guest_avatar_size), (int) getResources().getDimension(R.dimen.owned_guest_avatar_size));
        layoutParams.rightMargin = (int) getResources().getDimension(R.dimen.margin_small);
        layoutParams.addRule(10);
        imageAvatar.setLayoutParams(layoutParams);
        getManagedByText().setVisibility(0);
        if (getUiManagedFriend().hasChildSwid()) {
            getManagedByText().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_linked_disney_account, new String[0]));
            getPlayIconTextView().setVisibility(0);
        } else {
            getManagedByText().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]));
        }
        View viewFindViewById = getRootView().findViewById(R.id.btn_update_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.updateInfoButton = viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.detail_row_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.sectionGuestAvatar = viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R.id.remove_update_section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.removeUpdateSection = viewFindViewById3;
        VistaRadialLoader vistaRadialLoaderFindViewById = getRootView().findViewById(R.id.loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.loader = vistaRadialLoaderFindViewById;
        View viewFindViewById4 = getRootView().findViewById(R.id.hover_view_top);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.hoverViewTop = viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R.id.hover_view_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.hoverViewBottom = viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R.id.confirmation_view);
        CallToActionView callToActionView = (CallToActionView) viewFindViewById6;
        callToActionView.setOnConfirmActionListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "also(...)");
        this.callToActionView = callToActionView;
        configureLoader();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeRemoveButton() {
        super.initializeRemoveButton();
        enableRemoveButton(!this.friendWithPlans);
        if (this.friendWithPlans) {
            getRootView().findViewById(R.id.txt_detail_remove_not).setVisibility(0);
        }
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode != 10005 || resultCode != -1) {
            super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
            return;
        }
        Intrinsics.checkNotNull(data);
        UIFriend uIFriend = (UIFriend) data.getParcelableExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_CHANGED_AVATAR_RESULT);
        UIFriend uiFriend = getUiFriend();
        Intrinsics.checkNotNull(uIFriend);
        uiFriend.setAvatarId(uIFriend.getAvatarId());
        getUiFriend().setAvatarURL(uIFriend.getAvatarURL());
        FriendUtils.loadAvatar(getImageAvatar(), getUiFriend().getAvatarURL(), R.drawable.default_avatar);
        ChangeFriendAvatarListener changeFriendAvatarListener = this.changeFriendAvatarListener;
        if (changeFriendAvatarListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeFriendAvatarListener");
            changeFriendAvatarListener = null;
        }
        changeFriendAvatarListener.onUpdatedFriendAvatarListener(uIFriend);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof ChangeFriendAvatarListener)) {
            throw new ClassCastException(getActivity() + " must implement ChangeFriendAvatarListener.");
        }
        ChangeFriendAvatarListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.ChangeFriendAvatarListener");
        this.changeFriendAvatarListener = activity;
        if (!(getActivity() instanceof OnSendInvitationListener)) {
            throw new ClassCastException(getActivity() + " must implement OnSendInvitationListener.");
        }
        OnSendInvitationListener activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment.OnSendInvitationListener");
        this.onSendInvitationListener = activity2;
        if (getActivity() instanceof AddFriendByQRCodeFragment.AddFriendByQRCodeListener) {
            AddFriendByQRCodeFragment.AddFriendByQRCodeListener activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener");
            this.addFriendByQrCodeListener = activity3;
            this.friendWithPlans = requireArguments().getBoolean(HAS_FRIENDS_WITH_PLANS);
            return;
        }
        throw new ClassCastException(getActivity() + " must implement AddFriendByQRCodeListener.");
    }

    @Subscribe
    public final void onDisconnectManagedGuest(@NotNull FriendManager.DisconnectManagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Handler handler = this.loaderHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderHandler");
            handler = null;
        }
        handler.sendEmptyMessage(HIDE_LOADING_NUMBER);
        if (event.isSuccess()) {
            getOnGuestRemovedListener().onGuestRemoved(getUiFriend());
        } else {
            showErrorBanner(R.array.banner_error_removing_managed_guest, FriendBannerConstants.REMOVING_GUEST, this);
        }
    }

    public void onErrorBannerDismiss(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public void onErrorBannerRetry(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        View view = this.removeUpdateSection;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeUpdateSection");
            view = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(view, null, 2, null);
        disconnectManagedGuest();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView.OnConfirmActionListener
    public void onNegativeButtonClicked() {
        CallToActionView callToActionView = this.callToActionView;
        View view = null;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        View view2 = this.removeUpdateSection;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeUpdateSection");
        } else {
            view = view2;
        }
        FriendUIViewUtils.fadeOutFadeInViewsSequentially(callToActionView, view);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_GUEST_BACK, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView.OnConfirmActionListener
    public void onPositiveButtonClicked() {
        CallToActionView callToActionView = this.callToActionView;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(callToActionView, null, 2, null);
        disconnectManagedGuest();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_DELETE_GUEST_CONFIRM, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, AnalyticsConstants.FAMILY_AND_FRIEND_MANAGED_TYPE_ENTRY});
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        super.onResume();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i(AnalyticsConstants.STATE_MANAGED_GUEST, OwnedGuestFragment.class.getSimpleName(), new Map.Entry[]{AnalyticsConstants.FAMILY_AND_FRIENDS_OWNED_MANAGED_GUEST});
        checkUpdatedManagedFriend();
        setGuestDetailDescription();
        initializeSectionsByGuestAge();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        this.loaderHandler = new Handler(requireActivity().getMainLooper(), this);
    }

    public final void setGuestConnectionMethodsFlutterRouting(@NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "<set-?>");
        this.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void setGuestDetailDescription() {
        LinearLayout guestDetailContainer = getGuestDetailContainer();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(getGuestNameForAccessibility());
        dVar.f(getGuestAge().getText().toString());
        dVar.f(getManagedByText().getText().toString());
        dVar.f(getChangeCharacter().getText().toString());
        dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.accessibility_button_suffix, new String[0]));
        guestDetailContainer.setContentDescription(dVar.toString());
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }
}
