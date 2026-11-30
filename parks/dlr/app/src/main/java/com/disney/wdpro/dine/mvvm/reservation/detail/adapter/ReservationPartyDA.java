package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailPartyItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationPartyDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationPartyRecyclerModel> {
    public static final int VIEW_TYPE = 501;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ActionsListener;", "", "onUpdatePartyClick", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onUpdatePartyClick();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailPartyItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA;Landroid/view/ViewGroup;)V", "partyMemberAdapter", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter;", "updatePartyButton", "Landroid/widget/TextView;", "partyRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "reservationPartyText", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationPartyDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationPartyDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,64:1\n20#2:65\n*S KotlinDebug\n*F\n+ 1 ReservationPartyDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationPartyDA$ViewHolder\n*L\n35#1:65\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailPartyItemBinding> {

        @NotNull
        private final PartyMemberAdapter partyMemberAdapter;

        @NotNull
        private final RecyclerView partyRecyclerView;

        @NotNull
        private final TextView reservationPartyText;
        final /* synthetic */ ReservationPartyDA this$0;

        @NotNull
        private final TextView updatePartyButton;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final ReservationPartyDA reservationPartyDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = reservationPartyDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailPartyItemBinding dineUiReservationDetailPartyItemBindingInflate = DineUiReservationDetailPartyItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailPartyItemBindingInflate, "create(...)");
            super(dineUiReservationDetailPartyItemBindingInflate);
            PartyMemberAdapter partyMemberAdapter = new PartyMemberAdapter();
            this.partyMemberAdapter = partyMemberAdapter;
            TextView textView = getBinding().updatePartyButton;
            Intrinsics.checkNotNullExpressionValue(textView, "updatePartyButton");
            this.updatePartyButton = textView;
            RecyclerView recyclerView = getBinding().partyRecyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "partyRecyclerView");
            this.partyRecyclerView = recyclerView;
            TextView textView2 = getBinding().reservationPartyText;
            Intrinsics.checkNotNullExpressionValue(textView2, "reservationPartyText");
            this.reservationPartyText = textView2;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReservationPartyDA.ViewHolder._init_$lambda$0(reservationPartyDA, view);
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(getBinding().getRoot().getContext(), 0, false));
            r0.z0(recyclerView, false);
            recyclerView.setAdapter(partyMemberAdapter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ReservationPartyDA reservationPartyDA, View view) {
            reservationPartyDA.actionsListener.onUpdatePartyClick();
        }

        public final void bind$dine_ui_release(@NotNull ReservationPartyRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.reservationPartyText.setText(item.getPartyTotalLabel());
            this.updatePartyButton.setText(item.getUpdatePartyLabel());
            this.updatePartyButton.setVisibility(item.getIsUpdatePartyEnabled() ? 0 : 8);
            this.partyMemberAdapter.setParty(item.getPartyMemberList());
        }
    }

    @Inject
    public ReservationPartyDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationPartyRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
