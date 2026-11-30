package vz;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.animations.SnowballStatusBar;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0016\u0017\u0018\u0019B\u001d\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u001a"}, d2 = {"Lvz/g;", "Lcom/disney/wdpro/commons/adapter/c;", "Lvz/g$a;", "Lxz/b;", "Lvz/g$c;", "cardWithStatusBarListener", "Lvz/d$a;", "cardListener", "<init>", "(Lvz/g$c;Lvz/d$a;)V", "Landroid/view/ViewGroup;", "parent", "g", "(Landroid/view/ViewGroup;)Lvz/g$a;", "holder", "item", "", "f", "(Lvz/g$a;Lxz/b;)V", "Lvz/g$c;", "Lvz/d$a;", "Companion", "c", "d", "a", "b", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class g implements com.disney.wdpro.commons.adapter.c<a, xz.b> {
    private vz.d.a cardListener;
    private c cardWithStatusBarListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\nR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lvz/g$a;", "Lvz/d;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lvz/g;Landroid/view/ViewGroup;)V", "Lxz/b;", "item", "", "s", "(Lxz/b;)V", "t", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "q", "(Lxz/b;Lcom/disney/wdpro/opp/dine/data/services/order/model/g;)V", "w", "r", "()V", "p", "o", "Landroid/widget/Button;", "cardMainButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/opp/dine/animations/SnowballStatusBar;", "statusBar", "Lcom/disney/wdpro/opp/dine/animations/SnowballStatusBar;", "Landroid/view/View;", "arrivalWindowDivider", "Landroid/view/View;", "arrivalWindowContainer", "Landroid/widget/TextView;", "arrivalWindowHeaderText", "Landroid/widget/TextView;", "arrivalWindowTimeText", "", "arrivalWindowTextFormat", "Ljava/lang/String;", "Landroid/widget/LinearLayout;", "containerLocation", "Landroid/widget/LinearLayout;", "containerStatus", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class a extends vz.d {
        private final View arrivalWindowContainer;
        private final View arrivalWindowDivider;
        private final TextView arrivalWindowHeaderText;
        private final String arrivalWindowTextFormat;
        private final TextView arrivalWindowTimeText;
        private final Button cardMainButton;
        private final LinearLayout containerLocation;
        private final LinearLayout containerStatus;
        private final SnowballStatusBar statusBar;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, ViewGroup viewGroup) {
            super(viewGroup, rx.h.opp_dine_my_orders_list_card_with_button);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = gVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_card_main_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardMainButton = (Button) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_status_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.statusBar = (SnowballStatusBar) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_arrival_time_window_header_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.arrivalWindowDivider = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_arrival_time_window_header_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.arrivalWindowContainer = viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_arrival_time_window_header_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.arrivalWindowHeaderText = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_arrival_time_window_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.arrivalWindowTimeText = (TextView) viewFindViewById6;
            String string = ((RecyclerView.f0) this).itemView.getContext().getResources().getString(rx.j.opp_dine_arrival_window_time_brick_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.arrivalWindowTextFormat = string;
            View viewFindViewById7 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.order_list_card_location);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById7;
            this.containerLocation = linearLayout;
            View viewFindViewById8 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_card_status_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            LinearLayout linearLayout2 = (LinearLayout) viewFindViewById8;
            this.containerStatus = linearLayout2;
            linearLayout.setFocusable(true);
            linearLayout2.setFocusable(true);
        }

        private final void p(xz.b item) {
            item.f();
            if (item.getState() != 1 || !item.m()) {
                ViewExtKt.f(this.arrivalWindowDivider);
                ViewExtKt.f(this.arrivalWindowContainer);
                return;
            }
            ViewExtKt.g(this.arrivalWindowDivider);
            ViewExtKt.g(this.arrivalWindowContainer);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), this.arrivalWindowTextFormat, Arrays.copyOf(new Object[]{null, null}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ViewExtKt.g(this.arrivalWindowTimeText);
            this.arrivalWindowTimeText.setText(str);
            TextView textView = this.arrivalWindowHeaderText;
            item.g();
            textView.setText((CharSequence) null);
        }

        private final void q(xz.b item, com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder) {
            c cVar = this.this$0.cardWithStatusBarListener;
            if (cVar != null) {
                if (!item.getHideStatusProgressBar()) {
                    this.statusBar.t();
                }
                cVar.B1(oppOrder);
            }
        }

        private final void r() {
            ViewExtKt.f(this.primaryStatus);
            ViewExtKt.f(this.secondaryStatus);
            ViewExtKt.f(this.statusBar);
        }

        private final void s(xz.b item) {
            if (item.getShowMainButton()) {
                t(item);
            } else {
                ViewExtKt.f(this.cardMainButton);
            }
        }

        private final void t(final xz.b item) {
            String mainButtonCtaDisplayText;
            ViewExtKt.g(this.cardMainButton);
            this.cardMainButton.setMaxLines(1);
            item.f();
            int state = item.getState();
            if (state != 2 || (mainButtonCtaDisplayText = item.getMainButtonCtaDisplayText()) == null || mainButtonCtaDisplayText.length() == 0) {
                if (state == 2 || state == 3) {
                    Button button = this.cardMainButton;
                    item.g();
                    button.setText((CharSequence) null);
                    Button button2 = this.cardMainButton;
                    button2.setContentDescription(new k70.d(button2.getContext()).a(rx.j.opp_dine_accessibility_my_order_details_text).o());
                    g.e(this.this$0);
                    Button button3 = this.cardMainButton;
                    final g gVar = this.this$0;
                    button3.setOnClickListener(new View.OnClickListener() { // from class: vz.e
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            g.a.u(gVar, item, view);
                        }
                    });
                    return;
                }
                item.m();
            }
            Button button4 = this.cardMainButton;
            String mainButtonCtaDisplayText2 = item.getMainButtonCtaDisplayText();
            if (mainButtonCtaDisplayText2 == null) {
                com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder = item.getOppOrder();
                String strA = oppOrder != null ? oppOrder.a() : null;
                item.g();
                mainButtonCtaDisplayText2 = hy.b.a(strA, null);
            }
            button4.setText(mainButtonCtaDisplayText2);
            g.e(this.this$0);
            ViewExtKt.h(this.cardMainButton, new View.OnClickListener() { // from class: vz.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.a.v(item, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u(g gVar, xz.b bVar, View view) {
            vz.d.a aVar = gVar.cardListener;
            if (aVar != null) {
                aVar.Z0(bVar.getOppOrder());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(xz.b bVar, a aVar, View view) {
            com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder = bVar.getOppOrder();
            if (oppOrder != null) {
                aVar.q(bVar, oppOrder);
            }
        }

        private final void w(xz.b item) {
            if (item.getHideStatusProgressBar()) {
                ViewExtKt.f(this.statusBar);
                item.q(false);
                return;
            }
            ViewExtKt.g(this.statusBar);
            int state = item.getState();
            if (state == 1) {
                item.f();
                item.m();
                if (item.getIsShowAnimation()) {
                    this.statusBar.s();
                } else {
                    this.statusBar.n();
                }
            } else if (state != 2) {
                if (state != 3) {
                    this.statusBar.n();
                } else if (item.getIsFromDashboard()) {
                    r();
                } else if (item.getIsShowAnimation()) {
                    this.statusBar.o();
                    this.statusBar.u();
                } else {
                    this.statusBar.p();
                }
            } else if (item.getIsFromDashboard()) {
                r();
            } else if (item.getIsShowAnimation()) {
                this.statusBar.n();
                this.statusBar.t();
            } else {
                this.statusBar.o();
            }
            item.q(false);
        }

        public final void o(xz.b item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.g(item, this.this$0.cardListener);
            s(item);
            w(item);
            p(item);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lvz/g$c;", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "", "B1", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/g;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void B1(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lvz/g$d;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface d {
    }

    public g(c cVar, vz.d.a aVar) {
        this.cardWithStatusBarListener = cVar;
        this.cardListener = aVar;
    }

    public static final /* synthetic */ d e(g gVar) {
        gVar.getClass();
        return null;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, xz.b item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.o(item);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }
}
