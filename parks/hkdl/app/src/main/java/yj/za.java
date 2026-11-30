package yj;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$scrollView$2$1", f = "ScrollViewCaptureUseCase.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
public final class za extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ mb k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ String p;
    public final /* synthetic */ zd q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(mb mbVar, int i, int i2, int i3, int i4, String str, zd zdVar, Continuation<? super za> continuation) {
        super(1, continuation);
        this.k = mbVar;
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i4;
        this.p = str;
        this.q = zdVar;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new za(this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
    }

    public final Object invoke(Object obj) {
        return create((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mb mbVar = this.k;
            int i2 = this.l + 1;
            int i3 = this.m;
            int i4 = this.n;
            int i5 = this.o;
            String str = this.p;
            zd zdVar = this.q;
            this.j = 1;
            if (mbVar.a(i2, i3, i4, i5, str, zdVar, this) == coroutine_suspended) {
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
}
