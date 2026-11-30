package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.SnowballStatusBar;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.util.MapperUtils;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.support.recyclerview.h;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001a\u001b\u001c\u0019B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ\u001b\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$CardWithStatusAndBarViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$OrderCardNavigationConfiguration;", "orderCardNavigationConfiguration", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$OrderCardNavigationConfiguration;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;", "cardWithStatusBarListener", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "cardListener", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$CardWithStatusAndBarViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$CardWithStatusAndBarViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$OrderCardNavigationConfiguration;", "Companion", "Listener", "OrderCardNavigationConfiguration", "CardWithStatusAndBarViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersCardWithStatusAndBarDA implements com.disney.wdpro.commons.adapter.c<CardWithStatusAndBarViewHolder, MyOrderRecyclerModel> {
    public static final int VIEW_TYPE = 2202;

    @Nullable
    private MyOrdersCardViewHolder.Listener cardListener;

    @Nullable
    private Listener cardWithStatusBarListener;

    @Nullable
    private OrderCardNavigationConfiguration orderCardNavigationConfiguration;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$CardWithStatusAndBarViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA;Landroid/view/ViewGroup;)V", "cardMainButton", "Landroid/widget/Button;", "statusBar", "Lcom/disney/wdpro/opp/dine/animations/SnowballStatusBar;", "arrivalWindowDivider", "Landroid/view/View;", "arrivalWindowContainer", "arrivalWindowHeaderText", "Landroid/widget/TextView;", "arrivalWindowTimeText", "arrivalWindowTextFormat", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "containerLocation", "Landroid/widget/LinearLayout;", "containerStatus", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "initButton", "initCardMainButton", "setRecyclerModelListener", "checkMyOrderNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "callImHereListener", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "setStatus", "handleIsFromDashboard", "bindArrivalWindowHeader", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CardWithStatusAndBarViewHolder extends MyOrdersCardViewHolder {

        @NotNull
        private final View arrivalWindowContainer;

        @NotNull
        private final View arrivalWindowDivider;

        @NotNull
        private final TextView arrivalWindowHeaderText;

        @NotNull
        private final String arrivalWindowTextFormat;

        @NotNull
        private final TextView arrivalWindowTimeText;

        @NotNull
        private final Button cardMainButton;

        @NotNull
        private final LinearLayout containerLocation;

        @NotNull
        private final LinearLayout containerStatus;

        @NotNull
        private final SnowballStatusBar statusBar;
        final /* synthetic */ MyOrdersCardWithStatusAndBarDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardWithStatusAndBarViewHolder(@NotNull MyOrdersCardWithStatusAndBarDA myOrdersCardWithStatusAndBarDA, ViewGroup viewGroup) {
            super(viewGroup, R.layout.opp_dine_my_orders_list_card_with_button);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = myOrdersCardWithStatusAndBarDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_card_main_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardMainButton = (Button) viewFindViewById;
            SnowballStatusBar snowballStatusBarFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_status_bar);
            Intrinsics.checkNotNullExpressionValue(snowballStatusBarFindViewById, "findViewById(...)");
            this.statusBar = snowballStatusBarFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_arrival_time_window_header_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.arrivalWindowDivider = viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_arrival_time_window_header_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.arrivalWindowContainer = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_arrival_time_window_header_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.arrivalWindowHeaderText = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_arrival_time_window_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.arrivalWindowTimeText = (TextView) viewFindViewById5;
            String string = ((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.opp_dine_arrival_window_time_brick_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.arrivalWindowTextFormat = string;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.order_list_card_location);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById6;
            this.containerLocation = linearLayout;
            View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_card_status_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            LinearLayout linearLayout2 = (LinearLayout) viewFindViewById7;
            this.containerStatus = linearLayout2;
            linearLayout.setFocusable(true);
            linearLayout2.setFocusable(true);
        }

        private final void bindArrivalWindowHeader(MyOrderRecyclerModel item) {
            OrderArrivalWindowModel arrivalWindowModel = item.getArrivalWindowModel();
            if (item.getState() != 1 || !item.hasArrivalWindow()) {
                ViewExtKt.i(this.arrivalWindowDivider);
                ViewExtKt.i(this.arrivalWindowContainer);
                return;
            }
            if (arrivalWindowModel != null && arrivalWindowModel.isExpired()) {
                ViewExtKt.j(this.arrivalWindowDivider);
                ViewExtKt.j(this.arrivalWindowContainer);
                ViewExtKt.i(this.arrivalWindowTimeText);
                TextView textView = this.arrivalWindowHeaderText;
                MyOrderRecyclerCopyModel copyModel = item.getCopyModel();
                textView.setText(copyModel != null ? copyModel.getArrivalExpired() : null);
                return;
            }
            ViewExtKt.j(this.arrivalWindowDivider);
            ViewExtKt.j(this.arrivalWindowContainer);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), this.arrivalWindowTextFormat, Arrays.copyOf(new Object[]{arrivalWindowModel != null ? arrivalWindowModel.getStartTime() : null, arrivalWindowModel != null ? arrivalWindowModel.getEndTime() : null}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ViewExtKt.j(this.arrivalWindowTimeText);
            this.arrivalWindowTimeText.setText(str);
            TextView textView2 = this.arrivalWindowHeaderText;
            MyOrderRecyclerCopyModel copyModel2 = item.getCopyModel();
            textView2.setText(copyModel2 != null ? copyModel2.getArriveBetween() : null);
        }

        private final void callImHereListener(MyOrderRecyclerModel item, OppOrder oppOrder) {
            Listener listener = this.this$0.cardWithStatusBarListener;
            if (listener != null) {
                if (!item.getHideStatusProgressBar()) {
                    this.statusBar.startAnimPhase2();
                }
                listener.onImHereClicked(oppOrder);
            }
        }

        private final void handleIsFromDashboard() {
            ViewExtKt.i(this.primaryStatus);
            ViewExtKt.i(this.secondaryStatus);
            ViewExtKt.i(this.statusBar);
        }

        private final void initButton(MyOrderRecyclerModel item) {
            if (item.getShowMainButton()) {
                initCardMainButton(item);
            } else {
                ViewExtKt.i(this.cardMainButton);
            }
        }

        private final void initCardMainButton(final MyOrderRecyclerModel item) {
            String mainButtonCtaDisplayText;
            ViewExtKt.j(this.cardMainButton);
            this.cardMainButton.setMaxLines(1);
            OrderArrivalWindowModel arrivalWindowModel = item.getArrivalWindowModel();
            int state = item.getState();
            if ((state != 2 || (mainButtonCtaDisplayText = item.getMainButtonCtaDisplayText()) == null || mainButtonCtaDisplayText.length() == 0) && (state == 2 || state == 3 || (item.hasArrivalWindow() && ((arrivalWindowModel != null && arrivalWindowModel.isInactive()) || (arrivalWindowModel != null && arrivalWindowModel.isExpired()))))) {
                Button button = this.cardMainButton;
                MyOrderRecyclerCopyModel copyModel = item.getCopyModel();
                button.setText(copyModel != null ? copyModel.getViewMyOrderDetailsCta() : null);
                Button button2 = this.cardMainButton;
                button2.setContentDescription(new com.disney.wdpro.support.accessibility.d(button2.getContext()).a(R.string.opp_dine_accessibility_my_order_details_text).p());
                if (this.this$0.orderCardNavigationConfiguration == null) {
                    Button button3 = this.cardMainButton;
                    final MyOrdersCardWithStatusAndBarDA myOrdersCardWithStatusAndBarDA = this.this$0;
                    button3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MyOrdersCardWithStatusAndBarDA.CardWithStatusAndBarViewHolder.initCardMainButton$lambda$0(myOrdersCardWithStatusAndBarDA, item, view);
                        }
                    });
                    return;
                } else {
                    OrderCardNavigationConfiguration orderCardNavigationConfiguration = this.this$0.orderCardNavigationConfiguration;
                    setRecyclerModelListener(item, orderCardNavigationConfiguration != null ? orderCardNavigationConfiguration.getCheckMyOrderNavigationEntry(item) : null);
                    MyOrdersCardViewHolder.Listener listener = this.this$0.cardListener;
                    if (listener != null) {
                        listener.onCardClicked(item.getOppOrder());
                        return;
                    }
                    return;
                }
            }
            Button button4 = this.cardMainButton;
            String mainButtonCtaDisplayText2 = item.getMainButtonCtaDisplayText();
            if (mainButtonCtaDisplayText2 == null) {
                OppOrder oppOrder = item.getOppOrder();
                String callToActionText = oppOrder != null ? oppOrder.getCallToActionText() : null;
                MyOrderRecyclerCopyModel copyModel2 = item.getCopyModel();
                mainButtonCtaDisplayText2 = MapperUtils.getOrderCallToActionText(callToActionText, copyModel2 != null ? copyModel2.getImHereCta() : null);
            }
            button4.setText(mainButtonCtaDisplayText2);
            if (this.this$0.orderCardNavigationConfiguration == null) {
                ViewExtKt.k(this.cardMainButton, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MyOrdersCardWithStatusAndBarDA.CardWithStatusAndBarViewHolder.initCardMainButton$lambda$2(item, this, view);
                    }
                });
                return;
            }
            OrderCardNavigationConfiguration orderCardNavigationConfiguration2 = this.this$0.orderCardNavigationConfiguration;
            setRecyclerModelListener(item, orderCardNavigationConfiguration2 != null ? orderCardNavigationConfiguration2.getPrepareOrderNavigationEntry(item) : null);
            OppOrder oppOrder2 = item.getOppOrder();
            if (oppOrder2 != null) {
                callImHereListener(item, oppOrder2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initCardMainButton$lambda$0(MyOrdersCardWithStatusAndBarDA myOrdersCardWithStatusAndBarDA, MyOrderRecyclerModel myOrderRecyclerModel, View view) {
            MyOrdersCardViewHolder.Listener listener = myOrdersCardWithStatusAndBarDA.cardListener;
            if (listener != null) {
                listener.onCardClicked(myOrderRecyclerModel.getOppOrder());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initCardMainButton$lambda$2(MyOrderRecyclerModel myOrderRecyclerModel, CardWithStatusAndBarViewHolder cardWithStatusAndBarViewHolder, View view) {
            OppOrder oppOrder = myOrderRecyclerModel.getOppOrder();
            if (oppOrder != null) {
                cardWithStatusAndBarViewHolder.callImHereListener(myOrderRecyclerModel, oppOrder);
            }
        }

        private final void setRecyclerModelListener(MyOrderRecyclerModel item, NavigationEntry<?> checkMyOrderNavigationEntry) {
            if (checkMyOrderNavigationEntry != null) {
                h.b(this.cardMainButton, item, checkMyOrderNavigationEntry, (m) null, (View.OnClickListener) null);
            }
        }

        private final void setStatus(MyOrderRecyclerModel item) {
            if (item.getHideStatusProgressBar()) {
                ViewExtKt.i(this.statusBar);
                item.setShowAnimation(false);
                return;
            }
            ViewExtKt.j(this.statusBar);
            int state = item.getState();
            if (state == 1) {
                OrderArrivalWindowModel arrivalWindowModel = item.getArrivalWindowModel();
                if (item.hasArrivalWindow() && ((arrivalWindowModel != null && arrivalWindowModel.isExpired()) || (arrivalWindowModel != null && arrivalWindowModel.isInactive()))) {
                    ViewExtKt.i(this.statusBar);
                } else if (item.getIsShowAnimation()) {
                    this.statusBar.startAnimPhase1();
                } else {
                    this.statusBar.initInPhase1();
                }
            } else if (state != 2) {
                if (state != 3) {
                    this.statusBar.initInPhase1();
                } else if (item.getIsFromDashboard()) {
                    handleIsFromDashboard();
                } else if (item.getIsShowAnimation()) {
                    this.statusBar.initInPhase2();
                    this.statusBar.startAnimPhase3();
                } else {
                    this.statusBar.initInPhase3();
                }
            } else if (item.getIsFromDashboard()) {
                handleIsFromDashboard();
            } else if (item.getIsShowAnimation()) {
                this.statusBar.initInPhase1();
                this.statusBar.startAnimPhase2();
            } else {
                this.statusBar.initInPhase2();
            }
            item.setShowAnimation(false);
        }

        public final void bind(@NotNull MyOrderRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item, this.this$0.cardListener);
            initButton(item);
            setStatus(item);
            bindArrivalWindowHeader(item);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onImHereClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onImHereClicked(@NotNull OppOrder oppOrder);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$OrderCardNavigationConfiguration;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getPrepareOrderNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "myOrderRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "getCheckMyOrderNavigationEntry", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OrderCardNavigationConfiguration {
        @NotNull
        NavigationEntry<?> getCheckMyOrderNavigationEntry(@Nullable MyOrderRecyclerModel myOrderRecyclerModel);

        @NotNull
        NavigationEntry<?> getPrepareOrderNavigationEntry(@Nullable MyOrderRecyclerModel myOrderRecyclerModel);
    }

    public MyOrdersCardWithStatusAndBarDA(@Nullable OrderCardNavigationConfiguration orderCardNavigationConfiguration) {
        this.orderCardNavigationConfiguration = orderCardNavigationConfiguration;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CardWithStatusAndBarViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CardWithStatusAndBarViewHolder(this, parent);
    }

    public MyOrdersCardWithStatusAndBarDA(@Nullable Listener listener, @Nullable MyOrdersCardViewHolder.Listener listener2) {
        this.cardWithStatusBarListener = listener;
        this.cardListener = listener2;
    }

    public void onBindViewHolder(@NotNull CardWithStatusAndBarViewHolder holder, @NotNull MyOrderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
