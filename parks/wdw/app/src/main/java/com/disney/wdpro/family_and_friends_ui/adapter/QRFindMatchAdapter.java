package com.disney.wdpro.family_and_friends_ui.adapter;

import androidx.collection.m1;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FadeBaseRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.accessibility.adapters.GuestRadioSelectionAccessibilityAdapter;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001eB\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter$FindAMatchAdapterListener;", "findAMatchAdapterListener", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter$FindAMatchAdapterListener;)V", "friendItem", "", "onUIFriendClick", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "item", "", "positionInGroup", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)I", "size", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;", "friendsByPlans", "setFriendsByPlans", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter$FindAMatchAdapterListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "emptyListViewType", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "", "friendsWithPlans", "Ljava/util/List;", "friendsWithoutPlans", "FindAMatchAdapterListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QRFindMatchAdapter extends FadeBaseRecyclerViewAdapter implements FriendAdapter.OnUIFriendClickListener, com.disney.wdpro.support.accessibility.e<UIFriend> {

    @NotNull
    private final FadeRecyclerViewType emptyListViewType;

    @Nullable
    private final FindAMatchAdapterListener findAMatchAdapterListener;

    @NotNull
    private List<? extends UIFriend> friendsWithPlans;

    @NotNull
    private List<? extends UIFriend> friendsWithoutPlans;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter$FindAMatchAdapterListener;", "", "onSelectedGuestChange", "", "friendItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface FindAMatchAdapterListener {
        void onSelectedGuestChange(@NotNull UIFriend friendItem);
    }

    public QRFindMatchAdapter(@Nullable FindAMatchAdapterListener findAMatchAdapterListener) {
        this.findAMatchAdapterListener = findAMatchAdapterListener;
        FadeRecyclerViewType fadeRecyclerViewType = new FadeRecyclerViewType(RecyclerViewConstants.VIEW_GENERIC_TYPE);
        this.emptyListViewType = fadeRecyclerViewType;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.friendsWithPlans = arrayListI;
        ArrayList arrayListI2 = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        this.friendsWithoutPlans = arrayListI2;
        GuestRadioSelectionAdapter guestRadioSelectionAdapter = new GuestRadioSelectionAdapter(this, true, true);
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        m1Var.k(RecyclerViewConstants.WITH_PLANS_SECTION, new GenericFadeLayoutAdapter(R.layout.item_find_a_match_with_plans_header));
        m1Var.k(RecyclerViewConstants.WITHOUT_PLANS_SECTION, new GenericFadeLayoutAdapter(R.layout.item_find_a_match_without_plans_header));
        m1Var.k(fadeRecyclerViewType.getViewType(), new GenericFadeLayoutAdapter(R.layout.item_empty_friend_list));
        m1Var.k(RecyclerViewConstants.MANAGE_FRIEND, new com.disney.wdpro.support.recyclerview.a(guestRadioSelectionAdapter, new GuestRadioSelectionAccessibilityAdapter(this, true, true)));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter.OnUIFriendClickListener
    public void onUIFriendClick(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        if (this.findAMatchAdapterListener != null) {
            friendItem.setSelected(true);
            this.findAMatchAdapterListener.onSelectedGuestChange((UIManagedFriend) friendItem);
        }
    }

    public final void setFriendsByPlans(@NotNull UIFriendsByPlans friendsByPlans) {
        Intrinsics.checkNotNullParameter(friendsByPlans, "friendsByPlans");
        this.friendsWithPlans = friendsByPlans.getFriendsWithPlans();
        this.friendsWithoutPlans = friendsByPlans.getFriendsWithoutPlans();
        clearItemsAndNotify();
        if (this.friendsWithPlans.isEmpty() && this.friendsWithoutPlans.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.emptyListViewType);
        } else {
            boolean z = (this.friendsWithPlans.isEmpty() || this.friendsWithoutPlans.isEmpty()) ? false : true;
            if (z) {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(new FadeRecyclerViewType(RecyclerViewConstants.WITH_PLANS_SECTION));
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.friendsWithPlans);
            if (z) {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(new FadeRecyclerViewType(RecyclerViewConstants.WITHOUT_PLANS_SECTION));
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.friendsWithoutPlans);
        }
        notifyItemRangeInserted(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    public int positionInGroup(@Nullable UIFriend item) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(item) + 1;
    }

    public int size(@Nullable UIFriend item) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.size();
    }
}
