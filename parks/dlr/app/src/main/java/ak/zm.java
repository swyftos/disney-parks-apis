package ak;

import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.AppBarHandler$resetAppBar$2", f = "AppBarHandler.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
public final class zm extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ View p;
    public final /* synthetic */ al.a q;
    public final /* synthetic */ al r;
    public final /* synthetic */ View s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(View view, al.a aVar, al alVar, View view2, Continuation<? super zm> continuation) {
        super(2, continuation);
        this.p = view;
        this.q = aVar;
        this.r = alVar;
        this.s = view2;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new zm(this.p, this.q, this.r, this.s, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
            layoutParams.height = this.q.c;
            this.p.setLayoutParams(layoutParams);
            al.b(this.r, this.s, false);
            View view = this.p;
            this.o = 1;
            if (cm.b(view, this) == coroutine_suspended) {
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
