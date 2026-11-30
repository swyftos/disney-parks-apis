package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AccessibilityRadioButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableCopyParagraphView;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.profile_ui.utils.ResourcesUtils;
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
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 q2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002rqB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0014¢\u0006\u0004\b!\u0010\u0006J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0006J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001eH\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010,\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0014J\u0015\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0011¢\u0006\u0004\b.\u0010\u0014J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\t2\u0006\u00100\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010VR\u0016\u0010X\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010Y\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010LR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0016\u0010c\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0014\u0010g\u001a\u00020d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010p\u001a\u00020m8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006s"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$OnExpandableViewToggleListener;", "<init>", "()V", "", "checkedId", "", "onSharingPermissionChanged", "(I)V", "trackDisconnectUserEvent", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "permissions", "trackSharePlansSettingsChangeEvent", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "", "enable", "enableDisconnectButton", "(Z)V", "setSharingPermissions", "returnViewsToDefaultState", "shouldHidePlansSharingSection", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "initializeOnCreateViewComponents", "configureLoader", "disconnectUnmanagedGuest", "onPositiveButtonClicked", "onNegativeButtonClicked", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "firstTime", "onExpanded", "onCollapsed", "show", "showSharingPermissionsLoader", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "event", "onDisconnectUnmanagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;", "onRegisteredGuestUpdated", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment$OnSharingPermissionChangedListener;", "sharingPermissionChangedListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment$OnSharingPermissionChangedListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "callToActionView", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "sharingPermissionsLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/RadioGroup;", "sharingPermissionsRadioGroup", "Landroid/widget/RadioGroup;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton;", "shareAllPlansRadioButton", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton;", "onlySharedPlansRadioButton", "Landroid/view/View;", "sharingPermissionsRadioGroupContainer", "Landroid/view/View;", "hoverViewTop", "hoverViewBottom", "loader", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "expandableCopyParagraphViewRegisteredGuest", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "previousAccessClassificationType", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "changedAccessClassificationType", "isCallingService", "Z", "hasShowingLoaderAnimationEnded", "plansSharingSectionHidden", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "getUiRegisteredFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "uiRegisteredFriend", "getLayoutResId", "()I", "layoutResId", "getRemoveGuestButtonText", "removeGuestButtonText", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "removeButtonOnClickListener", "Companion", "OnSharingPermissionChangedListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegisteredGuestDetailFragment extends BaseGuestDetailFragment implements CallToActionView.OnConfirmActionListener, ErrorBannerFragment.d, ExpandableLayout.OnExpandableViewToggleListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String MIN_APP_VERSION_FNF_HIDE_PLAN_SHARING_KEY = "minAppVersionFnFHidePlanSharing";

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;
    private CallToActionView callToActionView;

    @Nullable
    private AccessClassificationType changedAccessClassificationType;
    private ExpandableCopyParagraphView expandableCopyParagraphViewRegisteredGuest;
    private boolean hasShowingLoaderAnimationEnded;
    private View hoverViewBottom;
    private View hoverViewTop;
    private boolean isCallingService;
    private VistaRadialLoader loader;
    private AccessibilityRadioButton onlySharedPlansRadioButton;
    private boolean plansSharingSectionHidden;

    @Nullable
    private AccessClassificationType previousAccessClassificationType;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private AccessibilityRadioButton shareAllPlansRadioButton;
    private OnSharingPermissionChangedListener sharingPermissionChangedListener;
    private VistaRadialLoader sharingPermissionsLoader;
    private RadioGroup sharingPermissionsRadioGroup;
    private View sharingPermissionsRadioGroupContainer;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment$Companion;", "", "<init>", "()V", "MIN_APP_VERSION_FNF_HIDE_PLAN_SHARING_KEY", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment;", "registeredFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RegisteredGuestDetailFragment newInstance(@NotNull UIRegisterFriend registeredFriend) {
            Intrinsics.checkNotNullParameter(registeredFriend, "registeredFriend");
            RegisteredGuestDetailFragment registeredGuestDetailFragment = new RegisteredGuestDetailFragment();
            registeredGuestDetailFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(BaseGuestDetailFragment.SELECT_USER_KEY, registeredFriend)}));
            return registeredGuestDetailFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment$OnSharingPermissionChangedListener;", "", "onSharingPermissionChanged", "", "uiRegisterFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnSharingPermissionChangedListener {
        void onSharingPermissionChanged(@NotNull UIRegisterFriend uiRegisterFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_removeButtonOnClickListener_$lambda$0(RegisteredGuestDetailFragment registeredGuestDetailFragment, View view) {
        CallToActionView callToActionView = registeredGuestDetailFragment.callToActionView;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        callToActionView.show();
        FriendUIViewUtils.hideViewWithFade$default(registeredGuestDetailFragment.getDisconnectButton(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableDisconnectButton(boolean enable) {
        View disconnectButton = getDisconnectButton();
        disconnectButton.setEnabled(enable);
        int i = enable ? R.color.text_dark_blue : R.color.text_light_gray;
        Intrinsics.checkNotNull(disconnectButton, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) disconnectButton;
        textView.setTextColor(textView.getResources().getColor(i, null));
    }

    private final UIRegisterFriend getUiRegisteredFriend() {
        UIFriend uiFriend = getUiFriend();
        Intrinsics.checkNotNull(uiFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend");
        return (UIRegisterFriend) uiFriend;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeOnCreateViewComponents$lambda$2$0(RegisteredGuestDetailFragment registeredGuestDetailFragment, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        registeredGuestDetailFragment.onSharingPermissionChanged(i);
    }

    @JvmStatic
    @NotNull
    public static final RegisteredGuestDetailFragment newInstance(@NotNull UIRegisterFriend uIRegisterFriend) {
        return INSTANCE.newInstance(uIRegisterFriend);
    }

    private final void onSharingPermissionChanged(int checkedId) {
        if (this.plansSharingSectionHidden || this.isCallingService) {
            return;
        }
        this.isCallingService = true;
        showSharingPermissionsLoader(true);
        this.previousAccessClassificationType = getUiRegisteredFriend().getAccessClassification();
        AccessClassificationType accessClassificationType = checkedId == R.id.rb_show_all_plans ? AccessClassificationType.PLAN_VIEW_ALL : AccessClassificationType.PLAN_VIEW_SHARED;
        getUiRegisteredFriend().setAccessClassification(accessClassificationType);
        trackSharePlansSettingsChangeEvent(accessClassificationType);
        getFriendManager().updateUnManagedFriend(getUiRegisteredFriend());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void returnViewsToDefaultState() {
        if (this.plansSharingSectionHidden) {
            return;
        }
        View view = this.sharingPermissionsLoader;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsLoader");
            view = null;
        }
        view.setVisibility(8);
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        view.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_opaque));
        View view3 = this.sharingPermissionsRadioGroupContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsRadioGroupContainer");
        } else {
            view2 = view3;
        }
        view2.setVisibility(0);
        Resources resources2 = view2.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        view2.setAlpha(ResourcesUtils.getFloat(resources2, R.dimen.alpha_opaque));
    }

    private final void setSharingPermissions(AccessClassificationType permissions) {
        if (this.plansSharingSectionHidden) {
            return;
        }
        AccessibilityRadioButton accessibilityRadioButton = this.shareAllPlansRadioButton;
        AccessibilityRadioButton accessibilityRadioButton2 = null;
        if (accessibilityRadioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareAllPlansRadioButton");
            accessibilityRadioButton = null;
        }
        accessibilityRadioButton.setChecked(permissions == AccessClassificationType.PLAN_VIEW_ALL);
        AccessibilityRadioButton accessibilityRadioButton3 = this.onlySharedPlansRadioButton;
        if (accessibilityRadioButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlySharedPlansRadioButton");
        } else {
            accessibilityRadioButton2 = accessibilityRadioButton3;
        }
        accessibilityRadioButton2.setChecked(permissions == AccessClassificationType.PLAN_VIEW_SHARED);
    }

    private final boolean shouldHidePlansSharingSection() {
        String asString = RemoteConfigurationKt.getAsString(getRemoteConfiguration(), MIN_APP_VERSION_FNF_HIDE_PLAN_SHARING_KEY);
        if (asString != null) {
            return getAppVersionUtils().b(asString, false);
        }
        return false;
    }

    private final void trackDisconnectUserEvent() {
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(AnalyticsConstants.ACTION_DISCONNECT, mapR);
    }

    private final void trackSharePlansSettingsChangeEvent(AccessClassificationType permissions) {
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        mapR.put(AnalyticsConstants.FNF_SHARED, permissions == AccessClassificationType.PLAN_VIEW_ALL ? "1" : "0");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(AnalyticsConstants.ACTION_SHARE_PLANS_SETTINGS_CHANGE, mapR);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_guest_removing_loader_msg);
        String simpleName = RegisteredGuestDetailFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("GuestDetailLoader", simpleName);
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void disconnectUnmanagedGuest() {
        View view = this.hoverViewTop;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewTop");
            view = null;
        }
        view.setVisibility(0);
        View view2 = this.hoverViewBottom;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewBottom");
            view2 = null;
        }
        view2.setVisibility(0);
        View view3 = this.loader;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view3 = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view3, null, 2, null);
        getFriendManager().disconnectUnmanagedFriend(getUiFriend());
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_REGISTERED_FRIEND;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getLayoutResId() {
        return R.layout.fragment_registered_guest_detail;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected View.OnClickListener getRemoveButtonOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisteredGuestDetailFragment._get_removeButtonOnClickListener_$lambda$0(this.a, view);
            }
        };
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getRemoveGuestButtonText() {
        return R.array.fnf_disconnect_guest_btn_text;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeOnCreateViewComponents() {
        getChangeCharacter().setVisibility(8);
        this.plansSharingSectionHidden = shouldHidePlansSharingSection();
        TextView textView = (TextView) getRootView().findViewById(R.id.tv_select_plans_user_can_see);
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(textView.getContext(), R.array.fnf_plans_permissions_description_text, getUiRegisteredFriend().getFirstName());
        textView.setText(strResolveGlueTextFromRes);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(textView.getContext());
        dVar.f(strResolveGlueTextFromRes);
        textView.setContentDescription(dVar.toString());
        VistaRadialLoader vistaRadialLoaderFindViewById = getRootView().findViewById(R.id.loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.loader = vistaRadialLoaderFindViewById;
        View viewFindViewById = getRootView().findViewById(R.id.hover_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.hoverViewTop = viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.hover_view_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.hoverViewBottom = viewFindViewById2;
        VistaRadialLoader vistaRadialLoaderFindViewById2 = getRootView().findViewById(R.id.loader_sharing_permissions);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById2, "findViewById(...)");
        this.sharingPermissionsLoader = vistaRadialLoaderFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R.id.container_sharing_permissions_radiogroup);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.sharingPermissionsRadioGroupContainer = viewFindViewById3;
        final View viewFindViewById4 = getRootView().findViewById(R.id.container_sharing_permissions);
        viewFindViewById4.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment$initializeOnCreateViewComponents$2$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                viewFindViewById4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).height = viewFindViewById4.getHeight();
                View view = this.sharingPermissionsLoader;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsLoader");
                    view = null;
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams2).addRule(15);
            }
        });
        View viewFindViewById5 = getRootView().findViewById(R.id.rb_show_all_plans);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.shareAllPlansRadioButton = (AccessibilityRadioButton) viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R.id.rb_show_only_our_shared_plans);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.onlySharedPlansRadioButton = (AccessibilityRadioButton) viewFindViewById6;
        setSharingPermissions(getUiRegisteredFriend().getAccessClassification());
        View viewFindViewById7 = getRootView().findViewById(R.id.rg_sharing_permissions);
        RadioGroup radioGroup = (RadioGroup) viewFindViewById7;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.r1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                RegisteredGuestDetailFragment.initializeOnCreateViewComponents$lambda$2$0(this.a, radioGroup2, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "apply(...)");
        this.sharingPermissionsRadioGroup = radioGroup;
        View viewFindViewById8 = getRootView().findViewById(R.id.norgie_registered_guest);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        ExpandableCopyParagraphView expandableCopyParagraphView = (ExpandableCopyParagraphView) viewFindViewById8;
        this.expandableCopyParagraphViewRegisteredGuest = expandableCopyParagraphView;
        ExpandableCopyParagraphView expandableCopyParagraphView2 = null;
        if (expandableCopyParagraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphViewRegisteredGuest");
            expandableCopyParagraphView = null;
        }
        expandableCopyParagraphView.setExpandedContentDescription(false);
        ExpandableCopyParagraphView expandableCopyParagraphView3 = this.expandableCopyParagraphViewRegisteredGuest;
        if (expandableCopyParagraphView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphViewRegisteredGuest");
        } else {
            expandableCopyParagraphView2 = expandableCopyParagraphView3;
        }
        expandableCopyParagraphView2.setOnExpandableViewToggleListener(this);
        View viewFindViewById9 = getRootView().findViewById(R.id.confirmation_view);
        CallToActionView callToActionView = (CallToActionView) viewFindViewById9;
        callToActionView.setOnConfirmActionListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "also(...)");
        this.callToActionView = callToActionView;
        if (this.plansSharingSectionHidden) {
            getRootView().findViewById(R.id.container_sharing_permissions).setVisibility(8);
            getRootView().findViewById(R.id.plans_sharing_section_bottom_divider).setVisibility(8);
        }
        configureLoader();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onCollapsed(boolean firstTime) {
        ExpandableCopyParagraphView expandableCopyParagraphView = this.expandableCopyParagraphViewRegisteredGuest;
        if (expandableCopyParagraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphViewRegisteredGuest");
            expandableCopyParagraphView = null;
        }
        expandableCopyParagraphView.setExpandedContentDescription(false);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() instanceof OnSharingPermissionChangedListener) {
            OnSharingPermissionChangedListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment.OnSharingPermissionChangedListener");
            this.sharingPermissionChangedListener = activity;
        } else {
            throw new ClassCastException(getActivity() + " must implement OnSharingPermissionChangedListener");
        }
    }

    @Subscribe
    public final void onDisconnectUnmanagedFriend(@NotNull FriendManager.DisconnectUnmanagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.loader;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view = null;
        }
        FriendUIViewUtils.fadeOutFadeInViewsSequentially(view, getDisconnectButton());
        View view3 = this.hoverViewTop;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewTop");
            view3 = null;
        }
        view3.setVisibility(8);
        View view4 = this.hoverViewBottom;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverViewBottom");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
        if (event.isSuccess()) {
            getOnGuestRemovedListener().onGuestRemoved((UIFriend) event.getPayload());
        } else {
            showErrorBanner(R.array.banner_error_removing_guest, FriendBannerConstants.REMOVING_GUEST, this);
        }
    }

    public void onErrorBannerDismiss(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public void onErrorBannerRetry(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(FriendBannerConstants.REMOVING_GUEST, tag)) {
            FriendUIViewUtils.hideViewWithFade$default(getDisconnectButton(), null, 2, null);
            disconnectUnmanagedGuest();
        } else if (Intrinsics.areEqual(FriendBannerConstants.CHANGE_SHARING_PERMISSIONS_FAILED, tag)) {
            setSharingPermissions(this.changedAccessClassificationType);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onExpanded(boolean firstTime) {
        ExpandableCopyParagraphView expandableCopyParagraphView = this.expandableCopyParagraphViewRegisteredGuest;
        if (expandableCopyParagraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphViewRegisteredGuest");
            expandableCopyParagraphView = null;
        }
        expandableCopyParagraphView.setExpandedContentDescription(true);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView.OnConfirmActionListener
    public void onNegativeButtonClicked() {
        CallToActionView callToActionView = this.callToActionView;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        FriendUIViewUtils.fadeOutFadeInViewsSequentially(callToActionView, getDisconnectButton());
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
        disconnectUnmanagedGuest();
        trackDisconnectUserEvent();
    }

    @Subscribe
    public final void onRegisteredGuestUpdated(@NotNull FriendManager.UpdateUnManagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.hasShowingLoaderAnimationEnded) {
            showSharingPermissionsLoader(false);
        }
        if (event.isSuccess()) {
            OnSharingPermissionChangedListener onSharingPermissionChangedListener = this.sharingPermissionChangedListener;
            if (onSharingPermissionChangedListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionChangedListener");
                onSharingPermissionChangedListener = null;
            }
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            onSharingPermissionChangedListener.onSharingPermissionChanged((UIRegisterFriend) payload);
        } else {
            this.changedAccessClassificationType = getUiRegisteredFriend().getAccessClassification();
            getUiRegisteredFriend().setAccessClassification(this.previousAccessClassificationType);
            setSharingPermissions(this.previousAccessClassificationType);
            showErrorBanner(R.array.banner_error_general_error, FriendBannerConstants.CHANGE_SHARING_PERMISSIONS_FAILED, this);
        }
        this.isCallingService = false;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        super.onResume();
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.FNF_SHARED, getUiRegisteredFriend().getAccessClassification() == AccessClassificationType.PLAN_VIEW_ALL ? "1" : "0");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsConstants.STATE_REGISTERED_FRIEND, RegisteredGuestDetailFragment.class.getSimpleName(), mapR);
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void showSharingPermissionsLoader(boolean show) {
        if (this.plansSharingSectionHidden) {
            return;
        }
        View view = null;
        if (!show) {
            if (this.hasShowingLoaderAnimationEnded) {
                View view2 = this.sharingPermissionsRadioGroupContainer;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsRadioGroupContainer");
                    view2 = null;
                }
                final ValueAnimator valueAnimatorFadeInAndVisibleAnimator$default = FriendUIViewUtils.fadeInAndVisibleAnimator$default(view2, null, 2, null);
                View view3 = this.sharingPermissionsLoader;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsLoader");
                } else {
                    view = view3;
                }
                ValueAnimator valueAnimatorFadeOutAndGoneAnimator = FriendUIViewUtils.fadeOutAndGoneAnimator(view);
                valueAnimatorFadeOutAndGoneAnimator.addListener(new FriendUIViewUtils.DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment.showSharingPermissionsLoader.3
                    @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.returnViewsToDefaultState();
                    }

                    @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        valueAnimatorFadeInAndVisibleAnimator$default.start();
                        this.enableDisconnectButton(true);
                    }
                });
                valueAnimatorFadeInAndVisibleAnimator$default.setDuration(500L);
                valueAnimatorFadeOutAndGoneAnimator.setDuration(500L);
                valueAnimatorFadeOutAndGoneAnimator.start();
                return;
            }
            return;
        }
        View view4 = this.sharingPermissionsRadioGroupContainer;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsRadioGroupContainer");
            view4 = null;
        }
        ValueAnimator valueAnimatorFadeOutAndGoneAnimator2 = FriendUIViewUtils.fadeOutAndGoneAnimator(view4);
        View view5 = this.sharingPermissionsLoader;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharingPermissionsLoader");
            view5 = null;
        }
        final ValueAnimator valueAnimatorFadeInAndVisibleAnimator$default2 = FriendUIViewUtils.fadeInAndVisibleAnimator$default(view5, null, 2, null);
        valueAnimatorFadeOutAndGoneAnimator2.addListener(new FriendUIViewUtils.DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment.showSharingPermissionsLoader.1
            @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.returnViewsToDefaultState();
            }

            @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                valueAnimatorFadeInAndVisibleAnimator$default2.start();
            }
        });
        valueAnimatorFadeOutAndGoneAnimator2.setDuration(500L);
        valueAnimatorFadeInAndVisibleAnimator$default2.setDuration(500L);
        valueAnimatorFadeInAndVisibleAnimator$default2.addListener(new FriendUIViewUtils.DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment.showSharingPermissionsLoader.2
            @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RegisteredGuestDetailFragment.this.hasShowingLoaderAnimationEnded = true;
                if (RegisteredGuestDetailFragment.this.isCallingService) {
                    return;
                }
                RegisteredGuestDetailFragment.this.showSharingPermissionsLoader(false);
            }
        });
        valueAnimatorFadeOutAndGoneAnimator2.start();
        this.hasShowingLoaderAnimationEnded = false;
        enableDisconnectButton(false);
    }
}
