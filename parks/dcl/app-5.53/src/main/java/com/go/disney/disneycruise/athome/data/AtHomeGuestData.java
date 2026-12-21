package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AtHomeGuestData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\r\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0014\u0010\u0019\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bJ\u001a\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b0\u001dH\u0002J\"\u0010\u001e\u001a\u00020\t2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b0\u001dH\u0002J\u000e\u0010 \u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\"\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "saveUserData", "", AtHomeGuestData.USER_DATA, "Lcom/go/disney/disneycruise/athome/model/UserData;", "getUserData", "clearUserData", "saveAtHomeState", "atHomeState", "Lcom/go/disney/disneycruise/util/AtHomeStateEngine;", "getAtHomeStateEngine", "resetAtHomeStateEngine", "saveConfirmationNumber", "confirmationNumber", "", "acknowledgeProhibitedItems", "isProhibitedItemsAcknowledged", "", "updateProhibitedItemsAcknowledgments", "upcomingConfirmationNumbers", "", "getProhibitedItemsAcknowledgedStates", "", "saveProhibitedItemsAcknowledgmentsMap", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "setSelectedReservationCompletedNumber", "isSelectedReservationCompletedNumber", "clearSelectedReservationCompletedNumber", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nAtHomeGuestData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeGuestData.kt\ncom/go/disney/disneycruise/athome/data/AtHomeGuestData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,127:1\n1#2:128\n41#3,12:129\n*S KotlinDebug\n*F\n+ 1 AtHomeGuestData.kt\ncom/go/disney/disneycruise/athome/data/AtHomeGuestData\n*L\n96#1:129,12\n*E\n"})
public final class AtHomeGuestData {
    public static final String AT_HOME_GUEST_DATA_PREFS = "AtHomeGuestDataPrefs";
    private static final String AT_HOME_STATE_ENGINE = "atHomeStateEngine";
    private static final String CONFIRMATION_NUMBER = "atHomeConfirmationNumber";
    private static final String KEY_SELECTED_RESERVATION_COMPLETED = "selected_reservation_completed";
    private static final String PROHIBITED_ITEMS_ACKNOWLEDGMENTS = "prohibitedItemsAcknowledgments";
    private static final String USER_DATA = "userData";
    private final AuthenticationManager authenticationManager;
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public AtHomeGuestData(@Named(AT_HOME_GUEST_DATA_PREFS) SharedPreferences sharedPreferences, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.sharedPreferences = sharedPreferences;
        this.authenticationManager = authenticationManager;
    }

    public final void saveUserData(UserData userData) {
        Intrinsics.checkNotNullParameter(userData, USER_DATA);
        this.sharedPreferences.edit().putString(USER_DATA, GsonInstrumentation.toJson(new Gson(), userData)).apply();
    }

    public final UserData getUserData() {
        String string = this.sharedPreferences.getString(USER_DATA, null);
        if (string != null) {
            return (UserData) GsonInstrumentation.fromJson(new Gson(), string, UserData.class);
        }
        return null;
    }

    public final void clearUserData() {
        this.sharedPreferences.edit().remove(USER_DATA).apply();
    }

    public final void saveAtHomeState(AtHomeStateEngine atHomeState) {
        Intrinsics.checkNotNullParameter(atHomeState, "atHomeState");
        this.sharedPreferences.edit().putString(AT_HOME_STATE_ENGINE, atHomeState.getState()).apply();
    }

    public final AtHomeStateEngine getAtHomeStateEngine() {
        String string = this.sharedPreferences.getString(AT_HOME_STATE_ENGINE, null);
        if (string == null) {
            string = AtHomeStateEngine.CURRENT_RESERVATION.getState();
        }
        for (AtHomeStateEngine atHomeStateEngine : AtHomeStateEngine.values()) {
            if (Intrinsics.areEqual(atHomeStateEngine.getState(), string)) {
                return atHomeStateEngine;
            }
        }
        return null;
    }

    public final void resetAtHomeStateEngine() {
        this.sharedPreferences.edit().putString(AT_HOME_STATE_ENGINE, AtHomeStateEngine.CURRENT_RESERVATION.getState()).apply();
    }

    public final void saveConfirmationNumber(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        this.sharedPreferences.edit().putString(CONFIRMATION_NUMBER, confirmationNumber).apply();
    }

    public final void acknowledgeProhibitedItems(String confirmationNumber) {
        Set linkedHashSet;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0 || confirmationNumber == null || confirmationNumber.length() == 0) {
            return;
        }
        Map<String, ? extends Set<String>> mutableMap = MapsKt.toMutableMap(getProhibitedItemsAcknowledgedStates());
        Set<String> set = mutableMap.get(userSwid);
        if (set == null || (linkedHashSet = CollectionsKt.toMutableSet(set)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (linkedHashSet.add(confirmationNumber)) {
            mutableMap.put(userSwid, linkedHashSet);
            saveProhibitedItemsAcknowledgmentsMap(mutableMap);
        }
    }

    public final boolean isProhibitedItemsAcknowledged(String confirmationNumber) {
        Set<String> set = getProhibitedItemsAcknowledgedStates().get(this.authenticationManager.getUserSwid());
        if (set != null) {
            return CollectionsKt.contains(set, confirmationNumber);
        }
        return false;
    }

    public final void updateProhibitedItemsAcknowledgments(Set<String> upcomingConfirmationNumbers) {
        Map<String, ? extends Set<String>> mutableMap;
        Set<String> set;
        Intrinsics.checkNotNullParameter(upcomingConfirmationNumbers, "upcomingConfirmationNumbers");
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0 || (set = (mutableMap = MapsKt.toMutableMap(getProhibitedItemsAcknowledgedStates())).get(userSwid)) == null) {
            return;
        }
        Set setIntersect = CollectionsKt.intersect(set, upcomingConfirmationNumbers);
        if (setIntersect.isEmpty()) {
            mutableMap.remove(userSwid);
        } else {
            mutableMap.put(userSwid, setIntersect);
        }
        saveProhibitedItemsAcknowledgmentsMap(mutableMap);
    }

    private final Map<String, Set<String>> getProhibitedItemsAcknowledgedStates() {
        String string = this.sharedPreferences.getString(PROHIBITED_ITEMS_ACKNOWLEDGMENTS, null);
        if (string == null || string.length() == 0) {
            return MapsKt.emptyMap();
        }
        try {
            Map<String, Set<String>> map = (Map) GsonInstrumentation.fromJson(new Gson(), string, new TypeToken<Map<String, ? extends Set<? extends String>>>() { // from class: com.go.disney.disneycruise.athome.data.AtHomeGuestData$getProhibitedItemsAcknowledgedStates$type$1
            }.getType());
            return map == null ? MapsKt.emptyMap() : map;
        } catch (Exception e) {
            e.printStackTrace();
            return MapsKt.emptyMap();
        }
    }

    private final void saveProhibitedItemsAcknowledgmentsMap(Map<String, ? extends Set<String>> map) {
        try {
            String json = GsonInstrumentation.toJson(new Gson(), map);
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putString(PROHIBITED_ITEMS_ACKNOWLEDGMENTS, json);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setSelectedReservationCompletedNumber(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        this.sharedPreferences.edit().putString(KEY_SELECTED_RESERVATION_COMPLETED, confirmationNumber).apply();
    }

    public final boolean isSelectedReservationCompletedNumber(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return Intrinsics.areEqual(this.sharedPreferences.getString(KEY_SELECTED_RESERVATION_COMPLETED, null), confirmationNumber);
    }

    public final void clearSelectedReservationCompletedNumber() {
        this.sharedPreferences.edit().remove(KEY_SELECTED_RESERVATION_COMPLETED).apply();
    }
}
