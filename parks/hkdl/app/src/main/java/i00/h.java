package i00;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Li00/h;", "Lcom/disney/wdpro/commons/adapter/c;", "Li00/h$c;", "Li00/h$b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Li00/h$c;", "holder", "item", "", "c", "(Li00/h$c;Li00/h$b;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class h implements com.disney.wdpro.commons.adapter.c<c, ItemSummary> {

    /* JADX INFO: renamed from: i00.h$b, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\u0004J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Li00/h$b;", "Lru/b;", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "titleLabel", "Ljava/lang/String;", "getTitleLabel", "orderState", "I", "c", "packagingOption", "d", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemSummary extends ru.b {
        public static final int $stable = ru.b.$stable;
        private final int orderState;
        private final String packagingOption;
        private final String titleLabel;

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getOrderState() {
            return this.orderState;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPackagingOption() {
            return this.packagingOption;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemSummary)) {
                return false;
            }
            ItemSummary itemSummary = (ItemSummary) other;
            return Intrinsics.areEqual(this.titleLabel, itemSummary.titleLabel) && this.orderState == itemSummary.orderState && Intrinsics.areEqual(this.packagingOption, itemSummary.packagingOption);
        }

        public int getViewType() {
            return 2409;
        }

        public int hashCode() {
            int iHashCode = ((this.titleLabel.hashCode() * 31) + Integer.hashCode(this.orderState)) * 31;
            String str = this.packagingOption;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ItemSummary(titleLabel=" + this.titleLabel + ", orderState=" + this.orderState + ", packagingOption=" + this.packagingOption + ")";
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Li00/h$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Liy/j;", "binding", "<init>", "(Li00/h;Liy/j;)V", "", "isReadyForPickUp", "", "i", "(Z)V", "Li00/h$b;", "item", "f", "(Li00/h$b;)V", "", "charSequence", "g", "(Ljava/lang/CharSequence;)V", "h", "Liy/j;", "getBinding", "()Liy/j;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "packagingSelection", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "lightBlue", "I", "darkBlue", "twentyPercentBackground", "cartBackground", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.f0 {
        private final iy.j binding;
        private final int cartBackground;
        private ConstraintLayout container;
        private final int darkBlue;
        private final int lightBlue;
        private TextView packagingSelection;
        final /* synthetic */ h this$0;
        private TextView title;
        private final int twentyPercentBackground;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, iy.j jVar) {
            super(jVar.getRoot());
            Intrinsics.checkNotNullParameter(jVar, "binding");
            this.this$0 = hVar;
            this.binding = jVar;
            TextView textView = jVar.itemSummary;
            Intrinsics.checkNotNullExpressionValue(textView, "itemSummary");
            this.title = textView;
            TextView textView2 = jVar.packagingSelection;
            Intrinsics.checkNotNullExpressionValue(textView2, "packagingSelection");
            this.packagingSelection = textView2;
            ConstraintLayout constraintLayout = jVar.itemSummaryContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "itemSummaryContainer");
            this.container = constraintLayout;
            this.lightBlue = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.sb_BB);
            this.darkBlue = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.sb_NB);
            this.twentyPercentBackground = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.opp_dine_order_detail_ready_for_pick_up_expanded_items_background_at_20_percent);
            this.cartBackground = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.opp_dine_order_detail_cart_background);
        }

        private final void i(boolean isReadyForPickUp) {
            int i = isReadyForPickUp ? this.lightBlue : this.darkBlue;
            this.title.setTextColor(i);
            this.packagingSelection.setTextColor(i);
            this.container.setBackgroundColor(isReadyForPickUp ? this.twentyPercentBackground : this.cartBackground);
        }

        public final void f(ItemSummary item) {
            Intrinsics.checkNotNullParameter(item, "item");
            i(item.getOrderState() == 3);
            u00.g.i(this.packagingSelection, item.getPackagingOption());
        }

        public final void g(CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            this.packagingSelection.setContentDescription(charSequence);
        }

        public final void h(CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            this.title.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        iy.j jVarC = iy.j.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jVarC, "inflate(...)");
        return new c(this, jVarC);
    }
}
