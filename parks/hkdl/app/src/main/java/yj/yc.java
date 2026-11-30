package yj;

import com.contentsquare.android.internal.core.logmonitor.processing.LogMessage;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class yc {
    public final zi.a a;
    public final kd b;
    public final kotlinx.coroutines.p0 c;
    public final aj.c d;
    public final AtomicInteger e;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.logmonitor.processing.LogProcessor$storeLog$1", f = "LogProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LogMessage k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LogMessage logMessage, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = logMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return yc.this.new a(this.k, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return yc.this.new a(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            kd kdVar = yc.this.b;
            LogMessage logMessage = this.k;
            kdVar.getClass();
            Intrinsics.checkNotNullParameter(logMessage, "logMessage");
            try {
                StringBuilder sb = new StringBuilder();
                Json.Default r3 = Json.Default;
                r3.getSerializersModule();
                sb.append(StringsKt.replace$default(r3.encodeToString(LogMessage.Companion.serializer(), logMessage), "\n", "", false, 4, (Object) null));
                sb.append('\n');
                String string = sb.toString();
                ej.h hVar = kdVar.b;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(kdVar.a.getFilesDir().getAbsolutePath());
                String str = File.separator;
                sb2.append(str);
                sb2.append("cs");
                sb2.append(str);
                sb2.append(kdVar.d);
                hVar.o(sb2.toString());
                kdVar.b.t(kdVar.e, string, true);
                kdVar.c.f("Store log on disk. : " + string);
            } catch (Throwable th2) {
                kdVar.c.h("Failed to save log to file at path: " + kdVar.e + " | error message: " + th2.getMessage());
            }
            if (yc.this.e.incrementAndGet() >= 5) {
                yc ycVar = yc.this;
                ycVar.getClass();
                if (xi.c.a(ni.a.INSTANCE.a(), "log_monitoring")) {
                    kotlinx.coroutines.i.d(ycVar.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ic(ycVar, null), 3, (Object) null);
                }
            }
            kd kdVar2 = yc.this.b;
            kdVar2.getClass();
            long j = 0;
            try {
                if (kdVar2.b.e(kdVar2.e).exists()) {
                    j = kdVar2.b.j(kdVar2.e);
                }
            } catch (Throwable th3) {
                kdVar2.c.h("Failed to get lof file physical size: " + th3.getMessage());
            }
            if (j > 1048576) {
                yc.this.d.f("The log file storage has reached max size limit. Clear all logs.");
                yc.this.b.a();
            }
            return Unit.INSTANCE;
        }
    }

    @JvmOverloads
    public yc(zi.a aVar, kd kdVar) {
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(kdVar, "logStorage");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(kotlinx.coroutines.v1.c(executorServiceNewSingleThreadExecutor));
        androidx.lifecycle.e0 e0VarA = androidx.lifecycle.x0.i.a();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(kdVar, "logStorage");
        Intrinsics.checkNotNullParameter(p0VarA, "coroutineScope");
        Intrinsics.checkNotNullParameter(e0VarA, "lifeCycleOwner");
        this.a = aVar;
        this.b = kdVar;
        this.c = p0VarA;
        this.d = new aj.c("LogProcessor");
        this.e = new AtomicInteger(0);
        e0VarA.getLifecycle().a(new qj.a(this));
    }

    public final void a(LogMessage logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        if (xi.c.a(ni.a.INSTANCE.a(), "log_monitoring")) {
            kotlinx.coroutines.i.d(this.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(logMessage, null), 3, (Object) null);
        }
    }
}
