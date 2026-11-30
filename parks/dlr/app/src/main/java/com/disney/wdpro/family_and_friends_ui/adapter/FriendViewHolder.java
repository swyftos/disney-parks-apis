package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "layoutResId", "", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "<init>", "(Landroid/view/ViewGroup;ILcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;)V", "friendItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "getFriendItem", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "setFriendItem", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FriendViewHolder extends PersonViewHolder {
    public UIFriend friendItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendViewHolder(@NotNull ViewGroup viewGroup, int i, @Nullable final FriendAdapter.OnUIFriendClickListener onUIFriendClickListener) {
        super(viewGroup, i);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendViewHolder._init_$lambda$0(onUIFriendClickListener, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, FriendViewHolder friendViewHolder, View view) {
        if (onUIFriendClickListener != null) {
            onUIFriendClickListener.onUIFriendClick(friendViewHolder.getFriendItem());
        }
    }

    @NotNull
    public final UIFriend getFriendItem() {
        UIFriend uIFriend = this.friendItem;
        if (uIFriend != null) {
            return uIFriend;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendItem");
        return null;
    }

    public final void setFriendItem(@NotNull UIFriend uIFriend) {
        Intrinsics.checkNotNullParameter(uIFriend, "<set-?>");
        this.friendItem = uIFriend;
    }
}
