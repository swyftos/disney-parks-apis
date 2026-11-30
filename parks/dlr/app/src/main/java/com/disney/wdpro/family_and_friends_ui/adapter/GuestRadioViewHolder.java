package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "layoutResId", "", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "<init>", "(Landroid/view/ViewGroup;ILcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;)V", "radioButtonAssociateWith", "Landroid/widget/RadioButton;", "getRadioButtonAssociateWith", "()Landroid/widget/RadioButton;", "setRadioButtonAssociateWith", "(Landroid/widget/RadioButton;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestRadioViewHolder extends FriendViewHolder {

    @NotNull
    private RadioButton radioButtonAssociateWith;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestRadioViewHolder(@NotNull ViewGroup viewGroup, int i, @Nullable final FriendAdapter.OnUIFriendClickListener onUIFriendClickListener) {
        super(viewGroup, i, onUIFriendClickListener);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.radio_select_guest_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RadioButton radioButton = (RadioButton) viewFindViewById;
        this.radioButtonAssociateWith = radioButton;
        radioButton.setOnCheckedChangeListener(null);
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuestRadioViewHolder._init_$lambda$0(this.a, onUIFriendClickListener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(GuestRadioViewHolder guestRadioViewHolder, FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, View view) {
        if (guestRadioViewHolder.getFriendItem().getIsSelected()) {
            return;
        }
        guestRadioViewHolder.getFriendItem().setSelected(true);
        if (onUIFriendClickListener != null) {
            onUIFriendClickListener.onUIFriendClick(guestRadioViewHolder.getFriendItem());
        }
    }

    @NotNull
    public final RadioButton getRadioButtonAssociateWith() {
        return this.radioButtonAssociateWith;
    }

    public final void setRadioButtonAssociateWith(@NotNull RadioButton radioButton) {
        Intrinsics.checkNotNullParameter(radioButton, "<set-?>");
        this.radioButtonAssociateWith = radioButton;
    }
}
