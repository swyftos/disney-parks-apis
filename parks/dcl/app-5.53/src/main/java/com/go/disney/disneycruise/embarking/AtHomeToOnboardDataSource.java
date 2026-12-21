package com.go.disney.disneycruise.embarking;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeToOnboardDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "saveAtHomeToOnboardLoginData", "", "atHomeToOnboardLoginData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "getAtHomeToOnboardLoginData", "savePrePopulationErrorReason", "errorReason", "Lcom/go/disney/disneycruise/embarking/PrePopulationErrorReasons;", "getPrePopulationErrorReason", "", "clearAtHomeToOnboardLoginData", "clearData", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class AtHomeToOnboardDataSource {
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public AtHomeToOnboardDataSource(@Named("CarryOverPrefs") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final void saveAtHomeToOnboardLoginData(AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
        Intrinsics.checkNotNullParameter(atHomeToOnboardLoginData, "atHomeToOnboardLoginData");
        this.sharedPreferences.edit().putString("CarryOverData", GsonInstrumentation.toJson(new Gson(), atHomeToOnboardLoginData)).apply();
    }

    public final AtHomeToOnboardLoginData getAtHomeToOnboardLoginData() {
        String string = this.sharedPreferences.getString("CarryOverData", null);
        if (string != null) {
            return (AtHomeToOnboardLoginData) GsonInstrumentation.fromJson(new Gson(), string, AtHomeToOnboardLoginData.class);
        }
        return null;
    }

    public final void savePrePopulationErrorReason(PrePopulationErrorReasons errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        this.sharedPreferences.edit().putString("PrePopulationErrorReason", errorReason.toString()).apply();
    }

    public final String getPrePopulationErrorReason() {
        String string = this.sharedPreferences.getString("PrePopulationErrorReason", null);
        return string == null ? PrePopulationErrorReasons.NO_AT_HOME_SESSION.toString() : string;
    }

    public final void clearAtHomeToOnboardLoginData() {
        this.sharedPreferences.edit().putString("CarryOverData", null).apply();
        this.sharedPreferences.edit().putString("prohibitedItemsAcknowledged", null).apply();
        savePrePopulationErrorReason(PrePopulationErrorReasons.MANUAL_LOGOUT);
    }

    public final void clearData() {
        this.sharedPreferences.edit().clear().apply();
    }
}
