package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "onClickListener", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;)V", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "OnProfileLandingTextRowClickListener", "TitleAndIconViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TitleAndIconDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TitleAndIconViewHolder, ProfileLandingRowItem> {

    @NotNull
    private final OnProfileLandingTextRowClickListener onClickListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "", "onRowClicked", "", "profileLandingRow", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnProfileLandingTextRowClickListener {
        void onRowClicked(@Nullable ProfileLandingRowItem profileLandingRow);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "rowHeaderTextView", "Landroid/widget/TextView;", "getRowHeaderTextView$profile_ui_release", "()Landroid/widget/TextView;", "rowIcon", "getRowIcon$profile_ui_release", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "profileLandingRowItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "getProfileLandingRowItem$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "setProfileLandingRowItem$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TitleAndIconViewHolder extends RecyclerView.g0 {
        public ProfileLandingRowItem profileLandingRowItem;

        @NotNull
        private final TextView rowHeaderTextView;

        @NotNull
        private final TextView rowIcon;
        final /* synthetic */ TitleAndIconDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleAndIconViewHolder(@NotNull final TitleAndIconDelegateAdapter titleAndIconDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_profile_text_and_icon, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = titleAndIconDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_profile_landing_row_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.rowHeaderTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_profile_landing_row_pencil_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.rowIcon = (TextView) viewFindViewById2;
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TitleAndIconDelegateAdapter.TitleAndIconViewHolder._init_$lambda$0(titleAndIconDelegateAdapter, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(TitleAndIconDelegateAdapter titleAndIconDelegateAdapter, TitleAndIconViewHolder titleAndIconViewHolder, View view) {
            titleAndIconDelegateAdapter.onClickListener.onRowClicked(titleAndIconViewHolder.getProfileLandingRowItem$profile_ui_release());
        }

        @NotNull
        public final ProfileLandingRowItem getProfileLandingRowItem$profile_ui_release() {
            ProfileLandingRowItem profileLandingRowItem = this.profileLandingRowItem;
            if (profileLandingRowItem != null) {
                return profileLandingRowItem;
            }
            Intrinsics.throwUninitializedPropertyAccessException("profileLandingRowItem");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: getRowHeaderTextView$profile_ui_release, reason: from getter */
        public final TextView getRowHeaderTextView() {
            return this.rowHeaderTextView;
        }

        @NotNull
        /* JADX INFO: renamed from: getRowIcon$profile_ui_release, reason: from getter */
        public final TextView getRowIcon() {
            return this.rowIcon;
        }

        public final void setProfileLandingRowItem$profile_ui_release(@NotNull ProfileLandingRowItem profileLandingRowItem) {
            Intrinsics.checkNotNullParameter(profileLandingRowItem, "<set-?>");
            this.profileLandingRowItem = profileLandingRowItem;
        }
    }

    public TitleAndIconDelegateAdapter(@NotNull OnProfileLandingTextRowClickListener onProfileLandingTextRowClickListener) {
        Intrinsics.checkNotNullParameter(onProfileLandingTextRowClickListener, "onClickListener");
        this.onClickListener = onProfileLandingTextRowClickListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TitleAndIconViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TitleAndIconViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TitleAndIconViewHolder holder, @NotNull ProfileLandingRowItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.setProfileLandingRowItem$profile_ui_release(item);
        holder.getRowHeaderTextView().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, item.getTitleResourceId(), new String[0]));
        holder.getRowIcon().setText(item.getIcon());
        holder.getRowIcon().setVisibility(item.isShowIcon() ? 0 : 8);
        TextView rowHeaderTextView = holder.getRowHeaderTextView();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        if (item.getActionType() == 3) {
            dVar.a(R.string.profile_accessibility_landing_item_open_prefix);
        } else {
            dVar.a(R.string.profile_accessibility_landing_item_edit_prefix);
        }
        dVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, item.getTitleResourceId(), new String[0]));
        dVar.k(R.string.accessibility_button_suffix);
        rowHeaderTextView.setContentDescription(dVar.toString());
    }
}
