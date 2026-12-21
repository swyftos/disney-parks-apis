package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.data.content.model.Ship;
import com.go.disney.disneycruise.data.content.model.Voyage;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.SingleEvent;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
public class VoyageShipData {
    private final MutableLiveData<SingleEvent<Boolean>> debarkationDateChangedLiveData = new MutableLiveData<>();
    private final SharedPreferences prefs;

    @Inject
    public VoyageShipData(@Named("generalInfo") SharedPreferences sharedPreferences) {
        this.prefs = sharedPreferences;
    }

    public void clear() {
        this.prefs.edit().clear().commit();
    }

    public void setVoyageInfo(Voyage voyage) {
        if (wasDebarkationDateChanged(voyage)) {
            this.debarkationDateChangedLiveData.postValue(new SingleEvent(Boolean.TRUE));
        }
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString("voyageStartDate", voyage.getStartDate());
        editorEdit.putString("voyageEndDate", voyage.getEndDate());
        editorEdit.putString("voyageStartTime", voyage.getStartTime());
        editorEdit.putString("voyageEndTime", voyage.getEndTime());
        editorEdit.putString("voyageNumber", voyage.getNumber());
        editorEdit.apply();
    }

    public void setPostVoyageInfo(String str, String str2, String str3, String str4) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString("voyageStartDate", str2);
        editorEdit.putString("voyageEndDate", str3);
        editorEdit.putString("voyageNumber", str);
        editorEdit.putString("atHomeShipName", str4);
        editorEdit.apply();
    }

    private boolean wasDebarkationDateChanged(Voyage voyage) {
        return (voyage.getEndDate().equals(this.prefs.getString("voyageEndDate", null)) && voyage.getEndTime().equals(this.prefs.getString("voyageEndTime", null))) ? false : true;
    }

    public Date getEmbarkationDate() {
        return DateUtils.parseLocalDateTime(this.prefs.getString("voyageStartDate", "1987-09-23"), this.prefs.getString("voyageStartTime", "00:00:00"));
    }

    public Date getDebarkationDate() {
        return DateUtils.parseLocalDateTime(this.prefs.getString("voyageEndDate", "1987-09-23"), this.prefs.getString("voyageEndTime", "00:00:00"));
    }

    public LiveData<SingleEvent<Boolean>> getDebarkationDateChangedLiveData() {
        return this.debarkationDateChangedLiveData;
    }

    public String getVoyageDuration() {
        return String.valueOf(DateUtils.getDateDiff(DateUtils.parseLocalDate(this.prefs.getString("voyageStartDate", "1987-09-23")), DateUtils.parseLocalDate(this.prefs.getString("voyageEndDate", "1987-09-23")), TimeUnit.DAYS) + 1);
    }

    public String getVoyageNumber() {
        return this.prefs.getString("voyageNumber", "");
    }

    public List<String> getVoyageDays() {
        return Arrays.asList(this.prefs.getString("voyageDays", "").split(AnalyticsConstants.ANALYTICS_DELIMITER));
    }

    public void setVoyageDays(String str) {
        this.prefs.edit().putString("voyageDays", str).apply();
    }

    public void setShipInfo(Ship ship) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString("shipName", ship.getName());
        editorEdit.putString("shipMaxDecks", ship.getMaxDecks());
        editorEdit.putString("shipMinDecks", ship.getMinDecks());
        editorEdit.apply();
    }

    public void setAtHomeShipName(String str) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString("atHomeShipName", str);
        editorEdit.apply();
    }

    public String getShipName() {
        return this.prefs.getString("shipName", "");
    }

    public String getAtHomeShipName() {
        return this.prefs.getString("atHomeShipName", "");
    }

    public Boolean hasDebarkationUpdatedFromContent() {
        return Boolean.valueOf(!getDebarkationDate().toString().equals(DateUtils.parseLocalDateTime("1987-09-23", "00:00:00").toString()));
    }
}
