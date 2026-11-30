package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendDetailActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableCopyParagraphView;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002POB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\"J\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0018R\u0014\u0010B\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0018R\u0014\u0010F\u001a\u00020C8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0018R\u0014\u0010J\u001a\u00020C8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bI\u0010ER\u0016\u0010N\u001a\u0004\u0018\u00010K8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout$OnExpandableViewToggleListener;", "Lcom/disney/wdpro/support/util/u$a;", "<init>", "()V", "Landroid/view/View;", "view", "", "isKeyboardOpen", "(Landroid/view/View;)Z", "", "initListeners", "updateButtonState", "sendInvitation", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "", "getAnalyticsPageName", "()Ljava/lang/String;", "initializeOnCreateViewComponents", "initializeRemoveButton", "setGuestDetailDescription", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "firstTime", "onExpanded", "(Z)V", "onCollapsed", "isVisible", "onKeyboardVisibilityChanged", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;", "event", "onSendInvite", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment$OnInvitationSentListener;", "onSendInvitationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment$OnInvitationSentListener;", "Lcom/disney/wdpro/support/util/u;", "keyboardUtil", "Lcom/disney/wdpro/support/util/u;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "expandableCopyParagraphView", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableCopyParagraphView;", "Landroid/widget/Button;", "submitInvitationButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "guestEmail", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "Landroid/widget/TextView;", "emailInvitationCaption", "Landroid/widget/TextView;", "Landroid/widget/ScrollView;", "scrollView", "Landroid/widget/ScrollView;", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "", "getLayoutResId", "()I", "layoutResId", "getScreenName", "screenName", "getRemoveGuestButtonText", "removeGuestButtonText", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "removeButtonOnClickListener", "Companion", "OnInvitationSentListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SendInvitationFragment extends BaseGuestDetailFragment implements ErrorBannerFragment.d, ExpandableLayout.OnExpandableViewToggleListener, com.disney.wdpro.support.util.u.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private TextView emailInvitationCaption;
    private ExpandableCopyParagraphView expandableCopyParagraphView;
    private FloatLabelTextField guestEmail;
    private com.disney.wdpro.support.util.u keyboardUtil;
    private OnInvitationSentListener onSendInvitationListener;
    private ScrollView scrollView;
    private Button submitInvitationButton;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment;", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SendInvitationFragment newInstance(@Nullable UIFriend uiFriend) {
            SendInvitationFragment sendInvitationFragment = new SendInvitationFragment();
            sendInvitationFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(BaseGuestDetailFragment.SELECT_USER_KEY, uiFriend)}));
            return sendInvitationFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment$OnInvitationSentListener;", "", "invitationSent", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnInvitationSentListener {
        void invitationSent();
    }

    private final void initListeners() {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.guestEmail;
        Button button = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestEmail");
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.e2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SendInvitationFragment.initListeners$lambda$0(this.a, textView, i, keyEvent);
            }
        });
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.guestEmail;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestEmail");
            abstractFloatLabelTextField2 = null;
        }
        abstractFloatLabelTextField2.getEditText().addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment.initListeners.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                SendInvitationFragment.this.updateButtonState();
            }
        });
        Button button2 = this.submitInvitationButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitInvitationButton");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.sendInvitation();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initListeners$lambda$0(SendInvitationFragment sendInvitationFragment, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(textView, "fieldLabel");
        if (i != 6) {
            return false;
        }
        com.disney.wdpro.support.util.u.b(sendInvitationFragment.requireActivity());
        textView.clearFocus();
        return false;
    }

    private final boolean isKeyboardOpen(View view) {
        Rect rect = new Rect();
        FriendDetailActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.FriendDetailActivity");
        int verticalPadding = activity.getVerticalPadding();
        view.getWindowVisibleDisplayFrame(rect);
        return (view.getHeight() - verticalPadding) - rect.height() > 0;
    }

    @JvmStatic
    @NotNull
    public static final SendInvitationFragment newInstance(@Nullable UIFriend uIFriend) {
        return INSTANCE.newInstance(uIFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExpanded$lambda$0(SendInvitationFragment sendInvitationFragment) {
        ScrollView scrollView = sendInvitationFragment.scrollView;
        ExpandableCopyParagraphView expandableCopyParagraphView = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        scrollView.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        ExpandableCopyParagraphView expandableCopyParagraphView2 = sendInvitationFragment.expandableCopyParagraphView;
        if (expandableCopyParagraphView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphView");
        } else {
            expandableCopyParagraphView = expandableCopyParagraphView2;
        }
        expandableCopyParagraphView.setExpandedContentDescription(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendInvitation() {
        getAlphaLoader().show();
        Button button = this.submitInvitationButton;
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitInvitationButton");
            button = null;
        }
        button.setVisibility(8);
        UIFriend uiFriend = getUiFriend();
        Intrinsics.checkNotNull(uiFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        UIManagedFriend uIManagedFriend = (UIManagedFriend) uiFriend;
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.guestEmail;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestEmail");
        } else {
            abstractFloatLabelTextField = abstractFloatLabelTextField2;
        }
        uIManagedFriend.setEmail(abstractFloatLabelTextField.getText());
        getFriendManager().sendInvitation(uIManagedFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    public final void updateButtonState() {
        boolean z;
        Button button = this.submitInvitationButton;
        AbstractFloatLabelTextField abstractFloatLabelTextField = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitInvitationButton");
            button = null;
        }
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.guestEmail;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestEmail");
            abstractFloatLabelTextField2 = null;
        }
        String text = abstractFloatLabelTextField2.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0) {
            z = false;
        } else {
            AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.guestEmail;
            if (abstractFloatLabelTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestEmail");
            } else {
                abstractFloatLabelTextField = abstractFloatLabelTextField3;
            }
            if (abstractFloatLabelTextField.validate()) {
                z = true;
            } else {
                z = false;
            }
        }
        button.setEnabled(z);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_share_planning_with_dynamic, getUiFriend().getFirstName());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_share_planning_with_dynamic, getUiFriend().getFirstName());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getLayoutResId() {
        return R.layout.fragment_send_invitation;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @Nullable
    protected View.OnClickListener getRemoveButtonOnClickListener() {
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected int getRemoveGuestButtonText() {
        return 0;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    @NotNull
    protected String getScreenName() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_share_planning_with_dynamic, getUiFriend().getFirstName());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeOnCreateViewComponents() {
        ImageView imageAvatar = getImageAvatar();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.owned_guest_avatar_size), (int) getResources().getDimension(R.dimen.owned_guest_avatar_size));
        layoutParams.rightMargin = (int) getResources().getDimension(R.dimen.margin_small);
        layoutParams.addRule(10);
        imageAvatar.setLayoutParams(layoutParams);
        getManagedByText().setVisibility(0);
        getManagedByText().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]));
        View viewFindViewById = getRootView().findViewById(R.id.scroll_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.scrollView = (ScrollView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.expandable_view);
        ExpandableCopyParagraphView expandableCopyParagraphView = (ExpandableCopyParagraphView) viewFindViewById2;
        expandableCopyParagraphView.setTxtViewTitle(R.array.fnf_norgie_send_invitation_header);
        Intrinsics.checkNotNull(expandableCopyParagraphView);
        expandableCopyParagraphView.setOnExpandableViewToggleListener(expandableCopyParagraphView);
        expandableCopyParagraphView.setExpandedContentDescription(false);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.expandableCopyParagraphView = expandableCopyParagraphView;
        FloatLabelTextField floatLabelTextFieldFindViewById = getRootView().findViewById(R.id.guest_email);
        FloatLabelTextField floatLabelTextField = floatLabelTextFieldFindViewById;
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.d(Patterns.EMAIL_ADDRESS.pattern()));
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.getEditText().setInputType(33);
        floatLabelTextField.getEditText().setImeOptions(6);
        Resources resources = floatLabelTextField.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        floatLabelTextField.setLabel(FriendUtils.getEmailHint(resources, getUiFriend().getFirstName()));
        floatLabelTextField.setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(floatLabelTextField.getContext(), R.array.fnf_guest_email_error_msg, new String[0]));
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById, "apply(...)");
        this.guestEmail = floatLabelTextField;
        View viewFindViewById3 = getRootView().findViewById(R.id.email_invitation_caption);
        TextView textView = (TextView) viewFindViewById3;
        Resources resources2 = textView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        textView.setText(FriendUtils.getEmailInvitationCaption(resources2));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "apply(...)");
        this.emailInvitationCaption = textView;
        View viewFindViewById4 = getRootView().findViewById(R.id.submit_invitation_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.submitInvitationButton = (Button) viewFindViewById4;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        setAlphaLoader(new AlphaLoader((Context) rVarRequireActivity, R.array.fnf_sending_invite, AlphaLoader.Alignment.BOTTOM));
        initListeners();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void initializeRemoveButton() {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onCollapsed(boolean firstTime) {
        ExpandableCopyParagraphView expandableCopyParagraphView = this.expandableCopyParagraphView;
        if (expandableCopyParagraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableCopyParagraphView");
            expandableCopyParagraphView = null;
        }
        expandableCopyParagraphView.setExpandedContentDescription(false);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() instanceof OnInvitationSentListener) {
            OnInvitationSentListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment.OnInvitationSentListener");
            this.onSendInvitationListener = activity;
            this.keyboardUtil = new com.disney.wdpro.support.util.u(requireActivity(), this);
            return;
        }
        throw new ClassCastException(getActivity() + " must implement OnSendInvitationListener");
    }

    public void onErrorBannerDismiss(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public void onErrorBannerRetry(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        sendInvitation();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout.OnExpandableViewToggleListener
    public void onExpanded(boolean firstTime) {
        ScrollView scrollView = this.scrollView;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        scrollView.post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.d2
            @Override // java.lang.Runnable
            public final void run() {
                SendInvitationFragment.onExpanded$lambda$0(this.a);
            }
        });
    }

    public void onKeyboardVisibilityChanged(boolean isVisible) {
        Button button = this.submitInvitationButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitInvitationButton");
            button = null;
        }
        int i = 0;
        if (isVisible && (Build.VERSION.SDK_INT < 35 || isKeyboardOpen(getRootView()))) {
            i = 8;
        }
        button.setVisibility(i);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onPause() {
        com.disney.wdpro.support.util.u uVar = this.keyboardUtil;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            uVar = null;
        }
        uVar.j();
        super.onPause();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        super.onResume();
        com.disney.wdpro.support.util.u uVar = this.keyboardUtil;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            uVar = null;
        }
        uVar.f();
        setGuestDetailDescription();
        updateButtonState();
    }

    @Subscribe
    public final void onSendInvite(@NotNull FriendManager.SendInvitationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Button button = this.submitInvitationButton;
        OnInvitationSentListener onInvitationSentListener = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitInvitationButton");
            button = null;
        }
        button.setVisibility(0);
        getAlphaLoader().dismiss();
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_general_error, FriendBannerConstants.INVITATION_SEND, this);
            return;
        }
        OnInvitationSentListener onInvitationSentListener2 = this.onSendInvitationListener;
        if (onInvitationSentListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onSendInvitationListener");
        } else {
            onInvitationSentListener = onInvitationSentListener2;
        }
        onInvitationSentListener.invitationSent();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment
    protected void setGuestDetailDescription() {
        LinearLayout guestDetailContainer = getGuestDetailContainer();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(getGuestNameForAccessibility());
        dVar.f(getGuestAge().getText().toString());
        dVar.f(getManagedByText().getText().toString());
        guestDetailContainer.setContentDescription(dVar.toString());
    }
}
