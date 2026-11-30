package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.key.dto.status.Detail;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 :2\u00020\u0001:\u0001:B\u001b\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tH\u0016J\b\u0010)\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020\rH\u0016J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020'H\u0016J\b\u0010/\u001a\u00020'H\u0016J\b\u00100\u001a\u00020'H\u0016J\b\u00101\u001a\u00020'H\u0016J\u0018\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0016J\u0018\u00105\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0016J\u0010\u00106\u001a\u00020'2\u0006\u00107\u001a\u00020\u0012H\u0016J\u0010\u00108\u001a\u00020'2\u0006\u00104\u001a\u00020\u0017H\u0016J\b\u00109\u001a\u00020'H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00120\u00168RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001b0\u00168RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000bR4\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010 2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010 8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/Context;Lcom/google/gson/Gson;)V", "optInState", "", "getOptInState", "()J", "isActivationNeeded", "", "()Z", "isFirstTimeRequestingPermission", "listFirstTapInfoRetry", "", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "getListFirstTapInfoRetry", "()Ljava/util/Collection;", "mapFirstTapInfoRetry", "", "", "getMapFirstTapInfoRetry", "()Ljava/util/Map;", "mapFirstTapNotificationSent", "", "getMapFirstTapNotificationSent", "systemCurrentTimeInMillis", "getSystemCurrentTimeInMillis", "scans", "", "recentScans", "getRecentScans", "()Ljava/util/List;", "setRecentScans", "(Ljava/util/List;)V", "saveOptInState", "", "currentTimestamp", "removeOptIn", "hasOpenedDoors", "setDoorsOpened", "removeDoorsOpened", "removeUserPreferences", "removeActivationNeeded", "setActivationNeeded", "removeFirstTimeRequestingPermission", "removeFirstTapNotificationSent", "saveFirstTapNotificationSent", "reservationId", "doorId", "isFirstTapNotificationSent", "saveFirstTapInfoRetry", "info", "removeFirstTapInfoRetry", "removeAllFirstTapInfoRetry", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class PreferencesUtils extends CommonPreferencesUtils {

    @NotNull
    private static final String ACTIVATION_NEEDED = "ACTIVATION_NEEDED";

    @NotNull
    private static final String DOORS_OPENED = "DOORS_OPENED";

    @NotNull
    private static final String FIRST_TAP_NOTIFICATION_SENT = "FIRST_TAP_NOTIFICATION_SENT";

    @NotNull
    private static final String FIRST_TAP_NOTIFICATION_SENT_RES_ID = "FIRST_TAP_NOTIFICATION_SENT_RES_ID";

    @NotNull
    private static final String FIRST_TIME_REQUESTING_PERMISSION = "FIRST_TIME_REQUESTING_PERMISSION";

    @NotNull
    private static final String LIST_FIRST_TAP_NOTIFICATION_TO_SEND = "LIST_FIRST_TAP_NOTIFICATION_TO_SEND";

    @NotNull
    private static final String OPT_IN_TIMESTAMP = "OPT_IN_TIMESTAMP";

    @NotNull
    private static final String RECENT_SCANS = "RECENT_SCANS";

    @NotNull
    public static final String RESERVATION_NUMBER = "RESERVATION_NUMBER";

    @NotNull
    private final Gson gson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PreferencesUtils(@Nullable Context context, @NotNull Gson gson) {
        super(context);
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    private Map<String, FirstTapInfo> getMapFirstTapInfoRetry() {
        Gson gson = new Gson();
        String string = getSharedPreferences().getString(LIST_FIRST_TAP_NOTIFICATION_TO_SEND, "");
        String str = string != null ? string : "";
        if (str.length() <= 0) {
            return new HashMap();
        }
        Object objFromJson = GsonInstrumentation.fromJson(gson, str, new TypeToken<HashMap<String, FirstTapInfo>>() { // from class: com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils$mapFirstTapInfoRetry$type$1
        }.getType());
        Intrinsics.checkNotNull(objFromJson);
        return (Map) objFromJson;
    }

    private Map<String, Set<String>> getMapFirstTapNotificationSent() {
        Gson gson = new Gson();
        String string = getSharedPreferences().getString(FIRST_TAP_NOTIFICATION_SENT_RES_ID, "");
        String str = string != null ? string : "";
        if (str.length() <= 0) {
            return new HashMap();
        }
        Object objFromJson = GsonInstrumentation.fromJson(gson, str, new TypeToken<HashMap<String, Set<? extends String>>>() { // from class: com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils$mapFirstTapNotificationSent$type$1
        }.getType());
        Intrinsics.checkNotNull(objFromJson);
        return (Map) objFromJson;
    }

    @NotNull
    public Collection<FirstTapInfo> getListFirstTapInfoRetry() {
        return getMapFirstTapInfoRetry().values();
    }

    public long getOptInState() {
        return getSharedPreferences().getLong(OPT_IN_TIMESTAMP, 0L);
    }

    @Nullable
    public List<Long> getRecentScans() {
        String string = getSharedPreferences().getString(RECENT_SCANS, null);
        if (TextUtils.isEmpty(string)) {
            return new ArrayList(3);
        }
        Type type = new TypeToken<List<? extends Long>>() { // from class: com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils$recentScans$scansList$type$1
        }.getType();
        Gson gson = this.gson;
        Object objFromJson = gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type);
        Intrinsics.checkNotNull(objFromJson);
        return (List) objFromJson;
    }

    public long getSystemCurrentTimeInMillis() {
        return System.currentTimeMillis();
    }

    public boolean hasOpenedDoors() {
        return getSharedPreferences().contains(DOORS_OPENED);
    }

    public boolean isActivationNeeded() {
        return getSharedPreferences().contains(ACTIVATION_NEEDED);
    }

    public boolean isFirstTapNotificationSent(@NotNull String reservationId, @NotNull String doorId) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(doorId, "doorId");
        Map<String, Set<String>> mapFirstTapNotificationSent = getMapFirstTapNotificationSent();
        if (!mapFirstTapNotificationSent.containsKey(reservationId)) {
            return false;
        }
        Set<String> set = mapFirstTapNotificationSent.get(reservationId);
        Intrinsics.checkNotNull(set);
        return set.contains(doorId);
    }

    public boolean isFirstTimeRequestingPermission() {
        return getSharedPreferences().getBoolean(FIRST_TIME_REQUESTING_PERMISSION, true);
    }

    public void removeActivationNeeded() {
        getSharedPreferences().edit().remove(ACTIVATION_NEEDED).apply();
    }

    public void removeAllFirstTapInfoRetry() {
        getSharedPreferences().edit().remove(LIST_FIRST_TAP_NOTIFICATION_TO_SEND).apply();
    }

    public void removeDoorsOpened() {
        getSharedPreferences().edit().remove(DOORS_OPENED).apply();
    }

    public void removeFirstTapInfoRetry(@NotNull String doorId) {
        Intrinsics.checkNotNullParameter(doorId, "doorId");
        Map<String, FirstTapInfo> mapFirstTapInfoRetry = getMapFirstTapInfoRetry();
        mapFirstTapInfoRetry.remove(doorId);
        getSharedPreferences().edit().putString(LIST_FIRST_TAP_NOTIFICATION_TO_SEND, GsonInstrumentation.toJson(new Gson(), mapFirstTapInfoRetry)).apply();
    }

    public void removeFirstTapNotificationSent() {
        getSharedPreferences().edit().remove(FIRST_TAP_NOTIFICATION_SENT).apply();
    }

    public void removeFirstTimeRequestingPermission() {
        getSharedPreferences().edit().putBoolean(FIRST_TIME_REQUESTING_PERMISSION, false).apply();
    }

    public void removeOptIn() {
        getSharedPreferences().edit().remove(OPT_IN_TIMESTAMP).apply();
    }

    public void removeUserPreferences() {
        removeOptIn();
        removeDoorsOpened();
        removeRegisteredUserEmail();
        removeActivationNeeded();
        removeFirstTapNotificationSent();
        removeAllFirstTapInfoRetry();
    }

    public void saveFirstTapInfoRetry(@NotNull FirstTapInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Map<String, FirstTapInfo> mapFirstTapInfoRetry = getMapFirstTapInfoRetry();
        Detail detail = info.getDetail();
        Intrinsics.checkNotNull(detail);
        mapFirstTapInfoRetry.put(detail.getDoorId(), info);
        getSharedPreferences().edit().putString(LIST_FIRST_TAP_NOTIFICATION_TO_SEND, GsonInstrumentation.toJson(new Gson(), mapFirstTapInfoRetry)).apply();
    }

    public void saveFirstTapNotificationSent(@NotNull String reservationId, @NotNull String doorId) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(doorId, "doorId");
        Map<String, Set<String>> mapFirstTapNotificationSent = getMapFirstTapNotificationSent();
        if (mapFirstTapNotificationSent.containsKey(reservationId)) {
            Set<String> set = mapFirstTapNotificationSent.get(reservationId);
            Intrinsics.checkNotNull(set);
            set.add(doorId);
        } else {
            HashSet hashSet = new HashSet();
            hashSet.add(doorId);
            mapFirstTapNotificationSent.put(reservationId, hashSet);
        }
        getSharedPreferences().edit().putString(FIRST_TAP_NOTIFICATION_SENT_RES_ID, GsonInstrumentation.toJson(new Gson(), mapFirstTapNotificationSent)).apply();
    }

    public void saveOptInState(long currentTimestamp) {
        getSharedPreferences().edit().putLong(OPT_IN_TIMESTAMP, currentTimestamp).apply();
    }

    public void setActivationNeeded() {
        getSharedPreferences().edit().putBoolean(ACTIVATION_NEEDED, true).apply();
    }

    public void setDoorsOpened() {
        getSharedPreferences().edit().putBoolean(DOORS_OPENED, true).apply();
    }

    public void setRecentScans(@Nullable List<Long> list) {
        List<Long> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        Gson gson = this.gson;
        editorEdit.putString(RECENT_SCANS, gson == null ? gson.toJson(list) : GsonInstrumentation.toJson(gson, list)).apply();
    }
}
