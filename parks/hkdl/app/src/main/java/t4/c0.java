package t4;

import android.content.Context;
import android.os.Build;
import androidx.concurrent.futures.e;
import androidx.p000work.a0;
import androidx.p000work.n;
import androidx.p000work.o;
import androidx.p000work.z;
import com.baidu.platform.comapi.UIMsg;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.v1;
import ln0.x0;
import na.u;
import pa.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroid/content/Context;", "context", "Lna/u;", "spec", "Landroidx/work/z;", "worker", "Landroidx/work/o;", "foregroundUpdater", "Lpa/b;", "taskExecutor", "", "b", "(Landroid/content/Context;Lna/u;Landroidx/work/z;Landroidx/work/o;Lpa/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class c0 {
    private static final String a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", i = {}, l = {42, UIMsg.MsgDefine.V_WM_BASEINDOORMAPMODE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkForeground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,55:1\n19#2:56\n*S KotlinDebug\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n*L\n49#1:56\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Void>, Object> {
        int j;
        final /* synthetic */ z k;
        final /* synthetic */ u l;
        final /* synthetic */ o m;
        final /* synthetic */ Context n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar, u uVar, o oVar, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = zVar;
            this.l = uVar;
            this.m = oVar;
            this.n = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p<n> foregroundInfoAsync = this.k.getForegroundInfoAsync();
                Intrinsics.checkNotNullExpressionValue(foregroundInfoAsync, "worker.getForegroundInfoAsync()");
                z zVar = this.k;
                this.j = 1;
                obj = x0.d(foregroundInfoAsync, zVar, this);
                if (obj != coroutine_suspended) {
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
            n nVar = (n) obj;
            if (nVar == null) {
                throw new IllegalStateException("Worker was marked important (" + this.l.workerClassName + ") but did not provide ForegroundInfo");
            }
            String str = c0.a;
            u uVar = this.l;
            a0.e().a(str, "Updating notification for " + uVar.workerClassName);
            p<Void> pVarA = this.m.a(this.n, this.k.getId(), nVar);
            Intrinsics.checkNotNullExpressionValue(pVarA, "foregroundUpdater.setFor…orker.id, foregroundInfo)");
            this.j = 2;
            Object objA = e.a(pVarA, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Void> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String strI = a0.i("WorkForegroundRunnable");
        Intrinsics.checkNotNullExpressionValue(strI, "tagWithPrefix(\"WorkForegroundRunnable\")");
        a = strI;
    }

    public static final Object b(Context context, u uVar, z zVar, o oVar, b bVar, Continuation<? super Unit> continuation) {
        if (!uVar.expedited || Build.VERSION.SDK_INT >= 31) {
            return Unit.INSTANCE;
        }
        Executor executorC = bVar.c();
        Intrinsics.checkNotNullExpressionValue(executorC, "taskExecutor.mainThreadExecutor");
        Object objG = i.g(v1.b(executorC), new a(zVar, uVar, oVar, context, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
