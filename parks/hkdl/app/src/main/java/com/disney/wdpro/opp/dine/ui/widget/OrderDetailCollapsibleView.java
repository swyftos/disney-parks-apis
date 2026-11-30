package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import rx.i;
import rx.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fJ\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0014J\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u0014J\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0014J\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0014J\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00105\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010+R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;¨\u0006="}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$b;", "model", "", "setupAccessibility", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$b;)V", "", "numItems", "setupText", "(I)V", "color", "a", "b", "()V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$a;", "listener", "setListener", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$a;)V", "setOrUpdateModel", "g", "f", "e", "h", "d", "", "c", "()Z", "isExpanded", "setExpanded", "(Z)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$a;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "orderNumber", "Landroid/widget/TextView;", "orderItems", "orderItem", "Landroid/widget/ImageView;", "orderArrow", "Landroid/widget/ImageView;", "Landroid/view/View;", "topDivider", "Landroid/view/View;", "bottomDivider", "orderSummaryLabel", "", "orderTextFormat", "Ljava/lang/String;", "orderItemsFormat", "white", "I", "transparent", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCollapsibleView extends LinearLayout {
    private final View bottomDivider;
    private final ConstraintLayout container;
    private a listener;
    private final ImageView orderArrow;
    private final TextView orderItem;
    private final TextView orderItems;
    private final String orderItemsFormat;
    private final TextView orderNumber;
    private final TextView orderSummaryLabel;
    private final String orderTextFormat;
    private final View topDivider;
    private final int transparent;
    private final int white;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$a;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCollapsibleView$b;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailCollapsibleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.white = androidx.core.content.a.getColor(context, rx.b.white);
        this.transparent = androidx.core.content.a.getColor(context, rx.b.transparent);
        View.inflate(context, rx.h.opp_dine_order_detail_collapsible, this);
        ConstraintLayout constraintLayoutFindViewById = findViewById(rx.f.opp_dine_collapsible_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.container = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(rx.f.opp_dine_collapsible_order_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.orderNumber = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(rx.f.opp_dine_collapsible_order_items);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.orderItems = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(rx.f.opp_dine_collapsible_order_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.orderItem = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(rx.f.opp_dine_collapsible_order_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.orderArrow = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(rx.f.opp_dine_collapsible_top_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.topDivider = viewFindViewById5;
        View viewFindViewById6 = findViewById(rx.f.opp_dine_collapsible_bottom_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(rx.f.opp_dine_collapsible_order_summary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.orderSummaryLabel = (TextView) viewFindViewById7;
        String string = context.getString(j.opp_dine_order_detail_order_num_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.orderTextFormat = string;
        String string2 = context.getString(j.opp_dine_order_detail_order_total_items);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.orderItemsFormat = string2;
    }

    private final void a(int color) {
        setBackgroundColor(color);
        this.container.setBackgroundColor(color);
    }

    private final void b() {
        a(this.transparent);
    }

    private final void setupAccessibility(b model) {
        this.container.getContext();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        throw null;
    }

    private final void setupText(int numItems) {
        String quantityString = this.orderItem.getContext().getResources().getQuantityString(i.opp_dine_order_detail_number_items, numItems);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        this.orderItem.setText(quantityString);
    }

    public final boolean c() {
        return false;
    }

    public final void d() {
        b();
        f();
    }

    public final void e() {
        a(this.white);
        f();
    }

    public final void f() {
        int color = androidx.core.content.a.getColor(this.topDivider.getContext(), rx.b.sb_NB);
        int color2 = androidx.core.content.a.getColor(this.topDivider.getContext(), rx.b.opp_dine_menu_footer_divider);
        this.orderSummaryLabel.setTextColor(color);
        this.orderItem.setTextColor(color);
        this.orderItems.setTextColor(color);
        this.orderNumber.setTextColor(color);
        this.topDivider.setBackgroundColor(color2);
        this.bottomDivider.setBackgroundColor(color2);
    }

    public final void g() {
        b();
        this.orderSummaryLabel.setTextColor(this.white);
        this.orderItem.setTextColor(this.white);
        this.orderItems.setTextColor(this.white);
        this.orderNumber.setTextColor(this.white);
        this.topDivider.setBackgroundColor(this.white);
        this.bottomDivider.setBackgroundColor(this.white);
    }

    public final void h() {
        b();
        int color = androidx.core.content.a.getColor(this.topDivider.getContext(), rx.b.wasabi_order_summary_separator);
        this.orderSummaryLabel.setTextColor(this.white);
        this.orderItem.setTextColor(this.white);
        this.orderItems.setTextColor(this.white);
        this.orderNumber.setTextColor(this.white);
        this.topDivider.setBackgroundColor(color);
        this.bottomDivider.setBackgroundColor(color);
    }

    public final void setExpanded(boolean isExpanded) {
    }

    public final void setListener(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setOrUpdateModel(b model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        throw null;
    }
}
