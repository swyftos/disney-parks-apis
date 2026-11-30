package ak;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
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
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.AppBarHandler$prepareAppBar$2", f = "AppBarHandler.kt", i = {0, 0, 1, 1}, l = {44, 49}, m = "invokeSuspend", n = {"uiState", "scrollContainerYBefore", "uiState", "scrollContainerDeltaY"}, s = {"L$0", "F$0", "L$0", "I$0"})
public final class om extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super al.a>, Object> {
    public al.a o;
    public float p;
    public int q;
    public int r;
    public final /* synthetic */ View s;
    public final /* synthetic */ View t;
    public final /* synthetic */ al u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om(View view, View view2, al alVar, Continuation<? super om> continuation) {
        super(2, continuation);
        this.s = view;
        this.t = view2;
        this.u = alVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new om(this.s, this.t, this.u, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        al.a aVar;
        float y;
        int i;
        al.a aVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = new al.a(new WeakReference(this.s), new WeakReference(this.t), this.t.getLayoutParams().height);
            y = this.t.getY();
            al.b(this.u, this.s, true);
            View view = this.s;
            this.o = aVar;
            this.p = y;
            this.r = 1;
            if (cm.b(view, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            y = this.p;
            al.a aVar3 = this.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.q;
            aVar2 = this.o;
            ResultKt.throwOnFailure(obj);
        }
        this.t.scrollBy(0, i);
        return aVar2;
        int y2 = (int) (this.t.getY() - y);
        ViewGroup.LayoutParams layoutParams = this.t.getLayoutParams();
        layoutParams.height = this.t.getHeight() - y2;
        this.t.setLayoutParams(layoutParams);
        View view2 = this.t;
        this.o = aVar;
        this.q = y2;
        this.r = 2;
        if (cm.b(view2, this) != coroutine_suspended) {
            i = y2;
            aVar2 = aVar;
            this.t.scrollBy(0, i);
            return aVar2;
        }
        return coroutine_suspended;
    }
}
