package com.disney.wdpro.family_and_friends_ui.adapter;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.FriendViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.QRCodeLinkingConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B#\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedFriendAdapter;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter;", "qrCodeLinkingConfig", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "provider", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "<init>", "(Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "onBindViewHolder", "", "holder", "friend", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManagedFriendAdapter<VH extends FriendViewHolder, T extends UIManagedFriend> extends FriendAdapter<VH, T> {

    @NotNull
    private final QRCodeLinkingConfig qrCodeLinkingConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedFriendAdapter(@NotNull QRCodeLinkingConfig qRCodeLinkingConfig, @Nullable FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        super(onUIFriendClickListener, accessibilityPositionAwareProvider);
        Intrinsics.checkNotNullParameter(qRCodeLinkingConfig, "qrCodeLinkingConfig");
        this.qrCodeLinkingConfig = qRCodeLinkingConfig;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter, com.disney.wdpro.family_and_friends_ui.adapter.PersonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T friend) {
        String strResolveGlueTextFromRes;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(friend, "friend");
        super.onBindViewHolder((FriendViewHolder) holder, friend);
        holder.getDescriptionTextView().setVisibility(0);
        TextView descriptionTextView = holder.getDescriptionTextView();
        if (friend.isInvitationPending()) {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]);
        } else if (friend.getIsManagedByMe()) {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]);
        } else {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by, String.valueOf(friend.getManagedBy()));
        }
        descriptionTextView.setText(strResolveGlueTextFromRes);
        if (this.qrCodeLinkingConfig.isQRCodeLinkingEnabled()) {
            if (friend.getIsQrCodeEligible()) {
                TextView qrCodeTextView = holder.getQrCodeTextView();
                if (qrCodeTextView != null) {
                    qrCodeTextView.setVisibility(0);
                    return;
                }
                return;
            }
            if (friend.hasChildSwid()) {
                holder.getDescriptionTextView().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_linked_disney_account, new String[0]));
                TextView playIconTextView = holder.getPlayIconTextView();
                if (playIconTextView != null) {
                    playIconTextView.setVisibility(0);
                }
            }
        }
    }
}
