package com.go.disney.disneycruise.onboard.data.favorites;

import android.content.SharedPreferences;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: compiled from: FavoritesPreferences.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesPreferences;", "", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "localFavoritesChanged", "", "setLocalFavoritesChanged", "", "changed", FasteningElement.ATTR_CLEAR, "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FavoritesPreferences {
    private static final String LOCAL_FAVORITES_CHANGED = "LOCAL_FAVORITES_CHANGED";
    public static final String PREFS_NAME = "FavoritePreferences";
    private final SharedPreferences preferences;

    @Inject
    public FavoritesPreferences(@Named(PREFS_NAME) SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
    }

    public final boolean localFavoritesChanged() {
        return this.preferences.getBoolean(LOCAL_FAVORITES_CHANGED, false);
    }

    public final void setLocalFavoritesChanged(boolean changed) {
        this.preferences.edit().putBoolean(LOCAL_FAVORITES_CHANGED, changed).apply();
    }

    public final void clear() {
        this.preferences.edit().clear().apply();
    }
}
