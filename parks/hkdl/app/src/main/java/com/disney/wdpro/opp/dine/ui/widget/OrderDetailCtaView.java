package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0003&'(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$c;", "model", "", "g", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$c;)V", "h", "", "f", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$c;)Z", "setupAccessibility", "", "charSequence", "setAccessibilityChangeArrivalWindowButton", "(Ljava/lang/CharSequence;)V", "setAccessibilityOrderActionButton", "setAccessibilityCancelButton", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$a;", "listener", "setListener", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$a;)V", "setOrUpdateModel", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$a;", "Landroid/widget/Button;", "orderActionButton", "Landroid/widget/Button;", "Landroid/widget/TextView;", "changeArrivalWindowButton", "Landroid/widget/TextView;", "cancelOrderButton", "Companion", "b", "c", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCtaView extends LinearLayout {
    private final TextView cancelOrderButton;
    private final TextView changeArrivalWindowButton;
    private a listener;
    private final Button orderActionButton;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$a;", "", "", "M0", "()V", "U0", "J1", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void J1();

        void M0();

        void U0();
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$c;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailCtaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        View.inflate(context, rx.h.opp_dine_order_detail_cta_loader_view, this);
        View viewFindViewById = findViewById(rx.f.opp_dine_order_state_transition_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        this.orderActionButton = button;
        button.setMaxLines(1);
        ViewExtKt.h(button, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView.b(this.a, view);
            }
        });
        View viewFindViewById2 = findViewById(rx.f.opp_dine_order_change_arrival_window_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.changeArrivalWindowButton = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView.d(this.a, view);
            }
        });
        View viewFindViewById3 = findViewById(rx.f.opp_dine_order_cancel_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.cancelOrderButton = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView.e(this.a, view);
            }
        });
    }

    public static void b(OrderDetailCtaView orderDetailCtaView, View view) {
        a aVar = orderDetailCtaView.listener;
        if (aVar != null) {
            aVar.M0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(OrderDetailCtaView orderDetailCtaView, View view) {
        a aVar = orderDetailCtaView.listener;
        if (aVar != null) {
            aVar.U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(OrderDetailCtaView orderDetailCtaView, View view) {
        a aVar = orderDetailCtaView.listener;
        if (aVar != null) {
            aVar.J1();
        }
    }

    private final boolean f(c model) {
        throw null;
    }

    private final void g(c model) {
        throw null;
    }

    private final void h(c model) {
        Button button = this.orderActionButton;
        if (f(model)) {
            u00.g.h(button);
        } else {
            u00.g.f(button);
        }
        throw null;
    }

    private final void setAccessibilityCancelButton(CharSequence charSequence) {
        this.cancelOrderButton.setContentDescription(charSequence);
    }

    private final void setAccessibilityChangeArrivalWindowButton(CharSequence charSequence) {
        this.changeArrivalWindowButton.setContentDescription(charSequence);
    }

    private final void setAccessibilityOrderActionButton(CharSequence charSequence) {
        this.orderActionButton.setContentDescription(charSequence);
    }

    private final void setupAccessibility(c model) {
        new k70.d(getContext());
        throw null;
    }

    public final void setListener(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setOrUpdateModel(c model) {
        Intrinsics.checkNotNullParameter(model, "model");
        h(model);
        g(model);
        setupAccessibility(model);
    }
}
