package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 (2\u00020\u0001:\u0001(B\u0013\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u0017H\u0012J\u001a\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0012\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u001f\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\u0010\u0010%\u001a\n '*\u0004\u0018\u00010&0&H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "gson", "Lcom/google/gson/Gson;", "registeredUserEmail", "", "getRegisteredUserEmail", "()I", "isDeviceDeactivated", "", "setDeviceDeactivated", "", "getBannerMap", "", "", "saveBannerValue", "reservationId", "bannerValue", "isBannerSetByReservation", "saveRegisteredUserEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "isUserRegistered", "removeRegisteredUserEmail", "saveTimeQRScanned", "time", "", "getQrTime", "removeQrTime", "Landroid/content/SharedPreferences$Editor;", "kotlin.jvm.PlatformType", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class CommonPreferencesUtils {

    @NotNull
    private static final String DEVICE_DEACTIVATED = "DEVICE_DEACTIVATED";

    @NotNull
    public static final String PREF_NAME = "com.wdpro.disney.eservices_ui";

    @NotNull
    public static final String QR_TIME = "qr_time";

    @NotNull
    public static final String REGISTERED_EMAIL_HASH = "REGISTERED_EMAIL_HASH";

    @NotNull
    private static final String SELF_ENCODE_BANNER = "SELF_ENCODE_BANNER";

    @NotNull
    private final Gson gson = new Gson();
    public SharedPreferences sharedPreferences;

    @Inject
    public CommonPreferencesUtils(@Nullable Context context) {
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            setSharedPreferences(sharedPreferences);
        }
    }

    private Map<String, Boolean> getBannerMap() {
        String string = getSharedPreferences().getString(SELF_ENCODE_BANNER, null);
        if (string == null) {
            return MapsKt.emptyMap();
        }
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(string, Map.class) : GsonInstrumentation.fromJson(gson, string, Map.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean>");
        return (Map) objFromJson;
    }

    public long getQrTime() {
        return getSharedPreferences().getLong(QR_TIME, -1L);
    }

    public int getRegisteredUserEmail() {
        return getSharedPreferences().getInt(REGISTERED_EMAIL_HASH, 0);
    }

    @NotNull
    public SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public boolean isBannerSetByReservation(@NotNull String reservationId) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Map mutableMap = MapsKt.toMutableMap(getBannerMap());
        if (!mutableMap.containsKey(reservationId)) {
            saveBannerValue(reservationId, true);
            return true;
        }
        Object obj = mutableMap.get(reservationId);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) obj).booleanValue();
    }

    public boolean isDeviceDeactivated() {
        return getSharedPreferences().getBoolean(DEVICE_DEACTIVATED, false);
    }

    public boolean isUserRegistered(@Nullable String email) {
        return email != null && email.hashCode() == getRegisteredUserEmail();
    }

    public SharedPreferences.Editor removeQrTime() {
        return getSharedPreferences().edit().remove(QR_TIME);
    }

    public void removeRegisteredUserEmail() {
        getSharedPreferences().edit().remove(REGISTERED_EMAIL_HASH).apply();
    }

    public void saveBannerValue(@Nullable String reservationId, boolean bannerValue) {
        if (reservationId != null) {
            Map mutableMap = MapsKt.toMutableMap(getBannerMap());
            mutableMap.put(reservationId, Boolean.valueOf(bannerValue));
            SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
            Gson gson = this.gson;
            editorEdit.putString(SELF_ENCODE_BANNER, gson == null ? gson.toJson(mutableMap) : GsonInstrumentation.toJson(gson, mutableMap)).apply();
        }
    }

    public void saveRegisteredUserEmail(@Nullable String email) {
        getSharedPreferences().edit().putInt(REGISTERED_EMAIL_HASH, email != null ? email.hashCode() : 0).apply();
    }

    public void saveTimeQRScanned(long time) {
        getSharedPreferences().edit().putLong(QR_TIME, time).apply();
    }

    public void setDeviceDeactivated() {
        getSharedPreferences().edit().putBoolean(DEVICE_DEACTIVATED, true).apply();
    }

    public void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }
}
