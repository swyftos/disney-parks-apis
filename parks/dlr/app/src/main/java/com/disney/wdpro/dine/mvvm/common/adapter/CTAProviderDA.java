package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailCtaSectionBinding;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderRecyclerModel;", "Lcom/disney/wdpro/support/views/h;", "ctaProvider", "Lcom/disney/wdpro/support/views/CTASection$c;", "ctaListener", "<init>", "(Lcom/disney/wdpro/support/views/h;Lcom/disney/wdpro/support/views/CTASection$c;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderRecyclerModel;)V", "Lcom/disney/wdpro/support/views/h;", "Lcom/disney/wdpro/support/views/CTASection$c;", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CTAProviderDA implements c<ViewHolder, CTAProviderRecyclerModel> {

    @NotNull
    private final CTASection.c ctaListener;

    @NotNull
    private final h ctaProvider;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailCtaSectionBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA;Landroid/view/ViewGroup;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCTAProviderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CTAProviderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,35:1\n20#2:36\n*S KotlinDebug\n*F\n+ 1 CTAProviderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/CTAProviderDA$ViewHolder\n*L\n25#1:36\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailCtaSectionBinding> {
        final /* synthetic */ CTAProviderDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull CTAProviderDA cTAProviderDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = cTAProviderDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailCtaSectionBinding dineUiReservationDetailCtaSectionBindingInflate = DineUiReservationDetailCtaSectionBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailCtaSectionBindingInflate, "create(...)");
            super(dineUiReservationDetailCtaSectionBindingInflate);
            CTASection cTASection = getBinding().reservationDetailCTASection;
            cTASection.setUpCTAs(cTAProviderDA.ctaProvider);
            cTASection.setCtaListener(cTAProviderDA.ctaListener);
        }
    }

    public CTAProviderDA(@NotNull h hVar, @NotNull CTASection.c cVar) {
        Intrinsics.checkNotNullParameter(hVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(cVar, "ctaListener");
        this.ctaProvider = hVar;
        this.ctaListener = cVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull CTAProviderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }
}
