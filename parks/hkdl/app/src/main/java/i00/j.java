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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Li00/j;", "Lcom/disney/wdpro/commons/adapter/c;", "Li00/j$b;", "Li00/h$b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Li00/j$b;", "holder", "item", "", "c", "(Li00/j$b;Li00/h$b;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class j implements com.disney.wdpro.commons.adapter.c<b, h.ItemSummary> {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Li00/j$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Liy/j;", "binding", "<init>", "(Li00/j;Liy/j;)V", "Li00/h$b;", "item", "", "f", "(Li00/h$b;)V", "", "charSequence", "g", "(Ljava/lang/CharSequence;)V", "h", "Liy/j;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "packagingSelection", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "lightText", "I", "wasabiBackground", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private final iy.j binding;
        private final ConstraintLayout container;
        private final int lightText;
        private final TextView packagingSelection;
        final /* synthetic */ j this$0;
        private final TextView title;
        private final int wasabiBackground;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j jVar, iy.j jVar2) {
            super(jVar2.getRoot());
            Intrinsics.checkNotNullParameter(jVar2, "binding");
            this.this$0 = jVar;
            this.binding = jVar2;
            TextView textView = jVar2.itemSummary;
            Intrinsics.checkNotNullExpressionValue(textView, "itemSummary");
            this.title = textView;
            TextView textView2 = jVar2.packagingSelection;
            Intrinsics.checkNotNullExpressionValue(textView2, "packagingSelection");
            this.packagingSelection = textView2;
            ConstraintLayout constraintLayout = jVar2.itemSummaryContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "itemSummaryContainer");
            this.container = constraintLayout;
            this.lightText = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.sb_BB);
            this.wasabiBackground = androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), rx.b.wasabi_order_summary_background);
        }

        public final void f(h.ItemSummary item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setTextColor(this.lightText);
            this.packagingSelection.setTextColor(this.lightText);
            this.container.setBackgroundColor(this.wasabiBackground);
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
    public void onBindViewHolder(b holder, h.ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        iy.j jVarC = iy.j.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jVarC, "inflate(...)");
        return new b(this, jVarC);
    }
}
