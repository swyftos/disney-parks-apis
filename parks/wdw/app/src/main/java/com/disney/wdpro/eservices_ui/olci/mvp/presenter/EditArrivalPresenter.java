package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.mvp.model.EditArrivalModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditArrivalView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItemsBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0012J\b\u0010\u0016\u001a\u00020\u000bH\u0012J\b\u0010\u0017\u001a\u00020\u000bH\u0012J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditArrivalPresenter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/TimeSliderAdapter$TimeSliderAdapterListener;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditArrivalModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditArrivalModel;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditArrivalModel;", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditArrivalView;", "setView", "", "loadData", "saveArrivalTime", "arrivalTime", "", "arrivalTimeLabel", "onTimeClicked", "item", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "onAccessibilityTimeClicked", "setItems", "setListeners", "setAdapter", "trackEditArrivalBackButton", "trackEditArrivalDismissButton", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class EditArrivalPresenter implements TimeSliderAdapter.TimeSliderAdapterListener {
    public static final int $stable = 8;

    @NotNull
    private final EditArrivalModel model;

    @Nullable
    private EditArrivalView view;

    @Inject
    public EditArrivalPresenter(@NotNull EditArrivalModel editArrivalModel) {
        Intrinsics.checkNotNullParameter(editArrivalModel, MMEConstants.ML_MODEL);
        this.model = editArrivalModel;
    }

    private void setAdapter() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.setViewModel(getModel().getEditArrivalViewModel(editArrivalView.getActivity()));
            editArrivalView.setRecyclerAdapter();
        }
    }

    private void setItems() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.setItems(new TimeSliderItemsBuilder().build());
        }
    }

    private void setListeners() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.addListeners(this);
        }
    }

    @NotNull
    public EditArrivalModel getModel() {
        return this.model;
    }

    public void loadData() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.setAccessibilityDelegate();
            setListeners();
            setItems();
            setAdapter();
            editArrivalView.setTitleAndContentDescription();
            editArrivalView.displayArrivalInfo();
            if (getModel().hasPreselectedArrivalTime(editArrivalView.getActivity())) {
                editArrivalView.showPreselectedArrivalTimeDescription();
            } else {
                editArrivalView.showDefaultArrivalTimeDescription();
            }
            editArrivalView.scrollToSelectedTime();
            getModel().trackStateEditArrivalScreen(editArrivalView.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter.TimeSliderAdapterListener
    public void onAccessibilityTimeClicked() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.focusResortStandardCheckInTime();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.TimeSliderAdapter.TimeSliderAdapterListener
    public void onTimeClicked(@Nullable TimeSliderItem item) {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            editArrivalView.updateArrivalTime(item != null ? item.getKey() : null, item != null ? item.getTimeLabel() : null);
        }
    }

    public void saveArrivalTime(@Nullable String arrivalTime, @NotNull String arrivalTimeLabel) {
        Intrinsics.checkNotNullParameter(arrivalTimeLabel, "arrivalTimeLabel");
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            getModel().saveArrivalTime(editArrivalView.getActivity(), arrivalTime, arrivalTimeLabel);
            getModel().trackEditArrivalContinueButton(arrivalTimeLabel, editArrivalView.getActivity());
            editArrivalView.goBack();
        }
    }

    public void setView(@Nullable EditArrivalView view) {
        this.view = view;
    }

    public void trackEditArrivalBackButton() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            getModel().trackEditArrivalBackButton(editArrivalView.getActivity());
        }
    }

    public void trackEditArrivalDismissButton() {
        EditArrivalView editArrivalView = this.view;
        if (editArrivalView != null) {
            getModel().trackEditArrivalDismissButton(editArrivalView.getActivity());
        }
    }
}
