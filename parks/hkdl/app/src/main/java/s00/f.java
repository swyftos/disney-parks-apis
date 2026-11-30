package s00;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ls00/f;", "Lcom/disney/wdpro/commons/adapter/c;", "Ls00/f$b;", "Lt00/v;", "<init>", "()V", "", "c", "()I", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Ls00/f$b;", "holder", "item", "", "d", "(Ls00/f$b;Lt00/v;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class f implements com.disney.wdpro.commons.adapter.c<b, t00.v> {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ls00/f$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ls00/f;Landroid/view/ViewGroup;)V", "Lt00/v;", "recyclerModel", "", "f", "(Lt00/v;)V", "Landroid/widget/TextView;", "modifierTitle", "Landroid/widget/TextView;", "detailTextView", "Landroid/view/View;", "noModifierLineView", "Landroid/view/View;", "", "leftMarginModifierSize", "I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private final TextView detailTextView;
        private final int leftMarginModifierSize;
        private final TextView modifierTitle;
        private final View noModifierLineView;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(fVar.c(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = fVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_receipt_modifier_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.modifierTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_receipt_detail_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.detailTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_receipt_no_price_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.noModifierLineView = viewFindViewById3;
            this.leftMarginModifierSize = ((RecyclerView.f0) this).itemView.getResources().getDimensionPixelSize(rx.c.margin_normal);
        }

        public final void f(t00.v recyclerModel) {
            Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
            Context context = ((RecyclerView.f0) this).itemView.getContext();
            ((RecyclerView.f0) this).itemView.setTag(recyclerModel.getId());
            this.modifierTitle.setText(recyclerModel.e(context));
            if (recyclerModel.l()) {
                ViewGroup.LayoutParams layoutParams = this.modifierTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins(this.leftMarginModifierSize, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                this.modifierTitle.setLayoutParams(layoutParams2);
            }
            String strG = recyclerModel.g(context);
            if (TextUtils.isEmpty(strG)) {
                this.detailTextView.setVisibility(8);
                this.noModifierLineView.setVisibility(0);
            } else {
                this.detailTextView.setText(strG);
                this.noModifierLineView.setVisibility(8);
                this.detailTextView.setVisibility(0);
            }
        }
    }

    public abstract int c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, t00.v item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
