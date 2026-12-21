package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleAndIconDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000e\u000fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "onClickListener", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "(Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "OnProfileLandingTextRowClickListener", "TitleAndIconViewHolder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TitleAndIconDelegateAdapter implements DelegateAdapter<TitleAndIconViewHolder, ProfileLandingRowItem> {
    private final OnProfileLandingTextRowClickListener onClickListener;

    /* JADX INFO: compiled from: TitleAndIconDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "", "onRowClicked", "", "profileLandingRow", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnProfileLandingTextRowClickListener {
        void onRowClicked(ProfileLandingRowItem profileLandingRow);
    }

    public TitleAndIconDelegateAdapter(OnProfileLandingTextRowClickListener onProfileLandingTextRowClickListener) {
        Intrinsics.checkNotNullParameter(onProfileLandingTextRowClickListener, "onClickListener");
        this.onClickListener = onProfileLandingTextRowClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public TitleAndIconViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TitleAndIconViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(TitleAndIconViewHolder holder, ProfileLandingRowItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setProfileLandingRowItem$profile_ui_release(item);
        holder.getRowHeaderTextView().setText(item.getTitleResourceId());
        holder.getRowIcon().setText(item.getIcon());
        holder.getRowIcon().setVisibility(item.getIsShowIcon() ? 0 : 8);
        Context context = ((RecyclerView.ViewHolder) holder).itemView.getContext();
        TextView rowHeaderTextView = holder.getRowHeaderTextView();
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        if (item.getActionType() == 3) {
            contentDescriptionBuilder.append(R$string.profile_accessibility_landing_item_open_prefix);
        } else {
            contentDescriptionBuilder.append(R$string.profile_accessibility_landing_item_edit_prefix);
        }
        contentDescriptionBuilder.append(context.getString(item.getTitleResourceId()));
        contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_button_suffix);
        rowHeaderTextView.setContentDescription(contentDescriptionBuilder.toString());
    }

    /* JADX INFO: compiled from: TitleAndIconDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$TitleAndIconViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/ViewGroup;", "(Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter;Landroid/view/ViewGroup;)V", "profileLandingRowItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "getProfileLandingRowItem$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "setProfileLandingRowItem$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;)V", "rowHeaderTextView", "Landroid/widget/TextView;", "getRowHeaderTextView$profile_ui_release", "()Landroid/widget/TextView;", "rowIcon", "getRowIcon$profile_ui_release", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class TitleAndIconViewHolder extends RecyclerView.ViewHolder {
        public ProfileLandingRowItem profileLandingRowItem;
        private final TextView rowHeaderTextView;
        private final TextView rowIcon;
        final /* synthetic */ TitleAndIconDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleAndIconViewHolder(final TitleAndIconDelegateAdapter titleAndIconDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.row_profile_text_and_icon, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = titleAndIconDelegateAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.tv_profile_landing_row_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "this.itemView.findViewBy…ofile_landing_row_header)");
            this.rowHeaderTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.iv_profile_landing_row_pencil_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "this.itemView.findViewBy…_landing_row_pencil_icon)");
            this.rowIcon = (TextView) viewFindViewById2;
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.TitleAndIconDelegateAdapter$TitleAndIconViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TitleAndIconDelegateAdapter.TitleAndIconViewHolder._init_$lambda$0(titleAndIconDelegateAdapter, this, view);
                }
            });
        }

        /* JADX INFO: renamed from: getRowHeaderTextView$profile_ui_release, reason: from getter */
        public final TextView getRowHeaderTextView() {
            return this.rowHeaderTextView;
        }

        /* JADX INFO: renamed from: getRowIcon$profile_ui_release, reason: from getter */
        public final TextView getRowIcon() {
            return this.rowIcon;
        }

        public final ProfileLandingRowItem getProfileLandingRowItem$profile_ui_release() {
            ProfileLandingRowItem profileLandingRowItem = this.profileLandingRowItem;
            if (profileLandingRowItem != null) {
                return profileLandingRowItem;
            }
            Intrinsics.throwUninitializedPropertyAccessException("profileLandingRowItem");
            return null;
        }

        public final void setProfileLandingRowItem$profile_ui_release(ProfileLandingRowItem profileLandingRowItem) {
            Intrinsics.checkNotNullParameter(profileLandingRowItem, "<set-?>");
            this.profileLandingRowItem = profileLandingRowItem;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(TitleAndIconDelegateAdapter titleAndIconDelegateAdapter, TitleAndIconViewHolder titleAndIconViewHolder, View view) {
            Intrinsics.checkNotNullParameter(titleAndIconDelegateAdapter, "this$0");
            Intrinsics.checkNotNullParameter(titleAndIconViewHolder, "this$1");
            titleAndIconDelegateAdapter.onClickListener.onRowClicked(titleAndIconViewHolder.getProfileLandingRowItem$profile_ui_release());
        }
    }
}
