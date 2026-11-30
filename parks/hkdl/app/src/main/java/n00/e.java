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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0007\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ln00/e;", "Lcom/disney/wdpro/commons/adapter/c;", "Ln00/e$c;", "Ln00/e$b;", "<init>", "()V", "", "c", "()I", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Ln00/e$c;", "holder", "item", "", "d", "(Ln00/e$c;Ln00/e$b;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class e implements com.disney.wdpro.commons.adapter.c<c, b> {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ln00/e$b;", "Lru/b;", "", "getViewType", "()I", "", "label", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lyz/a;", "priceModel", "Lyz/a;", "d", "()Lyz/a;", "", "isPromotion", "Z", "e", "()Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ru.b {
        public static final int $stable = ru.b.$stable;
        private final boolean isPromotion;
        private final String label;
        private final yz.a priceModel;

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final yz.a getPriceModel() {
            return this.priceModel;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsPromotion() {
            return this.isPromotion;
        }

        public int getViewType() {
            return 1998;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Ln00/e$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ln00/e;Landroid/view/ViewGroup;)V", "Ln00/e$b;", "model", "", "h", "(Ln00/e$b;)V", "f", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "priceTextView", "g", "()Landroid/widget/TextView;", "", "positivePriceFormat", "Ljava/lang/String;", "negativePriceFormat", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.f0 {
        private final TextView labelTextView;
        private final String negativePriceFormat;
        private final String positivePriceFormat;
        private final TextView priceTextView;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar, ViewGroup viewGroup) {
            super(u00.g.b(viewGroup, eVar.c(), false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = eVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_label_and_price_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.labelTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_label_and_price_label_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.priceTextView = (TextView) viewFindViewById2;
            String string = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_common_price_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.positivePriceFormat = string;
            String string2 = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_common_price_format_negative);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.negativePriceFormat = string2;
        }

        private final void h(b model) {
            this.labelTextView.setText(model.getIsPromotion() ? com.disney.wdpro.support.font.a.b(((RecyclerView.f0) this).itemView.getContext(), model.getLabel(), rx.k.opp_dine_review_promotion_label, com.disney.wdpro.support.font.a.c(((RecyclerView.f0) this).itemView.getContext())) : model.getLabel());
        }

        public final void f(b model) {
            Intrinsics.checkNotNullParameter(model, "model");
            h(model);
            yz.a priceModel = model.getPriceModel();
            TextView textView = this.priceTextView;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, priceModel.f() ? this.negativePriceFormat : this.positivePriceFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceModel.d()), Integer.valueOf(priceModel.b())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextView getPriceTextView() {
            return this.priceTextView;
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
