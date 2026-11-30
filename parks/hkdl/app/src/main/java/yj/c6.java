package yj;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$generateScreenGraph$2", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class c6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super g>, Object> {
    public final /* synthetic */ r5 j;
    public final /* synthetic */ sg k;
    public final /* synthetic */ m7 l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(r5 r5Var, sg sgVar, m7 m7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.j = r5Var;
        this.k = sgVar;
        this.l = m7Var;
        this.m = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c6(this.j, this.k, this.l, this.m, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        r5 r5Var = this.j;
        j2 j2Var = r5Var.f;
        ViewGroup viewGroupE = r5Var.e();
        if (viewGroupE == null) {
            return null;
        }
        r5 r5Var2 = this.j;
        ci.a[] aVarArr = ((rm) r5Var2.b).f;
        y9 y9Var = r5Var2.e;
        sg sgVar = this.k;
        a0 a0Var = new a0(r5Var2.e(), false);
        r5 r5Var3 = this.j;
        g gVarB = j2Var.b(viewGroupE, aVarArr, y9Var, sgVar, a0Var, new r5.a(r5Var3.k, r5Var3.m), this.l);
        String str = this.m;
        r5 r5Var4 = this.j;
        gVarB.a = str;
        String strH = r5Var4.h();
        Intrinsics.checkNotNullParameter(strH, "<set-?>");
        gVarB.b = strH;
        return gVarB;
    }
}
