package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.AvatarRowItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "onProfileAvatarRowClickListener", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;", "holder", "avatarRowItem", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;)V", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "ProfileLandingAvatarViewHolder", "OnProfileAvatarRowClickListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileAvatarRowDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileAvatarRowDelegateAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
public final class ProfileAvatarRowDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ProfileLandingAvatarViewHolder, AvatarRowItem> {

    @NotNull
    private final OnProfileAvatarRowClickListener onProfileAvatarRowClickListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "", "onRowClicked", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnProfileAvatarRowClickListener {
        void onRowClicked();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$ProfileLandingAvatarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/ImageView;", "rowAvatarImageView", "Landroid/widget/ImageView;", "getRowAvatarImageView", "()Landroid/widget/ImageView;", "setRowAvatarImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "rowProfileNameTextView", "Landroid/widget/TextView;", "getRowProfileNameTextView", "()Landroid/widget/TextView;", "setRowProfileNameTextView", "(Landroid/widget/TextView;)V", "rowChangeCharacterTextView", "getRowChangeCharacterTextView", "setRowChangeCharacterTextView", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ProfileLandingAvatarViewHolder extends RecyclerView.g0 {

        @NotNull
        private ImageView rowAvatarImageView;

        @NotNull
        private TextView rowChangeCharacterTextView;

        @NotNull
        private TextView rowProfileNameTextView;
        final /* synthetic */ ProfileAvatarRowDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileLandingAvatarViewHolder(@NotNull ProfileAvatarRowDelegateAdapter profileAvatarRowDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_profile_landing_avatar, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = profileAvatarRowDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_profile_landing_row_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.rowAvatarImageView = (ImageView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_profile_landing_row_profile_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.rowProfileNameTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_profile_landing_row_change_character);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.rowChangeCharacterTextView = (TextView) viewFindViewById3;
        }

        @NotNull
        public final ImageView getRowAvatarImageView() {
            return this.rowAvatarImageView;
        }

        @NotNull
        public final TextView getRowChangeCharacterTextView() {
            return this.rowChangeCharacterTextView;
        }

        @NotNull
        public final TextView getRowProfileNameTextView() {
            return this.rowProfileNameTextView;
        }

        public final void setRowAvatarImageView(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.rowAvatarImageView = imageView;
        }

        public final void setRowChangeCharacterTextView(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.rowChangeCharacterTextView = textView;
        }

        public final void setRowProfileNameTextView(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.rowProfileNameTextView = textView;
        }
    }

    public ProfileAvatarRowDelegateAdapter(@NotNull OnProfileAvatarRowClickListener onProfileAvatarRowClickListener) {
        Intrinsics.checkNotNullParameter(onProfileAvatarRowClickListener, "onProfileAvatarRowClickListener");
        this.onProfileAvatarRowClickListener = onProfileAvatarRowClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(ProfileAvatarRowDelegateAdapter profileAvatarRowDelegateAdapter, View view) {
        profileAvatarRowDelegateAdapter.onProfileAvatarRowClickListener.onRowClicked();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProfileLandingAvatarViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ProfileLandingAvatarViewHolder(this, parent);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00da  */
    public void onBindViewHolder(@NotNull ProfileLandingAvatarViewHolder holder, @NotNull AvatarRowItem avatarRowItem) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(avatarRowItem, "avatarRowItem");
        String userFullName = avatarRowItem.getUserFullName();
        int i = (userFullName == null || userFullName.length() == 0) ? 4 : 0;
        Picasso.get().load(avatarRowItem.getAvatarURL()).placeholder(R.drawable.default_avatar).error(R.drawable.default_avatar).fit().transform(new com.disney.wdpro.support.widget.b()).into(holder.getRowAvatarImageView());
        holder.getRowProfileNameTextView().setText(avatarRowItem.getUserFullName());
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileAvatarRowDelegateAdapter.onBindViewHolder$lambda$0(this.a, view);
            }
        });
        holder.getRowProfileNameTextView().setVisibility(i);
        holder.getRowChangeCharacterTextView().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) holder).itemView.getContext(), R.array.profile_row_change_character, new String[0]));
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
        View view = ((RecyclerView.g0) holder).itemView;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        dVar.f(avatarRowItem.getUserFullNameContentDescription());
        String avatarName = avatarRowItem.getAvatarName();
        if (avatarName != null) {
            if (avatarName.length() <= 0) {
                avatarName = null;
            }
            if (avatarName == null || dVar.m(avatarName) == null) {
                dVar.k(R.string.profile_accessibility_default_avatar);
            }
        } else {
            dVar.k(R.string.profile_accessibility_default_avatar);
        }
        dVar.m(holder.getRowChangeCharacterTextView().getText().toString());
        dVar.a(R.string.accessibility_button_suffix);
        view.setContentDescription(dVar.toString());
    }
}
