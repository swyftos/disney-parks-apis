package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DaySelectorViewModel extends ViewModel {
    private final DateChangedLiveData dateChangedLiveData;
    private MediatorLiveData<List<DaySelectorItem>> daySelectorItemsLiveData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final DaySelectorRepository repository;
    private MediatorLiveData<DaySelectorItem> selectedDaySelectorItemLiveData;

    public DaySelectorViewModel(Application application, DaySelectorRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        this.repository = repository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.dateChangedLiveData = new DateChangedLiveData(application);
    }

    public LiveData<List<DaySelectorItem>> getDaySelectorItemsLiveData() {
        if (this.daySelectorItemsLiveData == null) {
            MediatorLiveData<List<DaySelectorItem>> mediatorLiveData = new MediatorLiveData<>();
            this.daySelectorItemsLiveData = mediatorLiveData;
            mediatorLiveData.addSource(this.refreshSchedulerLiveData, new Observer<Boolean>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel.1
                @Override // androidx.lifecycle.Observer
                public void onChanged(Boolean aBoolean) {
                    final LiveData<List<DaySelectorItem>> daySelectorItemsLiveData = DaySelectorViewModel.this.repository.getDaySelectorItemsLiveData();
                    DaySelectorViewModel.this.daySelectorItemsLiveData.addSource(daySelectorItemsLiveData, new Observer<List<DaySelectorItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel.1.1
                        @Override // androidx.lifecycle.Observer
                        public void onChanged(List<DaySelectorItem> daySelectorItems) {
                            DaySelectorViewModel.this.daySelectorItemsLiveData.removeSource(daySelectorItemsLiveData);
                            DaySelectorViewModel.this.daySelectorItemsLiveData.setValue(daySelectorItems);
                        }
                    });
                }
            });
            this.daySelectorItemsLiveData.addSource(this.dateChangedLiveData, new Observer<Boolean>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel.2
                @Override // androidx.lifecycle.Observer
                public void onChanged(Boolean fromClockTick) {
                    if (fromClockTick == null || fromClockTick.booleanValue()) {
                        return;
                    }
                    DaySelectorViewModel.this.repository.clearSelectedDaySelectorItem();
                    DaySelectorViewModel.this.refreshSchedulerLiveData.refreshNow();
                }
            });
        }
        return this.daySelectorItemsLiveData;
    }

    public LiveData<DaySelectorItem> getSelectedDaySelectorItemLiveData() {
        if (this.selectedDaySelectorItemLiveData == null) {
            MediatorLiveData<DaySelectorItem> mediatorLiveData = new MediatorLiveData<>();
            this.selectedDaySelectorItemLiveData = mediatorLiveData;
            mediatorLiveData.addSource(this.daySelectorItemsLiveData, new Observer<List<DaySelectorItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel.3
                @Override // androidx.lifecycle.Observer
                public void onChanged(List<DaySelectorItem> daySelectorItems) {
                    final LiveData<DaySelectorItem> selectedDaySelectorItemLiveData = DaySelectorViewModel.this.repository.getSelectedDaySelectorItemLiveData();
                    DaySelectorViewModel.this.selectedDaySelectorItemLiveData.addSource(selectedDaySelectorItemLiveData, new Observer<DaySelectorItem>() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel.3.1
                        @Override // androidx.lifecycle.Observer
                        public void onChanged(DaySelectorItem daySelectorItem) {
                            DaySelectorViewModel.this.selectedDaySelectorItemLiveData.removeSource(selectedDaySelectorItemLiveData);
                            DaySelectorViewModel.this.selectedDaySelectorItemLiveData.setValue(daySelectorItem);
                        }
                    });
                }
            });
        }
        return this.selectedDaySelectorItemLiveData;
    }

    public void setSelectedDaySelectorItem(DaySelectorItem daySelectorItem) {
        this.repository.setSelectedDaySelectorItem(daySelectorItem);
    }
}
