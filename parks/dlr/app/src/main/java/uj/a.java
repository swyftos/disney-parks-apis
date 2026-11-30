package uj;

import ak.g9;
import ak.nc;
import ak.nl;
import ak.qe;
import ak.wd;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.e0;
import com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent;
import dj.c;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Luj/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ nc a;

    /* JADX INFO: renamed from: uj.a$a, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1$onStop$1", f = "TelemetryManager.kt", i = {}, l = {81, 85}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n*L\n80#1:280,2\n*E\n"})
    public static final class C0321a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public Iterator o;
        public int p;
        public final /* synthetic */ nc q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0321a(nc ncVar, Continuation<? super C0321a> continuation) {
            super(2, continuation);
            this.q = ncVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C0321a(this.q, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new C0321a(this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
        
            if (ak.nc.a(r4, r6, r5) == r0) goto L35;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Iterator it;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            try {
                if (i != 0) {
                    if (i == 1) {
                        it = this.o;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    qe qeVar = this.q.c;
                    qeVar.a.h(c.TELEMETRY_IS_REPORT_SENT, true);
                    qeVar.a.k(c.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, System.currentTimeMillis());
                    qeVar.a.k(c.TELEMETRY_CUSTOMER_APP_CODE_VERSION, qeVar.b.getBuildInformation().e());
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                it = this.q.j.iterator();
                while (it.hasNext()) {
                    g9 g9Var = (g9) it.next();
                    this.o = it;
                    this.p = 1;
                    if (g9Var.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (((nl) this.q.c.c.getValue()).b()) {
                    switch (((nl) this.q.c.c.getValue()).a()) {
                        case 1:
                            str = "install";
                            break;
                        case 2:
                            str = "update";
                            break;
                        case 3:
                            str = "fortnightly";
                            break;
                        case 4:
                            str = "forced";
                            break;
                        case 5:
                            str = "config";
                            break;
                        case 6:
                            str = "rejected";
                            break;
                        default:
                            throw null;
                    }
                    nc ncVar = this.q;
                    this.o = null;
                    this.p = 2;
                }
            } catch (Throwable th2) {
                wd.a(this.q.i, "Telemetry onStop life cycle event failed", th2);
            }
            return Unit.INSTANCE;
        }
    }

    public a(nc ncVar) {
        this.a = ncVar;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onCreate(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        try {
            ak.p0 p0Var = this.a.g;
            p0Var.getClass();
            p0Var.a(new AppLifeCycleEvent("start", 1L));
        } catch (Throwable th2) {
            wd.a(this.a.i, "Telemetry onCreate life cycle event failed", th2);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        try {
            nc ncVar = this.a;
            if (ncVar.o) {
                ncVar.o = false;
                return;
            }
            ncVar.b();
            ak.p0 p0Var = this.a.g;
            p0Var.c = ((Number) p0Var.a.invoke()).longValue();
            p0Var.a(new AppLifeCycleEvent("foreground", 1L));
        } catch (Throwable th2) {
            wd.a(this.a.i, "Telemetry onStart life cycle event failed", th2);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        ak.p0 p0Var = this.a.g;
        p0Var.a(new AppLifeCycleEvent("duration", ((Number) p0Var.a.invoke()).longValue() - p0Var.c));
        p0Var.a(new AppLifeCycleEvent("background", 1L));
        nc ncVar = this.a;
        i.d(ncVar.n, (CoroutineContext) null, (r0) null, new C0321a(ncVar, null), 3, (Object) null);
    }
}
