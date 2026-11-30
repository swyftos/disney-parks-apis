package ti;

import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002.=J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\nJU\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00112\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001fH&¢\u0006\u0004\b!\u0010\"J)\u0010&\u001a\u00020\u0004\"\b\b\u0000\u0010#*\u00020\u00012\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00028\u0000H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0011H&¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0004\u0018\u0001018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0004\u0018\u0001058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lti/b;", "", "Lti/b$a;", "listener", "", "b", "(Lti/b$a;)V", "Lui/a;", "crash", "m", "(Lui/a;)V", "Lui/b;", "networkEvent", "j", "(Lui/b;)V", "f", "", "", "i", "()Ljava/util/List;", "", "crashData", "l", "([B)V", "e", "Lti/b$c;", "logLevel", "description", "errorType", "errorMessage", "stacktrace", "", "additional", "k", "(Lti/b$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "T", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "value", "h", "(Ljava/lang/String;Ljava/lang/Object;)V", "", d.a, "()Z", "featureFlag", "isFeatureEnabled", "(Ljava/lang/String;)Z", "a", "()Ljava/lang/String;", "userId", "", "getSessionId", "()Ljava/lang/Integer;", "sessionId", "Loi/a;", "g", "()Loi/a;", "screenViewTracker", "Lxi/b;", "getConfiguration", "()Lxi/b;", "configuration", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface b {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lti/b$a;", "", "Lbj/c;", "key", "", "c", "(Lbj/c;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        void c(bj.c key);
    }

    /* JADX INFO: renamed from: ti.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0253b {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b bVar, c cVar, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeLogEvent");
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                str3 = "";
            }
            if ((i & 16) != 0) {
                str4 = "";
            }
            if ((i & 32) != 0) {
                map = null;
            }
            bVar.k(cVar, str, str2, str3, str4, map);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lti/b$c;", "", "<init>", "(Ljava/lang/String;I)V", "WARN", "ERROR", "CRITICAL", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum c {
        WARN,
        ERROR,
        CRITICAL
    }

    String a();

    void b(a listener);

    boolean d();

    void e(ui.a crash);

    void f(ui.b networkEvent);

    oi.a g();

    xi.b getConfiguration();

    Integer getSessionId();

    <T> void h(String name, T value);

    List<String> i();

    boolean isFeatureEnabled(String featureFlag);

    void j(ui.b networkEvent);

    void k(c logLevel, String description, String errorType, String errorMessage, String stacktrace, Map<String, ? extends Object> additional);

    void l(byte[] crashData);

    void m(ui.a crash);
}
