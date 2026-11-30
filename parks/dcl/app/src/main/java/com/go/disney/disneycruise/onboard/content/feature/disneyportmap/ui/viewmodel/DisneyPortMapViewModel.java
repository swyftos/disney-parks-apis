package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DisneyPortMapViewModel extends ViewModel {
    private LiveData<Resource<Drawable>> disneyPortMapLiveDataRepoSource;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final DisneyPortMapRepository repository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final MediatorLiveData<String> portNameMediatorLiveData = new MediatorLiveData<>();
    private final MediatorLiveData<Port> portMediatorLiveData = new MediatorLiveData<>();
    private final MediatorLiveData<Resource<Drawable>> disneyPortMapLiveData = new MediatorLiveData<>();

    public DisneyPortMapViewModel(DisneyPortMapRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        this.repository = repository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public void setupDisneyPortMapImageUrlLiveData(final String portId) {
        this.disneyPortMapLiveData.addSource(this.shipConnectivityLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupDisneyPortMapImageUrlLiveData$0(portId, (Boolean) obj);
            }
        });
        this.disneyPortMapLiveData.addSource(this.refreshSchedulerLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupDisneyPortMapImageUrlLiveData$1(portId, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDisneyPortMapImageUrlLiveData$0(String str, Boolean bool) {
        if (bool.booleanValue() || this.repository.isPortImageDownloaded(str).booleanValue()) {
            this.refreshSchedulerLiveData.refreshNow();
            return;
        }
        this.refreshSchedulerLiveData.cancel();
        this.disneyPortMapLiveData.removeSource(this.disneyPortMapLiveDataRepoSource);
        this.disneyPortMapLiveData.setValue(new Resource.Error("No internet connection"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDisneyPortMapImageUrlLiveData$1(String str, Boolean bool) {
        this.disneyPortMapLiveData.removeSource(this.disneyPortMapLiveDataRepoSource);
        LiveData<Resource<Drawable>> disneyPortMapLiveData = this.repository.getDisneyPortMapLiveData(str);
        this.disneyPortMapLiveDataRepoSource = disneyPortMapLiveData;
        final MediatorLiveData<Resource<Drawable>> mediatorLiveData = this.disneyPortMapLiveData;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(disneyPortMapLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue((Resource) obj);
            }
        });
    }

    public LiveData<Resource<Drawable>> getDisneyPortMapLiveData() {
        return this.disneyPortMapLiveData;
    }

    public void refresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    public void setupPortNameLiveData(String portId) {
        final LiveData<String> portNameLiveData = this.repository.getPortNameLiveData(portId);
        this.portNameMediatorLiveData.addSource(portNameLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupPortNameLiveData$2(portNameLiveData, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPortNameLiveData$2(LiveData liveData, String str) {
        this.portNameMediatorLiveData.removeSource(liveData);
        this.portNameMediatorLiveData.postValue(str);
    }

    public void getPortDataLiveData(String portId) {
        final LiveData<Port> portLiveData = this.repository.getPortLiveData(portId);
        this.portMediatorLiveData.addSource(portLiveData, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getPortDataLiveData$3(portLiveData, (Port) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getPortDataLiveData$3(LiveData liveData, Port port) {
        this.portMediatorLiveData.removeSource(liveData);
        this.portMediatorLiveData.postValue(port);
    }

    public LiveData<String> getPortNameLiveData() {
        return this.portNameMediatorLiveData;
    }

    public LiveData<Port> getPortLiveData() {
        return this.portMediatorLiveData;
    }
}
