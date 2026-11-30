package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.View;
import androidx.collection.m1;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FadeBaseRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.accessibility.adapters.GuestRadioSelectionAccessibilityAdapter;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0002#$B7\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR(\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnGuestSelectionListener;", "onGuestSelectionListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnAddGuestItemClickListener;", "onAddGuestClickListener", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "guestIds", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnGuestSelectionListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnAddGuestItemClickListener;Ljava/util/ArrayList;)V", "", "friendsAndUserList", "", "setFriendsAndUser", "(Ljava/util/List;)V", "friendItem", "onUIFriendClick", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "item", "", "positionInGroup", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)I", "size", "Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnGuestSelectionListener;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "addAGuestViewType", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "titleLineViewType", "Ljava/util/List;", "OnGuestSelectionListener", "OnAddGuestItemClickListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAssignTicketAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssignTicketAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n774#2:82\n865#2,2:83\n*S KotlinDebug\n*F\n+ 1 AssignTicketAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter\n*L\n55#1:82\n55#1:83,2\n*E\n"})
public final class AssignTicketAdapter extends FadeBaseRecyclerViewAdapter implements FriendAdapter.OnUIFriendClickListener, com.disney.wdpro.support.accessibility.e<UIFriend> {

    @NotNull
    private final FadeRecyclerViewType addAGuestViewType;

    @NotNull
    private List<? extends UIFriend> friendsAndUserList;

    @Nullable
    private final ArrayList<String> guestIds;

    @Nullable
    private final OnGuestSelectionListener onGuestSelectionListener;

    @NotNull
    private final FadeRecyclerViewType titleLineViewType;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnAddGuestItemClickListener;", "", "onAddGuestItemClick", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAddGuestItemClickListener {
        void onAddGuestItemClick();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/AssignTicketAdapter$OnGuestSelectionListener;", "", "onSelectedGuestChange", "", "friendItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnGuestSelectionListener {
        void onSelectedGuestChange(@NotNull UIFriend friendItem);
    }

    public AssignTicketAdapter(@Nullable OnGuestSelectionListener onGuestSelectionListener, @Nullable final OnAddGuestItemClickListener onAddGuestItemClickListener, @Nullable ArrayList<String> arrayList) {
        this.onGuestSelectionListener = onGuestSelectionListener;
        this.guestIds = arrayList;
        FadeRecyclerViewType fadeRecyclerViewType = new FadeRecyclerViewType(RecyclerViewConstants.ADD_GUEST_VIEW_TYPE);
        this.addAGuestViewType = fadeRecyclerViewType;
        FadeRecyclerViewType fadeRecyclerViewType2 = new FadeRecyclerViewType(RecyclerViewConstants.VIEW_GENERIC_TYPE);
        this.titleLineViewType = fadeRecyclerViewType2;
        this.friendsAndUserList = CollectionsKt.emptyList();
        GuestRadioSelectionAdapter guestRadioSelectionAdapter = new GuestRadioSelectionAdapter(this, false, false, 6, null);
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        m1Var.k(fadeRecyclerViewType2.getViewType(), new GenericFadeLayoutAdapter(R.layout.item_assign_ticket_header));
        if (arrayList == null || arrayList.isEmpty()) {
            m1Var.k(fadeRecyclerViewType.getViewType(), new GenericFadeLayoutAdapter(R.layout.item_add_guest_with_top_line, new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AssignTicketAdapter.b0(onAddGuestItemClickListener, view);
                }
            }));
        }
        int i = 6;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        boolean z2 = false;
        m1Var.k(RecyclerViewConstants.FRIEND, new com.disney.wdpro.support.recyclerview.a(guestRadioSelectionAdapter, new GuestRadioSelectionAccessibilityAdapter(this, z, z2, i, defaultConstructorMarker)));
        m1Var.k(RecyclerViewConstants.MANAGE_FRIEND, new com.disney.wdpro.support.recyclerview.a(guestRadioSelectionAdapter, new GuestRadioSelectionAccessibilityAdapter(this, z, z2, i, defaultConstructorMarker)));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
    }

    public static void b0(OnAddGuestItemClickListener onAddGuestItemClickListener, View view) {
        if (onAddGuestItemClickListener != null) {
            onAddGuestItemClickListener.onAddGuestItemClick();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter.OnUIFriendClickListener
    public void onUIFriendClick(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        OnGuestSelectionListener onGuestSelectionListener = this.onGuestSelectionListener;
        if (onGuestSelectionListener != null) {
            onGuestSelectionListener.onSelectedGuestChange(friendItem);
        }
    }

    public final void setFriendsAndUser(@NotNull List<? extends UIFriend> friendsAndUserList) {
        Intrinsics.checkNotNullParameter(friendsAndUserList, "friendsAndUserList");
        ArrayList<String> arrayList = this.guestIds;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : friendsAndUserList) {
                if (CollectionsKt.contains(this.guestIds, ((UIFriend) obj).getXid())) {
                    arrayList2.add(obj);
                }
            }
            friendsAndUserList = arrayList2;
        }
        this.friendsAndUserList = friendsAndUserList;
        clearItemsAndNotify();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.titleLineViewType);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(this.friendsAndUserList);
        ArrayList<String> arrayList3 = this.guestIds;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(this.addAGuestViewType);
        }
        notifyItemRangeInserted(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    public int positionInGroup(@NotNull UIFriend item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.friendsAndUserList.indexOf(item) + 1;
    }

    public int size(@NotNull UIFriend item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.friendsAndUserList.size();
    }
}
