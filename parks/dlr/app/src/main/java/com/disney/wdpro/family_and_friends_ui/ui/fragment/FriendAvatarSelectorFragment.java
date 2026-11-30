package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0007R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment;", "<init>", "()V", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "updateAvatarListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$UpdateAvatarListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getAnalyticsPageName", "", "injectAndExtractArgs", "updateAvatar", "selectedAvatar", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "setCurrentAvatarInformation", "trackUpdateAvatarAnalytics", "trackScrollAvatarAnalytics", "guests", "", "scrollPercentage", "onFetchAllAvatars", "event", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "onUpdateAvatar", "updateManagedFriendEvent", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "UpdateAvatarListener", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendAvatarSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendAvatarSelectorFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n295#2,2:107\n*S KotlinDebug\n*F\n+ 1 FriendAvatarSelectorFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment\n*L\n60#1:107,2\n*E\n"})
public final class FriendAvatarSelectorFragment extends BaseAvatarSelectorFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FRIEND = "friend";
    private static final int NO_AVATAR_ID_SELECTED = -1;

    @Inject
    public FriendManager friendManager;
    private UIFriend uiFriend;
    private UpdateAvatarListener updateAvatarListener;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$Companion;", "", "<init>", "()V", "FRIEND", "", "NO_AVATAR_ID_SELECTED", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment;", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FriendAvatarSelectorFragment newInstance(@NotNull UIFriend friend) {
            Intrinsics.checkNotNullParameter(friend, "friend");
            FriendAvatarSelectorFragment friendAvatarSelectorFragment = new FriendAvatarSelectorFragment();
            friendAvatarSelectorFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to("friend", friend)}));
            return friendAvatarSelectorFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$UpdateAvatarListener;", "", "onUpdateAvatarListener", "", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UpdateAvatarListener {
        void onUpdateAvatarListener(@NotNull UIFriend uiFriend);
    }

    @JvmStatic
    @NotNull
    public static final FriendAvatarSelectorFragment newInstance(@NotNull UIFriend uIFriend) {
        return INSTANCE.newInstance(uIFriend);
    }

    @NotNull
    public String getAnalyticsPageName() {
        String analyticsPageName = super.getAnalyticsPageName();
        Intrinsics.checkNotNull(analyticsPageName);
        return analyticsPageName;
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

    protected void injectAndExtractArgs() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.setClassLoader(FriendAvatarSelectorFragment.class.getClassLoader());
        Object obj = bundleRequireArguments.get("friend");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIFriend");
        this.uiFriend = (UIFriend) obj;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() instanceof UpdateAvatarListener) {
            UpdateAvatarListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment.UpdateAvatarListener");
            this.updateAvatarListener = activity;
        } else {
            throw new ClassCastException(getActivity() + " must implement UpdateAvatarListener");
        }
    }

    @Subscribe
    public final void onFetchAllAvatars(@NotNull ProfileManager.FetchAllAvatarsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsSuccess = event.isSuccess();
        List listEmptyList = (List) event.getPayload();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        super.onFetchAllAvatars(zIsSuccess, listEmptyList);
    }

    @Subscribe
    public final void onUpdateAvatar(@NotNull FriendManager.UpdateManagedFriendEvent updateManagedFriendEvent) {
        Intrinsics.checkNotNullParameter(updateManagedFriendEvent, "updateManagedFriendEvent");
        if (!updateManagedFriendEvent.isSuccess()) {
            onFailedUpdateAvatar();
            return;
        }
        UpdateAvatarListener updateAvatarListener = this.updateAvatarListener;
        UIFriend uIFriend = null;
        if (updateAvatarListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateAvatarListener");
            updateAvatarListener = null;
        }
        UIFriend uIFriend2 = this.uiFriend;
        if (uIFriend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
        } else {
            uIFriend = uIFriend2;
        }
        updateAvatarListener.onUpdateAvatarListener(uIFriend);
    }

    protected void setCurrentAvatarInformation() {
        UIFriend uIFriend;
        Object next;
        String id;
        UIFriend uIFriend2;
        List sortedAvatars = getSortedAvatars();
        if (sortedAvatars != null) {
            Iterator it = sortedAvatars.iterator();
            do {
                uIFriend = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                id = ((UiAvatar) next).getId();
                uIFriend2 = this.uiFriend;
                if (uIFriend2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
                    uIFriend2 = null;
                }
            } while (!Intrinsics.areEqual(id, uIFriend2.getAvatarId()));
            UiAvatar uiAvatar = (UiAvatar) next;
            if (uiAvatar == null || isDefaultAvatar(uiAvatar)) {
                return;
            }
            UIFriend uIFriend3 = this.uiFriend;
            if (uIFriend3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            } else {
                uIFriend = uIFriend3;
            }
            setCurrentAvatarId(uIFriend.getAvatarId());
        }
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    protected void trackScrollAvatarAnalytics(int guests, int scrollPercentage) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("ScrollAvatar", new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, com.google.common.collect.q1.m("page.detailName", String.valueOf(guests)), com.google.common.collect.q1.m("page.detailName", scrollPercentage + "%")});
    }

    protected void trackUpdateAvatarAnalytics(@NotNull UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("SelectCharacter", new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, com.google.common.collect.q1.m("page.detailName", selectedAvatar.getName())});
    }

    protected void updateAvatar(@NotNull UiAvatar selectedAvatar) {
        Intrinsics.checkNotNullParameter(selectedAvatar, "selectedAvatar");
        UIFriend uIFriend = this.uiFriend;
        UIFriend uIFriend2 = null;
        if (uIFriend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            uIFriend = null;
        }
        uIFriend.setAvatarId(selectedAvatar.getId());
        UIFriend uIFriend3 = this.uiFriend;
        if (uIFriend3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
            uIFriend3 = null;
        }
        uIFriend3.setAvatarURL(selectedAvatar.getImageAvatar());
        FriendManager friendManager = getFriendManager();
        UIFriend uIFriend4 = this.uiFriend;
        if (uIFriend4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiFriend");
        } else {
            uIFriend2 = uIFriend4;
        }
        friendManager.updateManagedFriendAvatar(uIFriend2);
    }
}
