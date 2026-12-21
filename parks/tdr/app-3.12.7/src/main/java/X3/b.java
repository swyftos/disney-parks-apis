package X3;

import android.util.Log;
import com.disney.id.android.C2552p;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: OneIDLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ)\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\"\u0010\u0019\u001a\u00020\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LX3/b;", "LX3/a;", "<init>", "()V", "", "tag", "h", "(Ljava/lang/String;)Ljava/lang/String;", "logTag", "message", "", "throwable", "Lza/G;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "b", "d", "a", "e", "Lcom/disney/id/android/p$d;", "Lcom/disney/id/android/p$d;", "getLogLevel", "()Lcom/disney/id/android/p$d;", "f", "(Lcom/disney/id/android/p$d;)V", "logLevel", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2552p.d f13139c = C2552p.d.ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private C2552p.d logLevel = f13139c;

    /* JADX INFO: renamed from: X3.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneIDLogger.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LX3/b$a;", "", "<init>", "()V", "Lcom/disney/id/android/p$d;", "DEFAULT_LOG_LEVEL", "Lcom/disney/id/android/p$d;", "a", "()Lcom/disney/id/android/p$d;", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final C2552p.d a() {
            return b.f13139c;
        }

        private Companion() {
        }
    }

    private final String h(String tag) {
        return "OneID:" + tag;
    }

    @Override // X3.a
    public void a(String logTag, String message, Throwable throwable) {
        C4448t.f(logTag, "logTag");
        C4448t.f(message, "message");
        if (getLogLevel().compareTo(C2552p.d.DEBUG) >= 0) {
            Log.d(h(logTag), message, throwable);
        }
    }

    @Override // X3.a
    public void b(String logTag, String message, Throwable throwable) {
        C4448t.f(logTag, "logTag");
        C4448t.f(message, "message");
        if (getLogLevel().compareTo(C2552p.d.WARN) >= 0) {
            Log.w(h(logTag), message, throwable);
        }
    }

    @Override // X3.a
    public void c(String logTag, String message, Throwable throwable) {
        C4448t.f(logTag, "logTag");
        C4448t.f(message, "message");
        if (getLogLevel().compareTo(C2552p.d.ERROR) >= 0) {
            Log.e(h(logTag), message, throwable);
        }
    }

    @Override // X3.a
    public void d(String logTag, String message, Throwable throwable) {
        C4448t.f(logTag, "logTag");
        C4448t.f(message, "message");
        if (getLogLevel().compareTo(C2552p.d.INFO) >= 0) {
            Log.i(h(logTag), message, throwable);
        }
    }

    @Override // X3.a
    public void e(String logTag, String message, Throwable throwable) {
        C4448t.f(logTag, "logTag");
        C4448t.f(message, "message");
        Log.wtf(h(logTag), message, throwable);
    }

    @Override // X3.a
    public void f(C2552p.d dVar) {
        C4448t.f(dVar, "<set-?>");
        this.logLevel = dVar;
    }

    @Override // X3.a
    public C2552p.d getLogLevel() {
        return this.logLevel;
    }
}
