package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.AffiliationItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "AffiliationItemViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AffiliationRowDelegateAdapter implements com.disney.wdpro.commons.adapter.c<AffiliationItemViewHolder, MembershipsAndPassesItem> {

    @NotNull
    private final LayoutInflater inflater;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter$AffiliationItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "view", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/AffiliationRowDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/ImageView;", "avatarIcon", "Landroid/widget/ImageView;", "getAvatarIcon", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "userName", "Landroid/widget/TextView;", "getUserName", "()Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "affiliationContainer", "Landroid/widget/LinearLayout;", "getAffiliationContainer", "()Landroid/widget/LinearLayout;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AffiliationItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout affiliationContainer;

        @NotNull
        private final ImageView avatarIcon;
        final /* synthetic */ AffiliationRowDelegateAdapter this$0;

        @NotNull
        private final TextView userName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AffiliationItemViewHolder(@NotNull AffiliationRowDelegateAdapter affiliationRowDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_avatar_and_affiliation, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "view");
            this.this$0 = affiliationRowDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_memberships_and_passes_user_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.avatarIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_memberships_and_passes_user_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.userName = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_affiliation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.affiliationContainer = (LinearLayout) viewFindViewById3;
        }

        @NotNull
        public final LinearLayout getAffiliationContainer() {
            return this.affiliationContainer;
        }

        @NotNull
        public final ImageView getAvatarIcon() {
            return this.avatarIcon;
        }

        @NotNull
        public final TextView getUserName() {
            return this.userName;
        }
    }

    public AffiliationRowDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflater = (LayoutInflater) systemService;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public AffiliationItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AffiliationItemViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull AffiliationItemViewHolder holder, @NotNull MembershipsAndPassesItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Picasso.get().load(item.getAvatarURL()).placeholder(R.drawable.default_avatar).error(R.drawable.default_avatar).fit().transform(new com.disney.wdpro.support.widget.b()).into(holder.getAvatarIcon());
        holder.getUserName().setText(item.getUserFullName());
        holder.getAffiliationContainer().removeAllViews();
        for (AffiliationItem affiliationItem : item.getListAffiliations()) {
            View viewInflate = this.inflater.inflate(R.layout.row_affiliation_item, (ViewGroup) holder.getAffiliationContainer(), false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_profile_affiliation_icon);
            if (imageView != null) {
                ProfileUIViewUtils.setImageDrawable(imageView, affiliationItem.getResourceIconId());
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.iv_profile_affiliation_title);
            if (textView != null) {
                textView.setText(affiliationItem.getTitle());
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.iv_profile_affiliation_description);
            if (textView2 != null) {
                ProfileUIViewUtils.setText(textView2, affiliationItem.getDescription());
            }
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.iv_profile_affiliation_sub_description);
            if (textView3 != null) {
                ProfileUIViewUtils.setText(textView3, affiliationItem.getSubDescription());
            }
            holder.getAffiliationContainer().addView(viewInflate);
        }
    }
}
