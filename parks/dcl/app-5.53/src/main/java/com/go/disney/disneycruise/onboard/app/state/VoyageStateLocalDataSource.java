package com.go.disney.disneycruise.onboard.app.state;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.app.state.AppVoyageState;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageStateLocalDataSource {
    public static final String PREFS_FILE_NAME = "voyageState";
    public static final String PREFS_KEY_STATE = "state";
    private final SharedPreferences preferences;

    public VoyageStateLocalDataSource(SharedPreferences preferences) {
        this.preferences = preferences;
    }

    public AppVoyageState getVoyageState() {
        return AppVoyageState.values()[this.preferences.getInt("state", AppVoyageState.PRE_VOYAGE.ordinal())];
    }

    public void setVoyageState(AppVoyageState voyageState) {
        this.preferences.edit().putInt("state", voyageState.ordinal()).apply();
    }

    public boolean isStatePreVoyage() {
        return getVoyageState() == AppVoyageState.PRE_VOYAGE;
    }

    public boolean isStateRollover() {
        return getVoyageState() == AppVoyageState.ROLLOVER;
    }

    public boolean isStateInVoyage() {
        return getVoyageState() == AppVoyageState.IN_VOYAGE;
    }

    public boolean isStatePostVoyage() {
        return getVoyageState() == AppVoyageState.POST_VOYAGE;
    }
}
