package p005a4;

import Na.d;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.tracker.TrackerEventKey;
import java.util.Map;
import p144kotlin.Metadata;
import p314y0.e;

/* JADX INFO: compiled from: Tracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001:\u0001\nJ\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006Jo\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\fH&¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\u00020\u00192\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u001c\u0010\u001bJO\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\u00042\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010!H&¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0019H&¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"La4/n;", "", "", "forceVersion", "Lza/G;", "e", "(Ljava/lang/String;)V", "version", "d", "browser", "b", "conversationId", "", "addTransactionId", "La4/c;", "action", "swid", "category", "codes", "info", "Lcom/disney/id/android/OptionalConfigs;", "config", "problem", "c", "(Ljava/lang/String;ZLa4/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "a", "(Ljava/lang/String;La4/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/tracker/TrackerEventKey;", "f", "trackerEventKey", "disableThrottling", "g", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "webEvent", "i", "(Ljava/util/Map;)V", "La4/k;", "h", "(Lcom/disney/id/android/tracker/TrackerEventKey;)La4/k;", "actionName", "j", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/tracker/TrackerEventKey;", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface n {

    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(n nVar, TrackerEventKey trackerEventKey, boolean z10, String str, String str2, String str3, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishEvent");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                str = null;
            }
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            if ((i10 & 32) != 0) {
                z11 = false;
            }
            nVar.g(trackerEventKey, z10, str, str2, str3, z11);
        }

        public static /* synthetic */ TrackerEventKey b(n nVar, String str, c cVar, String str2, String str3, OptionalConfigs optionalConfigs, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startConversationEvent");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                optionalConfigs = null;
            }
            return nVar.a(str, cVar, str2, str3, optionalConfigs);
        }

        public static /* synthetic */ TrackerEventKey c(n nVar, String str, c cVar, String str2, String str3, OptionalConfigs optionalConfigs, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTransactionEvent");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                optionalConfigs = null;
            }
            return nVar.f(str, cVar, str2, str3, optionalConfigs);
        }

        public static /* synthetic */ void d(n nVar, String str, boolean z10, c cVar, String str2, String str3, String str4, String str5, OptionalConfigs optionalConfigs, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackInstantEvent");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            if ((i10 & 32) != 0) {
                str4 = null;
            }
            if ((i10 & 64) != 0) {
                str5 = null;
            }
            if ((i10 & 128) != 0) {
                optionalConfigs = null;
            }
            if ((i10 & 256) != 0) {
                z11 = false;
            }
            nVar.c(str, z10, cVar, str2, str3, str4, str5, optionalConfigs, z11);
        }
    }

    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"La4/n$b;", "", "", "value", "<init>", "(Ljava/lang/String;ID)V", "a", "D", "getValue", "()D", "", "b", "()Z", "shouldNotThrottle", "c", "d", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum b {
        NONE(1.0d),
        NORMAL(0.02d),
        HIGH(2.0E-4d);


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final double value;

        b(double d10) {
            this.value = d10;
        }

        public final boolean b() {
            return this.value > d.INSTANCE.c();
        }
    }

    TrackerEventKey a(String conversationId, c action, String swid, String info, OptionalConfigs config);

    void b(String browser);

    void c(String conversationId, boolean addTransactionId, c action, String swid, String category, String codes, String info, OptionalConfigs config, boolean problem);

    void d(String version);

    void e(String forceVersion);

    TrackerEventKey f(String conversationId, c action, String swid, String info, OptionalConfigs config);

    void g(TrackerEventKey trackerEventKey, boolean problem, String codes, String category, String info, boolean disableThrottling);

    k h(TrackerEventKey trackerEventKey);

    void i(Map<String, ? extends Object> webEvent);

    TrackerEventKey j(String conversationId, String actionName);
}
