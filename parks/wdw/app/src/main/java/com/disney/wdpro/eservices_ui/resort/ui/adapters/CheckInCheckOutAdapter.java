package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.databinding.ResortCheckInCheckOutInfoBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.CheckInCheckOutAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCheckInCheckOutView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.CheckInCheckOutItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter$FacilityCheckInCheckOutInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/CheckInCheckOutItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/CheckInCheckOutAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/CheckInCheckOutAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter$FacilityCheckInCheckOutInfoViewHolder;", "holder", "resortReservationModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter$FacilityCheckInCheckOutInfoViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/CheckInCheckOutItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/CheckInCheckOutAdapterPresenter;", "FacilityCheckInCheckOutInfoViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInCheckOutAdapter implements com.disney.wdpro.commons.adapter.c<FacilityCheckInCheckOutInfoViewHolder, CheckInCheckOutItem> {

    @NotNull
    private final CheckInCheckOutAdapterPresenter presenter;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00168\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter$FacilityCheckInCheckOutInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortCheckInCheckOutView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortCheckInCheckOutInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/CheckInCheckOutAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortCheckInCheckOutInfoBinding;)V", "", "text", "", "setCheckInTime", "(Ljava/lang/String;)V", "setCheckOutTime", "hideCheckInCheckOutParentView", "()V", "Landroidx/appcompat/widget/AppCompatTextView;", "resortCheckInTime", "Landroidx/appcompat/widget/AppCompatTextView;", "getResortCheckInTime", "()Landroidx/appcompat/widget/AppCompatTextView;", "resortCheckOutTime", "getResortCheckOutTime", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mCheckInCheckOutContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FacilityCheckInCheckOutInfoViewHolder extends RecyclerView.g0 implements ResortCheckInCheckOutView {

        @NotNull
        private final ConstraintLayout mCheckInCheckOutContainer;

        @NotNull
        private final AppCompatTextView resortCheckInTime;

        @NotNull
        private final AppCompatTextView resortCheckOutTime;
        final /* synthetic */ CheckInCheckOutAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityCheckInCheckOutInfoViewHolder(@NotNull CheckInCheckOutAdapter checkInCheckOutAdapter, ResortCheckInCheckOutInfoBinding resortCheckInCheckOutInfoBinding) {
            super(resortCheckInCheckOutInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortCheckInCheckOutInfoBinding, "binding");
            this.this$0 = checkInCheckOutAdapter;
            AppCompatTextView appCompatTextView = resortCheckInCheckOutInfoBinding.checkInValue;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "checkInValue");
            this.resortCheckInTime = appCompatTextView;
            AppCompatTextView appCompatTextView2 = resortCheckInCheckOutInfoBinding.checkOutValue;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "checkOutValue");
            this.resortCheckOutTime = appCompatTextView2;
            ConstraintLayout constraintLayout = resortCheckInCheckOutInfoBinding.checkInCheckOutContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "checkInCheckOutContainer");
            this.mCheckInCheckOutContainer = constraintLayout;
            constraintLayout.setVisibility(0);
            getResortCheckInTime().setVisibility(8);
            getResortCheckOutTime().setVisibility(8);
        }

        @NotNull
        public AppCompatTextView getResortCheckInTime() {
            return this.resortCheckInTime;
        }

        @NotNull
        public AppCompatTextView getResortCheckOutTime() {
            return this.resortCheckOutTime;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCheckInCheckOutView
        public void hideCheckInCheckOutParentView() {
            this.mCheckInCheckOutContainer.setVisibility(8);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCheckInCheckOutView
        public void setCheckInTime(@Nullable String text) {
            AppCompatTextView resortCheckInTime = getResortCheckInTime();
            resortCheckInTime.setText(text);
            resortCheckInTime.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCheckInCheckOutView
        public void setCheckOutTime(@Nullable String text) {
            AppCompatTextView resortCheckOutTime = getResortCheckOutTime();
            resortCheckOutTime.setText(text);
            resortCheckOutTime.setVisibility(0);
        }
    }

    @Inject
    public CheckInCheckOutAdapter(@NotNull CheckInCheckOutAdapterPresenter checkInCheckOutAdapterPresenter) {
        Intrinsics.checkNotNullParameter(checkInCheckOutAdapterPresenter, "presenter");
        this.presenter = checkInCheckOutAdapterPresenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FacilityCheckInCheckOutInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortCheckInCheckOutInfoBinding resortCheckInCheckOutInfoBindingInflate = ResortCheckInCheckOutInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortCheckInCheckOutInfoBindingInflate, "inflate(...)");
        return new FacilityCheckInCheckOutInfoViewHolder(this, resortCheckInCheckOutInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityCheckInCheckOutInfoViewHolder holder, @NotNull CheckInCheckOutItem resortReservationModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(resortReservationModel, "resortReservationModel");
        this.presenter.setViewAndModel(holder, resortReservationModel.getResortReservationModel());
    }
}
