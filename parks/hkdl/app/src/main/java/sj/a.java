package sj;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import bj.c;
import com.contentsquare.android.internal.core.telemetry.event.AppLifeCycleEvent;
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
import yj.g9;
import yj.nc;
import yj.nl;
import yj.qe;
import yj.wd;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lsj/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ nc a;

    /* JADX INFO: renamed from: sj.a$a, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.processing.TelemetryManager$lifecycleObserver$1$onStop$1", f = "TelemetryManager.kt", i = {}, l = {81, 85}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager$lifecycleObserver$1$onStop$1\n*L\n80#1:280,2\n*E\n"})
    public static final class C0248a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public Iterator j;
        public int k;
        public final /* synthetic */ nc l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0248a(nc ncVar, Continuation<? super C0248a> continuation) {
            super(2, continuation);
            this.l = ncVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0248a(this.l, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new C0248a(this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
        
            if (yj.nc.a(r4, r6, r5) == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            try {
                if (i != 0) {
                    if (i == 1) {
                        it = this.j;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    qe qeVar = this.l.c;
                    qeVar.a.h(c.TELEMETRY_IS_REPORT_SENT, true);
                    qeVar.a.k(c.TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, System.currentTimeMillis());
                    qeVar.a.k(c.TELEMETRY_CUSTOMER_APP_CODE_VERSION, qeVar.b.getBuildInformation().e());
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                it = this.l.j.iterator();
                while (it.hasNext()) {
                    g9 g9Var = (g9) it.next();
                    this.j = it;
                    this.k = 1;
                    if (g9Var.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (((nl) this.l.c.c.getValue()).b()) {
                    switch (((nl) this.l.c.c.getValue()).a()) {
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
                    nc ncVar = this.l;
                    this.j = null;
                    this.k = 2;
                }
            } catch (Throwable th2) {
                wd.a(this.l.i, "Telemetry onStop life cycle event failed", th2);
            }
            return Unit.INSTANCE;
        }
    }

    public a(nc ncVar) {
        this.a = ncVar;
    }

    public final void onCreate(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        try {
            yj.p0 p0Var = this.a.g;
            p0Var.getClass();
            p0Var.a(new AppLifeCycleEvent("start", 1L));
        } catch (Throwable th2) {
            wd.a(this.a.i, "Telemetry onCreate life cycle event failed", th2);
        }
    }

    public final void onStart(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        try {
            nc ncVar = this.a;
            if (ncVar.o) {
                ncVar.o = false;
                return;
            }
            ncVar.b();
            yj.p0 p0Var = this.a.g;
            p0Var.c = ((Number) p0Var.a.invoke()).longValue();
            p0Var.a(new AppLifeCycleEvent("foreground", 1L));
        } catch (Throwable th2) {
            wd.a(this.a.i, "Telemetry onStart life cycle event failed", th2);
        }
    }

    public final void onStop(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        yj.p0 p0Var = this.a.g;
        p0Var.a(new AppLifeCycleEvent("duration", ((Number) p0Var.a.invoke()).longValue() - p0Var.c));
        p0Var.a(new AppLifeCycleEvent("background", 1L));
        nc ncVar = this.a;
        i.d(ncVar.n, (CoroutineContext) null, (r0) null, new C0248a(ncVar, null), 3, (Object) null);
    }
}
