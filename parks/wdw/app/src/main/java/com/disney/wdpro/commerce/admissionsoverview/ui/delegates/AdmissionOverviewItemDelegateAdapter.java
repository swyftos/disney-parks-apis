package com.disney.wdpro.commerce.admissionsoverview.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.TextUtils;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemListener;", "listener", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemListener;", "AdmissionOverviewItemViewHolder", "AdmissionOverviewItemListener", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionOverviewItemDelegateAdapter implements c<AdmissionOverviewItemViewHolder, AdmissionOverviewItem> {

    @Nullable
    private final AdmissionOverviewItemListener listener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemListener;", "", "onSelectedAdmissionClicked", "", CheckoutCouchbaseConstants.TITLE, "", "analyticsName", "link", "affiliation", "productTypeId", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AdmissionOverviewItemListener {
        void onSelectedAdmissionClicked(@Nullable String title, @Nullable String analyticsName, @Nullable String link, @Nullable String affiliation, @Nullable String productTypeId);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u0006\""}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter$AdmissionOverviewItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AdmissionOverviewItemDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;", "item", "", "goToSelectedAdmission", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;)V", "Landroid/widget/LinearLayout;", "layoutAdmissionOverviewItem", "Landroid/widget/LinearLayout;", "getLayoutAdmissionOverviewItem", "()Landroid/widget/LinearLayout;", "setLayoutAdmissionOverviewItem", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/TextView;", CheckoutCouchbaseConstants.TITLE, "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "subtitle", "getSubtitle", "setSubtitle", "caption", "getCaption", "setCaption", "startingFromPrice", "getStartingFromPrice", "setStartingFromPrice", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AdmissionOverviewItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private TextView caption;

        @NotNull
        private LinearLayout layoutAdmissionOverviewItem;

        @NotNull
        private TextView startingFromPrice;

        @NotNull
        private TextView subtitle;
        final /* synthetic */ AdmissionOverviewItemDelegateAdapter this$0;

        @NotNull
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdmissionOverviewItemViewHolder(@NotNull AdmissionOverviewItemDelegateAdapter admissionOverviewItemDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_title_and_subtitle_with_caption, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = admissionOverviewItemDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_header_title_and_subtitle_with_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.layoutAdmissionOverviewItem = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_subtitle);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.subtitle = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_caption);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.caption = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_starting_from_price);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
            this.startingFromPrice = (TextView) viewFindViewById5;
            this.layoutAdmissionOverviewItem.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commerce.admissionsoverview.ui.delegates.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdmissionOverviewItemDelegateAdapter.AdmissionOverviewItemViewHolder._init_$lambda$0(this.a, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(AdmissionOverviewItemViewHolder admissionOverviewItemViewHolder, View view) {
            Object tag = ((RecyclerView.g0) admissionOverviewItemViewHolder).itemView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.model.AdmissionOverviewItem");
            admissionOverviewItemViewHolder.goToSelectedAdmission((AdmissionOverviewItem) tag);
        }

        private final void goToSelectedAdmission(AdmissionOverviewItem item) {
            AdmissionOverviewItemListener admissionOverviewItemListener = this.this$0.listener;
            if (admissionOverviewItemListener != null) {
                admissionOverviewItemListener.onSelectedAdmissionClicked(item.getTitle(), item.getAnalyticsName(), item.getLink(), item.getAffiliation(), item.getProductTypeId());
            }
        }

        @NotNull
        public final TextView getCaption() {
            return this.caption;
        }

        @NotNull
        public final LinearLayout getLayoutAdmissionOverviewItem() {
            return this.layoutAdmissionOverviewItem;
        }

        @NotNull
        public final TextView getStartingFromPrice() {
            return this.startingFromPrice;
        }

        @NotNull
        public final TextView getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final TextView getTitle() {
            return this.title;
        }

        public final void setCaption(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.caption = textView;
        }

        public final void setLayoutAdmissionOverviewItem(@NotNull LinearLayout linearLayout) {
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.layoutAdmissionOverviewItem = linearLayout;
        }

        public final void setStartingFromPrice(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.startingFromPrice = textView;
        }

        public final void setSubtitle(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.subtitle = textView;
        }

        public final void setTitle(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.title = textView;
        }
    }

    public AdmissionOverviewItemDelegateAdapter(@Nullable AdmissionOverviewItemListener admissionOverviewItemListener) {
        this.listener = admissionOverviewItemListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public AdmissionOverviewItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AdmissionOverviewItemViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull AdmissionOverviewItemViewHolder holder, @NotNull AdmissionOverviewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = true;
        boolean z2 = (y.b(item.getTitle()) && item.getTitleRes() == -1) ? false : true;
        boolean z3 = (y.b(item.getSubtitle()) && item.getSubtitleRes() == -1) ? false : true;
        boolean z4 = (y.b(item.getCaption()) && item.getCaptionRes() == -1) ? false : true;
        if (y.b(item.getStartingFromPrice()) && item.getStartingFromPriceRes() == -1) {
            z = false;
        }
        if (item.getTitleRes() != -1) {
            holder.getTitle().setText(item.getTitleRes());
        } else {
            holder.getTitle().setText(TextUtils.INSTANCE.createSpannedFromHtml(item.getTitle()));
        }
        if (item.getSubtitleRes() != -1) {
            holder.getSubtitle().setText(item.getSubtitleRes());
        } else {
            holder.getSubtitle().setText(TextUtils.INSTANCE.createSpannedFromHtml(item.getSubtitle()));
        }
        if (item.getCaptionRes() != -1) {
            holder.getCaption().setText(item.getCaptionRes());
        } else {
            holder.getCaption().setText(TextUtils.INSTANCE.createSpannedFromHtml(item.getCaption()));
        }
        if (item.getStartingFromPriceRes() != -1) {
            holder.getStartingFromPrice().setText(item.getStartingFromPriceRes());
        } else {
            holder.getStartingFromPrice().setText(TextUtils.INSTANCE.createSpannedFromHtml(item.getStartingFromPrice()));
        }
        holder.getTitle().setVisibility(z2 ? 0 : 8);
        holder.getSubtitle().setVisibility(z3 ? 0 : 8);
        holder.getCaption().setVisibility(z4 ? 0 : 8);
        holder.getStartingFromPrice().setVisibility(z ? 0 : 8);
        ((RecyclerView.g0) holder).itemView.setTag(item);
    }
}
