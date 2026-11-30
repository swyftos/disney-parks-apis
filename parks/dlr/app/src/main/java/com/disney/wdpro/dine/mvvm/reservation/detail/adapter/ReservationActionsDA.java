package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.cta.CancelCTA;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001a2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\f2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "Lcom/disney/wdpro/support/views/CTASection$c;", "ctaListener", "<init>", "(Lcom/disney/wdpro/support/views/CTASection$c;)V", "Landroid/view/View;", "binding", "Lcom/disney/wdpro/support/views/j;", "callToAction", "", "animateAndNotifyCancelAction", "(Landroid/view/View;Lcom/disney/wdpro/support/views/j;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;)V", "Lcom/disney/wdpro/support/views/CTASection$c;", "getCtaListener", "()Lcom/disney/wdpro/support/views/CTASection$c;", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationActionsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationActionsRecyclerModel> {
    public static final int VIEW_TYPE = 500;

    @NotNull
    private final CTASection.c ctaListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailCtaSectionBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA;Landroid/view/ViewGroup;)V", "bind", "", "model", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationActionsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationActionsDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,58:1\n20#2:59\n*S KotlinDebug\n*F\n+ 1 ReservationActionsDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationActionsDA$ViewHolder\n*L\n31#1:59\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailCtaSectionBinding> {
        final /* synthetic */ ReservationActionsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ReservationActionsDA reservationActionsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = reservationActionsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailCtaSectionBinding dineUiReservationDetailCtaSectionBindingInflate = DineUiReservationDetailCtaSectionBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailCtaSectionBindingInflate, "create(...)");
            super(dineUiReservationDetailCtaSectionBindingInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ReservationActionsDA reservationActionsDA, ViewHolder viewHolder, j jVar) {
            if (!(jVar instanceof CancelCTA)) {
                reservationActionsDA.getCtaListener().onCallToActionClicked(jVar);
                return;
            }
            CTASection root = viewHolder.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            reservationActionsDA.animateAndNotifyCancelAction(root, jVar);
        }

        public final void bind(@NotNull ReservationActionsRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            CTASection cTASection = getBinding().reservationDetailCTASection;
            final ReservationActionsDA reservationActionsDA = this.this$0;
            cTASection.setUpCTAs(model.getCTAs());
            cTASection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.e
                public final void onCallToActionClicked(j jVar) {
                    ReservationActionsDA.ViewHolder.bind$lambda$0$0(reservationActionsDA, this, jVar);
                }
            });
        }
    }

    @Inject
    public ReservationActionsDA(@NotNull CTASection.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "ctaListener");
        this.ctaListener = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateAndNotifyCancelAction(View binding, final j callToAction) {
        binding.animate().alpha(0.0f).setDuration(600L).setListener(new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationActionsDA.animateAndNotifyCancelAction.1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ReservationActionsDA.this.getCtaListener().onCallToActionClicked(callToAction);
            }
        });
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationActionsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
