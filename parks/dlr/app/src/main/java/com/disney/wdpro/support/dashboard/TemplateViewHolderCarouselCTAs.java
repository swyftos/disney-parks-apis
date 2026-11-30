package com.disney.wdpro.support.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.facility.flex.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0003\u0017\u0018\u0019B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "multiItemResId", "", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;I)V", "itemAdapterCTA", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CTAItemAdapter;", "itemListVwCTA", "Landroidx/recyclerview/widget/RecyclerView;", "itemListSize", "itemList", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "bind", "", "cardViewItem", "Companion", "CTAItemAdapter", "CarouselCTAsViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderCarouselCTAs extends ViewHolder<CardViewItem<MultiCardItemBase>> {
    private static final int MAX_VISIBLE_CTAS = 3;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final CTAItemAdapter itemAdapterCTA;

    @NotNull
    private List<ShowcaseItem> itemList;
    private int itemListSize;

    @NotNull
    private final RecyclerView itemListVwCTA;
    private final int multiItemResId;
    public static final int $stable = 8;

    @NotNull
    private static final TemplateViewHolderCarouselCTAs$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new androidx.recyclerview.widget.h.f<ShowcaseItem>() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderCarouselCTAs$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(ShowcaseItem oldItem, ShowcaseItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CTAItemAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs;", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder;I)V", "getItemAt", "(I)Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CTAItemAdapter extends r<ShowcaseItem, CarouselCTAsViewHolder> {
        public CTAItemAdapter() {
            super(TemplateViewHolderCarouselCTAs.DIFF_CALLBACK);
        }

        @NotNull
        public final ShowcaseItem getItemAt(int position) {
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            return (ShowcaseItem) item;
        }

        public void onBindViewHolder(@NotNull CarouselCTAsViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bind((ShowcaseItem) item, position);
        }

        @NotNull
        public CarouselCTAsViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(TemplateViewHolderCarouselCTAs.this.multiItemResId, parent, false);
            TemplateViewHolderCarouselCTAs templateViewHolderCarouselCTAs = TemplateViewHolderCarouselCTAs.this;
            Intrinsics.checkNotNull(viewInflate);
            return new CarouselCTAsViewHolder(templateViewHolderCarouselCTAs, this, viewInflate);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CTAItemAdapter;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs;", "itemAdapterCTA", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs;Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CTAItemAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "showcaseItem", "", "position", "", "bind", "(Lcom/disney/wdpro/support/dashboard/ShowcaseItem;I)V", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CTAItemAdapter;", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "textviewCTAButton", "Landroid/widget/TextView;", "textviewCTAIcon", "divider", "Landroid/view/View;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2120:1\n278#2,2:2121\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder\n*L\n1180#1:2121,2\n*E\n"})
    public final class CarouselCTAsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ConstraintLayout buttonContainer;

        @NotNull
        private final View divider;
        private ShowcaseItem item;

        @NotNull
        private final CTAItemAdapter itemAdapterCTA;

        @NotNull
        private final TextView textviewCTAButton;

        @NotNull
        private final TextView textviewCTAIcon;
        final /* synthetic */ TemplateViewHolderCarouselCTAs this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselCTAsViewHolder(@NotNull TemplateViewHolderCarouselCTAs templateViewHolderCarouselCTAs, @NotNull CTAItemAdapter cTAItemAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(cTAItemAdapter, "itemAdapterCTA");
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderCarouselCTAs;
            this.itemAdapterCTA = cTAItemAdapter;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.button_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.buttonContainer = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(h70.g.textview_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.textviewCTAButton = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(h70.g.textview_cta_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.textviewCTAIcon = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(h70.g.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.divider = viewFindViewById3;
        }

        public final void bind(@NotNull ShowcaseItem showcaseItem, int position) {
            Intrinsics.checkNotNullParameter(showcaseItem, "showcaseItem");
            View view = ((RecyclerView.g0) this).itemView;
            final TemplateViewHolderCarouselCTAs templateViewHolderCarouselCTAs = this.this$0;
            ((RecyclerView.g0) this).itemView.setLayoutParams(new RecyclerView.r(this.itemAdapterCTA.getItemCount() <= 3 ? view.getContext().getResources().getDisplayMetrics().widthPixels / this.itemAdapterCTA.getItemCount() : -2, -2));
            this.item = showcaseItem;
            this.buttonContainer.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderCarouselCTAs$CarouselCTAsViewHolder$bind$1$1
                @Override // com.disney.wdpro.support.views.n
                public void onDebouncedClick(View v) {
                    ShowcaseItem showcaseItem2 = this.this$0.item;
                    if (showcaseItem2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("item");
                        showcaseItem2 = null;
                    }
                    CTA moduleCta = showcaseItem2.getModuleCta();
                    if (moduleCta != null) {
                        templateViewHolderCarouselCTAs.actionHandler.handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                }
            });
            com.disney.wdpro.support.extensions.a.b(this.textviewCTAIcon, showcaseItem.getImageDefinition().getImageRef(), null, null);
            this.textviewCTAButton.setText(showcaseItem.getTitle().getText());
            ConstraintLayout constraintLayout = this.buttonContainer;
            CTA moduleCta = showcaseItem.getModuleCta();
            constraintLayout.setContentDescription(moduleCta != null ? moduleCta.getAccessibleHint() : null);
            this.divider.setVisibility(position == this.itemAdapterCTA.getItemCount() - 1 ? 4 : 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderCarouselCTAs(@NotNull View view, @NotNull ActionHandler actionHandler, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.multiItemResId = i;
        CTAItemAdapter cTAItemAdapter = new CTAItemAdapter();
        this.itemAdapterCTA = cTAItemAdapter;
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.rv_tmp_item_list_cta);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.itemListVwCTA = recyclerView;
        this.itemList = CollectionsKt.emptyList();
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        recyclerView.setItemAnimator((RecyclerView.n) null);
        recyclerView.setAdapter(cTAItemAdapter);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<MultiCardItemBase> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        MultiCardItemBase multiCardItemBase = (MultiCardItemBase) cardViewItem.getCardItem();
        View view = ((RecyclerView.g0) this).itemView;
        view.setBackgroundColor(e0.b(view.getContext(), multiCardItemBase.getBackgroundColorHex(), h70.c.white));
        this.itemAdapterCTA.submitList(multiCardItemBase.getItems());
        this.itemList = multiCardItemBase.getItems();
        this.itemListSize = this.itemAdapterCTA.getItemCount();
    }
}
