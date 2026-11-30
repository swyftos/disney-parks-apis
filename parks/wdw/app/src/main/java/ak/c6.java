package ak;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$generateScreenGraph$2", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class c6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super g>, Object> {
    public final /* synthetic */ r5 o;
    public final /* synthetic */ sg p;
    public final /* synthetic */ m7 q;
    public final /* synthetic */ String r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(r5 r5Var, sg sgVar, m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.o = r5Var;
        this.p = sgVar;
        this.q = m7Var;
        this.r = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new c6(this.o, this.p, this.q, this.r, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        r5 r5Var = this.o;
        j2 j2Var = r5Var.f;
        ViewGroup viewGroupE = r5Var.e();
        if (viewGroupE == null) {
            return null;
        }
        r5 r5Var2 = this.o;
        ei.a[] aVarArr = ((rm) r5Var2.b).f;
        y9 y9Var = r5Var2.e;
        sg sgVar = this.p;
        a0 a0Var = new a0(r5Var2.e(), false);
        r5 r5Var3 = this.o;
        g gVarA = j2Var.a(viewGroupE, aVarArr, y9Var, sgVar, a0Var, new r5.a(r5Var3.k, r5Var3.m), this.q);
        String str = this.r;
        r5 r5Var4 = this.o;
        gVarA.a = str;
        String strH = r5Var4.h();
        Intrinsics.checkNotNullParameter(strH, "<set-?>");
        gVarA.b = strH;
        return gVarA;
    }
}
