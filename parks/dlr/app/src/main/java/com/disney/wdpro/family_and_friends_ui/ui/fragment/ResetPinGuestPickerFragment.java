package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentPinResetGuestPickerBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.family_and_friends_ui.ui.GuestPickerAdapter;
import com.disney.wdpro.family_and_friends_ui.ui.PaymentUtils;
import com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SharePhotoPassClassificationType;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 K2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J&\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001a\u0010<\u001a\u0002032\u0006\u0010=\u001a\u0002072\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u0010>\u001a\u000203H\u0016J\u000e\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020AJ\b\u0010B\u001a\u00020\u001dH\u0002J\u0010\u0010C\u001a\u0002032\u0006\u0010D\u001a\u00020EH\u0007J\u0010\u0010F\u001a\u0002032\u0006\u0010D\u001a\u00020GH\u0007J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u000203H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "<init>", "()V", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "resetPinManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "getResetPinManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "setResetPinManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;)V", "user", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "getUser", "()Lcom/disney/wdpro/service/model/UserMinimumProfile;", "setUser", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)V", "friendEntriesResponse", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "getFriendEntriesResponse", "()Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "setFriendEntriesResponse", "(Lcom/disney/wdpro/friendsservices/model/FriendEntries;)V", "targetUser", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getTargetUser", "()Lcom/disney/wdpro/friendsservices/model/Friend;", "setTargetUser", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "adapter", "Lcom/disney/wdpro/family_and_friends_ui/ui/GuestPickerAdapter;", "getAdapter", "()Lcom/disney/wdpro/family_and_friends_ui/ui/GuestPickerAdapter;", "setAdapter", "(Lcom/disney/wdpro/family_and_friends_ui/ui/GuestPickerAdapter;)V", "resetPinListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "getResetPinListener", "()Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "setResetPinListener", "(Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;)V", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentPinResetGuestPickerBinding;", "pinResetListGuestPicker", "Landroid/widget/ListView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", "onStart", "onItemClickCustom", "position", "", "sessionUserToFriend", "onRetrieveFriends", "event", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveFriendsEvent;", "onChargeAccountPinStatusEvent", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;", "getAnalyticsPageName", "", "showGenericErrorBanner", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResetPinGuestPickerFragment extends FriendBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long MINIMUM_CLICK_INTERVAL = 10;
    public GuestPickerAdapter adapter;
    private FragmentPinResetGuestPickerBinding binding;
    public FriendEntries friendEntriesResponse;

    @Inject
    public FriendManager friendManager;
    private ListView pinResetListGuestPicker;
    public ResetPinListener resetPinListener;

    @Inject
    public ResetPinManager resetPinManager;
    public Friend targetUser;
    public UserMinimumProfile user;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment$Companion;", "", "<init>", "()V", "MINIMUM_CLICK_INTERVAL", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment;", "params", "Landroid/os/Bundle;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResetPinGuestPickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResetPinGuestPickerFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ResetPinGuestPickerFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ResetPinGuestPickerFragment resetPinGuestPickerFragment = new ResetPinGuestPickerFragment();
            resetPinGuestPickerFragment.setArguments(params);
            return resetPinGuestPickerFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final ResetPinGuestPickerFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    private final Friend sessionUserToFriend() {
        String imageAvatar;
        Friend friend = new Friend((AccessClassificationType) null, (AccessClassificationType) null, (GroupClassificationType) null, (String) null, (SharePhotoPassClassificationType) null, 0, (Profile) null, (Friend.InviteState) null, (String) null, 511, (DefaultConstructorMarker) null);
        friend.setFirstName(getUser().getFirstName());
        String lastName = getUser().getLastName();
        String str = "";
        if (lastName == null) {
            lastName = "";
        }
        friend.setLastName(lastName);
        friend.setSwid(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
        Avatar avatar = getUser().getAvatar();
        if (avatar != null && (imageAvatar = avatar.getImageAvatar()) != null) {
            str = imageAvatar;
        }
        friend.setAvatarLink(str);
        return friend;
    }

    private final void showGenericErrorBanner() {
        com.disney.wdpro.support.dialog.c.g(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_common_error_message, new String[0]), getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_common_error_title, new String[0])).g().y();
    }

    @NotNull
    public final GuestPickerAdapter getAdapter() {
        GuestPickerAdapter guestPickerAdapter = this.adapter;
        if (guestPickerAdapter != null) {
            return guestPickerAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        String simpleName = ResetPinGuestPickerFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final FriendEntries getFriendEntriesResponse() {
        FriendEntries friendEntries = this.friendEntriesResponse;
        if (friendEntries != null) {
            return friendEntries;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendEntriesResponse");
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
    public final ResetPinListener getResetPinListener() {
        ResetPinListener resetPinListener = this.resetPinListener;
        if (resetPinListener != null) {
            return resetPinListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resetPinListener");
        return null;
    }

    @NotNull
    public final ResetPinManager getResetPinManager() {
        ResetPinManager resetPinManager = this.resetPinManager;
        if (resetPinManager != null) {
            return resetPinManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resetPinManager");
        return null;
    }

    @NotNull
    public final Friend getTargetUser() {
        Friend friend = this.targetUser;
        if (friend != null) {
            return friend;
        }
        Intrinsics.throwUninitializedPropertyAccessException("targetUser");
        return null;
    }

    @NotNull
    public final UserMinimumProfile getUser() {
        UserMinimumProfile userMinimumProfile = this.user;
        if (userMinimumProfile != null) {
            return userMinimumProfile;
        }
        Intrinsics.throwUninitializedPropertyAccessException("user");
        return null;
    }

    @Subscribe
    public final void onChargeAccountPinStatusEvent(@NotNull ResetPinManager.PinStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideProgress();
        if (!event.isSuccess()) {
            showGenericErrorBanner();
            return;
        }
        if (com.google.common.base.y.b(((ResetPinApiClient.ChargeAccountPinStatus) event.getPayload()).getChargeAccountId())) {
            ResetPinListener.navigateToResetPinView$default(getResetPinListener(), getTargetUser(), null, 2, null);
            return;
        }
        ResetPinListener resetPinListener = getResetPinListener();
        Friend targetUser = getTargetUser();
        String chargeAccountId = ((ResetPinApiClient.ChargeAccountPinStatus) event.getPayload()).getChargeAccountId();
        Intrinsics.checkNotNull(chargeAccountId);
        resetPinListener.navigateToResetPinView(targetUser, chargeAccountId);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        FragmentPinResetGuestPickerBinding fragmentPinResetGuestPickerBindingInflate = FragmentPinResetGuestPickerBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentPinResetGuestPickerBindingInflate, "inflate(...)");
        this.binding = fragmentPinResetGuestPickerBindingInflate;
        if (fragmentPinResetGuestPickerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetGuestPickerBindingInflate = null;
        }
        return fragmentPinResetGuestPickerBindingInflate.getRoot();
    }

    public final void onItemClickCustom(int position) {
        if (getAdapter().getItemViewType(position) == 0) {
            return;
        }
        showProgress();
        setTargetUser(sessionUserToFriend());
        if (position != 1) {
            Friend item = getAdapter().getItem(getAdapter().getGuestRealPosition(position));
            Intrinsics.checkNotNull(item);
            setTargetUser(item);
        }
        ResetPinListener.navigateToResetPinView$default(getResetPinListener(), getTargetUser(), null, 2, null);
    }

    @Subscribe
    public final void onRetrieveFriends(@NotNull FriendManager.RetrieveFriendsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideProgress();
        if (!event.isSuccess()) {
            showGenericErrorBanner();
            return;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        setFriendEntriesResponse((FriendEntries) payload);
        getAdapter().setGuests(PaymentUtils.getEligibleFamilyListForPINReset(getFriendEntriesResponse().filterFamily()));
    }

    public void onStart() {
        super.onStart();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.b();
        ListView listView = null;
        if (userMinimumProfile != null) {
            setUser(userMinimumProfile);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            setAdapter(new GuestPickerAdapter(contextRequireContext, getUser(), null));
            ListView listView2 = this.pinResetListGuestPicker;
            if (listView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinResetListGuestPicker");
                listView2 = null;
            }
            listView2.setAdapter((ListAdapter) getAdapter());
        }
        ListView listView3 = this.pinResetListGuestPicker;
        if (listView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinResetListGuestPicker");
        } else {
            listView = listView3;
        }
        listView.setOnItemClickListener(new com.disney.wdpro.support.views.o() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinGuestPickerFragment.onStart.2
            {
                super(ResetPinGuestPickerFragment.MINIMUM_CLICK_INTERVAL);
            }

            public void onDebouncedClick(AdapterView<?> adapterView, View v, int position, long itemId) {
                ResetPinGuestPickerFragment.this.onItemClickCustom(position);
            }
        });
        showProgress();
        getFriendManager().retrieveFriends();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener");
        setResetPinListener((ResetPinListener) activity);
        FragmentPinResetGuestPickerBinding fragmentPinResetGuestPickerBinding = this.binding;
        if (fragmentPinResetGuestPickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetGuestPickerBinding = null;
        }
        ListView listView = fragmentPinResetGuestPickerBinding.pinResetListGuestPicker;
        Intrinsics.checkNotNullExpressionValue(listView, "pinResetListGuestPicker");
        this.pinResetListGuestPicker = listView;
    }

    public final void setAdapter(@NotNull GuestPickerAdapter guestPickerAdapter) {
        Intrinsics.checkNotNullParameter(guestPickerAdapter, "<set-?>");
        this.adapter = guestPickerAdapter;
    }

    public final void setFriendEntriesResponse(@NotNull FriendEntries friendEntries) {
        Intrinsics.checkNotNullParameter(friendEntries, "<set-?>");
        this.friendEntriesResponse = friendEntries;
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    public final void setResetPinListener(@NotNull ResetPinListener resetPinListener) {
        Intrinsics.checkNotNullParameter(resetPinListener, "<set-?>");
        this.resetPinListener = resetPinListener;
    }

    public final void setResetPinManager(@NotNull ResetPinManager resetPinManager) {
        Intrinsics.checkNotNullParameter(resetPinManager, "<set-?>");
        this.resetPinManager = resetPinManager;
    }

    public final void setTargetUser(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "<set-?>");
        this.targetUser = friend;
    }

    public final void setUser(@NotNull UserMinimumProfile userMinimumProfile) {
        Intrinsics.checkNotNullParameter(userMinimumProfile, "<set-?>");
        this.user = userMinimumProfile;
    }
}
