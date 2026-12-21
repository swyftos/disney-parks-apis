package com.disney.id.android.tracker;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OptionalConfigs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.random.Random;

/* JADX INFO: compiled from: Tracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001:\u0001+J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006Jo\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\u00020\u00192\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u001c\u0010\u001bJO\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\u00042\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010!H&¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/id/android/tracker/Tracker;", "", "", "uiVersion", "", "launchCheck", "(Ljava/lang/String;)V", "version", "setLightboxVersion", "browser", "setBrowser", "conversationId", "", "addTransactionId", "Lcom/disney/id/android/tracker/EventAction;", "action", "swid", "category", "codes", "info", "Lcom/disney/id/android/OptionalConfigs;", "config", "problem", "trackInstantEvent", "(Ljava/lang/String;ZLcom/disney/id/android/tracker/EventAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "startConversationEvent", "(Ljava/lang/String;Lcom/disney/id/android/tracker/EventAction;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/tracker/TrackerEventKey;", "startTransactionEvent", "trackerEventKey", "disableThrottling", "finishEvent", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "webEvent", "trackWebEvent", "(Ljava/util/Map;)V", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "getEvent", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "actionName", "getEventFromConversationIdAndEventType", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/tracker/TrackerEventKey;", "Throttle", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Tracker {
    void finishEvent(TrackerEventKey trackerEventKey, boolean problem, String codes, String category, String info, boolean disableThrottling);

    OneIDTrackerEvent getEvent(TrackerEventKey trackerEventKey);

    TrackerEventKey getEventFromConversationIdAndEventType(String conversationId, String actionName);

    void launchCheck(String uiVersion);

    void setBrowser(String browser);

    void setLightboxVersion(String version);

    TrackerEventKey startConversationEvent(String conversationId, EventAction action, String swid, String info, OptionalConfigs config);

    TrackerEventKey startTransactionEvent(String conversationId, EventAction action, String swid, String info, OptionalConfigs config);

    void trackInstantEvent(String conversationId, boolean addTransactionId, EventAction action, String swid, String category, String codes, String info, OptionalConfigs config, boolean problem);

    void trackWebEvent(Map<String, ? extends Object> webEvent);

    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/tracker/Tracker$Throttle;", "", "", "value", "<init>", "(Ljava/lang/String;ID)V", "D", "getValue", "()D", "", "getShouldNotThrottle", "()Z", "shouldNotThrottle", "NONE", "NORMAL", "HIGH", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum Throttle {
        NONE(1.0d),
        NORMAL(0.02d),
        HIGH(2.0E-4d);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final double value;

        Throttle(double d) {
            this.value = d;
        }

        public final boolean getShouldNotThrottle() {
            return this.value > Random.Default.nextDouble();
        }
    }

    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackInstantEvent$default(Tracker tracker, String str, boolean z, EventAction eventAction, String str2, String str3, String str4, String str5, OptionalConfigs optionalConfigs, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackInstantEvent");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 16) != 0) {
                str3 = null;
            }
            if ((i & 32) != 0) {
                str4 = null;
            }
            if ((i & 64) != 0) {
                str5 = null;
            }
            if ((i & 128) != 0) {
                optionalConfigs = null;
            }
            if ((i & 256) != 0) {
                z2 = false;
            }
            tracker.trackInstantEvent(str, z, eventAction, str2, str3, str4, str5, optionalConfigs, z2);
        }

        public static /* synthetic */ TrackerEventKey startConversationEvent$default(Tracker tracker, String str, EventAction eventAction, String str2, String str3, OptionalConfigs optionalConfigs, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startConversationEvent");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                optionalConfigs = null;
            }
            return tracker.startConversationEvent(str, eventAction, str2, str3, optionalConfigs);
        }

        public static /* synthetic */ TrackerEventKey startTransactionEvent$default(Tracker tracker, String str, EventAction eventAction, String str2, String str3, OptionalConfigs optionalConfigs, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTransactionEvent");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                optionalConfigs = null;
            }
            return tracker.startTransactionEvent(str, eventAction, str2, str3, optionalConfigs);
        }

        public static /* synthetic */ void finishEvent$default(Tracker tracker, TrackerEventKey trackerEventKey, boolean z, String str, String str2, String str3, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishEvent");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                str3 = null;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            tracker.finishEvent(trackerEventKey, z, str, str2, str3, z2);
        }
    }
}
