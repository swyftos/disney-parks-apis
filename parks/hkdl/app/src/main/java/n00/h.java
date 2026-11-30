package n00;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0007\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ln00/h;", "Lcom/disney/wdpro/commons/adapter/c;", "Ln00/h$c;", "Ln00/h$b;", "<init>", "()V", "", "c", "()I", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Ln00/h$c;", "holder", "item", "", "d", "(Ln00/h$c;Ln00/h$b;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class h implements com.disney.wdpro.commons.adapter.c<c, b> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ln00/h$b;", "Lru/b;", "", "getViewType", "()I", "", "isOrderPlaced", "Z", "f", "()Z", "totalAmountDue", "I", "e", "showEntitlementWarningMessage", "d", "Ln00/g;", "copyModel", "Ln00/g;", "c", "()Ln00/g;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ru.b {
        public static final int $stable = ru.b.$stable;
        private final g copyModel;
        private final boolean isOrderPlaced;
        private final boolean showEntitlementWarningMessage;
        private final int totalAmountDue;

        /* JADX INFO: renamed from: c, reason: from getter */
        public final g getCopyModel() {
            return this.copyModel;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShowEntitlementWarningMessage() {
            return this.showEntitlementWarningMessage;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getTotalAmountDue() {
            return this.totalAmountDue;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsOrderPlaced() {
            return this.isOrderPlaced;
        }

        public int getViewType() {
            return 2001;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Ln00/h$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ln00/h;Landroid/view/ViewGroup;)V", "Ln00/h$b;", "model", "", "f", "(Ln00/h$b;)V", "", "contentDescription", "g", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "dollarTextView", "Landroid/widget/TextView;", "centsTextView", "Landroid/view/View;", "totalPaymentView", "Landroid/view/View;", "totalPaymentTextView", "dollarSignTextView", "", "priceFractionFormat", "Ljava/lang/String;", "entitlementWarningView", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.f0 {
        private final TextView centsTextView;
        private final TextView dollarSignTextView;
        private final TextView dollarTextView;
        private final View entitlementWarningView;
        private final String priceFractionFormat;
        final /* synthetic */ h this$0;
        private final TextView totalPaymentTextView;
        private final View totalPaymentView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, ViewGroup viewGroup) {
            super(u00.g.b(viewGroup, hVar.c(), false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = hVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_dollar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.dollarTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_dollar_cents);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.centsTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.totalPaymentView = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.totalPaymentTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_dollar_sign);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.dollarSignTextView = (TextView) viewFindViewById5;
            String string = viewGroup.getContext().getString(rx.j.opp_dine_menu_price_fraction_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceFractionFormat = string;
            View viewFindViewById6 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_total_payment_entitlement_warning);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.entitlementWarningView = viewFindViewById6;
        }

        public final void f(b model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.totalPaymentTextView.setText(model.getIsOrderPlaced() ? model.getCopyModel().b() : model.getCopyModel().c());
            yz.a aVarC = v00.h.c(model.getTotalAmountDue());
            if (aVarC.f()) {
                this.dollarTextView.setText(String.valueOf(aVarC.d()));
                TextView textView = this.centsTextView;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, this.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(aVarC.b())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                this.dollarSignTextView.setText(rx.j.opp_dine_cart_footer_subtotal_price_minus_symbol);
            } else {
                this.dollarTextView.setText(String.valueOf(aVarC.getDollars()));
                TextView textView2 = this.centsTextView;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format(Locale.US, this.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(aVarC.getCents())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
            }
            View view = this.entitlementWarningView;
            view.setVisibility(model.getShowEntitlementWarningMessage() ? 0 : 8);
            String strA = model.getCopyModel().a();
            if (strA == null || StringsKt.isBlank(strA)) {
                return;
            }
            ((TextView) view.findViewById(rx.f.opp_dine_plan_coupon_title)).setText(model.getCopyModel().a());
        }

        public final void g(CharSequence contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.totalPaymentView.setContentDescription(contentDescription);
        }
    }

    public abstract int c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, b item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new c(this, parent);
    }
}
