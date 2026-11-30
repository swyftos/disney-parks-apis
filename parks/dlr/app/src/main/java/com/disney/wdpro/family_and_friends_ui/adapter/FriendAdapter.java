package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.FriendViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005:\u0001$B\u001f\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000fB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u0010B%\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u0011J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAdapter;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "provider", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "layoutResId", "", "onClickListener", "(ILcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;)V", "(ILcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "(ILcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;)V", "getOnUIFriendClickListener", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "setOnUIFriendClickListener", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;", "onBindViewHolder", "", "holder", "friend", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "loadAvatar", "imageView", "Landroid/widget/ImageView;", "person", "(Landroid/widget/ImageView;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "OnUIFriendClickListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FriendAdapter<VH extends FriendViewHolder, T extends UIFriend> extends PersonAdapter<VH, T> {

    @Nullable
    private OnUIFriendClickListener onUIFriendClickListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "", "onUIFriendClick", "", "friendItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnUIFriendClickListener {
        void onUIFriendClick(@NotNull UIFriend friendItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FriendAdapter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    protected final OnUIFriendClickListener getOnUIFriendClickListener() {
        return this.onUIFriendClickListener;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    protected final void setOnUIFriendClickListener(@Nullable OnUIFriendClickListener onUIFriendClickListener) {
        this.onUIFriendClickListener = onUIFriendClickListener;
    }

    public FriendAdapter(@Nullable OnUIFriendClickListener onUIFriendClickListener, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        super(accessibilityPositionAwareProvider);
        this.onUIFriendClickListener = onUIFriendClickListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void loadAvatar(@NotNull ImageView imageView, @NotNull T person) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(person, "person");
        if (person.isInvitationPending()) {
            loadAvatar(imageView, null, R.drawable.ic_guest_pending_invite);
        } else {
            super.loadAvatar(imageView, person);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new FriendViewHolder(parent, getLayoutResId(), this.onUIFriendClickListener);
    }

    public /* synthetic */ FriendAdapter(OnUIFriendClickListener onUIFriendClickListener, AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : onUIFriendClickListener, (i & 2) != 0 ? null : accessibilityPositionAwareProvider);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T friend) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(friend, "friend");
        super.onBindViewHolder(holder, friend);
        holder.getFullNameTextView().setContentDescription(FriendUtils.getGuestFullNameForAccessibility(getContext(), friend));
        holder.setFriendItem(friend);
        TextView ageTextView = holder.getAgeTextView();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ageTextView.setText(FriendUtils.getAgeText(context, friend.getAge()));
        holder.getAgeTextView().setVisibility(0);
        if (friend.isInvitationPending()) {
            holder.getDescriptionTextView().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]));
            holder.getDescriptionTextView().setVisibility(0);
        } else {
            holder.getDescriptionTextView().setVisibility(8);
        }
    }

    public FriendAdapter(int i, @Nullable OnUIFriendClickListener onUIFriendClickListener) {
        this(onUIFriendClickListener, (AccessibilityUtils.AccessibilityPositionAwareProvider) null);
        setLayoutResId(i);
    }

    public FriendAdapter(int i, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        this((OnUIFriendClickListener) null, accessibilityPositionAwareProvider);
        setLayoutResId(i);
    }

    public FriendAdapter(int i, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider, @Nullable OnUIFriendClickListener onUIFriendClickListener) {
        this(onUIFriendClickListener, accessibilityPositionAwareProvider);
        setLayoutResId(i);
    }
}
