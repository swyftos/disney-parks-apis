package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$drawable;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.adapter_items.AvatarRowItem;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.widget.CropCircleTransformation;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileAvatarRowDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000e\u000fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "onProfileAvatarRowClickListener", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "(Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;)V", "onBindViewHolder", "", "holder", "avatarRowItem", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "OnProfileAvatarRowClickListener", "ProfileLandingAvatarViewHolder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfileAvatarRowDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileAvatarRowDelegateAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class ProfileAvatarRowDelegateAdapter implements DelegateAdapter<ProfileLandingAvatarViewHolder, AvatarRowItem> {
    private final OnProfileAvatarRowClickListener onProfileAvatarRowClickListener;

    /* JADX INFO: compiled from: ProfileAvatarRowDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "", "onRowClicked", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnProfileAvatarRowClickListener {
        void onRowClicked();
    }

    public ProfileAvatarRowDelegateAdapter(OnProfileAvatarRowClickListener onProfileAvatarRowClickListener) {
        Intrinsics.checkNotNullParameter(onProfileAvatarRowClickListener, "onProfileAvatarRowClickListener");
        this.onProfileAvatarRowClickListener = onProfileAvatarRowClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ProfileLandingAvatarViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ProfileLandingAvatarViewHolder(this, parent);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c6  */
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ProfileLandingAvatarViewHolder holder, AvatarRowItem avatarRowItem) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(avatarRowItem, "avatarRowItem");
        String userFullName = avatarRowItem.getUserFullName();
        int i = (userFullName == null || userFullName.length() == 0) ? 4 : 0;
        Picasso.get().load(avatarRowItem.getAvatarURL()).placeholder(R$drawable.default_avatar).error(R$drawable.default_avatar).fit().transform(new CropCircleTransformation()).into(holder.getRowAvatarImageView());
        holder.getRowProfileNameTextView().setText(avatarRowItem.getUserFullName());
        ((RecyclerView.ViewHolder) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.ProfileAvatarRowDelegateAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileAvatarRowDelegateAdapter.onBindViewHolder$lambda$0(this.f$0, view);
            }
        });
        holder.getRowProfileNameTextView().setVisibility(i);
        if (!avatarRowItem.getIsShowChangeCharacterCTA()) {
            holder.getRowChangeCharacterTextView().setVisibility(8);
            ViewGroup.LayoutParams layoutParams = holder.getRowProfileNameTextView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(15, -1);
            holder.getRowProfileNameTextView().setLayoutParams(layoutParams2);
            holder.getRowProfileNameTextView().invalidate();
        } else {
            holder.getRowChangeCharacterTextView().setVisibility(i);
        }
        View view = ((RecyclerView.ViewHolder) holder).itemView;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        contentDescriptionBuilder.append(avatarRowItem.getUserFullNameContentDescription());
        String avatarName = avatarRowItem.getAvatarName();
        if (avatarName != null) {
            if (avatarName.length() <= 0) {
                avatarName = null;
            }
            if (avatarName == null || contentDescriptionBuilder.appendWithSeparator(avatarName) == null) {
                contentDescriptionBuilder.appendWithSeparator(R$string.profile_accessibility_default_avatar);
            }
        } else {
            contentDescriptionBuilder.appendWithSeparator(R$string.profile_accessibility_default_avatar);
        }
        contentDescriptionBuilder.appendWithSeparator(holder.getRowChangeCharacterTextView().getText().toString());
        contentDescriptionBuilder.append(R$string.accessibility_button_suffix);
        view.setContentDescription(contentDescriptionBuilder.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(ProfileAvatarRowDelegateAdapter profileAvatarRowDelegateAdapter, View view) {
        Intrinsics.checkNotNullParameter(profileAvatarRowDelegateAdapter, "this$0");
        profileAvatarRowDelegateAdapter.onProfileAvatarRowClickListener.onRowClicked();
    }

    /* JADX INFO: compiled from: ProfileAvatarRowDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/ImageView;", "rowAvatarImageView", "Landroid/widget/ImageView;", "getRowAvatarImageView", "()Landroid/widget/ImageView;", "setRowAvatarImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "rowProfileNameTextView", "Landroid/widget/TextView;", "getRowProfileNameTextView", "()Landroid/widget/TextView;", "setRowProfileNameTextView", "(Landroid/widget/TextView;)V", "rowChangeCharacterTextView", "getRowChangeCharacterTextView", "setRowChangeCharacterTextView", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ProfileLandingAvatarViewHolder extends RecyclerView.ViewHolder {
        private ImageView rowAvatarImageView;
        private TextView rowChangeCharacterTextView;
        private TextView rowProfileNameTextView;
        final /* synthetic */ ProfileAvatarRowDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileLandingAvatarViewHolder(ProfileAvatarRowDelegateAdapter profileAvatarRowDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.row_profile_landing_avatar, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = profileAvatarRowDelegateAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.iv_profile_landing_row_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "this.itemView.findViewBy…ofile_landing_row_avatar)");
            this.rowAvatarImageView = (ImageView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.iv_profile_landing_row_profile_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "this.itemView.findViewBy…landing_row_profile_name)");
            this.rowProfileNameTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.iv_profile_landing_row_change_character);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "this.itemView.findViewBy…ing_row_change_character)");
            this.rowChangeCharacterTextView = (TextView) viewFindViewById3;
        }

        public final ImageView getRowAvatarImageView() {
            return this.rowAvatarImageView;
        }

        public final TextView getRowProfileNameTextView() {
            return this.rowProfileNameTextView;
        }

        public final TextView getRowChangeCharacterTextView() {
            return this.rowChangeCharacterTextView;
        }
    }
}
