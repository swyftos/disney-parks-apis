package com.disney.wdpro.opp.dine.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderArrivalWindowsViewAdapter;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeSlotItemDecoration;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import com.disney.wdpro.support.widget.ProgressWheel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ArrivalWindowsViewHolder extends RecyclerView.g0 implements ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions {
    private ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions actions;
    private final MobileOrderArrivalWindowsViewAdapter arrivalWindowsTimeBricksAdapter;
    private String defaultErrorAccessibility;
    private final TextView errorDisclaimer;
    private final ProgressWheel loader;
    private final RecyclerView recyclerView;
    private MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow;
    private final TextView textSelectArrivalWindow;
    private final View unavailableArrivalWindowsDisclaimerView;

    public ArrivalWindowsViewHolder(ViewGroup viewGroup, ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions arrivalWindowViewHolderActions) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_finder_detail_dining_arrival_time_window, viewGroup, false));
        Context context = viewGroup.getContext();
        this.actions = arrivalWindowViewHolderActions;
        MobileOrderArrivalWindowsViewAdapter mobileOrderArrivalWindowsViewAdapter = new MobileOrderArrivalWindowsViewAdapter(this);
        this.arrivalWindowsTimeBricksAdapter = mobileOrderArrivalWindowsViewAdapter;
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.no_arrival_windows_alert_container);
        this.unavailableArrivalWindowsDisclaimerView = viewFindViewById;
        this.loader = ((RecyclerView.g0) this).itemView.findViewById(R.id.arrival_windows_loader);
        RecyclerView recyclerViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.finder_detail_dining_arrival_time_window_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerViewFindViewById.setAdapter(mobileOrderArrivalWindowsViewAdapter);
        recyclerViewFindViewById.addItemDecoration(new ArrivalWindowTimeSlotItemDecoration(context.getResources()));
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.not_available_alert);
        this.errorDisclaimer = textView;
        textView.setTypeface(com.disney.wdpro.support.font.a.e(context));
        this.textSelectArrivalWindow = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textSelectAnArrivalWindow);
    }

    private void displayErrorDisclaimer(ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel) {
        if (arrivalWindowsViewRecyclerModel.getErrorType() == 2) {
            this.errorDisclaimer.setText(arrivalWindowsViewRecyclerModel.getNoWindowsAvailableError());
            this.unavailableArrivalWindowsDisclaimerView.setContentDescription(arrivalWindowsViewRecyclerModel.getNoWindowsAvailableErrorAccessibility());
        } else if (arrivalWindowsViewRecyclerModel.getErrorType() == 1) {
            this.errorDisclaimer.setText(arrivalWindowsViewRecyclerModel.getDefaultError());
            this.unavailableArrivalWindowsDisclaimerView.setContentDescription(this.defaultErrorAccessibility);
        }
        hideLoaderAndShowDisclaimer();
    }

    private void displayLoader() {
        this.unavailableArrivalWindowsDisclaimerView.setVisibility(8);
        this.recyclerView.setVisibility(8);
        this.loader.setVisibility(0);
    }

    private void hideLoaderAndShowDisclaimer() {
        this.unavailableArrivalWindowsDisclaimerView.setVisibility(0);
        this.recyclerView.setVisibility(8);
        this.loader.setVisibility(8);
    }

    private void hideLoaderAndShowList() {
        this.unavailableArrivalWindowsDisclaimerView.setVisibility(8);
        this.recyclerView.setVisibility(0);
        this.loader.setVisibility(8);
    }

    public void bind(ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel) {
        displayLoader();
        this.defaultErrorAccessibility = arrivalWindowsViewRecyclerModel.getDefaultErrorAccessibility();
        this.textSelectArrivalWindow.setText(arrivalWindowsViewRecyclerModel.getSelectArrivalWindow());
        if (arrivalWindowsViewRecyclerModel.getErrorType() != 0) {
            displayErrorDisclaimer(arrivalWindowsViewRecyclerModel);
        } else {
            if (CollectionUtils.isNullOrEmpty(arrivalWindowsViewRecyclerModel.getArrivalWindowTimeBrickModelList())) {
                return;
            }
            displayArrivalWindows(arrivalWindowsViewRecyclerModel.getArrivalWindowTimeBrickModelList());
            if (arrivalWindowsViewRecyclerModel.hasSelectedArrivalWindowTimeBrick()) {
                this.arrivalWindowsTimeBricksAdapter.setSelectedArrivalWindow(arrivalWindowsViewRecyclerModel.getSelectedTimeBrick());
            }
        }
    }

    public void displayArrivalWindows(List<MobileOrderArrivalWindowTimeBrickModel> list) {
        hideLoaderAndShowList();
        this.arrivalWindowsTimeBricksAdapter.setArrivalTimeWindows(list);
    }

    @Override // com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions
    public void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel2 = this.selectedArrivalWindow;
        if (mobileOrderArrivalWindowTimeBrickModel2 != null) {
            mobileOrderArrivalWindowTimeBrickModel2.setSelected(false);
        }
        mobileOrderArrivalWindowTimeBrickModel.setSelected(true);
        this.selectedArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
        this.arrivalWindowsTimeBricksAdapter.setSelectedArrivalWindow(mobileOrderArrivalWindowTimeBrickModel);
        this.actions.onArrivalWindowSelected(mobileOrderArrivalWindowTimeBrickModel);
    }

    @Override // com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions
    public void scrollToItem(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        RecyclerView.q layoutManager = this.recyclerView.getLayoutManager();
        int iIndexOf = this.arrivalWindowsTimeBricksAdapter.getItems().indexOf(mobileOrderArrivalWindowTimeBrickModel);
        if (!(layoutManager instanceof LinearLayoutManager) || iIndexOf == -1) {
            return;
        }
        layoutManager.smoothScrollToPosition(this.recyclerView, (RecyclerView.c0) null, iIndexOf);
    }
}
