package com.disney.wdpro.support.dashboard.orderstatus;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.DashboardMobileOrderCardItem;
import com.disney.wdpro.support.dashboard.OrderStatusListItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.n;
import h70.c;
import h70.e;
import h70.g;
import h70.k;
import h70.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001d2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0003\u001d\u001e\u001fB!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0016\u0010\u0017\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/DashboardMobileOrderCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "multiItemResId", "", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;I)V", "itemAdapterOrder", "Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderItemAdapter;", "dotIndicator", "Landroid/widget/LinearLayout;", "currentItemCount", "currentDotPosition", "rvCarousel", "Landroidx/recyclerview/widget/RecyclerView;", "updateRvHeight", "", "recyclerView", "bind", "cardViewItem", "setupDotIndicator", "itemCount", "updateDotIndicator", "position", "Companion", "OrderItemAdapter", "OrderStatusViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderOrderStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderOrderStatus.kt\ncom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class TemplateViewHolderOrderStatus extends ViewHolder<CardViewItem<DashboardMobileOrderCardItem>> {

    @NotNull
    public static final String DOT_CIRCLE = "e27c";

    @NotNull
    public static final String FOOD_ORDER_DEEPLINK = "hkdl://fulfillment/myexperience?transactionId=";
    public static final int MAX_VISIBLE_CARDS = 5;
    public static final int REDEMPTION_STATUS_10 = 10;
    public static final int REDEMPTION_STATUS_20 = 20;
    public static final int REDEMPTION_STATUS_30 = 30;

    @NotNull
    public static final String STORE_LOCATION = "e46c";

    @NotNull
    private final ActionHandler actionHandler;
    private int currentDotPosition;
    private int currentItemCount;

    @NotNull
    private final LinearLayout dotIndicator;

    @NotNull
    private final OrderItemAdapter itemAdapterOrder;
    private final int multiItemResId;

    @NotNull
    private final RecyclerView rvCarousel;
    public static final int $stable = 8;

    @NotNull
    private static final TemplateViewHolderOrderStatus$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new h.f<OrderStatusListItem>() { // from class: com.disney.wdpro.support.dashboard.orderstatus.TemplateViewHolderOrderStatus$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(OrderStatusListItem oldItem, OrderStatusListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getOrderId(), newItem.getOrderId())) {
                return false;
            }
            Text txnhubId = oldItem.getTxnhubId();
            String text = txnhubId != null ? txnhubId.getText() : null;
            Text txnhubId2 = newItem.getTxnhubId();
            return Intrinsics.areEqual(text, txnhubId2 != null ? txnhubId2.getText() : null);
        }

        public boolean areItemsTheSame(OrderStatusListItem oldItem, OrderStatusListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            Text txnhubId = oldItem.getTxnhubId();
            String text = txnhubId != null ? txnhubId.getText() : null;
            Text txnhubId2 = newItem.getTxnhubId();
            return Intrinsics.areEqual(text, txnhubId2 != null ? txnhubId2.getText() : null);
        }
    };

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderItemAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;", "Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderStatusViewHolder;", "Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus;", "<init>", "(Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderStatusViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderStatusViewHolder;I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrderItemAdapter extends r<OrderStatusListItem, OrderStatusViewHolder> {
        public OrderItemAdapter() {
            super(TemplateViewHolderOrderStatus.DIFF_CALLBACK);
        }

        public void onBindViewHolder(@NotNull OrderStatusViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bind((OrderStatusListItem) item);
        }

        @NotNull
        public OrderStatusViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(TemplateViewHolderOrderStatus.this.multiItemResId, parent, false);
            viewInflate.setLayoutParams(new RecyclerView.r(parent.getResources().getDisplayMetrics().widthPixels, -2));
            TemplateViewHolderOrderStatus templateViewHolderOrderStatus = TemplateViewHolderOrderStatus.this;
            Intrinsics.checkNotNull(viewInflate);
            return new OrderStatusViewHolder(templateViewHolderOrderStatus, viewInflate);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus$OrderStatusViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/support/dashboard/orderstatus/TemplateViewHolderOrderStatus;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;", "item", "", "bind", "(Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;)V", "Landroidx/cardview/widget/CardView;", "mobileOrderCard", "Landroidx/cardview/widget/CardView;", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "tvDescription", "tvStoreName", "tvStoreLocation", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieProgressBar", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieStatus", "Lcom/disney/wdpro/support/views/HyperionButton;", "ctaViewOrderDetails", "Lcom/disney/wdpro/support/views/HyperionButton;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OrderStatusViewHolder extends RecyclerView.g0 {

        @NotNull
        private final HyperionButton ctaViewOrderDetails;

        @NotNull
        private final LottieAnimationView lottieProgressBar;

        @NotNull
        private final LottieAnimationView lottieStatus;

        @NotNull
        private final CardView mobileOrderCard;
        final /* synthetic */ TemplateViewHolderOrderStatus this$0;

        @NotNull
        private final TextView tvDescription;

        @NotNull
        private final TextView tvStoreLocation;

        @NotNull
        private final TextView tvStoreName;

        @NotNull
        private final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderStatusViewHolder(@NotNull TemplateViewHolderOrderStatus templateViewHolderOrderStatus, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = templateViewHolderOrderStatus;
            CardView cardViewFindViewById = view.findViewById(g.mobile_order_card);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.mobileOrderCard = cardViewFindViewById;
            View viewFindViewById = view.findViewById(g.tvPickup_staus_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(g.tvPickup_status_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvDescription = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(g.tvStoreName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvStoreName = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(g.tvStoreLocation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvStoreLocation = (TextView) viewFindViewById4;
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(g.lottieProgressBar);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
            this.lottieProgressBar = lottieAnimationViewFindViewById;
            LottieAnimationView lottieAnimationViewFindViewById2 = view.findViewById(g.lottieOrderStatus);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById2, "findViewById(...)");
            this.lottieStatus = lottieAnimationViewFindViewById2;
            Object objFindViewById = view.findViewById(g.ctaViewOrderDetails);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.ctaViewOrderDetails = (HyperionButton) objFindViewById;
        }

        public final void bind(@NotNull final OrderStatusListItem item) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(item, "item");
            this.tvTitle.setText(item.getTitle().getText());
            TextView textView = this.tvDescription;
            Text subtitle = item.getSubtitle();
            textView.setText(subtitle != null ? subtitle.getText() : null);
            TextView textView2 = this.tvStoreName;
            Text storeName = item.getStoreName();
            textView2.setText(storeName != null ? storeName.getText() : null);
            TextView textView3 = this.tvStoreLocation;
            com.disney.wdpro.support.extensions.a.b(textView3, TemplateViewHolderOrderStatus.STORE_LOCATION, null, null);
            textView3.setTextColor(androidx.core.content.a.getColor(textView3.getContext(), c.text_light_gray));
            AppCompatButton appCompatButton = this.ctaViewOrderDetails;
            Text viewOrderDetail = item.getViewOrderDetail();
            appCompatButton.setText(viewOrderDetail != null ? viewOrderDetail.getText() : null);
            final TemplateViewHolderOrderStatus templateViewHolderOrderStatus = this.this$0;
            View.OnClickListener onClickListener = new n() { // from class: com.disney.wdpro.support.dashboard.orderstatus.TemplateViewHolderOrderStatus$OrderStatusViewHolder$bind$orderClickListener$1
                @Override // com.disney.wdpro.support.views.n
                public void onDebouncedClick(View v) {
                    Text txnhubId = item.getTxnhubId();
                    String str = TemplateViewHolderOrderStatus.FOOD_ORDER_DEEPLINK + (txnhubId != null ? txnhubId.getText() : null);
                    ActionHandler actionHandler = templateViewHolderOrderStatus.actionHandler;
                    Action.DeepLink deepLink = new Action.DeepLink(str, null, null, 6, null);
                    CTA moduleCta = item.getModuleCta();
                    actionHandler.handleAction(deepLink, moduleCta != null ? moduleCta.getAnalytics() : null);
                }
            };
            this.ctaViewOrderDetails.setOnClickListener(onClickListener);
            this.mobileOrderCard.setOnClickListener(onClickListener);
            LottieAnimationView lottieAnimationView = this.lottieProgressBar;
            Integer redemptionStatus = item.getRedemptionStatus();
            if (redemptionStatus != null && redemptionStatus.intValue() == 10) {
                i = k.progress_bar_status_01;
            } else if (redemptionStatus != null && redemptionStatus.intValue() == 20) {
                i = k.progress_bar_status_02;
            } else {
                i = (redemptionStatus != null && redemptionStatus.intValue() == 30) ? k.progress_bar_status_03 : k.progress_bar_status_01;
            }
            lottieAnimationView.setAnimation(i);
            LottieAnimationView lottieAnimationView2 = this.lottieStatus;
            Integer redemptionStatus2 = item.getRedemptionStatus();
            if (redemptionStatus2 != null && redemptionStatus2.intValue() == 10) {
                i2 = k.ready_for_food;
            } else {
                i2 = ((redemptionStatus2 != null && redemptionStatus2.intValue() == 20) || redemptionStatus2 == null || redemptionStatus2.intValue() != 30) ? k.preparing_my_food : k.enjoy_your_meal;
            }
            lottieAnimationView2.setAnimation(i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderOrderStatus(@NotNull View view, @NotNull ActionHandler actionHandler, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.multiItemResId = i;
        OrderItemAdapter orderItemAdapter = new OrderItemAdapter();
        this.itemAdapterOrder = orderItemAdapter;
        View viewFindViewById = view.findViewById(g.dotIndicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.dotIndicator = (LinearLayout) viewFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(g.rvCarousel);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.rvCarousel = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setItemAnimator((RecyclerView.n) null);
        recyclerView.setAdapter(orderItemAdapter);
        new v().attachToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.support.dashboard.orderstatus.TemplateViewHolderOrderStatus$1$1
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 0) {
                    LinearLayoutManager layoutManager = recyclerView2.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
                    if (linearLayoutManager != null) {
                        Integer numValueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
                        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
                        if (num != null) {
                            TemplateViewHolderOrderStatus templateViewHolderOrderStatus = this.this$0;
                            int iIntValue = num.intValue();
                            templateViewHolderOrderStatus.currentDotPosition = iIntValue;
                            templateViewHolderOrderStatus.updateDotIndicator(iIntValue);
                        }
                    }
                    this.this$0.updateRvHeight(recyclerView2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(boolean z, final TemplateViewHolderOrderStatus templateViewHolderOrderStatus) {
        if (z) {
            templateViewHolderOrderStatus.rvCarousel.scrollToPosition(0);
            templateViewHolderOrderStatus.currentDotPosition = 0;
            templateViewHolderOrderStatus.updateDotIndicator(0);
        }
        templateViewHolderOrderStatus.rvCarousel.post(new Runnable() { // from class: com.disney.wdpro.support.dashboard.orderstatus.b
            @Override // java.lang.Runnable
            public final void run() {
                TemplateViewHolderOrderStatus.bind$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(TemplateViewHolderOrderStatus templateViewHolderOrderStatus) {
        templateViewHolderOrderStatus.updateRvHeight(templateViewHolderOrderStatus.rvCarousel);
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
                com.disney.wdpro.support.extensions.a.b(textView, DOT_CIRCLE, null, null);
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
        int measuredHeight = viewFindViewByPosition.getMeasuredHeight();
        if (recyclerView.getLayoutParams().height != measuredHeight) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = measuredHeight;
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<DashboardMobileOrderCardItem> cardViewItem) {
        Text txnhubId;
        Text txnhubId2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        List listTake = CollectionsKt.take(((DashboardMobileOrderCardItem) cardViewItem.getCardItem()).getItems(), 5);
        List currentList = this.itemAdapterOrder.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        OrderStatusListItem orderStatusListItem = (OrderStatusListItem) CollectionsKt.firstOrNull(currentList);
        String text = null;
        String text2 = (orderStatusListItem == null || (txnhubId2 = orderStatusListItem.getTxnhubId()) == null) ? null : txnhubId2.getText();
        OrderStatusListItem orderStatusListItem2 = (OrderStatusListItem) CollectionsKt.firstOrNull(listTake);
        if (orderStatusListItem2 != null && (txnhubId = orderStatusListItem2.getTxnhubId()) != null) {
            text = txnhubId.getText();
        }
        final boolean z = (text2 == null || Intrinsics.areEqual(text2, text)) ? false : true;
        if (this.currentItemCount != listTake.size()) {
            this.currentItemCount = listTake.size();
            setupDotIndicator(listTake.size());
        }
        this.itemAdapterOrder.submitList(new ArrayList(listTake), new Runnable() { // from class: com.disney.wdpro.support.dashboard.orderstatus.a
            @Override // java.lang.Runnable
            public final void run() {
                TemplateViewHolderOrderStatus.bind$lambda$0(z, this);
            }
        });
    }
}
