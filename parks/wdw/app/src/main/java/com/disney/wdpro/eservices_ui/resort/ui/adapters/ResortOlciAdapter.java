package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciSectionParentBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortOlciItem;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\t\b\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter$FacilityOlciViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortOlciItem;", "<init>", "()V", "holder", "", "setDividers", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter$FacilityOlciViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter$FacilityOlciViewHolder;", "resortReservationModel", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter$FacilityOlciViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortOlciItem;)V", "FacilityOlciViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortOlciAdapter implements com.disney.wdpro.commons.adapter.c<FacilityOlciViewHolder, ResortOlciItem> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter$FacilityOlciViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/databinding/FinderitemRowOlciSectionParentBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortOlciAdapter;Lcom/disney/wdpro/eservices_ui/databinding/FinderitemRowOlciSectionParentBinding;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "olciWidget", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "getOlciWidget", "()Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FacilityOlciViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OlciWidget olciWidget;
        final /* synthetic */ ResortOlciAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityOlciViewHolder(@NotNull ResortOlciAdapter resortOlciAdapter, FinderitemRowOlciSectionParentBinding finderitemRowOlciSectionParentBinding) {
            super(finderitemRowOlciSectionParentBinding.getRoot());
            Intrinsics.checkNotNullParameter(finderitemRowOlciSectionParentBinding, "binding");
            this.this$0 = resortOlciAdapter;
            OlciWidget olciWidget = finderitemRowOlciSectionParentBinding.finderDetailOlciLayoutParent;
            Intrinsics.checkNotNullExpressionValue(olciWidget, "finderDetailOlciLayoutParent");
            this.olciWidget = olciWidget;
        }

        @NotNull
        public final OlciWidget getOlciWidget() {
            return this.olciWidget;
        }
    }

    @Inject
    public ResortOlciAdapter() {
    }

    private final void setDividers(FacilityOlciViewHolder holder) {
        OlciWidget olciWidget = holder.getOlciWidget();
        olciWidget.setDividerDrawable(androidx.core.content.a.getDrawable(olciWidget.getContext(), R.drawable.line_divider));
        olciWidget.setShowDividers(2);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FacilityOlciViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderitemRowOlciSectionParentBinding finderitemRowOlciSectionParentBindingInflate = FinderitemRowOlciSectionParentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderitemRowOlciSectionParentBindingInflate, "inflate(...)");
        return new FacilityOlciViewHolder(this, finderitemRowOlciSectionParentBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityOlciViewHolder holder, @NotNull ResortOlciItem resortReservationModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(resortReservationModel, "resortReservationModel");
        if (holder.getOlciWidget().getChildCount() == 0) {
            OlciWidget olciWidget = holder.getOlciWidget();
            ResortReservationModel resortReservationModel2 = resortReservationModel.getResortReservationModel();
            boolean z = false;
            if (resortReservationModel2 != null && resortReservationModel2.isResortIsDisneyOwned()) {
                z = true;
            }
            olciWidget.setResortIsDisneyOwned(z);
            ResortReservationModel resortReservationModel3 = resortReservationModel.getResortReservationModel();
            olciWidget.setResortItem(resortReservationModel3 != null ? resortReservationModel3.getReservation() : null);
            setDividers(holder);
        }
    }
}
