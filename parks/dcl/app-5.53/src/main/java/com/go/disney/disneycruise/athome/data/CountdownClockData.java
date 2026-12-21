package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CountdownClockData {
    public static final String COUNTDOWN_CLOCK_DATA_SP_NAME = "COUNTDOWN_CLOCK_DATA_SP_NAME";
    private static final String PREFS_KEY_DATE_LAST_SEEN = "dateLastSeen";
    private static final String PREFS_KEY_DATE_TIME_SET = "dateTimeSet";
    private static final String PREFS_KEY_VOYAGE_BEGINS_CARD_DISPLAYED = "voyageBeginsCardDisplayed";
    public static final String PREFS_NAME = "countdownClock";
    private final SharedPreferences sharedPreferences;

    @Inject
    public CountdownClockData(@Named(COUNTDOWN_CLOCK_DATA_SP_NAME) SharedPreferences prefs) {
        this.sharedPreferences = prefs;
    }

    public String getCruiseDateTime() {
        return this.sharedPreferences.getString(PREFS_KEY_DATE_TIME_SET, "");
    }

    public void setCruiseDateTime(String dateTime) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(PREFS_KEY_DATE_TIME_SET, dateTime);
        editorEdit.apply();
    }

    public String getDateLastSeen() {
        return this.sharedPreferences.getString(PREFS_KEY_DATE_LAST_SEEN, "");
    }

    public void setDateLastSeen(String dateLastSeen) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(PREFS_KEY_DATE_LAST_SEEN, dateLastSeen);
        editorEdit.apply();
    }

    public boolean getVoyageBeginsCardDisplayed() {
        return this.sharedPreferences.getBoolean(PREFS_KEY_VOYAGE_BEGINS_CARD_DISPLAYED, false);
    }

    public void setVoyageBeginsCardDisplayed(boolean voyageBeginsCardDisplayed) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean(PREFS_KEY_VOYAGE_BEGINS_CARD_DISPLAYED, voyageBeginsCardDisplayed);
        editorEdit.apply();
    }
}
