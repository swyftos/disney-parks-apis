package yj;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.UIMsg;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.AppBarHandler$prepareAppBar$2", f = "AppBarHandler.kt", i = {0, 0, 1, 1}, l = {44, UIMsg.k_event.V_WM_STREET_JUMP}, m = "invokeSuspend", n = {"uiState", "scrollContainerYBefore", "uiState", "scrollContainerDeltaY"}, s = {"L$0", "F$0", "L$0", "I$0"})
public final class om extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super al.a>, Object> {
    public al.a j;
    public float k;
    public int l;
    public int m;
    public final /* synthetic */ View n;
    public final /* synthetic */ View o;
    public final /* synthetic */ al p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om(View view, View view2, al alVar, Continuation<? super om> continuation) {
        super(2, continuation);
        this.n = view;
        this.o = view2;
        this.p = alVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new om(this.n, this.o, this.p, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        al.a aVar;
        float y;
        int i;
        al.a aVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = new al.a(new WeakReference(this.n), new WeakReference(this.o), this.o.getLayoutParams().height);
            y = this.o.getY();
            al.b(this.p, this.n, true);
            View view = this.n;
            this.j = aVar;
            this.k = y;
            this.m = 1;
            if (cm.a(view, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            y = this.k;
            al.a aVar3 = this.j;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.l;
            aVar2 = this.j;
            ResultKt.throwOnFailure(obj);
        }
        this.o.scrollBy(0, i);
        return aVar2;
        int y2 = (int) (this.o.getY() - y);
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        layoutParams.height = this.o.getHeight() - y2;
        this.o.setLayoutParams(layoutParams);
        View view2 = this.o;
        this.j = aVar;
        this.l = y2;
        this.m = 2;
        if (cm.a(view2, this) != coroutine_suspended) {
            i = y2;
            aVar2 = aVar;
            this.o.scrollBy(0, i);
            return aVar2;
        }
        return coroutine_suspended;
    }
}
