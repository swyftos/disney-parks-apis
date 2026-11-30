package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.GuestViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u001b\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestSelectionAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestViewHolder;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "T", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "provider", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "friend", "Lcom/disney/wdpro/support/accessibility/d;", "getGuestContentDescription", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)Lcom/disney/wdpro/support/accessibility/d;", "", "isSelected", "", "getFriendStatus", "(Z)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestViewHolder;", "holder", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class GuestSelectionAdapter<VH extends GuestViewHolder, T extends UIFriend> extends FriendAdapter<VH, T> {
    public GuestSelectionAdapter(@Nullable FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        super(R.layout.item_selected_guest_check_box, accessibilityPositionAwareProvider, onUIFriendClickListener);
    }

    private final String getFriendStatus(boolean isSelected) {
        return isSelected ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accessibility_checked_checkbox, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accessibility_unchecked_checkbox, new String[0]);
    }

    private final com.disney.wdpro.support.accessibility.d getGuestContentDescription(T friend) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.m(friend.getFullName());
        if (friend.getAge() == 0) {
            dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_age_infant, new String[0]));
        } else if (friend.getAge() >= 18) {
            dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_age_18, new String[0]));
        } else {
            dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_age, String.valueOf(friend.getAge())));
        }
        if (friend instanceof UIManagedFriend) {
            if (friend.isInvitationPending()) {
                dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]));
            } else {
                UIManagedFriend uIManagedFriend = (UIManagedFriend) friend;
                if (uIManagedFriend.getIsManagedByMe()) {
                    dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]));
                } else {
                    Context context = getContext();
                    int i = R.array.fnf_friend_item_managed_by;
                    String managedBy = uIManagedFriend.getManagedBy();
                    if (managedBy == null) {
                        managedBy = "";
                    }
                    dVar.m(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, managedBy));
                }
            }
        }
        dVar.m(getFriendStatus(friend.getIsSelected()));
        return dVar;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new GuestViewHolder(parent, getLayoutResId(), getOnUIFriendClickListener());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T friend) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(friend, "friend");
        super.onBindViewHolder(holder, (UIFriend) friend);
        holder.getCheckBoxConnectWith().setChecked(friend.getIsSelected());
        ((RecyclerView.g0) holder).itemView.setContentDescription(getGuestContentDescription(friend).toString());
    }
}
