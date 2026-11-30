package vi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002,)J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\nJU\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00112\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001fH&¢\u0006\u0004\b!\u0010\"J)\u0010&\u001a\u00020\u0004\"\b\b\u0000\u0010#*\u00020\u00012\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00028\u0000H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0011H&¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0004\u0018\u0001018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0004\u0018\u0001058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lvi/b;", ResidentOffersDataFactory.EMPTY_STRING, "Lvi/b$a;", "listener", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Lvi/b$a;)V", "Lwi/a;", "crash", "h", "(Lwi/a;)V", "Lwi/b;", "networkEvent", "e", "(Lwi/b;)V", "j", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "k", "()Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "crashData", "m", "([B)V", "b", "Lvi/b$c;", "logLevel", "description", "errorType", "errorMessage", "stacktrace", ResidentOffersDataFactory.EMPTY_STRING, "additional", "d", "(Lvi/b$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "T", "name", "value", "g", "(Ljava/lang/String;Ljava/lang/Object;)V", ResidentOffersDataFactory.EMPTY_STRING, "c", "()Z", "featureFlag", "a", "(Ljava/lang/String;)Z", "getUserId", "()Ljava/lang/String;", "userId", ResidentOffersDataFactory.EMPTY_STRING, "getSessionId", "()Ljava/lang/Integer;", "sessionId", "Lqi/a;", "f", "()Lqi/a;", "screenViewTracker", "Lzi/b;", "getConfiguration", "()Lzi/b;", "configuration", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface b {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvi/b$a;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/c;", "key", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ldj/c;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        void c(dj.c key);
    }

    /* JADX INFO: renamed from: vi.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0326b {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b bVar, c cVar, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeLogEvent");
            }
            if ((i & 4) != 0) {
                str2 = ResidentOffersDataFactory.EMPTY_STRING;
            }
            if ((i & 8) != 0) {
                str3 = ResidentOffersDataFactory.EMPTY_STRING;
            }
            if ((i & 16) != 0) {
                str4 = ResidentOffersDataFactory.EMPTY_STRING;
            }
            if ((i & 32) != 0) {
                map = null;
            }
            bVar.d(cVar, str, str2, str3, str4, map);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lvi/b$c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "WARN", "ERROR", "CRITICAL", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum c {
        WARN,
        ERROR,
        CRITICAL
    }

    boolean a(String featureFlag);

    void b(wi.a crash);

    boolean c();

    void d(c logLevel, String description, String errorType, String errorMessage, String stacktrace, Map<String, ? extends Object> additional);

    void e(wi.b networkEvent);

    @Nullable
    qi.a f();

    <T> void g(String name, T value);

    @Nullable
    zi.b getConfiguration();

    @Nullable
    Integer getSessionId();

    @Nullable
    String getUserId();

    void h(wi.a crash);

    void i(a listener);

    void j(wi.b networkEvent);

    @NotNull
    List<String> k();

    void m(byte[] crashData);
}
