package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.databinding.ResortTravelPartyContainerBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.TravelPartyAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortTravelPartyView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.TravelPartyItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0011\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter$FacilityTravelPartySectionViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/TravelPartyItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter$FacilityTravelPartySectionViewHolder;", "holder", MMEConstants.ML_MODEL, "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter$FacilityTravelPartySectionViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/TravelPartyItem;)V", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "updateRoomDetails", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/TravelPartyAdapterPresenter;", "FacilityTravelPartySectionViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TravelPartyAdapter implements com.disney.wdpro.commons.adapter.c<FacilityTravelPartySectionViewHolder, TravelPartyItem> {

    @NotNull
    private final TravelPartyAdapterPresenter presenter;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter$FacilityTravelPartySectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortTravelPartyView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/TravelPartyAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyContainerBinding;)V", "Landroid/widget/LinearLayout;", "getTravelPartySectionParentLayout", "()Landroid/widget/LinearLayout;", "", "setDividers", "()V", "travelPartySectionParentLayout", "Landroid/widget/LinearLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FacilityTravelPartySectionViewHolder extends RecyclerView.g0 implements ResortTravelPartyView {
        final /* synthetic */ TravelPartyAdapter this$0;

        @NotNull
        private final LinearLayout travelPartySectionParentLayout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityTravelPartySectionViewHolder(@NotNull TravelPartyAdapter travelPartyAdapter, ResortTravelPartyContainerBinding resortTravelPartyContainerBinding) {
            super(resortTravelPartyContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortTravelPartyContainerBinding, "binding");
            this.this$0 = travelPartyAdapter;
            LinearLayout linearLayout = resortTravelPartyContainerBinding.travelPartyLayoutParent;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "travelPartyLayoutParent");
            this.travelPartySectionParentLayout = linearLayout;
        }

        @NotNull
        public LinearLayout getTravelPartySectionParentLayout() {
            return this.travelPartySectionParentLayout;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortTravelPartyView
        public void setDividers() {
            LinearLayout linearLayout = this.travelPartySectionParentLayout;
            linearLayout.setDividerDrawable(androidx.core.content.a.getDrawable(linearLayout.getContext(), R.drawable.line_divider));
            linearLayout.setDividerPadding((int) linearLayout.getContext().getResources().getDimension(R.dimen.margin_normal));
            linearLayout.setShowDividers(2);
        }
    }

    @Inject
    public TravelPartyAdapter(@NotNull TravelPartyAdapterPresenter travelPartyAdapterPresenter) {
        Intrinsics.checkNotNullParameter(travelPartyAdapterPresenter, "presenter");
        this.presenter = travelPartyAdapterPresenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void updateRoomDetails(@Nullable RoomDetails roomDetails) {
        this.presenter.onRoomDetailsReceived(roomDetails);
    }

    @NotNull
    public FacilityTravelPartySectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortTravelPartyContainerBinding resortTravelPartyContainerBindingInflate = ResortTravelPartyContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortTravelPartyContainerBindingInflate, "inflate(...)");
        return new FacilityTravelPartySectionViewHolder(this, resortTravelPartyContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityTravelPartySectionViewHolder holder, @NotNull TravelPartyItem model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        try {
            this.presenter.setViewAndModel(holder, model.getResortReservationModel());
        } catch (TravelPartyAdapterPresenter.TravelPartyWrongCountException unused) {
        }
    }
}
