package oj;

import android.content.Context;
import android.content.pm.PackageManager;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Loj/e;", ResidentOffersDataFactory.EMPTY_STRING, "Loj/d;", "crashEventReporter", "Lvi/b;", "libraryInterface", "Lcj/c;", "logger", "<init>", "(Loj/d;Lvi/b;Lcj/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "a", "()V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)V", "d", ResidentOffersDataFactory.EMPTY_STRING, "b", "()Z", "Loj/d;", "Lvi/b;", "Lcj/c;", "Loj/f;", "Loj/f;", "errorCrashHandler", "e", "Z", "isStarted", "Loj/a;", "f", "Loj/a;", "applicationData", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d crashEventReporter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private f errorCrashHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isStarted;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private a applicationData;

    public e(d dVar, vi.b bVar, cj.c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "crashEventReporter");
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.crashEventReporter = dVar;
        this.libraryInterface = bVar;
        this.logger = cVar;
    }

    private final void a() {
        if (b()) {
            this.crashEventReporter.h();
        } else {
            this.crashEventReporter.d();
        }
    }

    public final boolean b() {
        return this.libraryInterface.a("crash_reporter");
    }

    public final void c(Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.isStarted) {
            return;
        }
        a aVarA = a.INSTANCE.a(context);
        this.applicationData = aVarA;
        f fVar = new f(Thread.getDefaultUncaughtExceptionHandler(), aVarA, this.crashEventReporter, this.libraryInterface);
        this.errorCrashHandler = fVar;
        Thread.setDefaultUncaughtExceptionHandler(fVar);
        a();
        this.isStarted = true;
        this.logger.j("Crash Reporter is enabled");
    }

    public final void d() {
        if (this.isStarted) {
            f fVar = this.errorCrashHandler;
            Thread.setDefaultUncaughtExceptionHandler(fVar != null ? fVar.getChainedHandler() : null);
            this.errorCrashHandler = null;
            this.isStarted = false;
            this.logger.j("Crash Reporter is disabled");
        }
    }

    public /* synthetic */ e(d dVar, vi.b bVar, cj.c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, bVar, (i & 4) != 0 ? new cj.c("CrashHandlerController") : cVar);
    }
}
