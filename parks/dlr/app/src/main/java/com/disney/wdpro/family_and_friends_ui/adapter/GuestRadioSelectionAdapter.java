package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.GuestRadioViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B%\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioSelectionAdapter;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "displayAge", "", "displayDescription", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;ZZ)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;", "onBindViewHolder", "", "holder", "friend", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "setManagedByMessage", "textView", "Landroid/widget/TextView;", "managedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestRadioSelectionAdapter<VH extends GuestRadioViewHolder, T extends UIFriend> extends FriendAdapter<VH, T> {
    private final boolean displayAge;
    private final boolean displayDescription;

    public /* synthetic */ GuestRadioSelectionAdapter(FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(onUIFriendClickListener, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    private final void setManagedByMessage(TextView textView, UIManagedFriend managedFriend) {
        if (managedFriend.isInvitationPending()) {
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]));
        } else if (managedFriend.getIsManagedByMe()) {
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]));
        } else {
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by, String.valueOf(managedFriend.getManagedBy())));
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public GuestRadioSelectionAdapter(@Nullable FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, boolean z, boolean z2) {
        super(R.layout.item_selected_guest_radio_button, onUIFriendClickListener);
        this.displayAge = z;
        this.displayDescription = z2;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new GuestRadioViewHolder(parent, getLayoutResId(), getOnUIFriendClickListener());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T friend) {
        String strResolveGlueTextFromRes;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(friend, "friend");
        super.onBindViewHolder(holder, (UIFriend) friend);
        holder.getRadioButtonAssociateWith().setChecked(friend.getIsSelected());
        int i = 0;
        if (friend.getIsLoggedUser()) {
            ((RecyclerView.g0) holder).itemView.setFocusableInTouchMode(false);
            ((RecyclerView.g0) holder).itemView.setClickable(true);
        }
        int age = friend.getAge();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        TextView ageTextView = holder.getAgeTextView();
        if (this.displayAge) {
            Intrinsics.checkNotNull(context);
            strResolveGlueTextFromRes = FriendUtils.getAgeText(context, age);
        } else if (age >= 10) {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_generic_adult, new String[0]);
        } else {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_generic_child, new String[0]);
        }
        ageTextView.setText(strResolveGlueTextFromRes);
        holder.getAgeTextView().setVisibility(0);
        TextView descriptionTextView = holder.getDescriptionTextView();
        if (this.displayDescription && (friend instanceof UIManagedFriend)) {
            setManagedByMessage(holder.getDescriptionTextView(), (UIManagedFriend) friend);
        } else {
            i = 8;
        }
        descriptionTextView.setVisibility(i);
    }
}
