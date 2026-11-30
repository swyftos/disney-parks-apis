package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailCtaSectionBinding;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "Lcom/disney/wdpro/support/views/CTASection$c;", "ctaListener", "<init>", "(Lcom/disney/wdpro/support/views/CTASection$c;)V", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder;", "Lcom/disney/wdpro/support/views/CTASection$c;", "getCtaListener", "()Lcom/disney/wdpro/support/views/CTASection$c;", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationFacilityMoreActionsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationFacilityMoreActionsRecyclerModel> {
    public static final int VIEW_TYPE = 502;

    @NotNull
    private final CTASection.c ctaListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailCtaSectionBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA;Landroid/view/ViewGroup;)V", "bind", "", "model", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationFacilityMoreActionsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationFacilityMoreActionsDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,34:1\n20#2:35\n*S KotlinDebug\n*F\n+ 1 ReservationFacilityMoreActionsDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationFacilityMoreActionsDA$ViewHolder\n*L\n19#1:35\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailCtaSectionBinding> {
        final /* synthetic */ ReservationFacilityMoreActionsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ReservationFacilityMoreActionsDA reservationFacilityMoreActionsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = reservationFacilityMoreActionsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailCtaSectionBinding dineUiReservationDetailCtaSectionBindingInflate = DineUiReservationDetailCtaSectionBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailCtaSectionBindingInflate, "create(...)");
            super(dineUiReservationDetailCtaSectionBindingInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ReservationFacilityMoreActionsDA reservationFacilityMoreActionsDA, j jVar) {
            reservationFacilityMoreActionsDA.getCtaListener().onCallToActionClicked(jVar);
        }

        public final void bind(@NotNull ReservationFacilityMoreActionsRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            CTASection cTASection = getBinding().reservationDetailCTASection;
            final ReservationFacilityMoreActionsDA reservationFacilityMoreActionsDA = this.this$0;
            cTASection.setUpCTAs(model.getCTAs());
            cTASection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.f
                public final void onCallToActionClicked(j jVar) {
                    ReservationFacilityMoreActionsDA.ViewHolder.bind$lambda$0$0(reservationFacilityMoreActionsDA, jVar);
                }
            });
        }
    }

    @Inject
    public ReservationFacilityMoreActionsDA(@NotNull CTASection.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "ctaListener");
        this.ctaListener = cVar;
    }

    @NotNull
    public final CTASection.c getCtaListener() {
        return this.ctaListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationFacilityMoreActionsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
