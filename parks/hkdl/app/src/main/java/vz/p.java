package vz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xz.OrderListEmptyRecyclerModel;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0015B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lvz/p;", "Lcom/disney/wdpro/commons/adapter/c;", "Lvz/p$c;", "Lxz/g;", "Lvz/p$b;", "actions", "<init>", "(Lvz/p$b;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lvz/p$c;", "holder", "model", "", "d", "(Lvz/p$c;Lxz/g;)V", "Lvz/p$b;", "Companion", "c", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class p implements com.disney.wdpro.commons.adapter.c<c, OrderListEmptyRecyclerModel> {
    private final b actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lvz/p$b;", "", "", "H", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void H();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lvz/p$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Liy/l;", "binding", "<init>", "(Lvz/p;Liy/l;)V", "", "contentDescription", "", "k", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "orderListEmptyIcon", "Landroid/widget/TextView;", "i", "()Landroid/widget/TextView;", "orderListEmptyTitle", "j", "createNewOrderView", "h", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.f0 {
        private final TextView createNewOrderView;
        private final TextView orderListEmptyIcon;
        private final TextView orderListEmptyTitle;
        final /* synthetic */ p this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(final p pVar, iy.l lVar) {
            super(lVar.getRoot());
            Intrinsics.checkNotNullParameter(lVar, "binding");
            this.this$0 = pVar;
            TextView textView = lVar.orderListEmptyIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "orderListEmptyIconTextView");
            this.orderListEmptyIcon = textView;
            TextView textView2 = lVar.orderListEmptyTitleTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "orderListEmptyTitleTextView");
            this.orderListEmptyTitle = textView2;
            TextView textView3 = lVar.mobileOrderMyOrdersNewOrderButton.oppDineCreateNewOrderCta;
            Intrinsics.checkNotNullExpressionValue(textView3, "oppDineCreateNewOrderCta");
            this.createNewOrderView = textView3;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: vz.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p.c.g(pVar, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(p pVar, View view) {
            b bVar = pVar.actions;
            if (bVar != null) {
                bVar.H();
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final TextView getCreateNewOrderView() {
            return this.createNewOrderView;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final TextView getOrderListEmptyIcon() {
            return this.orderListEmptyIcon;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final TextView getOrderListEmptyTitle() {
            return this.orderListEmptyTitle;
        }

        public final void k(CharSequence contentDescription) {
            this.createNewOrderView.setContentDescription(contentDescription);
        }
    }

    public p(b bVar) {
        this.actions = bVar;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, OrderListEmptyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        holder.getOrderListEmptyTitle().setText(model.getTitle());
        holder.getCreateNewOrderView().setText(model.getCta());
        holder.getOrderListEmptyIcon().setText(model.getIcon());
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        iy.l lVarC = iy.l.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(lVarC, "inflate(...)");
        return new c(this, lVarC);
    }
}
