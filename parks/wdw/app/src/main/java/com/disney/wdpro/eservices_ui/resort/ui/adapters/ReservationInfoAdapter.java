package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.databinding.ResortReservationInfoBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ReservationInfoAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ReservationInfoItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter;", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter$FacilityResortInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ReservationInfoItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationInfoAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationInfoAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter$FacilityResortInfoViewHolder;", "holder", MMEConstants.ML_MODEL, "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter$FacilityResortInfoViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ReservationInfoItem;)V", "item", "onBindStickyHeaderViewHolder", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationInfoAdapterPresenter;", "FacilityResortInfoViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationInfoAdapter implements com.disney.wdpro.support.sticky_header.f<FacilityResortInfoViewHolder, ReservationInfoItem> {

    @NotNull
    private final ReservationInfoAdapterPresenter presenter;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter$FacilityResortInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortFacilityInfoView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortReservationInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ReservationInfoAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortReservationInfoBinding;)V", "", "text", "", "setResortName", "(Ljava/lang/String;)V", "setResortArea", "setResortDates", "setResortDatesContentDescription", "Landroidx/appcompat/widget/AppCompatTextView;", "mResortTitleName", "Landroidx/appcompat/widget/AppCompatTextView;", "mResortSubTitle", "mResortReservationCheckInDates", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FacilityResortInfoViewHolder extends RecyclerView.g0 implements ResortFacilityInfoView {

        @NotNull
        private final AppCompatTextView mResortReservationCheckInDates;

        @NotNull
        private final AppCompatTextView mResortSubTitle;

        @NotNull
        private final AppCompatTextView mResortTitleName;
        final /* synthetic */ ReservationInfoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityResortInfoViewHolder(@NotNull ReservationInfoAdapter reservationInfoAdapter, ResortReservationInfoBinding resortReservationInfoBinding) {
            super(resortReservationInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortReservationInfoBinding, "binding");
            this.this$0 = reservationInfoAdapter;
            AppCompatTextView appCompatTextView = resortReservationInfoBinding.resortName;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "resortName");
            this.mResortTitleName = appCompatTextView;
            AppCompatTextView appCompatTextView2 = resortReservationInfoBinding.resortArea;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "resortArea");
            this.mResortSubTitle = appCompatTextView2;
            AppCompatTextView appCompatTextView3 = resortReservationInfoBinding.reservationDates;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "reservationDates");
            this.mResortReservationCheckInDates = appCompatTextView3;
            appCompatTextView.setVisibility(8);
            appCompatTextView2.setVisibility(8);
            appCompatTextView3.setVisibility(8);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView
        public void setResortArea(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.mResortSubTitle;
            appCompatTextView.setText(text);
            appCompatTextView.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView
        public void setResortDates(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.mResortReservationCheckInDates;
            appCompatTextView.setText(text);
            appCompatTextView.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView
        public void setResortDatesContentDescription(@Nullable String text) {
            this.mResortReservationCheckInDates.setContentDescription(text);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortFacilityInfoView
        public void setResortName(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.mResortTitleName;
            appCompatTextView.setText(text);
            appCompatTextView.setVisibility(0);
        }
    }

    @Inject
    public ReservationInfoAdapter(@NotNull ReservationInfoAdapterPresenter reservationInfoAdapterPresenter) {
        Intrinsics.checkNotNullParameter(reservationInfoAdapterPresenter, "presenter");
        this.presenter = reservationInfoAdapterPresenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindStickyHeaderViewHolder(@NotNull FacilityResortInfoViewHolder holder, @NotNull ReservationInfoItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @NotNull
    public FacilityResortInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortReservationInfoBinding resortReservationInfoBindingInflate = ResortReservationInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortReservationInfoBindingInflate, "inflate(...)");
        return new FacilityResortInfoViewHolder(this, resortReservationInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityResortInfoViewHolder holder, @NotNull ReservationInfoItem model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        this.presenter.setViewAndModel(holder, model.getResortReservationModel());
    }
}
