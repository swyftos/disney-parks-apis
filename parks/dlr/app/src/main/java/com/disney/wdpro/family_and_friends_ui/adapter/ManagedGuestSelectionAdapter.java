package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.GuestViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestSelectionAdapter;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestViewHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestSelectionAdapter;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "provider", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "onBindViewHolder", "", "holder", "friend", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManagedGuestSelectionAdapter<VH extends GuestViewHolder, T extends UIManagedFriend> extends GuestSelectionAdapter<VH, T> {
    public ManagedGuestSelectionAdapter(@Nullable FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        super(onUIFriendClickListener, accessibilityPositionAwareProvider);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.GuestSelectionAdapter, com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.GuestSelectionAdapter, com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T friend) {
        String strResolveGlueTextFromRes;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(friend, "friend");
        super.onBindViewHolder((GuestViewHolder) holder, friend);
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        TextView descriptionTextView = holder.getDescriptionTextView();
        descriptionTextView.setVisibility(0);
        if (friend.isInvitationPending()) {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_pending_invite, new String[0]);
        } else {
            strResolveGlueTextFromRes = friend.getIsManagedByMe() ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_managed_by_me, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_managed_by, String.valueOf(friend.getManagedBy()));
        }
        descriptionTextView.setText(strResolveGlueTextFromRes);
    }
}
