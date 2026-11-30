package at;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.views.CTASection;
import ft.CTAItemRow;
import java.util.ArrayList;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.g2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lat/r;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/r$a;", "Lft/e;", "Ldt/b;", "ctaProvider", "<init>", "(Ldt/b;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lat/r$a;", "holder", "item", "", "c", "(Lat/r$a;Lft/e;)V", "Ldt/b;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r implements com.disney.wdpro.commons.adapter.c<a, CTAItemRow> {
    private final dt.b ctaProvider;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lat/r$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lrs/c;", "itemBinding", "<init>", "(Lat/r;Lrs/c;)V", "", "j", "()V", "Lft/e;", "ctaItemRow", "g", "(Lft/e;)V", "i", "Lrs/c;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.f0 {
        private final rs.c itemBinding;
        final /* synthetic */ r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r rVar, rs.c cVar) {
            super(cVar.getRoot());
            Intrinsics.checkNotNullParameter(cVar, "itemBinding");
            this.this$0 = rVar;
            this.itemBinding = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(a aVar, com.disney.wdpro.support.views.j jVar) {
            CTASection.c context = aVar.itemBinding.getRoot().getContext();
            if (context instanceof CTASection.c) {
                context.q0(jVar);
            }
        }

        private final void j() {
            ViewGroup.LayoutParams layoutParams = this.itemBinding.itemCtaSection.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int dimension = (int) this.itemBinding.getRoot().getContext().getResources().getDimension(g2.margin_large);
            marginLayoutParams.setMargins(0, dimension, 0, dimension);
            this.itemBinding.itemCtaSection.setLayoutParams(marginLayoutParams);
        }

        public final void g(CTAItemRow ctaItemRow) {
            Intrinsics.checkNotNullParameter(ctaItemRow, "ctaItemRow");
            Set<String> setP = ctaItemRow.getFinderDetailViewModel().p();
            if (setP.contains(gu.c.ALL_CTAS)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            dt.b ctaProvider = ctaItemRow.getCtaProvider();
            Intrinsics.checkNotNull(ctaProvider);
            for (com.disney.wdpro.support.views.j jVar : ctaProvider.a(ctaItemRow.getFinderDetailViewModel())) {
                if (!setP.contains(jVar.f())) {
                    Intrinsics.checkNotNull(jVar);
                    arrayList.add(jVar);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.itemBinding.itemCtaSection.setVisibility(0);
            j();
            this.itemBinding.itemCtaSection.setUpCTAs(arrayList);
            this.itemBinding.itemCtaSection.setCtaListener(new CTASection.c() { // from class: at.q
                public final void q0(com.disney.wdpro.support.views.j jVar2) {
                    r.a.h(this.a, jVar2);
                }
            });
        }

        public final void i() {
            this.itemBinding.itemCtaSection.setVisibility(8);
        }
    }

    @Inject
    public r(dt.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        this.ctaProvider = bVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, CTAItemRow item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.i();
        holder.g(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        rs.c cVarC = rs.c.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        return new a(this, cVarC);
    }
}
