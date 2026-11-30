package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0014\u0010+\u001a\u00020(8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/UnownedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "trackDisconnectGuestUnmanagedFriendAnalytics", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "initializeOnCreateViewComponents", "configureLoader", "disconnectUnmanagedGuest", "onPositiveButtonClicked", "onNegativeButtonClicked", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "event", "onDisconnectUnmanagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/view/View;", "hoverView", "Landroid/view/View;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "callToActionView", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "", "getLayoutResId", "()I", "layoutResId", "getRemoveGuestButtonText", "removeGuestButtonText", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "removeButtonOnClickListener", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UnownedGuestFragment extends BaseGuestDetailFragment implements CallToActionView.OnConfirmActionListener, ErrorBannerFragment.d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private CallToActionView callToActionView;
    private View hoverView;
    private VistaRadialLoader loader;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/UnownedGuestFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/UnownedGuestFragment;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UnownedGuestFragment newInstance(@NotNull UIManagedFriend uiManagedFriend) {
            Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
            UnownedGuestFragment unownedGuestFragment = new UnownedGuestFragment();
            unownedGuestFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(BaseGuestDetailFragment.SELECT_USER_KEY, uiManagedFriend)}));
            return unownedGuestFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_removeButtonOnClickListener_$lambda$0(UnownedGuestFragment unownedGuestFragment, View view) {
        CallToActionView callToActionView = unownedGuestFragment.callToActionView;
        if (callToActionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callToActionView");
            callToActionView = null;
        }
        callToActionView.show();
        FriendUIViewUtils.hideViewWithFade$default(unownedGuestFragment.getDisconnectButton(), null, 2, null);
    }

    @JvmStatic
    @NotNull
    public static final UnownedGuestFragment newInstance(@NotNull UIManagedFriend uIManagedFriend) {
        return INSTANCE.newInstance(uIManagedFriend);
    }

    private final void trackDisconnectGuestUnmanagedFriendAnalytics() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e(AnalyticsConstants.ACTION_DISCONNECT, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, AnalyticsConstants.FAMILY_AND_FRIEND_UNMANAGED_TYPE_ENTRY});
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_guest_removing_loader_msg);
        String simpleName = UnownedGuestFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("UnownedGuestLoader", simpleName);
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
        if (getDisconnectButton().getVisibility() == 0) {
            View disconnectButton = getDisconnectButton();
            View view = this.loader;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                view = null;
            }
            FriendUIViewUtils.fadeOutFadeInViewsSequentially(disconnectButton, view);
        } else {
            View view2 = this.loader;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
                view2 = null;
            }
            FriendUIViewUtils.showViewWithFade$default(view2, null, 2, null);
        }
        View view3 = this.hoverView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverView");
            view3 = null;
        }
        FriendUIViewUtils.showViewWithFade$default(view3, null, 2, null);
        getFriendManager().disconnectUnmanagedFriend(getUiFriend());
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getLayoutResId() {
        return R.layout.fragment_unowned_guest_detail;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected View.OnClickListener getRemoveButtonOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnownedGuestFragment._get_removeButtonOnClickListener_$lambda$0(this.a, view);
            }
        };
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getRemoveGuestButtonText() {
        return R.array.fnf_disconnect_guest_btn_text;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeOnCreateViewComponents() {
        VistaRadialLoader vistaRadialLoaderFindViewById = getRootView().findViewById(R.id.loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.loader = vistaRadialLoaderFindViewById;
        configureLoader();
        View viewFindViewById = getRootView().findViewById(R.id.hover_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.hoverView = viewFindViewById;
        getChangeCharacter().setVisibility(8);
        getManagedByText().setVisibility(0);
        TextView managedByText = getManagedByText();
        Context context = getContext();
        int i = R.array.fnf_friend_item_managed_by;
        UIFriend uiFriend = getUiFriend();
        Intrinsics.checkNotNull(uiFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        String managedBy = ((UIManagedFriend) uiFriend).getManagedBy();
        if (managedBy == null) {
            managedBy = "";
        }
        managedByText.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, managedBy));
        View viewFindViewById2 = getRootView().findViewById(R.id.confirmation_view);
        CallToActionView callToActionView = (CallToActionView) viewFindViewById2;
        callToActionView.setOnConfirmActionListener(this);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "also(...)");
        this.callToActionView = callToActionView;
    }

    @Subscribe
    public final void onDisconnectUnmanagedFriend(@NotNull FriendManager.DisconnectUnmanagedFriendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.loader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view = null;
        }
        FriendUIViewUtils.fadeOutFadeInViewsSequentially(view, getDisconnectButton());
        View view2 = this.hoverView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hoverView");
            view2 = null;
        }
        FriendUIViewUtils.hideViewWithFade$default(view2, null, 2, null);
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
        disconnectUnmanagedGuest();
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
        disconnectUnmanagedGuest();
        trackDisconnectGuestUnmanagedFriendAnalytics();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        super.onResume();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i(AnalyticsConstants.STATE_MANAGED_GUEST, UnownedGuestFragment.class.getSimpleName(), new Map.Entry[]{AnalyticsConstants.FAMILY_AND_FRIENDS_UNOWNED_MANAGED_GUEST});
    }
}
