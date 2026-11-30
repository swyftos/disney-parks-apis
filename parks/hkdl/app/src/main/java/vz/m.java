package vz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import xz.NewOrderButtonRecyclerModel;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0013\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lvz/m;", "Lcom/disney/wdpro/commons/adapter/c;", "Lvz/m$c;", "Lxz/d;", "Lvz/m$b;", "actions", "<init>", "(Lvz/m$b;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lvz/m$c;", "holder", "item", "", "c", "(Lvz/m$c;Lxz/d;)V", "Lvz/m$b;", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class m implements com.disney.wdpro.commons.adapter.c<c, NewOrderButtonRecyclerModel> {
    private final b actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lvz/m$b;", "", "", "H", "()V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void H();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lvz/m$c;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Liy/b;", "binding", "Lvz/m$b;", "actions", "<init>", "(Liy/b;Lvz/m$b;)V", "", "contentDescription", "", "i", "(Ljava/lang/CharSequence;)V", "Liy/b;", "h", "()Liy/b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends RecyclerView.f0 {
        private final iy.b binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(iy.b bVar, final b bVar2) {
            super(bVar.getRoot());
            Intrinsics.checkNotNullParameter(bVar, "binding");
            Intrinsics.checkNotNullParameter(bVar2, "actions");
            this.binding = bVar;
            bVar.newOrderButtonLayout.oppDineCreateNewOrderCta.setOnClickListener(new View.OnClickListener() { // from class: vz.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.c.g(bVar2, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(b bVar, View view) {
            bVar.H();
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final iy.b getBinding() {
            return this.binding;
        }

        public final void i(CharSequence contentDescription) {
            this.binding.newOrderButtonLayout.oppDineCreateNewOrderCta.setContentDescription(contentDescription);
        }
    }

    public m(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "actions");
        this.actions = bVar;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, NewOrderButtonRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().newOrderButtonLayout.oppDineCreateNewOrderCta.setText(item.getCta());
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        iy.b bVarC = iy.b.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(bVarC, "inflate(...)");
        return new c(bVarC, this.actions);
    }
}
