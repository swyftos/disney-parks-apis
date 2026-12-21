package com.go.disney.disneycruise.athome.utils;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.SingleLiveEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class UserReservations {
    private static UserReservations userReservationInstance;
    private boolean hasUpdatedReservationData;
    private Boolean reservationApiCallStatus;
    private SingleLiveEvent<Boolean> webFlowEvent = new SingleLiveEvent<>();

    private UserReservations() {
    }

    public static synchronized UserReservations getInstance() {
        try {
            if (userReservationInstance == null) {
                userReservationInstance = new UserReservations();
            }
        } catch (Throwable th) {
            throw th;
        }
        return userReservationInstance;
    }

    public void updatedReservationDataSuccessful() {
        this.hasUpdatedReservationData = true;
    }

    public void onDataChanged() {
        setReservationCallStatus(true);
        this.hasUpdatedReservationData = false;
        this.webFlowEvent.postValue(Boolean.TRUE);
    }

    public boolean hasUpdatedData() {
        return this.hasUpdatedReservationData;
    }

    public MutableLiveData<Boolean> observableData() {
        return this.webFlowEvent;
    }

    public void removeObserver(LifecycleOwner lifecycleOwner) {
        this.webFlowEvent.removeListener(lifecycleOwner);
    }

    public boolean hasReservationCallFailed() {
        Boolean bool = this.reservationApiCallStatus;
        if (bool == null) {
            return false;
        }
        return !bool.booleanValue();
    }

    public void setReservationCallStatus(boolean status) {
        this.reservationApiCallStatus = Boolean.valueOf(status);
    }

    public void clearData() {
        userReservationInstance = null;
    }
}
