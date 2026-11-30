package cj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \t2\u00020\u0001:\u0007\t\u0007\n\u000b\f\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcj/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcj/b$d;", "logLevel", "Lcj/b$f;", "b", "(Lcj/b$d;)Lcj/b$f;", "a", "c", "d", "e", "f", "g", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static e b = new e();

    /* JADX INFO: renamed from: cj.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcj/b$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcj/b$e;", "logcatWrapper", "Lcj/b$e;", "a", "()Lcj/b$e;", "setLogcatWrapper", "(Lcj/b$e;)V", "getLogcatWrapper$annotations", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return b.b;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: cj.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcj/b$b;", "Lcj/b$f;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/lang/String;Ljava/lang/String;)I", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0079b implements f {
        @Override // cj.b.f
        public int a(String str, String str2) {
            return f.a.c(this, str, str2);
        }

        @Override // cj.b.f
        public int b(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().e(tag, msg);
        }

        @Override // cj.b.f
        public int c(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().e(tag, msg);
        }

        @Override // cj.b.f
        public int d(String str, String str2) {
            return f.a.a(this, str, str2);
        }

        @Override // cj.b.f
        public int e(String str, String str2, Throwable th2) {
            return f.a.d(this, str, str2, th2);
        }

        @Override // cj.b.f
        public int w(String str, String str2) {
            return f.a.f(this, str, str2);
        }

        @Override // cj.b.f
        public int d(String str, String str2, Throwable th2) {
            return f.a.b(this, str, str2, th2);
        }

        @Override // cj.b.f
        public int w(String str, String str2, Throwable th2) {
            return f.a.g(this, str, str2, th2);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\tJ'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\tJ'\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcj/b$c;", "Lcj/b$f;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Ljava/lang/String;Ljava/lang/String;)I", ResidentOffersDataFactory.EMPTY_STRING, "tr", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", "c", "w", "a", "e", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c implements f {
        @Override // cj.b.f
        public int a(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().c(tag, msg);
        }

        @Override // cj.b.f
        public int b(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().e(tag, msg);
        }

        @Override // cj.b.f
        public int c(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().e(tag, msg);
        }

        @Override // cj.b.f
        public int d(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().a(tag, msg);
        }

        @Override // cj.b.f
        public int e(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return b.INSTANCE.a().d(tag, msg, tr);
        }

        @Override // cj.b.f
        public int w(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().f(tag, msg);
        }

        @Override // cj.b.f
        public int d(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return b.INSTANCE.a().b(tag, msg, tr);
        }

        @Override // cj.b.f
        public int w(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return b.INSTANCE.a().g(tag, msg, tr);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcj/b$d;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "CS_IN_APP", "DEBUG", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum d {
        PUBLIC,
        CS_IN_APP,
        DEBUG
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\tJ%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\tJ%\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcj/b$e;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;Ljava/lang/String;)I", ResidentOffersDataFactory.EMPTY_STRING, "tr", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", "e", "f", "g", "c", "d", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Instrumented
    public static final class e {
        public final int a(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return LogInstrumentation.d(tag, msg);
        }

        public final int b(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return LogInstrumentation.d(tag, msg, tr);
        }

        public final int c(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return LogInstrumentation.e(tag, msg);
        }

        public final int d(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return LogInstrumentation.e(tag, msg, tr);
        }

        public final int e(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return LogInstrumentation.i(tag, msg);
        }

        public final int f(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return LogInstrumentation.w(tag, msg);
        }

        public final int g(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            return LogInstrumentation.w(tag, msg, tr);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0007J'\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcj/b$f;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Ljava/lang/String;Ljava/lang/String;)I", ResidentOffersDataFactory.EMPTY_STRING, "tr", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", "c", "w", "a", "e", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface f {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            public static int a(f fVar, String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                return 0;
            }

            public static int b(f fVar, String str, String str2, Throwable th2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                Intrinsics.checkNotNullParameter(th2, "tr");
                return 0;
            }

            public static int c(f fVar, String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                return 0;
            }

            public static int d(f fVar, String str, String str2, Throwable th2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                Intrinsics.checkNotNullParameter(th2, "tr");
                return 0;
            }

            public static int e(f fVar, String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                return 0;
            }

            public static int f(f fVar, String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                return 0;
            }

            public static int g(f fVar, String str, String str2, Throwable th2) {
                Intrinsics.checkNotNullParameter(str, "tag");
                Intrinsics.checkNotNullParameter(str2, "msg");
                Intrinsics.checkNotNullParameter(th2, "tr");
                return 0;
            }
        }

        int a(String tag, String msg);

        int b(String tag, String msg);

        int c(String tag, String msg);

        int d(String tag, String msg);

        int d(String tag, String msg, Throwable tr);

        int e(String tag, String msg, Throwable tr);

        int w(String tag, String msg);

        int w(String tag, String msg, Throwable tr);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcj/b$g;", "Lcj/b$f;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/String;Ljava/lang/String;)I", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class g implements f {
        @Override // cj.b.f
        public int a(String str, String str2) {
            return f.a.c(this, str, str2);
        }

        @Override // cj.b.f
        public int b(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return b.INSTANCE.a().e(tag, msg);
        }

        @Override // cj.b.f
        public int c(String str, String str2) {
            return f.a.e(this, str, str2);
        }

        @Override // cj.b.f
        public int d(String str, String str2) {
            return f.a.a(this, str, str2);
        }

        @Override // cj.b.f
        public int e(String str, String str2, Throwable th2) {
            return f.a.d(this, str, str2, th2);
        }

        @Override // cj.b.f
        public int w(String str, String str2) {
            return f.a.f(this, str, str2);
        }

        @Override // cj.b.f
        public int d(String str, String str2, Throwable th2) {
            return f.a.b(this, str, str2, th2);
        }

        @Override // cj.b.f
        public int w(String str, String str2, Throwable th2) {
            return f.a.g(this, str, str2, th2);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.CS_IN_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @NotNull
    public final f b(d logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        int i = h.a[logLevel.ordinal()];
        if (i != 1) {
            return i != 2 ? new c() : new C0079b();
        }
        return new g();
    }
}
