package ak;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$scrollView$2$1", f = "ScrollViewCaptureUseCase.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
public final class za extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ mb p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ String u;
    public final /* synthetic */ zd v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(mb mbVar, int i, int i2, int i3, int i4, String str, zd zdVar, Continuation<? super za> continuation) {
        super(1, continuation);
        this.p = mbVar;
        this.q = i;
        this.r = i2;
        this.s = i3;
        this.t = i4;
        this.u = str;
        this.v = zdVar;
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new za(this.p, this.q, this.r, this.s, this.t, this.u, this.v, continuation);
    }

    public final Object invoke(Object obj) {
        return create((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mb mbVar = this.p;
            int i2 = this.q + 1;
            int i3 = this.r;
            int i4 = this.s;
            int i5 = this.t;
            String str = this.u;
            zd zdVar = this.v;
            this.o = 1;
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
