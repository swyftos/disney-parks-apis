package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.OrderDetailAnimationConstantsKt;
import com.disney.wdpro.opp.dine.common.AnimationUtilsKt;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u000212B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001aH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020\u001fJ\u0006\u0010(\u001a\u00020\u001fJ\u0006\u0010)\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020\u001fJ\u0006\u0010+\u001a\u00020\u001fJ\u0006\u0010,\u001a\u00020\u001fJ\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001aH\u0002J\b\u0010/\u001a\u00020\u001fH\u0002J\u0006\u0010%\u001a\u00020&J\u000e\u00100\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$Actions;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "orderNumber", "Landroid/widget/TextView;", "orderItems", "orderItem", "orderArrow", "Landroid/widget/ImageView;", "topDivider", "Landroid/view/View;", "bottomDivider", "orderSummaryLabel", "orderTextFormat", OppStringUtils.EMPTY_STRING, "orderItemsFormat", "white", OppStringUtils.EMPTY_STRING, "transparent", "model", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$Model;", "setListener", OppStringUtils.EMPTY_STRING, "setOrUpdateModel", "setupAccessibility", "setupText", "numItems", "changeArrowDirection", "isExpanded", OppStringUtils.EMPTY_STRING, "fadeTextToWhite", "setTextToWhite", "setTextToDefault", "setStandardMoSummaryHeaderChrome", "setWasabiSummaryChrome", "resetSummaryChrome", "applySummaryHeaderBackground", "color", "clearSummaryHeaderBackground", "setExpanded", "Actions", "Model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCollapsibleView extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final View bottomDivider;

    @NotNull
    private final ConstraintLayout container;

    @Nullable
    private Actions listener;

    @Nullable
    private Model model;

    @NotNull
    private final ImageView orderArrow;

    @NotNull
    private final TextView orderItem;

    @NotNull
    private final TextView orderItems;

    @NotNull
    private final String orderItemsFormat;

    @NotNull
    private final TextView orderNumber;

    @NotNull
    private final TextView orderSummaryLabel;

    @NotNull
    private final String orderTextFormat;

    @NotNull
    private final View topDivider;
    private final int transparent;
    private final int white;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$Actions;", OppStringUtils.EMPTY_STRING, "onCollapsibleClick", OppStringUtils.EMPTY_STRING, "isExpanded", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onCollapsibleClick(boolean isExpanded);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$Model;", OppStringUtils.EMPTY_STRING, "isExpanded", OppStringUtils.EMPTY_STRING, "orderNumber", OppStringUtils.EMPTY_STRING, "totalItems", OppStringUtils.EMPTY_STRING, "orderSummaryLabel", "<init>", "(ZLjava/lang/String;ILjava/lang/String;)V", "()Z", "setExpanded", "(Z)V", "getOrderNumber", "()Ljava/lang/String;", "setOrderNumber", "(Ljava/lang/String;)V", "getTotalItems", "()I", "setTotalItems", "(I)V", "getOrderSummaryLabel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model {
        public static final int $stable = 8;
        private boolean isExpanded;

        @NotNull
        private String orderNumber;

        @NotNull
        private final String orderSummaryLabel;
        private int totalItems;

        public Model(boolean z, @NotNull String str, int i, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "orderNumber");
            Intrinsics.checkNotNullParameter(str2, "orderSummaryLabel");
            this.isExpanded = z;
            this.orderNumber = str;
            this.totalItems = i;
            this.orderSummaryLabel = str2;
        }

        @NotNull
        public final String getOrderNumber() {
            return this.orderNumber;
        }

        @NotNull
        public final String getOrderSummaryLabel() {
            return this.orderSummaryLabel;
        }

        public final int getTotalItems() {
            return this.totalItems;
        }

        /* JADX INFO: renamed from: isExpanded, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }

        public final void setExpanded(boolean z) {
            this.isExpanded = z;
        }

        public final void setOrderNumber(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.orderNumber = str;
        }

        public final void setTotalItems(int i) {
            this.totalItems = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailCollapsibleView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.white = androidx.core.content.a.getColor(context, R.color.white);
        this.transparent = androidx.core.content.a.getColor(context, R.color.transparent);
        View.inflate(context, R.layout.opp_dine_order_detail_collapsible, this);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.opp_dine_collapsible_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.container = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(R.id.opp_dine_collapsible_order_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.orderNumber = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.opp_dine_collapsible_order_items);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.orderItems = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.opp_dine_collapsible_order_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.orderItem = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.opp_dine_collapsible_order_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.orderArrow = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.opp_dine_collapsible_top_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.topDivider = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.opp_dine_collapsible_bottom_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.opp_dine_collapsible_order_summary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.orderSummaryLabel = (TextView) viewFindViewById7;
        String string = context.getString(R.string.opp_dine_order_detail_order_num_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.orderTextFormat = string;
        String string2 = context.getString(R.string.opp_dine_order_detail_order_total_items);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.orderItemsFormat = string2;
    }

    private final void applySummaryHeaderBackground(int color) {
        setBackgroundColor(color);
        this.container.setBackgroundColor(color);
    }

    private final void changeArrowDirection(boolean isExpanded) {
        ImageView imageView = this.orderArrow;
        float f = isExpanded ? -1.0f : 1.0f;
        imageView.setScaleY(f);
        imageView.setScaleX(f);
        if (isExpanded) {
            ViewExtensionKt.setAsGone(this.bottomDivider);
        } else {
            ViewExtensionKt.setAsVisible(this.bottomDivider);
        }
    }

    private final void clearSummaryHeaderBackground() {
        applySummaryHeaderBackground(this.transparent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOrUpdateModel$lambda$0(OrderDetailCollapsibleView orderDetailCollapsibleView, Model model, View view) {
        Actions actions = orderDetailCollapsibleView.listener;
        if (actions != null) {
            actions.onCollapsibleClick(model.getIsExpanded());
        }
        model.setExpanded(!model.getIsExpanded());
        orderDetailCollapsibleView.changeArrowDirection(model.getIsExpanded());
        orderDetailCollapsibleView.setupAccessibility(model);
    }

    private final void setupAccessibility(Model model) {
        Context context = this.container.getContext();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.orderTextFormat, Arrays.copyOf(new Object[]{model.getOrderNumber()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String quantityString = context.getResources().getQuantityString(R.plurals.opp_dine_order_detail_number_items, model.getTotalItems());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String string = context.getResources().getString(R.string.opp_dine_order_detail_tap);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = model.getIsExpanded() ? context.getResources().getString(R.string.opp_dine_order_detail_hide) : context.getResources().getString(R.string.opp_dine_order_detail_reveal);
        Intrinsics.checkNotNull(string2);
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(context).f(context.getResources().getString(R.string.opp_dine_order_detail_summary_title)).f(str).m(String.valueOf(model.getTotalItems())).f(quantityString);
        String str2 = String.format(string, Arrays.copyOf(new Object[]{string2}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.container.setContentDescription(dVarF.m(str2).m(context.getResources().getString(R.string.opp_dine_order_detail_button)).p());
    }

    private final void setupText(int numItems) {
        String quantityString = this.orderItem.getContext().getResources().getQuantityString(R.plurals.opp_dine_order_detail_number_items, numItems);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        this.orderItem.setText(quantityString);
    }

    public final void fadeTextToWhite() {
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderSummaryLabel, (String) null, Integer.valueOf(this.white));
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderItem, (String) null, Integer.valueOf(this.white));
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderItems, (String) null, Integer.valueOf(this.white));
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderNumber, (String) null, Integer.valueOf(this.white));
        AnimationUtilsKt.fadeViewBackgroundTo(this.topDivider, this.white, 100L, 900L);
        AnimationUtilsKt.fadeViewBackgroundTo(this.bottomDivider, this.white, 100L, 900L);
    }

    public final boolean isExpanded() {
        Model model = this.model;
        return model != null && model.getIsExpanded();
    }

    public final void resetSummaryChrome() {
        clearSummaryHeaderBackground();
        setTextToDefault();
    }

    public final void setExpanded(boolean isExpanded) {
        Model model = this.model;
        if (model != null) {
            model.setExpanded(isExpanded);
            setOrUpdateModel(model);
        }
    }

    public final void setListener(@NotNull Actions listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setOrUpdateModel(@NotNull final Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        TextView textView = this.orderNumber;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.orderTextFormat, Arrays.copyOf(new Object[]{model.getOrderNumber()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = this.orderItems;
        String str2 = String.format(this.orderItemsFormat, Arrays.copyOf(new Object[]{Integer.valueOf(model.getTotalItems())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        this.orderSummaryLabel.setText(model.getOrderSummaryLabel());
        setupText(model.getTotalItems());
        changeArrowDirection(model.getIsExpanded());
        this.container.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCollapsibleView.setOrUpdateModel$lambda$0(this.a, model, view);
            }
        });
        setupAccessibility(model);
    }

    public final void setStandardMoSummaryHeaderChrome() {
        applySummaryHeaderBackground(this.white);
        setTextToDefault();
    }

    public final void setTextToDefault() {
        int color = androidx.core.content.a.getColor(this.topDivider.getContext(), R.color.sb_NB);
        int color2 = androidx.core.content.a.getColor(this.topDivider.getContext(), R.color.opp_dine_menu_footer_divider);
        this.orderSummaryLabel.setTextColor(color);
        this.orderItem.setTextColor(color);
        this.orderItems.setTextColor(color);
        this.orderNumber.setTextColor(color);
        this.topDivider.setBackgroundColor(color2);
        this.bottomDivider.setBackgroundColor(color2);
    }

    public final void setTextToWhite() {
        clearSummaryHeaderBackground();
        this.orderSummaryLabel.setTextColor(this.white);
        this.orderItem.setTextColor(this.white);
        this.orderItems.setTextColor(this.white);
        this.orderNumber.setTextColor(this.white);
        this.topDivider.setBackgroundColor(this.white);
        this.bottomDivider.setBackgroundColor(this.white);
    }

    public final void setWasabiSummaryChrome() {
        clearSummaryHeaderBackground();
        int color = androidx.core.content.a.getColor(this.topDivider.getContext(), R.color.wasabi_order_summary_separator);
        this.orderSummaryLabel.setTextColor(this.white);
        this.orderItem.setTextColor(this.white);
        this.orderItems.setTextColor(this.white);
        this.orderNumber.setTextColor(this.white);
        this.topDivider.setBackgroundColor(color);
        this.bottomDivider.setBackgroundColor(color);
    }
}
