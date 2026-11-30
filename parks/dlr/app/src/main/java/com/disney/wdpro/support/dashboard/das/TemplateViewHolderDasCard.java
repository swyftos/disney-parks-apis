package com.disney.wdpro.support.dashboard.das;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.v;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.DasCardListItem;
import com.disney.wdpro.support.dashboard.DashboardDasCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.views.n;
import gh.i;
import h70.c;
import h70.e;
import h70.g;
import h70.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0003\u001c\u001d\u001eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00060\u000bR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/DashboardDasCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "itemAdapter", "Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasItemAdapter;", "dotIndicator", "Landroid/widget/LinearLayout;", "rvCarousel", "Landroidx/recyclerview/widget/RecyclerView;", "currentItemCount", "", "currentDotPosition", "updateRvHeight", "", "recyclerView", "bind", "cardViewItem", "setupDotIndicator", "itemCount", "updateDotIndicator", "position", "Companion", "DasItemAdapter", "DasCardViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderDasCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderDasCard.kt\ncom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
public final class TemplateViewHolderDasCard extends ViewHolder<CardViewItem<DashboardDasCardItem>> {

    @NotNull
    private static final String DOT_CIRCLE = "e27c";

    @NotNull
    private final ActionHandler actionHandler;
    private int currentDotPosition;
    private int currentItemCount;

    @NotNull
    private final LinearLayout dotIndicator;

    @NotNull
    private final DasItemAdapter itemAdapter;

    @NotNull
    private final RecyclerView rvCarousel;
    public static final int $stable = 8;

    @NotNull
    private static final TemplateViewHolderDasCard$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new h.f<DasCardListItem>() { // from class: com.disney.wdpro.support.dashboard.das.TemplateViewHolderDasCard$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(DasCardListItem oldItem, DasCardListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(DasCardListItem oldItem, DasCardListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getCardID(), newItem.getCardID());
        }
    };

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/DasCardListItem;", "item", "", "bind", "(Lcom/disney/wdpro/support/dashboard/DasCardListItem;)V", "Landroidx/cardview/widget/CardView;", "dasCard", "Landroidx/cardview/widget/CardView;", "Landroid/widget/TextView;", "tvHeaderIcon", "Landroid/widget/TextView;", "tvHeader", "tvFacilityName", "tvRedeemAfterText", "tvRedeemAfterTime", "tvRegisteredGuestName", "Landroid/widget/ImageView;", "ivThumbnail", "Landroid/widget/ImageView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DasCardViewHolder extends RecyclerView.g0 {

        @NotNull
        private final CardView dasCard;

        @NotNull
        private final ImageView ivThumbnail;
        final /* synthetic */ TemplateViewHolderDasCard this$0;

        @NotNull
        private final TextView tvFacilityName;

        @NotNull
        private final TextView tvHeader;

        @NotNull
        private final TextView tvHeaderIcon;

        @NotNull
        private final TextView tvRedeemAfterText;

        @NotNull
        private final TextView tvRedeemAfterTime;

        @NotNull
        private final TextView tvRegisteredGuestName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DasCardViewHolder(@NotNull TemplateViewHolderDasCard templateViewHolderDasCard, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderDasCard;
            CardView cardViewFindViewById = view.findViewById(g.das_card);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.dasCard = cardViewFindViewById;
            View viewFindViewById = view.findViewById(g.tvDasHeaderIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvHeaderIcon = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(g.tvDasHeader);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvHeader = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(g.tvDasFacilityName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvFacilityName = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(g.tvDasRedeemAfterText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvRedeemAfterText = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(g.tvDasRedeemAfterTime);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvRedeemAfterTime = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(g.tvDasRegisteredGuestName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvRegisteredGuestName = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(g.ivDasThumbnail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.ivThumbnail = (ImageView) viewFindViewById7;
        }

        public final void bind(@NotNull final DasCardListItem item) {
            String accessibilityText;
            String accessibilityText2;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getHeaderIcon() != null) {
                this.tvHeaderIcon.setVisibility(0);
                com.disney.wdpro.support.extensions.a.b(this.tvHeaderIcon, item.getHeaderIcon(), null, null);
                this.tvHeaderIcon.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), c.hyperion_cool_gray_900));
            } else {
                this.tvHeaderIcon.setVisibility(8);
            }
            TextView textView = this.tvHeader;
            Text header = item.getHeader();
            com.disney.wdpro.support.extensions.a.g(textView, header != null ? header.getText() : null, 0, 2, null);
            TextView textView2 = this.tvFacilityName;
            Text facilityName = item.getFacilityName();
            com.disney.wdpro.support.extensions.a.g(textView2, facilityName != null ? facilityName.getText() : null, 0, 2, null);
            Text facilityName2 = item.getFacilityName();
            if (facilityName2 != null && (accessibilityText2 = facilityName2.getAccessibilityText()) != null) {
                this.tvFacilityName.setContentDescription(accessibilityText2);
            }
            TextView textView3 = this.tvRedeemAfterText;
            Text redeemAfterText = item.getRedeemAfterText();
            com.disney.wdpro.support.extensions.a.g(textView3, redeemAfterText != null ? redeemAfterText.getText() : null, 0, 2, null);
            TextView textView4 = this.tvRedeemAfterTime;
            Text redeemAfterTime = item.getRedeemAfterTime();
            com.disney.wdpro.support.extensions.a.g(textView4, redeemAfterTime != null ? redeemAfterTime.getText() : null, 0, 2, null);
            Text redeemAfterTime2 = item.getRedeemAfterTime();
            if (redeemAfterTime2 != null && (accessibilityText = redeemAfterTime2.getAccessibilityText()) != null) {
                this.tvRedeemAfterTime.setContentDescription(accessibilityText);
            }
            TextView textView5 = this.tvRegisteredGuestName;
            Text registeredGuestName = item.getRegisteredGuestName();
            com.disney.wdpro.support.extensions.a.g(textView5, registeredGuestName != null ? registeredGuestName.getText() : null, 0, 2, null);
            String thumbnailUrl = item.getThumbnailUrl();
            if (thumbnailUrl == null || thumbnailUrl.length() == 0) {
                this.ivThumbnail.setVisibility(8);
            } else {
                this.ivThumbnail.setVisibility(0);
                Intrinsics.checkNotNull(com.bumptech.glide.b.u(((RecyclerView.g0) this).itemView).l(item.getThumbnailUrl()).p0(new i()).D0(this.ivThumbnail));
            }
            CTA moduleCta = item.getModuleCta();
            final Action action = moduleCta != null ? moduleCta.getAction() : null;
            if (action == null || !(action instanceof Action.DeepLink) || ((Action.DeepLink) action).getUrl().length() <= 0) {
                this.dasCard.setOnClickListener(null);
                this.dasCard.setClickable(false);
            } else {
                final TemplateViewHolderDasCard templateViewHolderDasCard = this.this$0;
                this.dasCard.setOnClickListener(new n() { // from class: com.disney.wdpro.support.dashboard.das.TemplateViewHolderDasCard$DasCardViewHolder$bind$clickListener$1
                    @Override // com.disney.wdpro.support.views.n
                    public void onDebouncedClick(View v) {
                        ActionHandler actionHandler = templateViewHolderDasCard.actionHandler;
                        Action action2 = action;
                        CTA moduleCta2 = item.getModuleCta();
                        actionHandler.handleAction(action2, moduleCta2 != null ? moduleCta2.getAnalytics() : null);
                    }
                });
                this.dasCard.setClickable(true);
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasItemAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/support/dashboard/DasCardListItem;", "Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasCardViewHolder;", "Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard;", "<init>", "(Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasCardViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/das/TemplateViewHolderDasCard$DasCardViewHolder;I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DasItemAdapter extends r<DasCardListItem, DasCardViewHolder> {
        public DasItemAdapter() {
            super(TemplateViewHolderDasCard.DIFF_CALLBACK);
        }

        public void onBindViewHolder(@NotNull DasCardViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bind((DasCardListItem) item);
        }

        @NotNull
        public DasCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(h70.i.template_das_card_item, parent, false);
            viewInflate.setLayoutParams(new RecyclerView.r(parent.getResources().getDisplayMetrics().widthPixels, -2));
            TemplateViewHolderDasCard templateViewHolderDasCard = TemplateViewHolderDasCard.this;
            Intrinsics.checkNotNull(viewInflate);
            return new DasCardViewHolder(templateViewHolderDasCard, viewInflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderDasCard(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        DasItemAdapter dasItemAdapter = new DasItemAdapter();
        this.itemAdapter = dasItemAdapter;
        View viewFindViewById = view.findViewById(g.dotIndicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.dotIndicator = (LinearLayout) viewFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(g.rvCarousel);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.rvCarousel = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setItemAnimator((RecyclerView.n) null);
        recyclerView.setAdapter(dasItemAdapter);
        new v().attachToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.support.dashboard.das.TemplateViewHolderDasCard$1$1
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 0) {
                    LinearLayoutManager layoutManager = recyclerView2.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
                    if (linearLayoutManager != null) {
                        Integer numValueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
                        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
                        if (num != null) {
                            TemplateViewHolderDasCard templateViewHolderDasCard = this.this$0;
                            int iIntValue = num.intValue();
                            templateViewHolderDasCard.currentDotPosition = iIntValue;
                            templateViewHolderDasCard.updateDotIndicator(iIntValue);
                        }
                    }
                    this.this$0.updateRvHeight(recyclerView2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(final TemplateViewHolderDasCard templateViewHolderDasCard) {
        templateViewHolderDasCard.rvCarousel.post(new Runnable() { // from class: com.disney.wdpro.support.dashboard.das.a
            @Override // java.lang.Runnable
            public final void run() {
                TemplateViewHolderDasCard.bind$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(TemplateViewHolderDasCard templateViewHolderDasCard) {
        templateViewHolderDasCard.updateRvHeight(templateViewHolderDasCard.rvCarousel);
    }

    private final void setupDotIndicator(int itemCount) {
        this.dotIndicator.setVisibility(itemCount > 1 ? 0 : 8);
        if (itemCount <= 1) {
            return;
        }
        this.dotIndicator.removeAllViews();
        for (int i = 0; i < itemCount; i++) {
            LinearLayout linearLayout = this.dotIndicator;
            View textView = new TextView(((RecyclerView.g0) this).itemView.getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(16);
            textView.setLayoutParams(layoutParams);
            linearLayout.addView(textView);
        }
        updateDotIndicator(this.currentDotPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDotIndicator(int position) {
        int childCount = this.dotIndicator.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.dotIndicator.getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) childAt;
            if (i == position) {
                textView.setText("");
                textView.setCompoundDrawablesWithIntrinsicBounds(e.ic_dot_indigator, 0, 0, 0);
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                textView.setTextAppearance(m.Peptasia);
                com.disney.wdpro.support.extensions.a.b(textView, "e27c", null, null);
                textView.setTextColor(androidx.core.content.a.getColor(textView.getContext(), c.text_light_gray));
                textView.setTextSize(9.0f);
            }
            textView.setBackground(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRvHeight(RecyclerView recyclerView) {
        View viewFindViewByPosition;
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        if (num == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue())) == null) {
            return;
        }
        viewFindViewByPosition.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = viewFindViewByPosition.getMeasuredHeight() + recyclerView.getPaddingTop() + recyclerView.getPaddingBottom();
        if (recyclerView.getLayoutParams().height != measuredHeight) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = measuredHeight;
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<DashboardDasCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        List<DasCardListItem> items = ((DashboardDasCardItem) cardViewItem.getCardItem()).getItems();
        if (this.currentItemCount != items.size()) {
            this.currentItemCount = items.size();
            setupDotIndicator(items.size());
        }
        this.itemAdapter.submitList(new ArrayList(items), new Runnable() { // from class: com.disney.wdpro.support.dashboard.das.b
            @Override // java.lang.Runnable
            public final void run() {
                TemplateViewHolderDasCard.bind$lambda$0(this.a);
            }
        });
    }
}
