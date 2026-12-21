package p005a4;

import Ua.s;
import android.os.SystemClock;
import com.disney.id.android.OneIDError;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.U;
import p314y0.e;

/* JADX INFO: compiled from: OneIDTrackerEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000 U2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BE\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\rB\u001f\b\u0016\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0002\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0019\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&R\"\u0010-\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R&\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010@\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010<\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u0010?R\u0014\u0010\u0012\u001a\u00020A8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u001dR\u0016\u0010F\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u001dR\u0014\u0010\f\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR(\u0010K\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010?R(\u0010N\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010?R(\u0010Q\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010?R(\u0010T\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bR\u0010\u001d\"\u0004\bS\u0010?R\u0016\u0010V\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u001dR(\u0010Y\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bW\u0010\u001d\"\u0004\bX\u0010?¨\u0006Z"}, d2 = {"La4/k;", "Ljava/io/Serializable;", "<init>", "()V", "", "existingConversationId", "", "addTransactionId", "La4/c;", "action", "swid", "info", "problem", "(Ljava/lang/String;ZLa4/c;Ljava/lang/String;Ljava/lang/String;Z)V", "", "", "webEvent", "(Ljava/util/Map;)V", "key", "value", "Lza/G;", "p", "(Ljava/lang/String;Ljava/lang/String;)V", "codes", "category", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "v", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "oldCategory", "n", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "La4/n$b;", "La4/n$b;", "k", "()La4/n$b;", "setThrottle$OneID_release", "(La4/n$b;)V", "throttle", "", "b", "J", "g", "()J", "setInitialElapsedTimeInMillis$OneID_release", "(J)V", "initialElapsedTimeInMillis", "", "c", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "currentStateParam", "Ljava/lang/String;", "j", "q", "(Ljava/lang/String;)V", "reportBase64", "Lcom/disney/id/android/tracker/TrackerEventKey;", "h", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationId", "m", "transactionId", "i", "()Z", "getReportingData$OneID_release", "s", "reportingData", "getReportingSource$OneID_release", "t", "reportingSource", "getReportingContext$OneID_release", "r", "reportingContext", "f", "o", "idToken", "e", "detectedCountry", "l", "u", "throttleLevel", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class k implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f14735f = {"PPU_LEGAL"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f14736g = {"PPU_SECURITY", OneIDError.MISSING_VALUE, "PROFILE_MISSING_EMAIL"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f14737h = {"GC_CODE_OR_CONFIG_ERROR", "SYSTEM_UNAVAILABLE", OneIDError.UNKNOWN, "FAILURE_BY_DESIGN", "GUEST_BLOCKED", "FAILURE_CONTACT_CSR", "ACTIONABLE_INPUT", "ADVISORY"};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private n.b throttle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long initialElapsedTimeInMillis;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, String> currentStateParam;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String reportBase64;

    public k() {
        this.throttle = n.b.NONE;
        this.initialElapsedTimeInMillis = SystemClock.elapsedRealtime();
        this.currentStateParam = new HashMap();
    }

    public static /* synthetic */ void b(k kVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        kVar.a(str, str2, str3);
    }

    private final String n(String category, String oldCategory) {
        String[] strArr = f14737h;
        int iN = C4416j.N(strArr, category);
        return (iN == -1 || iN > C4416j.N(strArr, oldCategory)) ? oldCategory : category;
    }

    public final void a(String codes, String category, String info) {
        if (info != null && info.length() != 0) {
            if (this.currentStateParam.get("info") != null) {
                U u10 = U.f47262a;
                String str = String.format("%s,%s", Arrays.copyOf(new Object[]{String.valueOf(this.currentStateParam.get("info")), info}, 2));
                C4448t.e(str, "format(format, *args)");
                this.currentStateParam.put("info", str);
            } else {
                this.currentStateParam.put("info", info);
            }
        }
        if (codes != null && codes.length() != 0) {
            if (this.currentStateParam.get("error_codes") != null) {
                U u11 = U.f47262a;
                String str2 = String.format("%s,%s", Arrays.copyOf(new Object[]{String.valueOf(this.currentStateParam.get("error_codes")), codes}, 2));
                C4448t.e(str2, "format(format, *args)");
                this.currentStateParam.put("error_codes", str2);
            } else {
                this.currentStateParam.put("error_codes", codes);
            }
        }
        if (category == null || category.length() == 0) {
            return;
        }
        if (this.currentStateParam.get("error_category") == null) {
            this.currentStateParam.put("error_category", category);
        } else {
            this.currentStateParam.put("error_category", n(category, String.valueOf(this.currentStateParam.get("error_category"))));
        }
    }

    public final String c() {
        String str = this.currentStateParam.get("conversation_id");
        return str == null ? "" : str;
    }

    public final Map<String, String> d() {
        return this.currentStateParam;
    }

    public final String e() {
        return this.currentStateParam.get("detected_country");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!C4448t.a(k.class, other != null ? other.getClass() : null)) {
            return false;
        }
        C4448t.d(other, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDTrackerEvent");
        k kVar = (k) other;
        return this.throttle == kVar.throttle && this.initialElapsedTimeInMillis == kVar.initialElapsedTimeInMillis && C4448t.a(this.currentStateParam, kVar.currentStateParam);
    }

    public final String f() {
        return this.currentStateParam.get("id_token");
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getInitialElapsedTimeInMillis() {
        return this.initialElapsedTimeInMillis;
    }

    public final TrackerEventKey h() {
        String strM = m();
        if (strM == null) {
            strM = c();
        }
        String str = this.currentStateParam.get("action_name");
        if (str == null) {
            str = "actionNameMissing";
        }
        return new TrackerEventKey(strM, str);
    }

    public int hashCode() {
        return (((this.throttle.hashCode() * 31) + Long.hashCode(this.initialElapsedTimeInMillis)) * 31) + this.currentStateParam.hashCode();
    }

    public final boolean i() {
        return C4448t.a("true", this.currentStateParam.get("problem"));
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getReportBase64() {
        return this.reportBase64;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final n.b getThrottle() {
        return this.throttle;
    }

    public final String l() {
        return this.currentStateParam.get("throttle_level");
    }

    public final String m() {
        return this.currentStateParam.get("transaction_id");
    }

    public final void o(String str) {
        if (str == null) {
            this.currentStateParam.remove("id_token");
            return;
        }
        if (s.i0(str)) {
            str = "blank";
        }
        if (str.length() <= 6) {
            this.currentStateParam.put("id_token", str);
            return;
        }
        Map<String, String> map = this.currentStateParam;
        String strSubstring = str.substring(str.length() - 6);
        C4448t.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        map.put("id_token", "..." + strSubstring);
    }

    public final void p(String key, String value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        this.currentStateParam.put(key, value);
    }

    public final void q(String str) {
        this.reportBase64 = str;
    }

    public final void r(String str) {
        if (str == null) {
            this.currentStateParam.remove("context");
        } else {
            this.currentStateParam.put("context", str);
        }
    }

    public final void s(String str) {
        if (str == null) {
            this.currentStateParam.remove("reporting");
        } else {
            this.currentStateParam.put("reporting", str);
        }
    }

    public final void t(String str) {
        if (str == null) {
            this.currentStateParam.remove("source");
        } else {
            this.currentStateParam.put("source", str);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        for (String str : this.currentStateParam.keySet()) {
            sb2.append(str);
            sb2.append(" : ");
            sb2.append(this.currentStateParam.get(str) != null ? String.valueOf(this.currentStateParam.get(str)) : "null");
            sb2.append(", ");
        }
        sb2.append("}");
        String string = sb2.toString();
        C4448t.e(string, "sb.toString()");
        return string;
    }

    public final void u(String str) {
        if (str == null) {
            this.currentStateParam.remove("throttle_level");
        } else {
            this.currentStateParam.put("throttle_level", str);
        }
    }

    public final void v() {
        this.currentStateParam.put("process_time", String.valueOf(SystemClock.elapsedRealtime() - this.initialElapsedTimeInMillis));
    }

    public /* synthetic */ k(String str, boolean z10, c cVar, String str2, String str3, boolean z11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, cVar, str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(String str, boolean z10, c action, String swid, String str2, boolean z11) {
        this();
        C4448t.f(action, "action");
        C4448t.f(swid, "swid");
        this.throttle = action.getThrottle();
        this.initialElapsedTimeInMillis = SystemClock.elapsedRealtime();
        if (str != null) {
            this.currentStateParam.put("conversation_id", str);
        } else {
            Map<String, String> map = this.currentStateParam;
            String string = UUID.randomUUID().toString();
            C4448t.e(string, "randomUUID().toString()");
            map.put("conversation_id", string);
        }
        if (z10) {
            Map<String, String> map2 = this.currentStateParam;
            String string2 = UUID.randomUUID().toString();
            C4448t.e(string2, "randomUUID().toString()");
            map2.put("transaction_id", string2);
        }
        this.currentStateParam.put("swid", swid);
        if (s.S(swid, '{', false, 2, null)) {
            this.currentStateParam.put("anon", "false");
        } else {
            this.currentStateParam.put("anon", "true");
        }
        this.currentStateParam.put("action_name", action.getActionName());
        this.currentStateParam.put("process_time", "1");
        this.currentStateParam.put("throttle_level", this.throttle.name());
        this.currentStateParam.put("problem", String.valueOf(z11));
        if (str2 != null) {
            this.currentStateParam.put("info", str2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Map<String, ? extends Object> webEvent) {
        this();
        C4448t.f(webEvent, "webEvent");
        for (Map.Entry<String, ? extends Object> entry : webEvent.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                this.currentStateParam.put(entry.getKey(), value.toString());
            }
        }
        String strRemove = this.currentStateParam.remove("sdk_version");
        if (strRemove != null) {
            this.currentStateParam.put("direct_flow_version", strRemove);
        }
    }
}
