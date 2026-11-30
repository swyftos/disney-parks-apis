package ln0;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import d.e;
import d.x;
import h.i;
import k1.d3;
import k1.k2;
import k1.q0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: renamed from: ol.w, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lln0/i;", C4Constants.LogDomain.DEFAULT, "routeToMaintenanceEvent", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", C4Constants.LogDomain.DEFAULT, "onResult", "d", "(Lln0/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLaunchMaintenanceActivityCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchMaintenanceActivityCompose.kt\ncom/disney/hkdlfulfillment/view/compose/LaunchMaintenanceActivityComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,41:1\n1282#2,6:42\n1282#2,6:49\n1282#2,6:55\n75#3:48\n*S KotlinDebug\n*F\n+ 1 LaunchMaintenanceActivityCompose.kt\ncom/disney/hkdlfulfillment/view/compose/LaunchMaintenanceActivityComposeKt\n*L\n19#1:42,6\n24#1:49,6\n28#1:55,6\n21#1:48\n*E\n"})
public final class C0366w {

    /* JADX INFO: renamed from: ol.w$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1", f = "LaunchMaintenanceActivityCompose.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ i<String> l;
        final /* synthetic */ Context m;
        final /* synthetic */ x<Intent, ActivityResult> n;

        /* JADX INFO: renamed from: ol.w$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class C0142a<T> implements j {
            final /* synthetic */ p0 a;
            final /* synthetic */ Context b;
            final /* synthetic */ x<Intent, ActivityResult> c;

            C0142a(p0 p0Var, Context context, x<Intent, ActivityResult> xVar) {
                this.a = p0Var;
                this.b = context;
                this.c = xVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Object obj;
                Context context = this.b;
                x<Intent, ActivityResult> xVar = this.c;
                try {
                    Result.Companion companion = Result.Companion;
                    Intent intent = new Intent(context, (Class<?>) MaintenanceActivity.class);
                    intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.FULFILLMENT);
                    intent.putExtra(MaintenanceActivity.KEY_TITLE, str);
                    xVar.a(intent);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    th2.toString();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i<String> iVar, Context context, x<Intent, ActivityResult> xVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = iVar;
            this.m = context;
            this.n = xVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, this.n, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<String> iVar = this.l;
                C0142a c0142a = new C0142a(p0Var, this.m, this.n);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVar.collect(c0142a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void d(final i<String> iVar, final Function1<? super ActivityResult, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(iVar, "routeToMaintenanceEvent");
        Composer composerD = composer.D(-1958894186);
        if ((i & 6) == 0) {
            i3 = (composerD.R(iVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ol.t
                        public final Object invoke(Object obj) {
                            return C0366w.e((ActivityResult) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function1 = (Function1) objO;
            }
            if (d.P()) {
                d.Y(-1958894186, i3, -1, "com.disney.hkdlfulfillment.view.compose.LaunchMaintenanceActivityCompose (LaunchMaintenanceActivityCompose.kt:19)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            i iVar2 = new i();
            boolean z = (i3 & 112) == 32;
            Object objO2 = composerD.O();
            if (z || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: ol.u
                    public final Object invoke(Object obj) {
                        return C0366w.f(function1, (ActivityResult) obj);
                    }
                };
                composerD.I(objO2);
            }
            x xVarD = e.d(iVar2, (Function1) objO2, composerD, 0);
            boolean zR = composerD.R(iVar) | composerD.R(context) | composerD.R(xVarD);
            Object objO3 = composerD.O();
            if (zR || objO3 == Composer.a.a()) {
                objO3 = new a(iVar, context, xVarD, null);
                composerD.I(objO3);
            }
            q0.g(iVar, (Function2) objO3, composerD, i3 & 14);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.v
                public final Object invoke(Object obj, Object obj2) {
                    return C0366w.g(iVar, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        function1.invoke(activityResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(i iVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        d(iVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
