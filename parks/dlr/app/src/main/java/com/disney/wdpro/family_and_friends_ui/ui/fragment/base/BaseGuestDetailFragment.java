package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlphaLoader;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.accessibility.d;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 h2\u00020\u0001:\u0002ghB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010W\u001a\u00020XH$J\u0012\u0010Y\u001a\u00020X2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J&\u0010\\\u001a\u0004\u0018\u00010\u001d2\u0006\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\u001a\u0010a\u001a\u00020X2\u0006\u0010b\u001a\u00020\u001d2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\b\u0010c\u001a\u00020XH\u0002J\b\u0010d\u001a\u00020XH\u0014J\b\u0010e\u001a\u00020XH\u0014J\b\u0010f\u001a\u00020XH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001a\u00101\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001a\u00104\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R\u001a\u00107\u001a\u00020)X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R\u001a\u0010:\u001a\u00020;X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020\u001dX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010!R\u0012\u0010C\u001a\u00020DX¤\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0012\u0010G\u001a\u00020DX¤\u0004¢\u0006\u0006\u001a\u0004\bH\u0010FR\u0014\u0010I\u001a\u0004\u0018\u00010JX¤\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020N8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020N8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0016\u0010S\u001a\u0004\u0018\u00010N8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bT\u0010PR\u0011\u0010U\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bV\u0010P¨\u0006i"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "<init>", "()V", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "onGuestRemovedListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment$OnGuestRemovedListener;", "getOnGuestRemovedListener", "()Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment$OnGuestRemovedListener;", "setOnGuestRemovedListener", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment$OnGuestRemovedListener;)V", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "getUiFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "setUiFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "alphaLoader", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "getAlphaLoader", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;", "setAlphaLoader", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlphaLoader;)V", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "imageAvatar", "Landroid/widget/ImageView;", "getImageAvatar", "()Landroid/widget/ImageView;", "setImageAvatar", "(Landroid/widget/ImageView;)V", "guestName", "Landroid/widget/TextView;", "getGuestName", "()Landroid/widget/TextView;", "setGuestName", "(Landroid/widget/TextView;)V", "guestAge", "getGuestAge", "setGuestAge", "changeCharacter", "getChangeCharacter", "setChangeCharacter", "managedByText", "getManagedByText", "setManagedByText", "playIconTextView", "getPlayIconTextView", "setPlayIconTextView", "guestDetailContainer", "Landroid/widget/LinearLayout;", "getGuestDetailContainer", "()Landroid/widget/LinearLayout;", "setGuestDetailContainer", "(Landroid/widget/LinearLayout;)V", "disconnectButton", "getDisconnectButton", "setDisconnectButton", "layoutResId", "", "getLayoutResId", "()I", "removeGuestButtonText", "getRemoveGuestButtonText", "removeButtonOnClickListener", "Landroid/view/View$OnClickListener;", "getRemoveButtonOnClickListener", "()Landroid/view/View$OnClickListener;", "headerTitle", "", "getHeaderTitle", "()Ljava/lang/String;", "headerContentDescription", "getHeaderContentDescription", "screenName", "getScreenName", "guestNameForAccessibility", "getGuestNameForAccessibility", "initializeOnCreateViewComponents", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "initializeGuestDetailInfo", "initializeRemoveButton", "disconnectUnmanagedGuest", "setGuestDetailDescription", "OnGuestRemovedListener", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseGuestDetailFragment extends FriendBaseSecondLevelFragment {

    @NotNull
    public static final String SELECT_USER_KEY = "SELECT_USER_KEY";
    protected AlphaLoader alphaLoader;
    protected TextView changeCharacter;
    protected View disconnectButton;

    @Inject
    public FriendManager friendManager;
    protected TextView guestAge;
    protected LinearLayout guestDetailContainer;
    protected TextView guestName;
    protected ImageView imageAvatar;
    protected TextView managedByText;
    protected OnGuestRemovedListener onGuestRemovedListener;
    protected TextView playIconTextView;
    protected View rootView;
    protected UIFriend uiFriend;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment$OnGuestRemovedListener;", "", "onGuestRemoved", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnGuestRemovedListener {
        void onGuestRemoved(@Nullable UIFriend uiFriend);
    }

    private final void initializeGuestDetailInfo() {
        View viewFindViewById = getRootView().findViewById(R.id.detail_guest_avatar);
        ImageView imageView = (ImageView) viewFindViewById;
        if (getUiFriend().isInvitationPending()) {
            Intrinsics.checkNotNull(imageView);
            FriendUtils.loadAvatar(imageView, null, R.drawable.ic_guest_pending_invite);
        } else {
            Intrinsics.checkNotNull(imageView);
            FriendUtils.loadAvatar(imageView, getUiFriend().getAvatarURL(), R.drawable.default_avatar);
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        setImageAvatar(imageView);
        View viewFindViewById2 = getRootView().findViewById(R.id.detail_guest_name);
        TextView textView = (TextView) viewFindViewById2;
        textView.setText(getUiFriend().getFullName());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        setGuestName(textView);
        View viewFindViewById3 = getRootView().findViewById(R.id.detail_guest_age);
        TextView textView2 = (TextView) viewFindViewById3;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView2.setText(FriendUtils.getAgeText(contextRequireContext, getUiFriend().getAge()));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "apply(...)");
        setGuestAge(textView2);
        View viewFindViewById4 = getRootView().findViewById(R.id.detail_guest_character_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setChangeCharacter((TextView) viewFindViewById4);
        View viewFindViewById5 = getRootView().findViewById(R.id.detail_guest_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        setManagedByText((TextView) viewFindViewById5);
        View viewFindViewById6 = getRootView().findViewById(R.id.detail_guest_play_icon);
        TextView textView3 = (TextView) viewFindViewById6;
        textView3.setVisibility(8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "apply(...)");
        setPlayIconTextView(textView3);
        View viewFindViewById7 = getRootView().findViewById(R.id.detail_guest_avatar_information);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setGuestDetailContainer((LinearLayout) viewFindViewById7);
    }

    protected void disconnectUnmanagedGuest() {
        getAlphaLoader().show();
        getFriendManager().disconnectUnmanagedFriend(getUiFriend());
    }

    @NotNull
    protected final AlphaLoader getAlphaLoader() {
        AlphaLoader alphaLoader = this.alphaLoader;
        if (alphaLoader != null) {
            return alphaLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("alphaLoader");
        return null;
    }

    @NotNull
    protected final TextView getChangeCharacter() {
        TextView textView = this.changeCharacter;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("changeCharacter");
        return null;
    }

    @NotNull
    protected final View getDisconnectButton() {
        View view = this.disconnectButton;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disconnectButton");
        return null;
    }

    @NotNull
    public final FriendManager getFriendManager() {
        FriendManager friendManager = this.friendManager;
        if (friendManager != null) {
            return friendManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendManager");
        return null;
    }

    @NotNull
    protected final TextView getGuestAge() {
        TextView textView = this.guestAge;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestAge");
        return null;
    }

    @NotNull
    protected final LinearLayout getGuestDetailContainer() {
        LinearLayout linearLayout = this.guestDetailContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestDetailContainer");
        return null;
    }

    @NotNull
    protected final TextView getGuestName() {
        TextView textView = this.guestName;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestName");
        return null;
    }

    @NotNull
    public final String getGuestNameForAccessibility() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return FriendUtils.getGuestFullNameForAccessibility(contextRequireContext, getUiFriend());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_detail_fragment_title, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_detail_fragment_title, new String[0]);
    }

    @NotNull
    protected final ImageView getImageAvatar() {
        ImageView imageView = this.imageAvatar;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageAvatar");
        return null;
    }

    protected abstract int getLayoutResId();

    @NotNull
    protected final TextView getManagedByText() {
        TextView textView = this.managedByText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managedByText");
        return null;
    }

    @NotNull
    protected final OnGuestRemovedListener getOnGuestRemovedListener() {
        OnGuestRemovedListener onGuestRemovedListener = this.onGuestRemovedListener;
        if (onGuestRemovedListener != null) {
            return onGuestRemovedListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onGuestRemovedListener");
        return null;
    }

    @NotNull
    protected final TextView getPlayIconTextView() {
        TextView textView = this.playIconTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playIconTextView");
        return null;
    }

    @Nullable
    protected abstract View.OnClickListener getRemoveButtonOnClickListener();

    protected abstract int getRemoveGuestButtonText();

    @NotNull
    protected final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Nullable
    protected String getScreenName() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_guest_detail_fragment_screen, new String[0]);
    }

    @NotNull
    protected final UIFriend getUiFriend() {
        UIFriend uIFriend = this.uiFriend;
        if (uIFriend != null) {
            return uIFriend;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
        return null;
    }

    protected abstract void initializeOnCreateViewComponents();

    protected void initializeRemoveButton() {
        View viewFindViewById = getRootView().findViewById(R.id.btn_detail_remove);
        viewFindViewById.setOnClickListener(getRemoveButtonOnClickListener());
        d dVar = new d(viewFindViewById.getContext());
        dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(viewFindViewById.getContext(), getRemoveGuestButtonText(), new String[0]));
        dVar.a(R.string.accessibility_button_suffix);
        viewFindViewById.setContentDescription(dVar.toString());
        if (viewFindViewById instanceof TextView) {
            TextView textView = (TextView) viewFindViewById;
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(textView.getContext(), getRemoveGuestButtonText(), new String[0]));
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        setDisconnectButton(viewFindViewById);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof OnGuestRemovedListener)) {
            throw new ClassCastException(getActivity() + " must implement OnGuestRemovedListener");
        }
        r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment.OnGuestRemovedListener");
        setOnGuestRemovedListener((OnGuestRemovedListener) activity);
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.setClassLoader(getClass().getClassLoader());
        Object obj = bundleRequireArguments.get(SELECT_USER_KEY);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIFriend");
        setUiFriend((UIFriend) obj);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(getLayoutResId(), container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        setRootView(viewInflate);
        initializeGuestDetailInfo();
        initializeOnCreateViewComponents();
        initializeRemoveButton();
        setGuestDetailDescription();
        return getRootView();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        getAccessibilityListener().announceScreenName(getScreenName());
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        setAlphaLoader(new AlphaLoader((Context) rVarRequireActivity, R.array.fnf_guest_removing_loader_msg));
    }

    protected final void setAlphaLoader(@NotNull AlphaLoader alphaLoader) {
        Intrinsics.checkNotNullParameter(alphaLoader, "<set-?>");
        this.alphaLoader = alphaLoader;
    }

    protected final void setChangeCharacter(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.changeCharacter = textView;
    }

    protected final void setDisconnectButton(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.disconnectButton = view;
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    protected final void setGuestAge(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.guestAge = textView;
    }

    protected final void setGuestDetailContainer(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.guestDetailContainer = linearLayout;
    }

    protected void setGuestDetailDescription() {
        LinearLayout guestDetailContainer = getGuestDetailContainer();
        d dVar = new d(getContext());
        dVar.f(getGuestNameForAccessibility());
        dVar.f(getGuestAge().getText().toString());
        dVar.f(getManagedByText().getText().toString());
        guestDetailContainer.setContentDescription(dVar.toString());
    }

    protected final void setGuestName(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.guestName = textView;
    }

    protected final void setImageAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.imageAvatar = imageView;
    }

    protected final void setManagedByText(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.managedByText = textView;
    }

    protected final void setOnGuestRemovedListener(@NotNull OnGuestRemovedListener onGuestRemovedListener) {
        Intrinsics.checkNotNullParameter(onGuestRemovedListener, "<set-?>");
        this.onGuestRemovedListener = onGuestRemovedListener;
    }

    protected final void setPlayIconTextView(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.playIconTextView = textView;
    }

    protected final void setRootView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    protected final void setUiFriend(@NotNull UIFriend uIFriend) {
        Intrinsics.checkNotNullParameter(uIFriend, "<set-?>");
        this.uiFriend = uIFriend;
    }
}
