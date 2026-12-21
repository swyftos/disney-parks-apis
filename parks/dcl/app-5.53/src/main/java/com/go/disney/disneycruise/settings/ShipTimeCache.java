package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.DisneyShip;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipTimeCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/settings/ShipTimeCache;", "", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "clear", "()V", "", "currentShipDateAndTime", "()Ljava/lang/String;", "value", "setCurrentShipDateAndTime", "(Ljava/lang/String;)V", "setCurrentShipTimeOffset", "", "shipTimeElapsedMillis", "()J", "setShipTimeElapsedMillis", "(J)V", "setVoyageStatusShipName", "formattedCurrentShipName", "Landroid/content/SharedPreferences;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ShipTimeCache {
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    @Inject
    public ShipTimeCache(@Named("shipTimeSettings") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    public final void clear() {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public final String currentShipDateAndTime() {
        return KotlinExtensionsKt.valueOrDefaultString$default(this.preferences.getString("currentShipDateAndTime", ""), null, 1, null);
    }

    public final void setCurrentShipDateAndTime(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString("currentShipDateAndTime", value);
        editorEdit.apply();
    }

    public final void setCurrentShipTimeOffset(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString("currentShipTimeOffset", value);
        editorEdit.apply();
    }

    public final long shipTimeElapsedMillis() {
        return this.preferences.getLong("shipTimeElapsedMillis", 0L);
    }

    public final void setShipTimeElapsedMillis(long value) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putLong("shipTimeElapsedMillis", value);
        editorEdit.apply();
    }

    public final void setVoyageStatusShipName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString("currentShipName", value);
        editorEdit.apply();
    }

    public final String formattedCurrentShipName() {
        String displayName;
        String strValueOrDefaultString$default = KotlinExtensionsKt.valueOrDefaultString$default(this.preferences.getString("currentShipName", ""), null, 1, null);
        DisneyShip disneyShipFromPrefs = DisneyShip.INSTANCE.fromPrefs(strValueOrDefaultString$default);
        return (disneyShipFromPrefs == null || (displayName = disneyShipFromPrefs.getDisplayName()) == null) ? strValueOrDefaultString$default : displayName;
    }
}
