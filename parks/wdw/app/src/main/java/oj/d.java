package oj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006 "}, d2 = {"Loj/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lvi/b;", "libraryInterface", "Loj/c;", "dataUploader", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lvi/b;Loj/c;Lkotlinx/coroutines/l0;)V", ResidentOffersDataFactory.EMPTY_STRING, "c", "()V", "g", ResidentOffersDataFactory.EMPTY_STRING, "it", "e", "(Ljava/lang/String;)V", "Lwi/a;", "crashWrapped", "f", "(Lwi/a;)V", "h", "d", "a", "Lvi/b;", "b", "Loj/c;", "Lkotlinx/coroutines/l0;", "Lcj/c;", "Lcj/c;", "logger", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrashEventReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashEventReporter.kt\ncom/contentsquare/android/error/analysis/crash/CrashEventReporter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1855#2,2:84\n1855#2,2:86\n*S KotlinDebug\n*F\n+ 1 CrashEventReporter.kt\ncom/contentsquare/android/error/analysis/crash/CrashEventReporter\n*L\n47#1:84,2\n57#1:86,2\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final oj.c dataUploader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l0 backgroundDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.error.analysis.crash.CrashEventReporter$deletePendingCrashEvents$1", f = "CrashEventReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.c();
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.error.analysis.crash.CrashEventReporter$sendPendingCrashEvents$1", f = "CrashEventReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new c(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.g();
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(vi.b bVar, oj.c cVar, l0 l0Var) {
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        Intrinsics.checkNotNullParameter(cVar, "dataUploader");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.libraryInterface = bVar;
        this.dataUploader = cVar;
        this.backgroundDispatcher = l0Var;
        this.logger = new cj.c("CrashEventReporter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void c() {
        try {
            Iterator<T> it = this.libraryInterface.k().iterator();
            while (it.hasNext()) {
                new File((String) it.next()).delete();
            }
        } catch (IOException e) {
            this.logger.i(e, "Failed to delete crash file");
        }
    }

    private final void e(String it) {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        File file = new File(it);
        byte[] bytes = FilesKt.readBytes(file);
        if (bytes.length == 0) {
            return;
        }
        zi.b configuration = this.libraryInterface.getConfiguration();
        if (this.dataUploader.a(((configuration == null || (projectConfigurationB = configuration.b()) == null) ? null : projectConfigurationB.getEndpoint()) + "/mobile/v1/crashes", bytes, this.libraryInterface.c())) {
            this.libraryInterface.m(bytes);
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void g() {
        try {
            Iterator<T> it = this.libraryInterface.k().iterator();
            while (it.hasNext()) {
                e((String) it.next());
            }
        } catch (IOException e) {
            this.logger.i(e, "Failed to send crash file");
        }
    }

    public final void d() {
        i.d(q0.a(this.backgroundDispatcher), (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
    }

    public final void f(wi.a crashWrapped) {
        Intrinsics.checkNotNullParameter(crashWrapped, "crashWrapped");
        this.libraryInterface.h(crashWrapped);
        this.libraryInterface.b(crashWrapped);
    }

    public final void h() {
        i.d(q0.a(this.backgroundDispatcher), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
    }

    public /* synthetic */ d(vi.b bVar, oj.c cVar, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, cVar, (i & 4) != 0 ? g1.b() : l0Var);
    }
}
