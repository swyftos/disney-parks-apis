package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PreferenceCenterViewModel extends ViewModel {
    private final MutableLiveData<Boolean> errorOnLastUpdateLiveData;
    private final MutableLiveData<Boolean> isVisibleLiveData;
    private final MutableLiveData<Boolean> preferenceCenterCTAVisibilityLiveData;
    private final PreferenceCenterRepository preferenceCenterRepository;
    private LiveData<Resource<List<PromoPreferenceOption>>> preferenceOptionsRepoResultLiveData;
    private final MediatorLiveData<Resource<List<PromoPreferenceOption>>> promoPreferenceOptionsLiveData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private boolean tutorialBeingShown;
    private final MediatorLiveData<Resource<Void>> updatePreferenceOptionLiveData;
    private LiveData<Resource<Void>> updatePreferenceOptionRepoResultLiveData;

    public PreferenceCenterViewModel(PreferenceCenterRepository preferenceCenterRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.preferenceCenterCTAVisibilityLiveData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.isVisibleLiveData = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.errorOnLastUpdateLiveData = mutableLiveData3;
        this.tutorialBeingShown = false;
        this.preferenceCenterRepository = preferenceCenterRepository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.promoPreferenceOptionsLiveData = new MediatorLiveData<>();
        this.updatePreferenceOptionLiveData = new MediatorLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData2.setValue(bool);
        mutableLiveData3.setValue(bool);
        mutableLiveData.setValue(Boolean.valueOf(preferenceCenterRepository.showPreferencesCenter()));
        setupPromoPreferenceOptionsLiveData();
    }

    private void setupPromoPreferenceOptionsLiveData() {
        this.promoPreferenceOptionsLiveData.addSource(this.refreshSchedulerLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupPromoPreferenceOptionsLiveData$1((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPromoPreferenceOptionsLiveData$1(Boolean bool) {
        this.promoPreferenceOptionsLiveData.removeSource(this.preferenceOptionsRepoResultLiveData);
        LiveData<Resource<List<PromoPreferenceOption>>> promoPreferenceOptions = this.preferenceCenterRepository.getPromoPreferenceOptions();
        this.preferenceOptionsRepoResultLiveData = promoPreferenceOptions;
        this.promoPreferenceOptionsLiveData.addSource(promoPreferenceOptions, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupPromoPreferenceOptionsLiveData$0((Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPromoPreferenceOptionsLiveData$0(Resource resource) {
        this.promoPreferenceOptionsLiveData.setValue(resource);
        Status status = resource.status;
        if (status == Status.ERROR || status == Status.SUCCESS) {
            this.promoPreferenceOptionsLiveData.setValue(null);
        }
    }

    public LiveData<Boolean> getShipConnectivityLiveData() {
        return this.shipConnectivityLiveData;
    }

    public LiveData<Resource<List<PromoPreferenceOption>>> getPromoPreferenceOptionsLiveData() {
        return this.promoPreferenceOptionsLiveData;
    }

    public LiveData<Resource<Void>> getUpdatePreferenceOptionLiveData() {
        return this.updatePreferenceOptionLiveData;
    }

    public void refresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    public void updatePreferenceOption(final PromoPreferenceOption preferenceOption) {
        this.updatePreferenceOptionLiveData.removeSource(this.updatePreferenceOptionRepoResultLiveData);
        LiveData<Resource<Void>> liveDataUpdatePromoPreferenceOption = this.preferenceCenterRepository.updatePromoPreferenceOption(preferenceOption);
        this.updatePreferenceOptionRepoResultLiveData = liveDataUpdatePromoPreferenceOption;
        this.updatePreferenceOptionLiveData.addSource(liveDataUpdatePromoPreferenceOption, new Observer<Resource<Void>>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel.1
            @Override // androidx.lifecycle.Observer
            public void onChanged(Resource<Void> resource) {
                if (resource != null && resource.status == Status.ERROR) {
                    PromoPreferenceOption promoPreferenceOption = preferenceOption;
                    promoPreferenceOption.setSelected(!promoPreferenceOption.isSelected());
                }
                PreferenceCenterViewModel.this.updatePreferenceOptionLiveData.setValue(resource);
            }
        });
    }

    public boolean isPreferenceCenterTutorialAcknowledged() {
        return this.preferenceCenterRepository.isPreferenceCenterTutorialAcknowledged();
    }

    public void setPreferenceCenterTutorialAcknowledged() {
        this.preferenceCenterRepository.setPreferenceCenterTutorialAcknowledged();
    }

    public boolean isPreferenceCenterTutorialBeingPresented() {
        return this.preferenceCenterRepository.isPreferenceCenterTutorialBeingPresented();
    }

    public void setPreferenceCenterTutorialBeingPresented(boolean isBeingPresented) {
        this.preferenceCenterRepository.setPreferenceCenterTutorialBeingPresented(isBeingPresented);
    }

    public LiveData<Boolean> getPreferenceCenterCTAVisibilityLiveData() {
        return this.preferenceCenterCTAVisibilityLiveData;
    }

    public LiveData<Boolean> isVisibleLiveData() {
        return this.isVisibleLiveData;
    }

    public void setVisible(boolean visible) {
        this.isVisibleLiveData.setValue(Boolean.valueOf(visible));
    }

    public LiveData<Boolean> getErrorOnLastUpdateLiveData() {
        return this.errorOnLastUpdateLiveData;
    }

    public void setErrorOnLastUpdate(boolean errorOnLastUpdate) {
        this.errorOnLastUpdateLiveData.setValue(Boolean.valueOf(errorOnLastUpdate));
    }

    public boolean isTutorialBeingShown() {
        return this.tutorialBeingShown;
    }

    public void setTutorialBeingShown(boolean tutorialBeingShown) {
        this.tutorialBeingShown = tutorialBeingShown;
    }

    public Boolean showPreferenceCenterTutorial() {
        return Boolean.valueOf(this.preferenceCenterRepository.showPreferencesCenter() && !this.preferenceCenterRepository.isPreferenceCenterTutorialAcknowledged());
    }
}
