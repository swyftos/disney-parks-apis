package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.support.views.CTASection;
import java.util.ArrayList;
import java.util.Set;
import javax.inject.Inject;
import jo.CTAItemRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r$a;", "Ljo/e;", "Lho/b;", "ctaProvider", "<init>", "(Lho/b;)V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r$a;", "holder", "item", "", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r$a;Ljo/e;)V", "Lho/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r implements com.disney.wdpro.commons.adapter.c<a, CTAItemRow> {

    @NotNull
    private final ho.b ctaProvider;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lbo/c;", "itemBinding", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/r;Lbo/c;)V", "", "g", "()V", "Ljo/e;", "ctaItemRow", "d", "(Ljo/e;)V", "f", "Lbo/c;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private final bo.c itemBinding;
        final /* synthetic */ r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull r rVar, bo.c cVar) {
            super(cVar.getRoot());
            Intrinsics.checkNotNullParameter(cVar, "itemBinding");
            this.this$0 = rVar;
            this.itemBinding = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, com.disney.wdpro.support.views.j jVar) {
            CTASection.c context = aVar.itemBinding.getRoot().getContext();
            if (context instanceof CTASection.c) {
                context.onCallToActionClicked(jVar);
            }
        }

        private final void g() {
            ViewGroup.LayoutParams layoutParams = this.itemBinding.itemCtaSection.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int dimension = (int) this.itemBinding.getRoot().getContext().getResources().getDimension(g2.margin_large);
            marginLayoutParams.setMargins(0, dimension, 0, dimension);
            this.itemBinding.itemCtaSection.setLayoutParams(marginLayoutParams);
        }

        public final void d(@NotNull CTAItemRow ctaItemRow) {
            Intrinsics.checkNotNullParameter(ctaItemRow, "ctaItemRow");
            Set<String> setP = ctaItemRow.getFinderDetailViewModel().p();
            if (setP.contains(com.disney.wdpro.facilityui.util.c.ALL_CTAS)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ho.b ctaProvider = ctaItemRow.getCtaProvider();
            Intrinsics.checkNotNull(ctaProvider);
            for (com.disney.wdpro.support.views.j jVar : ctaProvider.a(ctaItemRow.getFinderDetailViewModel())) {
                if (!setP.contains(jVar.getIdentifier())) {
                    Intrinsics.checkNotNull(jVar);
                    arrayList.add(jVar);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.itemBinding.itemCtaSection.setVisibility(0);
            g();
            this.itemBinding.itemCtaSection.setUpCTAs(arrayList);
            this.itemBinding.itemCtaSection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q
                public final void onCallToActionClicked(com.disney.wdpro.support.views.j jVar2) {
                    r.a.e(this.a, jVar2);
                }
            });
        }

        public final void f() {
            this.itemBinding.itemCtaSection.setVisibility(8);
        }
    }

    @Inject
    public r(@NotNull ho.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        this.ctaProvider = bVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, @NotNull CTAItemRow item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f();
        holder.d(item);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        bo.c cVarC = bo.c.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        return new a(this, cVarC);
    }
}
