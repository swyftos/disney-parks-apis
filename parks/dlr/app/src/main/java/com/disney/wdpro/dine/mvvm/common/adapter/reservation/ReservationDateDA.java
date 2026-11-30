package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiDineDateRecyclerItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDateDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationDateRecyclerModel> {
    public static final int VIEW_TYPE = 100;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiDineDateRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "dineReservationDayText", "Landroid/widget/TextView;", "getDineReservationDayText$dine_ui_release", "()Landroid/widget/TextView;", "dineReservationDateText", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationDateDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDateDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,40:1\n20#2:41\n*S KotlinDebug\n*F\n+ 1 ReservationDateDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA$ViewHolder\n*L\n30#1:41\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiDineDateRecyclerItemBinding> {

        @NotNull
        private final TextView dineReservationDateText;

        @NotNull
        private final TextView dineReservationDayText;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiDineDateRecyclerItemBinding dineUiDineDateRecyclerItemBindingInflate = DineUiDineDateRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiDineDateRecyclerItemBindingInflate, "create(...)");
            super(dineUiDineDateRecyclerItemBindingInflate);
            TextView textView = getBinding().dineReservationDayText;
            Intrinsics.checkNotNullExpressionValue(textView, "dineReservationDayText");
            this.dineReservationDayText = textView;
            TextView textView2 = getBinding().dineReservationDateText;
            Intrinsics.checkNotNullExpressionValue(textView2, "dineReservationDateText");
            this.dineReservationDateText = textView2;
        }

        public final void bind$dine_ui_release(@NotNull ReservationDateRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.dineReservationDayText.setText(getBinding().getRoot().getResources().getString(R.string.dine_day_name_with_separator, item.getDayName()));
            this.dineReservationDateText.setText(item.getFormattedDate());
        }

        @NotNull
        /* JADX INFO: renamed from: getDineReservationDayText$dine_ui_release, reason: from getter */
        public final TextView getDineReservationDayText() {
            return this.dineReservationDayText;
        }
    }

    @Inject
    public ReservationDateDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationDateRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
