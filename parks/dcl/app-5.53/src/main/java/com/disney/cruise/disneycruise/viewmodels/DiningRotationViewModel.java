package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.utils.VoyageDateSelectedLiveData;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningRotationViewModel extends ViewModel {
    private MediatorLiveData<List<Plan>> diningRotationListMediator;
    private Boolean isRefreshing = Boolean.FALSE;
    private DCLDatabaseManager databaseManager = DCLDatabaseManager.getInstance();

    public DiningRotationViewModel() {
        MutableLiveData<Boolean> contentRefreshLiveData = RefreshManager.getInstance().getContentRefreshLiveData();
        VoyageDateSelectedLiveData voyageDateSelectedLiveData = new VoyageDateSelectedLiveData();
        MediatorLiveData<List<Plan>> mediatorLiveData = new MediatorLiveData<>();
        this.diningRotationListMediator = mediatorLiveData;
        mediatorLiveData.addSource(contentRefreshLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DiningRotationViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0((Boolean) obj);
            }
        });
        this.diningRotationListMediator.addSource(voyageDateSelectedLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DiningRotationViewModel$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        addDiningRotationLiveDataSources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(String str) {
        addDiningRotationLiveDataSources();
    }

    public void setRefreshing(Boolean refreshing) {
        this.isRefreshing = refreshing;
    }

    public void addDiningRotationLiveDataSources() {
        if (this.isRefreshing.booleanValue()) {
            return;
        }
        this.isRefreshing = Boolean.TRUE;
        final LiveData<List<Plan>> allByType = this.databaseManager.getFrontDB().itineraryDao().getAllByType(2);
        this.diningRotationListMediator.addSource(allByType, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DiningRotationViewModel$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$addDiningRotationLiveDataSources$2(allByType, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addDiningRotationLiveDataSources$2(LiveData liveData, List list) {
        this.diningRotationListMediator.setValue(list);
        this.diningRotationListMediator.removeSource(liveData);
    }

    public MutableLiveData<List<Plan>> getDiningRotationListMediator() {
        return this.diningRotationListMediator;
    }
}
