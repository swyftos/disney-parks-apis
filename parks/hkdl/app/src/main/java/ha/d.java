package ha;

import androidx.p000work.n0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.k0;
import ln0.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lha/d;", "", "Landroidx/work/n0;", "runnableScheduler", "Lga/k0;", "launcher", "", "timeoutMs", "<init>", "(Landroidx/work/n0;Lga/k0;J)V", "Lga/y;", "token", "", "c", "(Lga/y;)V", "b", "a", "Landroidx/work/n0;", "Lga/k0;", "J", com.baidu.mapsdkplatform.comapi.d.a, "Ljava/lang/Object;", "lock", "", "Ljava/lang/Runnable;", "e", "Ljava/util/Map;", "tracked", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeLimiter.kt\nandroidx/work/impl/background/greedy/TimeLimiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n0 runnableScheduler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k0 launcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long timeoutMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map<y, Runnable> tracked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d(n0 n0Var, k0 k0Var) {
        this(n0Var, k0Var, 0L, 4, null);
        Intrinsics.checkNotNullParameter(n0Var, "runnableScheduler");
        Intrinsics.checkNotNullParameter(k0Var, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, y yVar) {
        dVar.launcher.a(yVar, 3);
    }

    public final void b(y token) {
        Runnable runnableRemove;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.lock) {
            runnableRemove = this.tracked.remove(token);
        }
        if (runnableRemove != null) {
            this.runnableScheduler.a(runnableRemove);
        }
    }

    public final void c(final y token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Runnable runnable = new Runnable() { // from class: ha.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(this.a, token);
            }
        };
        synchronized (this.lock) {
            this.tracked.put(token, runnable);
        }
        this.runnableScheduler.b(this.timeoutMs, runnable);
    }

    @JvmOverloads
    public d(n0 n0Var, k0 k0Var, long j) {
        Intrinsics.checkNotNullParameter(n0Var, "runnableScheduler");
        Intrinsics.checkNotNullParameter(k0Var, "launcher");
        this.runnableScheduler = n0Var;
        this.launcher = k0Var;
        this.timeoutMs = j;
        this.lock = new Object();
        this.tracked = new LinkedHashMap();
    }

    public /* synthetic */ d(n0 n0Var, k0 k0Var, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(n0Var, k0Var, (i & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j);
    }
}
