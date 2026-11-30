package ak;

import android.graphics.Rect;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase$capture$2", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 2}, l = {64, 65, 81}, m = "invokeSuspend", n = {"recyclerView", "snapshotId", "scrollRect", "delayAfterScrollMilliseconds", "numberOfItems", "throwable"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "L$2"})
public final class ya extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public Object o;
    public Object p;
    public String q;
    public Rect r;
    public int s;
    public int t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ ma w;
    public final /* synthetic */ zd x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(ma maVar, zd zdVar, Continuation<? super ya> continuation) {
        super(2, continuation);
        this.w = maVar;
        this.x = zdVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ya yaVar = new ya(this.w, this.x, continuation);
        yaVar.v = obj;
        return yaVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x018c  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a0, code lost:
    
        if (kotlinx.coroutines.s3.a(r17) == r8) goto L50;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.ya.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
