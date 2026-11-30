package androidx.p000work;

import androidx.preference.Preference;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.e;
import x4.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 S2\u00020\u0001:\u0003\u0007\r\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0007\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001a\u0010.R\u001f\u00102\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010.R\u001f\u00106\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010.R\u001f\u00108\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b7\u0010.R\u0019\u0010<\u001a\u0004\u0018\u0001098\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b\u0012\u0010;R\u0017\u0010@\u001a\u00020=8G¢\u0006\f\n\u0004\b\u0013\u0010>\u001a\u0004\b4\u0010?R\u0017\u0010B\u001a\u00020=8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\b0\u0010?R\u0017\u0010C\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b%\u0010?R\u0017\u0010D\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b\r\u0010?R\u0017\u0010E\u001a\u00020=8G¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\b,\u0010?R\u0017\u0010H\u001a\u00020F8G¢\u0006\f\n\u0004\b5\u0010G\u001a\u0004\bH\u0010IR \u0010M\u001a\u00020F8GX\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010G\u0012\u0004\bK\u0010L\u001a\u0004\bJ\u0010IR\u0017\u0010R\u001a\u00020N8G¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bA\u0010Q¨\u0006T"}, d2 = {"Landroidx/work/c;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/work/c$a;", "builder", "<init>", "(Landroidx/work/c$a;)V", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "executor", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "o", "()Lkotlin/coroutines/CoroutineContext;", "workerCoroutineContext", "c", "m", "taskExecutor", "Landroidx/work/b;", "Landroidx/work/b;", "()Landroidx/work/b;", "clock", "Landroidx/work/w0;", "e", "Landroidx/work/w0;", "q", "()Landroidx/work/w0;", "workerFactory", "Landroidx/work/q;", "f", "Landroidx/work/q;", "()Landroidx/work/q;", "inputMergerFactory", "Landroidx/work/n0;", "g", "Landroidx/work/n0;", "k", "()Landroidx/work/n0;", "runnableScheduler", "Lx4/b;", ResidentOffersDataFactory.EMPTY_STRING, "h", "Lx4/b;", "()Lx4/b;", "initializationExceptionHandler", "i", "l", "schedulingExceptionHandler", "Landroidx/work/v0;", "j", "r", "workerInitializationExceptionHandler", "p", "workerExecutionExceptionHandler", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/String;", "()Ljava/lang/String;", "defaultProcessName", ResidentOffersDataFactory.EMPTY_STRING, "I", "()I", "minimumLoggingLevel", "n", "minJobSchedulerId", "maxJobSchedulerId", "contentUriTriggerWorkersLimit", "maxSchedulerLimit", ResidentOffersDataFactory.EMPTY_STRING, "Z", "isUsingDefaultTaskExecutor", "()Z", "s", "isMarkingJobsAsImportantWhileForeground$annotations", "()V", "isMarkingJobsAsImportantWhileForeground", "Landroidx/work/p0;", "t", "Landroidx/work/p0;", "()Landroidx/work/p0;", "tracer", "u", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Executor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext workerCoroutineContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Executor taskExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b clock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final w0 workerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final q inputMergerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final n0 runnableScheduler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final b<Throwable> initializationExceptionHandler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final b<Throwable> schedulingExceptionHandler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private final b<v0> workerInitializationExceptionHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private final b<v0> workerExecutionExceptionHandler;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private final String defaultProcessName;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int minimumLoggingLevel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int minJobSchedulerId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int maxJobSchedulerId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int contentUriTriggerWorkersLimit;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int maxSchedulerLimit;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final boolean isUsingDefaultTaskExecutor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean isMarkingJobsAsImportantWhileForeground;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private final p0 tracer;

    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010*\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\f\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010\u0010R$\u00101\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b\u0013\u0010.\"\u0004\b/\u00100R$\u00108\u001a\u0004\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u0010@\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b,\u0010=\"\u0004\b>\u0010?R*\u0010D\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R*\u0010I\u001a\n\u0012\u0004\u0012\u00020E\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bG\u0010=\"\u0004\bH\u0010?R*\u0010M\u001a\n\u0012\u0004\u0012\u00020E\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010=\"\u0004\bL\u0010?R$\u0010T\u001a\u0004\u0018\u00010N8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\b!\u0010Q\"\u0004\bR\u0010SR\"\u0010Z\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010V\u001a\u0004\b;\u0010W\"\u0004\bX\u0010YR\"\u0010\\\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010V\u001a\u0004\bO\u0010W\"\u0004\b[\u0010YR\"\u0010^\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010V\u001a\u0004\bF\u0010W\"\u0004\b]\u0010YR\"\u0010a\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010V\u001a\u0004\bJ\u0010W\"\u0004\b`\u0010YR\"\u0010c\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010V\u001a\u0004\b\u001a\u0010W\"\u0004\bb\u0010YR\"\u0010i\u001a\u00020d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010e\u001a\u0004\bA\u0010f\"\u0004\bg\u0010hR$\u0010o\u001a\u0004\u0018\u00010j8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010k\u001a\u0004\b_\u0010l\"\u0004\bm\u0010n¨\u0006p"}, d2 = {"Landroidx/work/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/work/w0;", "workerFactory", "u", "(Landroidx/work/w0;)Landroidx/work/c$a;", "Landroidx/work/c;", "a", "()Landroidx/work/c;", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "setExecutor$work_runtime_release", "(Ljava/util/concurrent/Executor;)V", "executor", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "q", "()Lkotlin/coroutines/CoroutineContext;", "setWorkerContext$work_runtime_release", "(Lkotlin/coroutines/CoroutineContext;)V", "workerContext", "c", "Landroidx/work/w0;", "s", "()Landroidx/work/w0;", "setWorkerFactory$work_runtime_release", "(Landroidx/work/w0;)V", "Landroidx/work/q;", "d", "Landroidx/work/q;", "g", "()Landroidx/work/q;", "setInputMergerFactory$work_runtime_release", "(Landroidx/work/q;)V", "inputMergerFactory", "o", "setTaskExecutor$work_runtime_release", "taskExecutor", "Landroidx/work/b;", "f", "Landroidx/work/b;", "()Landroidx/work/b;", "setClock$work_runtime_release", "(Landroidx/work/b;)V", "clock", "Landroidx/work/n0;", "Landroidx/work/n0;", "m", "()Landroidx/work/n0;", "setRunnableScheduler$work_runtime_release", "(Landroidx/work/n0;)V", "runnableScheduler", "Lx4/b;", ResidentOffersDataFactory.EMPTY_STRING, "h", "Lx4/b;", "()Lx4/b;", "setInitializationExceptionHandler$work_runtime_release", "(Lx4/b;)V", "initializationExceptionHandler", "i", "n", "setSchedulingExceptionHandler$work_runtime_release", "schedulingExceptionHandler", "Landroidx/work/v0;", "j", "t", "setWorkerInitializationExceptionHandler$work_runtime_release", "workerInitializationExceptionHandler", "k", "r", "setWorkerExecutionExceptionHandler$work_runtime_release", "workerExecutionExceptionHandler", ResidentOffersDataFactory.EMPTY_STRING, "l", "Ljava/lang/String;", "()Ljava/lang/String;", "setDefaultProcessName$work_runtime_release", "(Ljava/lang/String;)V", "defaultProcessName", ResidentOffersDataFactory.EMPTY_STRING, "I", "()I", "setLoggingLevel$work_runtime_release", "(I)V", "loggingLevel", "setMinJobSchedulerId$work_runtime_release", "minJobSchedulerId", "setMaxJobSchedulerId$work_runtime_release", "maxJobSchedulerId", "p", "setMaxSchedulerLimit$work_runtime_release", "maxSchedulerLimit", "setContentUriTriggerWorkersLimit$work_runtime_release", "contentUriTriggerWorkersLimit", ResidentOffersDataFactory.EMPTY_STRING, "Z", "()Z", "setMarkJobsAsImportantWhileForeground$work_runtime_release", "(Z)V", "markJobsAsImportantWhileForeground", "Landroidx/work/p0;", "Landroidx/work/p0;", "()Landroidx/work/p0;", "setTracer$work_runtime_release", "(Landroidx/work/p0;)V", "tracer", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private Executor executor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private CoroutineContext workerContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private w0 workerFactory;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private q inputMergerFactory;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private Executor taskExecutor;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private b clock;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private n0 runnableScheduler;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private b<Throwable> initializationExceptionHandler;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private b<Throwable> schedulingExceptionHandler;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private b<v0> workerInitializationExceptionHandler;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        private b<v0> workerExecutionExceptionHandler;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private String defaultProcessName;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private int minJobSchedulerId;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @Nullable
        private p0 tracer;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private int loggingLevel = 4;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private int maxJobSchedulerId = Preference.DEFAULT_ORDER;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private int maxSchedulerLimit = 20;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private int contentUriTriggerWorkersLimit = 8;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private boolean markJobsAsImportantWhileForeground = true;

        @NotNull
        public final c a() {
            return new c(this);
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getClock() {
            return this.clock;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getContentUriTriggerWorkersLimit() {
            return this.contentUriTriggerWorkersLimit;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDefaultProcessName() {
            return this.defaultProcessName;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        @Nullable
        public final b<Throwable> f() {
            return this.initializationExceptionHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final q getInputMergerFactory() {
            return this.inputMergerFactory;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getLoggingLevel() {
            return this.loggingLevel;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getMarkJobsAsImportantWhileForeground() {
            return this.markJobsAsImportantWhileForeground;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getMaxJobSchedulerId() {
            return this.maxJobSchedulerId;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getMaxSchedulerLimit() {
            return this.maxSchedulerLimit;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getMinJobSchedulerId() {
            return this.minJobSchedulerId;
        }

        @Nullable
        /* JADX INFO: renamed from: m, reason: from getter */
        public final n0 getRunnableScheduler() {
            return this.runnableScheduler;
        }

        @Nullable
        public final b<Throwable> n() {
            return this.schedulingExceptionHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: o, reason: from getter */
        public final Executor getTaskExecutor() {
            return this.taskExecutor;
        }

        @Nullable
        /* JADX INFO: renamed from: p, reason: from getter */
        public final p0 getTracer() {
            return this.tracer;
        }

        @Nullable
        /* JADX INFO: renamed from: q, reason: from getter */
        public final CoroutineContext getWorkerContext() {
            return this.workerContext;
        }

        @Nullable
        public final b<v0> r() {
            return this.workerExecutionExceptionHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: s, reason: from getter */
        public final w0 getWorkerFactory() {
            return this.workerFactory;
        }

        @Nullable
        public final b<v0> t() {
            return this.workerInitializationExceptionHandler;
        }

        @NotNull
        public final a u(@NotNull w0 workerFactory) {
            Intrinsics.checkNotNullParameter(workerFactory, "workerFactory");
            this.workerFactory = workerFactory;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.work.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/work/c$c;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/work/c;", "y", "()Landroidx/work/c;", "workManagerConfiguration", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface InterfaceC0063c {
        @NotNull
        c y();
    }

    public c(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        l0 workerContext = aVar.getWorkerContext();
        Executor executor = aVar.getExecutor();
        if (executor == null) {
            executor = workerContext != null ? d.d(workerContext) : null;
            if (executor == null) {
                executor = d.e(false);
            }
        }
        this.executor = executor;
        if (workerContext == null) {
            workerContext = aVar.getExecutor() != null ? v1.b(executor) : g1.a();
        }
        this.workerCoroutineContext = workerContext;
        this.isUsingDefaultTaskExecutor = aVar.getTaskExecutor() == null;
        Executor taskExecutor = aVar.getTaskExecutor();
        this.taskExecutor = taskExecutor == null ? d.e(true) : taskExecutor;
        b clock = aVar.getClock();
        this.clock = clock == null ? new o0() : clock;
        w0 workerFactory = aVar.getWorkerFactory();
        this.workerFactory = workerFactory == null ? h.a : workerFactory;
        q inputMergerFactory = aVar.getInputMergerFactory();
        this.inputMergerFactory = inputMergerFactory == null ? c0.a : inputMergerFactory;
        n0 runnableScheduler = aVar.getRunnableScheduler();
        this.runnableScheduler = runnableScheduler == null ? new e() : runnableScheduler;
        this.minimumLoggingLevel = aVar.getLoggingLevel();
        this.minJobSchedulerId = aVar.getMinJobSchedulerId();
        this.maxJobSchedulerId = aVar.getMaxJobSchedulerId();
        this.maxSchedulerLimit = aVar.getMaxSchedulerLimit();
        this.initializationExceptionHandler = aVar.f();
        this.schedulingExceptionHandler = aVar.n();
        this.workerInitializationExceptionHandler = aVar.t();
        this.workerExecutionExceptionHandler = aVar.r();
        this.defaultProcessName = aVar.getDefaultProcessName();
        this.contentUriTriggerWorkersLimit = aVar.getContentUriTriggerWorkersLimit();
        this.isMarkingJobsAsImportantWhileForeground = aVar.getMarkJobsAsImportantWhileForeground();
        p0 tracer = aVar.getTracer();
        this.tracer = tracer == null ? d.f() : tracer;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getClock() {
        return this.clock;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getContentUriTriggerWorkersLimit() {
        return this.contentUriTriggerWorkersLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDefaultProcessName() {
        return this.defaultProcessName;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    @Nullable
    public final b<Throwable> e() {
        return this.initializationExceptionHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final q getInputMergerFactory() {
        return this.inputMergerFactory;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMaxJobSchedulerId() {
        return this.maxJobSchedulerId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getMaxSchedulerLimit() {
        return this.maxSchedulerLimit;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getMinJobSchedulerId() {
        return this.minJobSchedulerId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMinimumLoggingLevel() {
        return this.minimumLoggingLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final n0 getRunnableScheduler() {
        return this.runnableScheduler;
    }

    @Nullable
    public final b<Throwable> l() {
        return this.schedulingExceptionHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Executor getTaskExecutor() {
        return this.taskExecutor;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final p0 getTracer() {
        return this.tracer;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final CoroutineContext getWorkerCoroutineContext() {
        return this.workerCoroutineContext;
    }

    @Nullable
    public final b<v0> p() {
        return this.workerExecutionExceptionHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final w0 getWorkerFactory() {
        return this.workerFactory;
    }

    @Nullable
    public final b<v0> r() {
        return this.workerInitializationExceptionHandler;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsMarkingJobsAsImportantWhileForeground() {
        return this.isMarkingJobsAsImportantWhileForeground;
    }
}
