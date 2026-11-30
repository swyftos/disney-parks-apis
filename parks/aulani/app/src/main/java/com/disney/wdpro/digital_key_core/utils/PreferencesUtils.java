package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferencesUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\nJ\u0010\u0010\u001f\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010 \u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010!\u001a\u00020\u0016J\u0014\u0010\"\u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "(Landroid/content/Context;Lcom/google/gson/Gson;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getOptIntState", "", "getRecentScans", "", "getRegisteredUserEmail", "", "isActivationNeeded", "", "isDeviceDeactivated", "isUserRegistered", "email", "", "removeActivationNeeded", "", "removeAllFirstTapInfoRetry", "removeDoorsOpened", "removeFirstTapNotificationSent", "removeOptIn", "removeRegisteredUserEmail", "removeUserPreferences", "saveOptInState", "currentTimestamp", "saveRegisteredUserEmail", "setActivationNeeded", "setDeviceDeactivated", "setRecentScans", "scans", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class PreferencesUtils {
    public static final String ACTIVATION_NEEDED = "ACTIVATION_NEEDED";
    public static final String DEVICE_DEACTIVATED = "DEVICE_DEACTIVATED";
    public static final String DOORS_OPENED = "DOORS_OPENED";
    public static final String FIRST_TAP_NOTIFICATION_SENT = "FIRST_TAP_NOTIFICATION_SENT";
    public static final String LIST_FIRST_TAP_NOTIFICATION_TO_SEND = "LIST_FIRST_TAP_NOTIFICATION_TO_SEND";
    public static final String OPT_IN_TIMESTAMP = "OPT_IN_TIMESTAMP";
    public static final String PREF_NAME = "com.wdpro.disney.digital_key_core";
    public static final String RECENT_SCANS = "RECENT_SCANS";
    public static final String REGISTERED_EMAIL_HASH = "REGISTERED_EMAIL_HASH";
    private final Context context;
    private final Gson gson;
    private final SharedPreferences sharedPreferences;

    @Inject
    public PreferencesUtils(Context context, Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.context = context;
        this.gson = gson;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
    }

    public final boolean isUserRegistered(String email) {
        return email != null && email.hashCode() == getRegisteredUserEmail();
    }

    public final int getRegisteredUserEmail() {
        return this.sharedPreferences.getInt(REGISTERED_EMAIL_HASH, 0);
    }

    public final void removeUserPreferences() {
        removeOptIn();
        removeDoorsOpened();
        removeRegisteredUserEmail();
        removeActivationNeeded();
        removeFirstTapNotificationSent();
        removeAllFirstTapInfoRetry();
    }

    public final void saveRegisteredUserEmail(String email) {
        this.sharedPreferences.edit().putInt(REGISTERED_EMAIL_HASH, email != null ? email.hashCode() : 0).apply();
    }

    public final long getOptIntState() {
        return this.sharedPreferences.getLong(OPT_IN_TIMESTAMP, 0L);
    }

    public final void saveOptInState(long currentTimestamp) {
        this.sharedPreferences.edit().putLong(OPT_IN_TIMESTAMP, currentTimestamp).apply();
    }

    public final void removeActivationNeeded() {
        this.sharedPreferences.edit().remove(ACTIVATION_NEEDED).apply();
    }

    public final void removeOptIn() {
        this.sharedPreferences.edit().remove(OPT_IN_TIMESTAMP).apply();
    }

    public final void removeDoorsOpened() {
        this.sharedPreferences.edit().remove(DOORS_OPENED).apply();
    }

    public final void removeRegisteredUserEmail() {
        this.sharedPreferences.edit().remove(REGISTERED_EMAIL_HASH).apply();
    }

    public final void removeAllFirstTapInfoRetry() {
        this.sharedPreferences.edit().remove(LIST_FIRST_TAP_NOTIFICATION_TO_SEND).apply();
    }

    public final void removeFirstTapNotificationSent() {
        this.sharedPreferences.edit().remove(FIRST_TAP_NOTIFICATION_SENT).apply();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.disney.wdpro.digital_key_core.utils.PreferencesUtils$getRecentScans$type$1] */
    public final List<Long> getRecentScans() {
        String string = this.sharedPreferences.getString(RECENT_SCANS, null);
        if (TextUtils.isEmpty(string)) {
            return new ArrayList(3);
        }
        Type type = new TypeToken<List<? extends Long>>() { // from class: com.disney.wdpro.digital_key_core.utils.PreferencesUtils$getRecentScans$type$1
        }.getType();
        Gson gson = this.gson;
        Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n            val type =…on(scans, type)\n        }");
        return (List) objFromJson;
    }

    public final void setRecentScans(List<Long> scans) {
        Intrinsics.checkNotNullParameter(scans, "scans");
        if (scans.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Gson gson = this.gson;
        editorEdit.putString(RECENT_SCANS, !(gson instanceof Gson) ? gson.toJson(scans) : GsonInstrumentation.toJson(gson, scans)).apply();
    }

    public final void setDeviceDeactivated() {
        this.sharedPreferences.edit().putBoolean(DEVICE_DEACTIVATED, true).apply();
    }

    public final boolean isDeviceDeactivated() {
        return this.sharedPreferences.getBoolean(DEVICE_DEACTIVATED, false);
    }

    public final void setActivationNeeded(boolean isActivationNeeded) {
        this.sharedPreferences.edit().putBoolean(ACTIVATION_NEEDED, isActivationNeeded).apply();
    }

    public final boolean isActivationNeeded() {
        return this.sharedPreferences.contains(ACTIVATION_NEEDED);
    }
}
