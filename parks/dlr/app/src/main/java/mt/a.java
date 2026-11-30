package mt;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lmt/a;", StringUtils.EMPTY, "a", "b", "Lmt/a$a;", "Lmt/a$b;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: mt.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmt/a$a;", "Lmt/a;", "<init>", "()V", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0102a implements a {

        @NotNull
        public static final C0102a INSTANCE = new C0102a();

        private C0102a() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Lmt/a$b;", "Lmt/a;", StringUtils.EMPTY, "times", "b", "(I)I", StringUtils.EMPTY, "e", "(I)Ljava/lang/String;", "d", StringUtils.EMPTY, "other", StringUtils.EMPTY, "c", "(ILjava/lang/Object;)Z", "I", "getTimes", "()I", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JvmInline
    public static final class b implements a {
        private final int times;

        private /* synthetic */ b(int i) {
            this.times = i;
        }

        public static final /* synthetic */ b a(int i) {
            return new b(i);
        }

        public static int b(int i) {
            if (i > 0) {
                return i;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        public static boolean c(int i, Object obj) {
            return (obj instanceof b) && i == ((b) obj).getTimes();
        }

        public static int d(int i) {
            return Integer.hashCode(i);
        }

        public static String e(int i) {
            return "WithRetry(times=" + i + ")";
        }

        public boolean equals(Object obj) {
            return c(this.times, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ int getTimes() {
            return this.times;
        }

        public int hashCode() {
            return d(this.times);
        }

        public String toString() {
            return e(this.times);
        }
    }
}
