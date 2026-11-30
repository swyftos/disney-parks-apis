package com.disney.wdpro.ma.orion.ui.common.compose.helper;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.e0;
import androidx.lifecycle.o;
import androidx.lifecycle.u;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\n\u001a3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "R", "Lzm0/i;", "initial", "Lkotlin/coroutines/CoroutineContext;", "context", "Ln1/v4;", "collectAsStateLifecycleAware", "(Lzm0/i;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Ln1/m;II)Ln1/v4;", "Lkotlinx/coroutines/flow/StateFlow;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Ln1/m;II)Ln1/v4;", "flow", "Landroidx/lifecycle/e0;", "lifecycleOwner", "rememberFlow", "(Lzm0/i;Landroidx/lifecycle/e0;Ln1/m;II)Lzm0/i;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/disney/wdpro/ma/orion/ui/common/compose/helper/ExtensionsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,54:1\n75#2:55\n1282#3,6:56\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/disney/wdpro/ma/orion/ui/common/compose/helper/ExtensionsKt\n*L\n48#1:55\n50#1:56,6\n*E\n"})
public final class ExtensionsKt {
    @NotNull
    public static final <T extends R, R> v4<R> collectAsStateLifecycleAware(@NotNull i<? extends T> iVar, R r, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if ((i2 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (w.P()) {
            w.Y(-2102842692, i, -1, "com.disney.wdpro.ma.orion.ui.common.compose.helper.collectAsStateLifecycleAware (Extensions.kt:33)");
        }
        v4<R> v4VarB = j4.b(rememberFlow(iVar, null, mVar, i & 14, 2), r, coroutineContext2, mVar, (((i >> 3) & 8) << 3) | (i & 112) | (i & 896), 0);
        if (w.P()) {
            w.X();
        }
        return v4VarB;
    }

    @NotNull
    public static final <T> i<T> rememberFlow(@NotNull i<? extends T> iVar, @Nullable e0 e0Var, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(iVar, "flow");
        if ((i2 & 2) != 0) {
            e0Var = (e0) mVar.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        }
        if (w.P()) {
            w.Y(-1288161243, i, -1, "com.disney.wdpro.ma.orion.ui.common.compose.helper.rememberFlow (Extensions.kt:48)");
        }
        boolean zChanged = mVar.changed(iVar) | mVar.changed(e0Var);
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            objN = o.a(iVar, e0Var.getLifecycle(), u.b.STARTED);
            mVar.G(objN);
        }
        i<T> iVar2 = (i) objN;
        if (w.P()) {
            w.X();
        }
        return iVar2;
    }

    @NotNull
    public static final <T> v4<T> collectAsStateLifecycleAware(@NotNull StateFlow<? extends T> stateFlow, @Nullable CoroutineContext coroutineContext, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(stateFlow, "<this>");
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (w.P()) {
            w.Y(-1588941129, i, -1, "com.disney.wdpro.ma.orion.ui.common.compose.helper.collectAsStateLifecycleAware (Extensions.kt:42)");
        }
        v4<T> v4VarCollectAsStateLifecycleAware = collectAsStateLifecycleAware(stateFlow, stateFlow.getValue(), coroutineContext2, mVar, (i & 14) | ((i << 3) & 896), 0);
        if (w.P()) {
            w.X();
        }
        return v4VarCollectAsStateLifecycleAware;
    }
}
