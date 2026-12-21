package com.go.disney.disneycruise.onboard.embarking;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeToOnboardSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardSettings;", "", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "isAlreadyShowedOnce", "", "setFirstTimeShowed", "", "clear", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeToOnboardSettings {
    private static final String ALREADY_SHOWED_ONCE_PREFS_KEY = "alreadyShowedOnce";
    public static final String PREFS_NAME = "atHomeToOnboardSettings";
    private final SharedPreferences preferences;

    @Inject
    public AtHomeToOnboardSettings(@Named(PREFS_NAME) SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    public final boolean isAlreadyShowedOnce() {
        return this.preferences.getBoolean(ALREADY_SHOWED_ONCE_PREFS_KEY, false);
    }

    public final void setFirstTimeShowed() {
        this.preferences.edit().putBoolean(ALREADY_SHOWED_ONCE_PREFS_KEY, true).apply();
    }

    public final void clear() {
        this.preferences.edit().clear().apply();
    }
}
