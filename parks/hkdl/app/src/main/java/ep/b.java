package ep;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0010\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lb30/b;", "", "<init>", "()V", "", "e", "f", "", "lastBeat", "J", "", "isRunning", "Z", "Landroid/os/Handler;", "main", "Landroid/os/Handler;", "b30/b$b", "beat", "Lb30/b$b;", "Ljava/lang/Runnable;", "watchdog", "Ljava/lang/Runnable;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnrWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnrWatcher.kt\ncom/disney/wdpro/park/util/AnrWatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class b {
    private volatile boolean isRunning;
    private volatile long lastBeat;
    public static final int $stable = 8;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final RunnableC0006b beat = new RunnableC0006b();
    private final Runnable watchdog = new Runnable() { // from class: b30.a
        @Override // java.lang.Runnable
        public final void run() {
            b.g(this.a);
        }
    };

    /* JADX INFO: renamed from: b30.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"b30/b$b", "Ljava/lang/Runnable;", "", "run", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class RunnableC0006b implements Runnable {
        RunnableC0006b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.lastBeat = SystemClock.uptimeMillis();
                if (b.this.isRunning) {
                    b.this.main.postDelayed(this, 500L);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Inject
    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar) {
        while (bVar.isRunning) {
            try {
                Thread.sleep(500L);
                if (SystemClock.uptimeMillis() - bVar.lastBeat > 5000) {
                    new Throwable("ANR").setStackTrace(Looper.getMainLooper().getThread().getStackTrace());
                }
            } catch (InterruptedException unused) {
                return;
            } catch (Exception unused2) {
            }
        }
    }

    public final void e() {
        Object obj;
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.lastBeat = SystemClock.uptimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            this.main.post(this.beat);
            Thread thread = new Thread(this.watchdog, "Anr-Watchdog");
            thread.setDaemon(true);
            thread.start();
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            this.isRunning = false;
            this.main.removeCallbacks(this.beat);
        }
    }

    public final void f() {
        Object obj;
        this.isRunning = false;
        try {
            Result.Companion companion = Result.Companion;
            this.main.removeCallbacks(this.beat);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
    }
}
