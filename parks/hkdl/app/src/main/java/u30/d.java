package u30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001'B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R.\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lu30/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lu30/d$a;", "Lkotlin/Function1;", "Lcom/disney/wdpro/payments/models/a;", "", "onAddressClickListener", "Lkotlin/Function0;", "onAddressSelectedListener", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "L", "(Landroid/view/ViewGroup;I)Lu30/d$a;", "getItemCount", "()I", "holder", "position", "K", "(Lu30/d$a;I)V", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "value", "selectedAddress", "Lcom/disney/wdpro/payments/models/a;", "J", "()Lcom/disney/wdpro/payments/models/a;", "N", "(Lcom/disney/wdpro/payments/models/a;)V", "", "addressList", "Ljava/util/List;", "getAddressList", "()Ljava/util/List;", "M", "(Ljava/util/List;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class d extends RecyclerView.h<a> {
    private List<? extends com.disney.wdpro.payments.models.a> addressList;
    private final Function1<com.disney.wdpro.payments.models.a, Unit> onAddressClickListener;
    private final Function0<Unit> onAddressSelectedListener;
    private com.disney.wdpro.payments.models.a selectedAddress;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lu30/d$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lnp/t;", "cardBinding", "<init>", "(Lu30/d;Lnp/t;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "", "i", "(Lcom/disney/wdpro/payments/models/a;)V", "binding", "Lnp/t;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.f0 {
        private np.t binding;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, np.t tVar) {
            super(tVar.b());
            Intrinsics.checkNotNullParameter(tVar, "cardBinding");
            this.this$0 = dVar;
            this.binding = tVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(d dVar, com.disney.wdpro.payments.models.a aVar, View view) {
            dVar.N(aVar);
            dVar.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(d dVar, com.disney.wdpro.payments.models.a aVar, View view) {
            dVar.N(aVar);
            dVar.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(d dVar, com.disney.wdpro.payments.models.a aVar, View view) {
            dVar.onAddressClickListener.invoke(aVar);
        }

        public final void i(final com.disney.wdpro.payments.models.a address) {
            Intrinsics.checkNotNullParameter(address, "address");
            np.t tVar = this.binding;
            final d dVar = this.this$0;
            tVar.addressFirstLine.setText(address.a());
            tVar.addressSecondLine.setText(address.c() + ", " + address.f() + " " + address.e());
            tVar.addressRadioButton.setOnClickListener(new View.OnClickListener() { // from class: u30.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a.j(dVar, address, view);
                }
            });
            tVar.addressContainer.setOnClickListener(new View.OnClickListener() { // from class: u30.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a.k(dVar, address, view);
                }
            });
            tVar.addressSelectEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: u30.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a.l(dVar, address, view);
                }
            });
            tVar.addressRadioButton.setChecked(Intrinsics.areEqual(address, dVar.getSelectedAddress()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(Function1<? super com.disney.wdpro.payments.models.a, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "onAddressClickListener");
        Intrinsics.checkNotNullParameter(function0, "onAddressSelectedListener");
        this.onAddressClickListener = function1;
        this.onAddressSelectedListener = function0;
        this.addressList = CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final com.disney.wdpro.payments.models.a getSelectedAddress() {
        return this.selectedAddress;
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.payments.models.a aVar = (com.disney.wdpro.payments.models.a) CollectionsKt.getOrNull(this.addressList, position);
        if (aVar != null) {
            holder.i(aVar);
        }
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        np.t tVarC = np.t.c(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(tVarC, "inflate(...)");
        return new a(this, tVarC);
    }

    public final void M(List<? extends com.disney.wdpro.payments.models.a> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.addressList = list;
        notifyDataSetChanged();
    }

    public final void N(com.disney.wdpro.payments.models.a aVar) {
        this.selectedAddress = aVar;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.addressList.size();
    }
}
