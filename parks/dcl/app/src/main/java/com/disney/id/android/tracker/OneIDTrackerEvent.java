package com.disney.id.android.tracker;

import android.os.SystemClock;
import co.ujet.android.ui.textview.AutoResizeTextView;
import com.disney.id.android.OneIDError;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: OneIDTrackerEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BE\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\rB\u001f\b\u0016\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0002\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001c\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R&\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010=\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010 \"\u0004\b@\u0010AR\u0014\u0010\u0012\u001a\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010 R\u0016\u0010H\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010 R\u0014\u0010\f\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR(\u0010M\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bK\u0010 \"\u0004\bL\u0010AR(\u0010P\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bN\u0010 \"\u0004\bO\u0010AR(\u0010S\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bQ\u0010 \"\u0004\bR\u0010AR(\u0010V\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bT\u0010 \"\u0004\bU\u0010AR\u0016\u0010X\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010 R(\u0010[\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bY\u0010 \"\u0004\bZ\u0010A¨\u0006]"}, d2 = {"Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "Ljava/io/Serializable;", "<init>", "()V", "", "existingConversationId", "", "addTransactionId", "Lcom/disney/id/android/tracker/EventAction;", "action", "swid", "info", "problem", "(Ljava/lang/String;ZLcom/disney/id/android/tracker/EventAction;Ljava/lang/String;Ljava/lang/String;Z)V", "", "", "webEvent", "(Ljava/util/Map;)V", "key", "value", "", "setParameter$OneID_release", "(Ljava/lang/String;Ljava/lang/String;)V", "setParameter", "codes", AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE, "appendCodes$OneID_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "appendCodes", "stopTiming$OneID_release", "stopTiming", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "oldCategory", "mostSevereErrorCategory", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/id/android/tracker/Tracker$Throttle;", "throttle", "Lcom/disney/id/android/tracker/Tracker$Throttle;", "getThrottle$OneID_release", "()Lcom/disney/id/android/tracker/Tracker$Throttle;", "setThrottle$OneID_release", "(Lcom/disney/id/android/tracker/Tracker$Throttle;)V", "", "initialElapsedTimeInMillis", "J", "getInitialElapsedTimeInMillis$OneID_release", "()J", "setInitialElapsedTimeInMillis$OneID_release", "(J)V", "", "currentStateParam", "Ljava/util/Map;", "getCurrentStateParam$OneID_release", "()Ljava/util/Map;", "reportBase64", "Ljava/lang/String;", "getReportBase64$OneID_release", "setReportBase64$OneID_release", "(Ljava/lang/String;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getKey$OneID_release", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "getConversationId$OneID_release", "conversationId", "getTransactionId$OneID_release", "transactionId", "getProblem$OneID_release", "()Z", "getReportingData$OneID_release", "setReportingData$OneID_release", "reportingData", "getReportingSource$OneID_release", "setReportingSource$OneID_release", "reportingSource", "getReportingContext$OneID_release", "setReportingContext$OneID_release", "reportingContext", "getIdToken$OneID_release", "setIdToken$OneID_release", "idToken", "getDetectedCountry$OneID_release", "detectedCountry", "getThrottleLevel$OneID_release", "setThrottleLevel$OneID_release", "throttleLevel", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneIDTrackerEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDTrackerEvent.kt\ncom/disney/id/android/tracker/OneIDTrackerEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,488:1\n1#2:489\n215#3,2:490\n*S KotlinDebug\n*F\n+ 1 OneIDTrackerEvent.kt\ncom/disney/id/android/tracker/OneIDTrackerEvent\n*L\n369#1:490,2\n*E\n"})
public final class OneIDTrackerEvent implements Serializable {
    private final Map<String, String> currentStateParam;
    private long initialElapsedTimeInMillis;
    private String reportBase64;
    private Tracker.Throttle throttle;
    private static final String[] LEGAL_PPU_CODES = {"PPU_LEGAL"};
    private static final String[] PROFILE_PPU_CODES = {"PPU_SECURITY", OneIDError.MISSING_VALUE, "PROFILE_MISSING_EMAIL"};
    private static final String[] ERROR_CATEGORY_SEVERITIES = {"GC_CODE_OR_CONFIG_ERROR", "SYSTEM_UNAVAILABLE", OneIDError.UNKNOWN, "FAILURE_BY_DESIGN", "GUEST_BLOCKED", "FAILURE_CONTACT_CSR", "ACTIONABLE_INPUT", "ADVISORY"};

    public OneIDTrackerEvent() {
        this.throttle = Tracker.Throttle.NONE;
        this.initialElapsedTimeInMillis = SystemClock.elapsedRealtime();
        this.currentStateParam = new HashMap();
    }

    public final TrackerEventKey getKey$OneID_release() {
        String transactionId$OneID_release = getTransactionId$OneID_release();
        if (transactionId$OneID_release == null) {
            transactionId$OneID_release = getConversationId$OneID_release();
        }
        String str = this.currentStateParam.get("action_name");
        if (str == null) {
            str = "actionNameMissing";
        }
        return new TrackerEventKey(transactionId$OneID_release, str);
    }

    /* JADX INFO: renamed from: getThrottle$OneID_release, reason: from getter */
    public final Tracker.Throttle getThrottle() {
        return this.throttle;
    }

    /* JADX INFO: renamed from: getInitialElapsedTimeInMillis$OneID_release, reason: from getter */
    public final long getInitialElapsedTimeInMillis() {
        return this.initialElapsedTimeInMillis;
    }

    public final Map<String, String> getCurrentStateParam$OneID_release() {
        return this.currentStateParam;
    }

    public final String getConversationId$OneID_release() {
        String str = this.currentStateParam.get("conversation_id");
        return str == null ? "" : str;
    }

    public final String getTransactionId$OneID_release() {
        return this.currentStateParam.get("transaction_id");
    }

    public final boolean getProblem$OneID_release() {
        return Intrinsics.areEqual("true", this.currentStateParam.get("problem"));
    }

    /* JADX INFO: renamed from: getReportBase64$OneID_release, reason: from getter */
    public final String getReportBase64() {
        return this.reportBase64;
    }

    public final void setReportBase64$OneID_release(String str) {
        this.reportBase64 = str;
    }

    public final void setReportingData$OneID_release(String str) {
        if (str == null) {
            this.currentStateParam.remove("reporting");
        } else {
            this.currentStateParam.put("reporting", str);
        }
    }

    public final void setReportingSource$OneID_release(String str) {
        if (str == null) {
            this.currentStateParam.remove("source");
        } else {
            this.currentStateParam.put("source", str);
        }
    }

    public final void setReportingContext$OneID_release(String str) {
        if (str == null) {
            this.currentStateParam.remove("context");
        } else {
            this.currentStateParam.put("context", str);
        }
    }

    public final String getIdToken$OneID_release() {
        return this.currentStateParam.get("id_token");
    }

    public final void setIdToken$OneID_release(String str) {
        if (str == null) {
            this.currentStateParam.remove("id_token");
            return;
        }
        if (StringsKt.isBlank(str)) {
            str = "blank";
        }
        if (str.length() <= 6) {
            this.currentStateParam.put("id_token", str);
            return;
        }
        Map<String, String> map = this.currentStateParam;
        String strSubstring = str.substring(str.length() - 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        map.put("id_token", AutoResizeTextView.ELLIPSIS + strSubstring);
    }

    public final String getDetectedCountry$OneID_release() {
        return this.currentStateParam.get("detected_country");
    }

    public final String getThrottleLevel$OneID_release() {
        return this.currentStateParam.get("throttle_level");
    }

    public final void setThrottleLevel$OneID_release(String str) {
        if (str == null) {
            this.currentStateParam.remove("throttle_level");
        } else {
            this.currentStateParam.put("throttle_level", str);
        }
    }

    public /* synthetic */ OneIDTrackerEvent(String str, boolean z, EventAction eventAction, String str2, String str3, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, eventAction, str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneIDTrackerEvent(String str, boolean z, EventAction action, String swid, String str2, boolean z2) {
        this();
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(swid, "swid");
        this.throttle = action.getThrottle();
        this.initialElapsedTimeInMillis = SystemClock.elapsedRealtime();
        if (str != null) {
            this.currentStateParam.put("conversation_id", str);
        } else {
            Map<String, String> map = this.currentStateParam;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            map.put("conversation_id", string);
        }
        if (z) {
            Map<String, String> map2 = this.currentStateParam;
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            map2.put("transaction_id", string2);
        }
        this.currentStateParam.put("swid", swid);
        if (StringsKt.contains$default((CharSequence) swid, AbstractJsonLexerKt.BEGIN_OBJ, false, 2, (Object) null)) {
            this.currentStateParam.put("anon", "false");
        } else {
            this.currentStateParam.put("anon", "true");
        }
        this.currentStateParam.put("action_name", action.getActionName());
        this.currentStateParam.put("process_time", "1");
        this.currentStateParam.put("throttle_level", this.throttle.name());
        this.currentStateParam.put("problem", String.valueOf(z2));
        if (str2 != null) {
            this.currentStateParam.put("info", str2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneIDTrackerEvent(Map<String, ? extends Object> webEvent) {
        this();
        Intrinsics.checkNotNullParameter(webEvent, "webEvent");
        for (Map.Entry<String, ? extends Object> entry : webEvent.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                this.currentStateParam.put(entry.getKey(), value.toString());
            }
        }
        String strRemove = this.currentStateParam.remove(EventKeys.SDK_VERSION_KEY);
        if (strRemove != null) {
            this.currentStateParam.put("direct_flow_version", strRemove);
        }
    }

    public final void setParameter$OneID_release(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.currentStateParam.put(key, value);
    }

    public static /* synthetic */ void appendCodes$OneID_release$default(OneIDTrackerEvent oneIDTrackerEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        oneIDTrackerEvent.appendCodes$OneID_release(str, str2, str3);
    }

    public final void appendCodes$OneID_release(String codes, String category, String info) {
        if (info != null && info.length() != 0) {
            if (this.currentStateParam.get("info") != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s,%s", Arrays.copyOf(new Object[]{String.valueOf(this.currentStateParam.get("info")), info}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                this.currentStateParam.put("info", str);
            } else {
                this.currentStateParam.put("info", info);
            }
        }
        if (codes != null && codes.length() != 0) {
            if (this.currentStateParam.get("error_codes") != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("%s,%s", Arrays.copyOf(new Object[]{String.valueOf(this.currentStateParam.get("error_codes")), codes}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                this.currentStateParam.put("error_codes", str2);
            } else {
                this.currentStateParam.put("error_codes", codes);
            }
        }
        if (category == null || category.length() == 0) {
            return;
        }
        if (this.currentStateParam.get("error_category") != null) {
            this.currentStateParam.put("error_category", mostSevereErrorCategory(category, String.valueOf(this.currentStateParam.get("error_category"))));
        } else {
            this.currentStateParam.put("error_category", category);
        }
    }

    private final String mostSevereErrorCategory(String category, String oldCategory) {
        String[] strArr = ERROR_CATEGORY_SEVERITIES;
        int iIndexOf = ArraysKt.indexOf(strArr, category);
        return (iIndexOf == -1 || iIndexOf > ArraysKt.indexOf(strArr, oldCategory)) ? oldCategory : category;
    }

    public final void stopTiming$OneID_release() {
        this.currentStateParam.put("process_time", String.valueOf(SystemClock.elapsedRealtime() - this.initialElapsedTimeInMillis));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (String str : this.currentStateParam.keySet()) {
            sb.append(str);
            sb.append(" : ");
            sb.append(this.currentStateParam.get(str) != null ? String.valueOf(this.currentStateParam.get(str)) : "null");
            sb.append(", ");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(OneIDTrackerEvent.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDTrackerEvent");
        OneIDTrackerEvent oneIDTrackerEvent = (OneIDTrackerEvent) other;
        return this.throttle == oneIDTrackerEvent.throttle && this.initialElapsedTimeInMillis == oneIDTrackerEvent.initialElapsedTimeInMillis && Intrinsics.areEqual(this.currentStateParam, oneIDTrackerEvent.currentStateParam);
    }

    public int hashCode() {
        return (((this.throttle.hashCode() * 31) + Long.hashCode(this.initialElapsedTimeInMillis)) * 31) + this.currentStateParam.hashCode();
    }
}
