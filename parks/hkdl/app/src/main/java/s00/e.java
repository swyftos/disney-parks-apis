package s00;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ls00/e;", "Lcom/disney/wdpro/commons/adapter/c;", "Ls00/e$b;", "Lt00/u;", "<init>", "()V", "", "c", "()I", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Ls00/e$b;", "holder", "item", "", "d", "(Ls00/e$b;Lt00/u;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class e implements com.disney.wdpro.commons.adapter.c<b, t00.u> {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Ls00/e$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ls00/e;Landroid/view/ViewGroup;)V", "Lt00/u;", "item", "", "f", "(Lt00/u;)V", "", "text", "i", "(Ljava/lang/CharSequence;)V", "", "titleFirstFormat", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "titleRegularFormat", "h", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        final /* synthetic */ e this$0;
        private final String titleFirstFormat;
        private final String titleRegularFormat;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(eVar.c(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = eVar;
            String string = viewGroup.getContext().getString(rx.j.opp_dine_plan_combo_meal_title_first_description_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.titleFirstFormat = string;
            String string2 = viewGroup.getContext().getString(rx.j.opp_dine_plan_combo_meal_title_description_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.titleRegularFormat = string2;
        }

        public final void f(t00.u item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((TextView) ((RecyclerView.f0) this).itemView.findViewById(rx.f.oppDineReceiptModifierComboTitle)).setText(item.getTitle());
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTitleFirstFormat() {
            return this.titleFirstFormat;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getTitleRegularFormat() {
            return this.titleRegularFormat;
        }

        public final void i(CharSequence text) {
            Intrinsics.checkNotNullParameter(text, "text");
            ((RecyclerView.f0) this).itemView.findViewById(rx.f.oppDineReceiptModifierComboTitleContainer).setContentDescription(text);
        }
    }

    public abstract int c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, t00.u item) {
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
