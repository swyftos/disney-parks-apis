package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfoViewModel extends ViewModel {
    private final DestinationInfoAnalytics analytics;
    private final MutableLiveData<String> dateStrLiveData = new MutableLiveData<>();
    final MutableLiveData<Integer> dayStrLiveData = new MutableLiveData<>();
    private final DestinationInfoRepository repository;

    public DestinationInfoViewModel(DestinationInfoRepository repository, DestinationInfoAnalytics analytics) {
        this.repository = repository;
        this.analytics = analytics;
    }

    public void setDateStr(String dateStr) {
        this.dateStrLiveData.setValue(dateStr);
    }

    public LiveData<DestinationInfo> getDestinationInfoLiveData() {
        MutableLiveData<String> mutableLiveData = this.dateStrLiveData;
        final DestinationInfoRepository destinationInfoRepository = this.repository;
        Objects.requireNonNull(destinationInfoRepository);
        return Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return destinationInfoRepository.getDestinationInfoLiveData((String) obj);
            }
        });
    }

    public LiveData<DestinationInfo> getDestinationInfoDayLiveData() {
        MutableLiveData<Integer> mutableLiveData = this.dayStrLiveData;
        final DestinationInfoRepository destinationInfoRepository = this.repository;
        Objects.requireNonNull(destinationInfoRepository);
        return Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return destinationInfoRepository.getDestinationInfoDayLiveData(((Integer) obj).intValue());
            }
        });
    }

    public void trackDestinationInfoState(String destination) {
        this.analytics.trackDestinationInfoState(destination);
    }

    public void trackGoingAshoreAction() {
        this.analytics.trackGoingAshoreAction();
    }

    public void trackDisneyPortMapAction(String name) {
        this.analytics.trackDisneyPortMapAction(name);
    }

    public void trackPortShoppingMapAction(String portName) {
        this.analytics.trackPortShoppingMapAction(portName);
    }

    public void setVoyageDay(int voyageDay) {
        this.dayStrLiveData.setValue(Integer.valueOf(voyageDay));
    }
}
