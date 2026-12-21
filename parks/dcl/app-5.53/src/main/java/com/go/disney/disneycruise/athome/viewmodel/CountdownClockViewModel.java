package com.go.disney.disneycruise.athome.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.data.CountdownClockData;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.util.DateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CountdownClockViewModel extends ViewModel {
    private final CountdownClockData countdownClockData;
    private MutableLiveData<String> dateLastSeen = new MutableLiveData<>();
    private MutableLiveData<String> countdownClockDate = new MutableLiveData<>();
    private MutableLiveData<Boolean> countdownFinished = new MutableLiveData<>();
    private MutableLiveData<Boolean> voyageBeginsCardDisplayed = new MutableLiveData<>();

    public CountdownClockViewModel(CountdownClockData countdownClockData) {
        this.countdownClockData = countdownClockData;
        this.dateLastSeen.setValue(countdownClockData.getDateLastSeen());
        this.countdownClockDate.setValue(countdownClockData.getCruiseDateTime());
        this.voyageBeginsCardDisplayed.setValue(Boolean.valueOf(countdownClockData.getVoyageBeginsCardDisplayed()));
        this.countdownFinished.setValue(Boolean.FALSE);
        if (TextUtils.isEmpty((CharSequence) this.countdownClockDate.getValue()) || !DateUtils.parseLocalDate((String) this.countdownClockDate.getValue()).before(AtHomeDateUtils.getCurrentDate())) {
            return;
        }
        updateCountdownFinished(true);
    }

    public MutableLiveData<String> getCountdownClockDateTimeSet() {
        return this.countdownClockDate;
    }

    public void updateCountdownClockDate(String countdownClockDate) {
        this.countdownClockDate.setValue(countdownClockDate);
        this.countdownClockData.setCruiseDateTime(countdownClockDate);
    }

    public void updateDateLastSeen(String dateLastSeen) {
        this.dateLastSeen.setValue(dateLastSeen);
        this.countdownClockData.setDateLastSeen(dateLastSeen);
    }

    public MutableLiveData<String> getDateLastSeen() {
        return this.dateLastSeen;
    }

    public MutableLiveData<Boolean> getCountdownFinished() {
        return this.countdownFinished;
    }

    public void updateCountdownFinished(boolean countdownFinished) {
        this.countdownFinished.setValue(Boolean.valueOf(countdownFinished && !((Boolean) this.voyageBeginsCardDisplayed.getValue()).booleanValue()));
    }

    public void updateVoyageBeginsCardDisplayed(boolean voyageBeginsCardDisplayed) {
        this.voyageBeginsCardDisplayed.setValue(Boolean.valueOf(voyageBeginsCardDisplayed));
        this.countdownClockData.setVoyageBeginsCardDisplayed(voyageBeginsCardDisplayed);
    }
}
