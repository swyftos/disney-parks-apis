package ln0;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.p000work.WorkerParameters;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.o;
import androidx.p000work.s0;
import androidx.p000work.x;
import androidx.p000work.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.v1;
import na.WorkGenerationalId;
import na.u;
import na.v;
import t4.C0346i0;
import t4.c0;
import t4.e0;
import t4.g0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002(.B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0!¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010\rR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010VR\u0014\u0010W\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00102R\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010YR\u0011\u0010]\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\bS\u0010\\¨\u0006^"}, d2 = {"Lga/v0;", "", "Lga/v0$a;", "builder", "<init>", "(Lga/v0$a;)V", "Lga/v0$b;", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/z$a;", "result", "", "r", "(Landroidx/work/z$a;)Z", "", "stopReason", "u", "(I)Z", "n", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "()Z", "", "workSpecId", "", "p", "(Ljava/lang/String;)V", "s", "t", "y", "", "tags", "k", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/google/common/util/concurrent/p;", "q", "()Lcom/google/common/util/concurrent/p;", "o", "(I)V", "x", "Lna/u;", "a", "Lna/u;", "m", "()Lna/u;", "workSpec", "Landroid/content/Context;", "b", "Landroid/content/Context;", "appContext", "c", "Ljava/lang/String;", "Landroidx/work/WorkerParameters$a;", com.baidu.mapsdkplatform.comapi.d.a, "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "Landroidx/work/z;", "e", "Landroidx/work/z;", "builderWorker", "Lpa/b;", "f", "Lpa/b;", "workTaskExecutor", "Landroidx/work/c;", "g", "Landroidx/work/c;", "configuration", "Landroidx/work/b;", "h", "Landroidx/work/b;", "clock", "Lma/a;", "i", "Lma/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "j", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lna/v;", "Lna/v;", "workSpecDao", "Lna/b;", "l", "Lna/b;", "dependencyDao", "Ljava/util/List;", "workDescription", "Lkotlinx/coroutines/a0;", "Lkotlinx/coroutines/a0;", "workerJob", "Lna/m;", "()Lna/m;", "workGenerationalId", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n29#2:608\n29#2:609\n27#2:610\n32#2:611\n19#2:612\n19#2:613\n24#2:614\n24#2:615\n24#2:616\n24#2:617\n19#2:618\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n*L\n206#1:608\n240#1:609\n315#1:610\n318#1:611\n354#1:612\n367#1:613\n374#1:614\n381#1:615\n384#1:616\n477#1:617\n151#1:618\n*E\n"})
public final class v0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final u workSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String workSpecId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final WorkerParameters.a runtimeExtras;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final z builderWorker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final pa.b workTaskExecutor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final androidx.p000work.c configuration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final androidx.p000work.b clock;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ma.a foregroundProcessor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final WorkDatabase workDatabase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final v workSpecDao;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final na.b dependencyDao;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List<String> tags;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final String workDescription;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final a0 workerJob;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u00100\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b\u001d\u0010/R$\u00107\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\b'\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lga/v0$a;", "", "Landroid/content/Context;", "context", "Landroidx/work/c;", "configuration", "Lpa/b;", "workTaskExecutor", "Lma/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lna/u;", "workSpec", "", "", "tags", "<init>", "(Landroid/content/Context;Landroidx/work/c;Lpa/b;Lma/a;Landroidx/work/impl/WorkDatabase;Lna/u;Ljava/util/List;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "k", "(Landroidx/work/WorkerParameters$a;)Lga/v0$a;", "Lga/v0;", "a", "()Lga/v0;", "Landroidx/work/c;", "c", "()Landroidx/work/c;", "b", "Lpa/b;", "i", "()Lpa/b;", "Lma/a;", com.baidu.mapsdkplatform.comapi.d.a, "()Lma/a;", "Landroidx/work/impl/WorkDatabase;", "g", "()Landroidx/work/impl/WorkDatabase;", "e", "Lna/u;", "h", "()Lna/u;", "f", "Ljava/util/List;", "()Ljava/util/List;", "Landroid/content/Context;", "()Landroid/content/Context;", "appContext", "Landroidx/work/z;", "Landroidx/work/z;", "j", "()Landroidx/work/z;", "setWorker", "(Landroidx/work/z;)V", "worker", "Landroidx/work/WorkerParameters$a;", "()Landroidx/work/WorkerParameters$a;", "setRuntimeExtras", "(Landroidx/work/WorkerParameters$a;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final androidx.p000work.c configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final pa.b workTaskExecutor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final ma.a foregroundProcessor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final WorkDatabase workDatabase;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final u workSpec;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List<String> tags;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Context appContext;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private z worker;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private WorkerParameters.a runtimeExtras;

        @SuppressLint({"LambdaLast"})
        public a(Context context, androidx.p000work.c cVar, pa.b bVar, ma.a aVar, WorkDatabase workDatabase, u uVar, List<String> list) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cVar, "configuration");
            Intrinsics.checkNotNullParameter(bVar, "workTaskExecutor");
            Intrinsics.checkNotNullParameter(aVar, "foregroundProcessor");
            Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
            Intrinsics.checkNotNullParameter(uVar, "workSpec");
            Intrinsics.checkNotNullParameter(list, "tags");
            this.configuration = cVar;
            this.workTaskExecutor = bVar;
            this.foregroundProcessor = aVar;
            this.workDatabase = workDatabase;
            this.workSpec = uVar;
            this.tags = list;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.appContext = applicationContext;
            this.runtimeExtras = new WorkerParameters.a();
        }

        public final v0 a() {
            return new v0(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Context getAppContext() {
            return this.appContext;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final androidx.p000work.c getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ma.a getForegroundProcessor() {
            return this.foregroundProcessor;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final WorkerParameters.a getRuntimeExtras() {
            return this.runtimeExtras;
        }

        public final List<String> f() {
            return this.tags;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final WorkDatabase getWorkDatabase() {
            return this.workDatabase;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final u getWorkSpec() {
            return this.workSpec;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final pa.b getWorkTaskExecutor() {
            return this.workTaskExecutor;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final z getWorker() {
            return this.worker;
        }

        public final a k(WorkerParameters.a runtimeExtras) {
            if (runtimeExtras != null) {
                this.runtimeExtras = runtimeExtras;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lga/v0$b;", "", "<init>", "()V", "a", "b", "c", "Lga/v0$b$a;", "Lga/v0$b$b;", "Lga/v0$b$c;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lga/v0$b$a;", "Lga/v0$b;", "Landroidx/work/z$a;", "result", "<init>", "(Landroidx/work/z$a;)V", "a", "Landroidx/work/z$a;", "()Landroidx/work/z$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final z.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(z.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "result");
                this.result = aVar;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final z.a getResult() {
                return this.result;
            }

            public /* synthetic */ a(z.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? new z.a.C0058a() : aVar);
            }
        }

        /* JADX INFO: renamed from: ga.v0$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lga/v0$b$b;", "Lga/v0$b;", "Landroidx/work/z$a;", "result", "<init>", "(Landroidx/work/z$a;)V", "a", "Landroidx/work/z$a;", "()Landroidx/work/z$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0180b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final z.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0180b(z.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "result");
                this.result = aVar;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final z.a getResult() {
                return this.result;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lga/v0$b$c;", "Lga/v0$b;", "", "reason", "<init>", "(I)V", "a", "I", "()I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int reason;

            public c(int i) {
                super(null);
                this.reason = i;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getReason() {
                return this.reason;
            }

            public /* synthetic */ c(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? -256 : i);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n32#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n*L\n105#1:608\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lga/v0$b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lga/v0$b;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super b>, Object> {
            int j;
            final /* synthetic */ v0 k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v0 v0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = v0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                v0 v0Var = this.k;
                this.j = 1;
                Object objV = v0Var.v(this);
                return objV == coroutine_suspended ? coroutine_suspended : objV;
            }

            public final Object invoke(p0 p0Var, Continuation<? super b> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Boolean c(b bVar, v0 v0Var) throws NoWhenBranchMatchedException {
            boolean zU;
            if (bVar instanceof b.C0180b) {
                zU = v0Var.r(((b.C0180b) bVar).getResult());
            } else if (bVar instanceof b.a) {
                v0Var.x(((b.a) bVar).getResult());
                zU = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                zU = v0Var.u(((b.c) bVar).getReason());
            }
            return Boolean.valueOf(zU);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            final b aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            int i2 = 1;
            z.a aVar2 = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a0 a0Var = v0.this.workerJob;
                    a aVar3 = new a(v0.this, null);
                    this.j = 1;
                    obj = i.g(a0Var, aVar3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                aVar = (b) obj;
            } catch (q0 e) {
                aVar = new b.c(e.getReason());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i2, aVar2);
            } catch (Throwable th2) {
                androidx.p000work.a0.e().d(x0.a, "Unexpected error in WorkerWrapper", th2);
                aVar = new b.a(aVar2, i2, aVar2);
            }
            WorkDatabase workDatabase = v0.this.workDatabase;
            final v0 v0Var = v0.this;
            Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: ga.w0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return v0.c.c(aVar, v0Var);
                }
            });
            Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…          }\n            )");
            return objRunInTransaction;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper", f = "WorkerWrapper.kt", i = {0, 0}, l = {299}, m = "runWorker", n = {"this", "params"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= LinearLayoutManager.INVALID_OFFSET;
            return v0.this.v(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class e extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ z a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ v0 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z zVar, boolean z, String str, v0 v0Var) {
            super(1);
            this.a = zVar;
            this.b = z;
            this.c = str;
            this.d = v0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 instanceof q0) {
                this.a.stop(((q0) th2).getReason());
            }
            if (!this.b || this.c == null) {
                return;
            }
            this.d.configuration.getTracer().b(this.c, this.d.getWorkSpec().hashCode());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroidx/work/z$a;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroidx/work/z$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", i = {}, l = {UIMsg.MsgDefine.RENDER_STATE_FIRST_FRAME, 311}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n19#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n*L\n307#1:608\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super z.a>, Object> {
        int j;
        final /* synthetic */ z l;
        final /* synthetic */ o m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z zVar, o oVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.l = zVar;
            this.m = oVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v0.this.new f(this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = v0.this.appContext;
                u workSpec = v0.this.getWorkSpec();
                z zVar = this.l;
                o oVar = this.m;
                pa.b bVar = v0.this.workTaskExecutor;
                this.j = 1;
                fVar = this;
                if (c0.b(context, workSpec, zVar, oVar, bVar, fVar) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            fVar = this;
            String str = x0.a;
            v0 v0Var = v0.this;
            androidx.p000work.a0.e().a(str, "Starting work for " + v0Var.getWorkSpec().workerClassName);
            p<z.a> pVarStartWork = fVar.l.startWork();
            Intrinsics.checkNotNullExpressionValue(pVarStartWork, "worker.startWork()");
            z zVar2 = fVar.l;
            fVar.j = 2;
            Object objD = x0.d(pVarStartWork, zVar2, fVar);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        public final Object invoke(p0 p0Var, Continuation<? super z.a> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public v0(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        u workSpec = aVar.getWorkSpec();
        this.workSpec = workSpec;
        this.appContext = aVar.getAppContext();
        this.workSpecId = workSpec.id;
        this.runtimeExtras = aVar.getRuntimeExtras();
        this.builderWorker = aVar.getWorker();
        this.workTaskExecutor = aVar.getWorkTaskExecutor();
        androidx.p000work.c configuration = aVar.getConfiguration();
        this.configuration = configuration;
        this.clock = configuration.getClock();
        this.foregroundProcessor = aVar.getForegroundProcessor();
        WorkDatabase workDatabase = aVar.getWorkDatabase();
        this.workDatabase = workDatabase;
        this.workSpecDao = workDatabase.j();
        this.dependencyDao = workDatabase.e();
        List<String> listF = aVar.f();
        this.tags = listF;
        this.workDescription = k(listF);
        this.workerJob = i2.b((f2) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A(v0 v0Var) {
        boolean z;
        if (v0Var.workSpecDao.c(v0Var.workSpecId) == s0.c.ENQUEUED) {
            v0Var.workSpecDao.h(s0.c.RUNNING, v0Var.workSpecId);
            v0Var.workSpecDao.C(v0Var.workSpecId);
            v0Var.workSpecDao.a(v0Var.workSpecId, -256);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    private final String k(List<String> tags) {
        return "Work [ id=" + this.workSpecId + ", tags={ " + CollectionsKt.joinToString$default(tags, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " } ]";
    }

    private final boolean n(z.a result) {
        if (result instanceof z.a.c) {
            String str = x0.a;
            androidx.p000work.a0.e().f(str, "Worker result SUCCESS for " + this.workDescription);
            return this.workSpec.n() ? t() : y(result);
        }
        if (result instanceof z.a.b) {
            String str2 = x0.a;
            androidx.p000work.a0.e().f(str2, "Worker result RETRY for " + this.workDescription);
            return s(-256);
        }
        String str3 = x0.a;
        androidx.p000work.a0.e().f(str3, "Worker result FAILURE for " + this.workDescription);
        if (this.workSpec.n()) {
            return t();
        }
        if (result == null) {
            result = new z.a.C0058a();
        }
        return x(result);
    }

    private final void p(String workSpecId) {
        List listMutableListOf = CollectionsKt.mutableListOf(new String[]{workSpecId});
        while (!listMutableListOf.isEmpty()) {
            String str = (String) CollectionsKt.removeLast(listMutableListOf);
            if (this.workSpecDao.c(str) != s0.c.CANCELLED) {
                this.workSpecDao.h(s0.c.FAILED, str);
            }
            listMutableListOf.addAll(this.dependencyDao.a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(z.a result) {
        s0.c cVarC = this.workSpecDao.c(this.workSpecId);
        this.workDatabase.i().delete(this.workSpecId);
        if (cVarC == null) {
            return false;
        }
        if (cVarC == s0.c.RUNNING) {
            return n(result);
        }
        if (cVarC.isFinished()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int stopReason) {
        this.workSpecDao.h(s0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.i(this.workSpecId, this.clock.currentTimeMillis());
        this.workSpecDao.n(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.w(this.workSpecId, -1L);
        this.workSpecDao.a(this.workSpecId, stopReason);
        return true;
    }

    private final boolean t() {
        this.workSpecDao.i(this.workSpecId, this.clock.currentTimeMillis());
        this.workSpecDao.h(s0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.k(this.workSpecId);
        this.workSpecDao.n(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.o(this.workSpecId);
        this.workSpecDao.w(this.workSpecId, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int stopReason) {
        s0.c cVarC = this.workSpecDao.c(this.workSpecId);
        if (cVarC == null || cVarC.isFinished()) {
            String str = x0.a;
            androidx.p000work.a0.e().a(str, "Status for " + this.workSpecId + " is " + cVarC + " ; not doing any work");
            return false;
        }
        String str2 = x0.a;
        androidx.p000work.a0.e().a(str2, "Status for " + this.workSpecId + " is " + cVarC + "; not doing any work and rescheduling for later execution");
        this.workSpecDao.h(s0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.a(this.workSpecId, stopReason);
        this.workSpecDao.w(this.workSpecId, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x0229  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object v(Continuation<? super b> continuation) {
        d dVar;
        androidx.p000work.f fVarA;
        WorkerParameters workerParameters;
        Throwable th2;
        t4.b<androidx.p000work.v0> bVarP;
        CancellationException e2;
        final v0 v0Var = this;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.n;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                dVar.n = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                dVar = v0Var.new d(continuation);
            }
        } else {
            dVar = v0Var.new d(continuation);
        }
        Object objG = dVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.n;
        int i3 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            boolean zIsEnabled = v0Var.configuration.getTracer().isEnabled();
            String traceTag = v0Var.workSpec.getTraceTag();
            if (zIsEnabled && traceTag != null) {
                v0Var.configuration.getTracer().c(traceTag, v0Var.workSpec.hashCode());
            }
            Boolean bool = (Boolean) v0Var.workDatabase.runInTransaction(new Callable() { // from class: ga.t0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return v0.w(this.a);
                }
            });
            Intrinsics.checkNotNullExpressionValue(bool, "shouldExit");
            int i4 = 0;
            if (bool.booleanValue()) {
                return new b.c(i4, i3, defaultConstructorMarker);
            }
            if (v0Var.workSpec.n()) {
                fVarA = v0Var.workSpec.input;
            } else {
                androidx.p000work.p pVarB = v0Var.configuration.getInputMergerFactory().b(v0Var.workSpec.inputMergerClassName);
                if (pVarB == null) {
                    String str = x0.a;
                    androidx.p000work.a0.e().c(str, "Could not create Input Merger " + v0Var.workSpec.inputMergerClassName);
                    return new b.a(defaultConstructorMarker, i3, defaultConstructorMarker);
                }
                fVarA = pVarB.a(CollectionsKt.plus(CollectionsKt.listOf(v0Var.workSpec.input), v0Var.workSpecDao.e(v0Var.workSpecId)));
            }
            androidx.p000work.f fVar = fVarA;
            UUID uuidFromString = UUID.fromString(v0Var.workSpecId);
            List<String> list = v0Var.tags;
            WorkerParameters.a aVar = v0Var.runtimeExtras;
            u uVar = v0Var.workSpec;
            workerParameters = new WorkerParameters(uuidFromString, fVar, list, aVar, uVar.runAttemptCount, uVar.getGeneration(), v0Var.configuration.getExecutor(), v0Var.configuration.getWorkerCoroutineContext(), v0Var.workTaskExecutor, v0Var.configuration.getWorkerFactory(), new g0(v0Var.workDatabase, v0Var.workTaskExecutor), new e0(v0Var.workDatabase, v0Var.foregroundProcessor, v0Var.workTaskExecutor));
            z zVarB = v0Var.builderWorker;
            if (zVarB == null) {
                try {
                    zVarB = v0Var.configuration.getWorkerFactory().b(v0Var.appContext, v0Var.workSpec.workerClassName, workerParameters);
                } catch (Throwable th3) {
                    String str2 = x0.a;
                    androidx.p000work.a0.e().c(str2, "Could not create Worker " + v0Var.workSpec.workerClassName);
                    t4.b<androidx.p000work.v0> bVarR = v0Var.configuration.r();
                    if (bVarR != null) {
                        C0346i0.a(bVarR, new androidx.p000work.v0(v0Var.workSpec.workerClassName, workerParameters, th3), x0.a);
                    }
                    z.a aVar2 = null;
                    return new b.a(aVar2, 1, aVar2);
                }
            }
            zVarB.setUsed();
            f2 f2Var = dVar.getContext().get(f2.x0);
            Intrinsics.checkNotNull(f2Var);
            f2 f2Var2 = f2Var;
            f2Var2.invokeOnCompletion(new e(zVarB, zIsEnabled, traceTag, v0Var));
            if (!v0Var.z()) {
                return new b.c(0, 1, null);
            }
            int i5 = 0;
            int i10 = 1;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            if (f2Var2.isCancelled()) {
                return new b.c(i5, i10, defaultConstructorMarker2);
            }
            o oVarB = workerParameters.b();
            Intrinsics.checkNotNullExpressionValue(oVarB, "params.foregroundUpdater");
            Executor executorC = v0Var.workTaskExecutor.c();
            Intrinsics.checkNotNullExpressionValue(executorC, "workTaskExecutor.getMainThreadExecutor()");
            l0 l0VarB = v1.b(executorC);
            try {
                f fVar2 = v0Var.new f(zVarB, oVarB, null);
                dVar.j = v0Var;
                dVar.k = workerParameters;
                dVar.n = 1;
                objG = i.g(l0VarB, fVar2, dVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException e3) {
                e2 = e3;
                String str3 = x0.a;
                androidx.p000work.a0.e().g(str3, v0Var.workDescription + " was cancelled", e2);
                throw e2;
            } catch (Throwable th4) {
                th2 = th4;
                String str4 = x0.a;
                androidx.p000work.a0.e().d(str4, v0Var.workDescription + " failed because it threw an exception/error", th2);
                bVarP = v0Var.configuration.p();
                if (bVarP != null) {
                    C0346i0.a(bVarP, new androidx.p000work.v0(v0Var.workSpec.workerClassName, workerParameters, th2), x0.a);
                }
                z.a aVar3 = null;
                return new b.a(aVar3, 1, aVar3);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WorkerParameters workerParameters2 = (WorkerParameters) dVar.k;
            v0 v0Var2 = (v0) dVar.j;
            try {
                ResultKt.throwOnFailure(objG);
                workerParameters = workerParameters2;
                v0Var = v0Var2;
            } catch (CancellationException e4) {
                e2 = e4;
                v0Var = v0Var2;
                String str5 = x0.a;
                androidx.p000work.a0.e().g(str5, v0Var.workDescription + " was cancelled", e2);
                throw e2;
            } catch (Throwable th5) {
                th2 = th5;
                workerParameters = workerParameters2;
                v0Var = v0Var2;
                String str6 = x0.a;
                androidx.p000work.a0.e().d(str6, v0Var.workDescription + " failed because it threw an exception/error", th2);
                bVarP = v0Var.configuration.p();
                if (bVarP != null) {
                    C0346i0.a(bVarP, new androidx.p000work.v0(v0Var.workSpec.workerClassName, workerParameters, th2), x0.a);
                }
                z.a aVar4 = null;
                return new b.a(aVar4, 1, aVar4);
            }
        }
        z.a aVar5 = (z.a) objG;
        Intrinsics.checkNotNullExpressionValue(aVar5, "result");
        return new b.C0180b(aVar5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(v0 v0Var) {
        u uVar = v0Var.workSpec;
        if (uVar.state != s0.c.ENQUEUED) {
            String str = x0.a;
            androidx.p000work.a0.e().a(str, v0Var.workSpec.workerClassName + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!uVar.n() && !v0Var.workSpec.m()) || v0Var.clock.currentTimeMillis() >= v0Var.workSpec.c()) {
            return Boolean.FALSE;
        }
        androidx.p000work.a0.e().a(x0.a, "Delaying execution for " + v0Var.workSpec.workerClassName + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    private final boolean y(z.a result) {
        this.workSpecDao.h(s0.c.SUCCEEDED, this.workSpecId);
        Intrinsics.checkNotNull(result, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.p000work.f fVarD = ((z.a.c) result).d();
        Intrinsics.checkNotNullExpressionValue(fVarD, "success.outputData");
        this.workSpecDao.A(this.workSpecId, fVarD);
        long jCurrentTimeMillis = this.clock.currentTimeMillis();
        for (String str : this.dependencyDao.a(this.workSpecId)) {
            if (this.workSpecDao.c(str) == s0.c.BLOCKED && this.dependencyDao.b(str)) {
                String str2 = x0.a;
                androidx.p000work.a0.e().f(str2, "Setting status to enqueued for " + str);
                this.workSpecDao.h(s0.c.ENQUEUED, str);
                this.workSpecDao.i(str, jCurrentTimeMillis);
            }
        }
        return false;
    }

    private final boolean z() {
        Object objRunInTransaction = this.workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: ga.u0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v0.A(this.a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…e\n            }\n        )");
        return ((Boolean) objRunInTransaction).booleanValue();
    }

    public final WorkGenerationalId l() {
        return na.z.a(this.workSpec);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final u getWorkSpec() {
        return this.workSpec;
    }

    public final void o(int stopReason) {
        this.workerJob.cancel(new q0(stopReason));
    }

    public final p<Boolean> q() {
        return x.k(this.workTaskExecutor.a().plus(i2.b((f2) null, 1, (Object) null)), null, new c(null), 2, null);
    }

    public final boolean x(z.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        p(this.workSpecId);
        androidx.p000work.f fVarD = ((z.a.C0058a) result).d();
        Intrinsics.checkNotNullExpressionValue(fVarD, "failure.outputData");
        this.workSpecDao.n(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.A(this.workSpecId, fVarD);
        return false;
    }
}
