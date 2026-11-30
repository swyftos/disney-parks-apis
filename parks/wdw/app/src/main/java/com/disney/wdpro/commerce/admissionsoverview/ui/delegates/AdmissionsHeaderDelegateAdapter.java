package com.disney.wdpro.commerce.admissionsoverview.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsHeaderOverviewItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.ImageUtil;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;)V", "AdmissionsHeaderViewHolder", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsHeaderDelegateAdapter implements c<AdmissionsHeaderViewHolder, AdmissionsHeaderOverviewItem> {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsHeaderDelegateAdapter$AdmissionsHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", CheckoutCouchbaseConstants.TITLE, "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "heroImage", "Landroid/widget/ImageView;", "getHeroImage", "()Landroid/widget/ImageView;", "", "heroImageAltTextDefault", "Ljava/lang/String;", "getHeroImageAltTextDefault", "()Ljava/lang/String;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AdmissionsHeaderViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView heroImage;

        @NotNull
        private final String heroImageAltTextDefault;

        @NotNull
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdmissionsHeaderViewHolder(@NotNull ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_admissions_overview_header, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_admissions_overview_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.admissions_overview_header_banner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.heroImage = (ImageView) viewFindViewById2;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.accessibility_image_alt_text_default);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.heroImageAltTextDefault = string;
        }

        @NotNull
        public final ImageView getHeroImage() {
            return this.heroImage;
        }

        @NotNull
        public final String getHeroImageAltTextDefault() {
            return this.heroImageAltTextDefault;
        }

        @NotNull
        public final TextView getTitle() {
            return this.title;
        }

        public final void setTitle(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.title = textView;
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public AdmissionsHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AdmissionsHeaderViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull AdmissionsHeaderViewHolder holder, @NotNull AdmissionsHeaderOverviewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageUtil.INSTANCE.loadImage(holder.getHeroImage(), item.getImageUrl());
        if (y.b(item.getTitle())) {
            holder.getTitle().setVisibility(8);
        } else {
            holder.getTitle().setVisibility(0);
            holder.getTitle().setText(item.getTitle());
        }
    }
}
