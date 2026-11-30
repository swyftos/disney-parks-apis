package com.disney.wdpro.commerce.admissionsoverview.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsOverviewFooterItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.ImageUtil;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionsFooterViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsOverviewFooterItem;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionOverviewBottomBannerListener;", "listener", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionOverviewBottomBannerListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionsFooterViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionsFooterViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsOverviewFooterItem;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionOverviewBottomBannerListener;", "Companion", "AdmissionsFooterViewHolder", "AdmissionOverviewBottomBannerListener", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewBottomBannerDelegateAdapter implements c<AdmissionsFooterViewHolder, AdmissionsOverviewFooterItem> {

    @NotNull
    public static final String KEY_PRODUCT_TYPE = "product_type";

    @Nullable
    private final AdmissionOverviewBottomBannerListener listener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&J$\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionOverviewBottomBannerListener;", "", "onAdmissionBottomBannerSelected", "", "link", "", "bannerAdPromoTitle", "onViewExternalLink", CheckoutCouchbaseConstants.TITLE, "isCTA", "", "onViewDeepLink", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AdmissionOverviewBottomBannerListener {
        void onAdmissionBottomBannerSelected(@Nullable String link, @Nullable String bannerAdPromoTitle);

        void onViewDeepLink(@Nullable String link, @Nullable String title, boolean isCTA);

        void onViewExternalLink(@Nullable String link, @Nullable String title, boolean isCTA);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter$AdmissionsFooterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View$OnClickListener;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionsOverviewBottomBannerDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "bottomBannerImage", "Landroid/widget/ImageView;", "getBottomBannerImage", "()Landroid/widget/ImageView;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AdmissionsFooterViewHolder extends RecyclerView.g0 implements View.OnClickListener {

        @NotNull
        private final ImageView bottomBannerImage;
        final /* synthetic */ AdmissionsOverviewBottomBannerDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdmissionsFooterViewHolder(@NotNull AdmissionsOverviewBottomBannerDelegateAdapter admissionsOverviewBottomBannerDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_admissions_overview_footer, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = admissionsOverviewBottomBannerDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.admissions_overview_footer_banner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            this.bottomBannerImage = imageView;
            imageView.setOnClickListener(this);
        }

        @NotNull
        public final ImageView getBottomBannerImage() {
            return this.bottomBannerImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (this.this$0.listener != null) {
                Object tag = ((RecyclerView.g0) this).itemView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionsOverviewFooterItem");
                AdmissionsOverviewFooterItem admissionsOverviewFooterItem = (AdmissionsOverviewFooterItem) tag;
                String title = admissionsOverviewFooterItem.getTitle();
                String link = admissionsOverviewFooterItem.getLink();
                if (y.b(title)) {
                    title = admissionsOverviewFooterItem.getAlternateText();
                }
                Intrinsics.checkNotNull(link);
                if (StringsKt.startsWith$default(link, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) && URLUtil.isValidUrl(link)) {
                    this.this$0.listener.onViewExternalLink(link, title, false);
                } else if (StringsKt.startsWith$default(link, "mdx", false, 2, (Object) null) || StringsKt.startsWith$default(link, "dlr", false, 2, (Object) null)) {
                    this.this$0.listener.onViewDeepLink(link, title, false);
                } else {
                    this.this$0.listener.onAdmissionBottomBannerSelected(link, title);
                }
            }
        }
    }

    public AdmissionsOverviewBottomBannerDelegateAdapter(@Nullable AdmissionOverviewBottomBannerListener admissionOverviewBottomBannerListener) {
        this.listener = admissionOverviewBottomBannerListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public AdmissionsFooterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AdmissionsFooterViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull AdmissionsFooterViewHolder holder, @NotNull AdmissionsOverviewFooterItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageUtil.INSTANCE.loadImage(holder.getBottomBannerImage(), item.getImageUrl());
        ((RecyclerView.g0) holder).itemView.setTag(item);
        if (com.disney.wdpro.support.util.b.u(((RecyclerView.g0) holder).itemView.getContext()).w()) {
            com.disney.wdpro.support.util.b.h(holder.getBottomBannerImage(), y.b(item.getAlternateText()) ? ((RecyclerView.g0) holder).itemView.getContext().getString(R.string.accessibility_image_alt_text_default) : item.getAlternateText());
        }
    }
}
