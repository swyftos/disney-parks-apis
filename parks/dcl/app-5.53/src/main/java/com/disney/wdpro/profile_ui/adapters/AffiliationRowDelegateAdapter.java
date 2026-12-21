package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$drawable;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.model.adapter_items.AffiliationItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.disney.wdpro.support.widget.CropCircleTransformation;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AffiliationRowDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0014\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "inflater", "Landroid/view/LayoutInflater;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "AffiliationItemViewHolder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AffiliationRowDelegateAdapter implements DelegateAdapter<AffiliationItemViewHolder, MembershipsAndPassesItem> {
    private final LayoutInflater inflater;

    public AffiliationRowDelegateAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflater = (LayoutInflater) systemService;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public AffiliationItemViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AffiliationItemViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(AffiliationItemViewHolder holder, MembershipsAndPassesItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Picasso.get().load(item.getAvatarURL()).placeholder(R$drawable.default_avatar).error(R$drawable.default_avatar).fit().transform(new CropCircleTransformation()).into(holder.getAvatarIcon());
        holder.getUserName().setText(item.getUserFullName());
        holder.getAffiliationContainer().removeAllViews();
        for (AffiliationItem affiliationItem : item.getListAffiliations()) {
            View viewInflate = this.inflater.inflate(R$layout.row_affiliation_item, (ViewGroup) holder.getAffiliationContainer(), false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_profile_affiliation_icon);
            if (imageView != null) {
                Intrinsics.checkNotNullExpressionValue(imageView, "findViewById<ImageView>(…profile_affiliation_icon)");
                ProfileUIViewUtils.setImageDrawable(imageView, affiliationItem.getResourceIconId());
            }
            TextView textView = (TextView) viewInflate.findViewById(R$id.iv_profile_affiliation_title);
            if (textView != null) {
                textView.setText(affiliationItem.getTitle());
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.iv_profile_affiliation_description);
            if (textView2 != null) {
                Intrinsics.checkNotNullExpressionValue(textView2, "findViewById<TextView>(R…_affiliation_description)");
                ProfileUIViewUtils.setText(textView2, affiliationItem.getDescription());
            }
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.iv_profile_affiliation_sub_description);
            if (textView3 != null) {
                Intrinsics.checkNotNullExpressionValue(textView3, "findViewById<TextView>(R…iliation_sub_description)");
                ProfileUIViewUtils.setText(textView3, affiliationItem.getSubDescription());
            }
            holder.getAffiliationContainer().addView(viewInflate);
        }
    }

    /* JADX INFO: compiled from: AffiliationRowDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/ViewGroup;", "(Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter;Landroid/view/ViewGroup;)V", "affiliationContainer", "Landroid/widget/LinearLayout;", "getAffiliationContainer", "()Landroid/widget/LinearLayout;", "avatarIcon", "Landroid/widget/ImageView;", "getAvatarIcon", "()Landroid/widget/ImageView;", "userName", "Landroid/widget/TextView;", "getUserName", "()Landroid/widget/TextView;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class AffiliationItemViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout affiliationContainer;
        private final ImageView avatarIcon;
        final /* synthetic */ AffiliationRowDelegateAdapter this$0;
        private final TextView userName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AffiliationItemViewHolder(AffiliationRowDelegateAdapter affiliationRowDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.row_avatar_and_affiliation, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "view");
            this.this$0 = affiliationRowDelegateAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.iv_memberships_and_passes_user_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.…s_and_passes_user_avatar)");
            this.avatarIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.tv_memberships_and_passes_user_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.…ips_and_passes_user_name)");
            this.userName = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.container_affiliation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.container_affiliation)");
            this.affiliationContainer = (LinearLayout) viewFindViewById3;
        }

        public final ImageView getAvatarIcon() {
            return this.avatarIcon;
        }

        public final TextView getUserName() {
            return this.userName;
        }

        public final LinearLayout getAffiliationContainer() {
            return this.affiliationContainer;
        }
    }
}
