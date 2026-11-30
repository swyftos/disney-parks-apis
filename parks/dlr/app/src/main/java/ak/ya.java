package ak;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Object obj3;
        ma maVar;
        Throwable th2;
        ma maVar2;
        zd zdVar;
        String str;
        Rect rect;
        int i;
        int i2;
        RecyclerView recyclerView;
        ma maVar3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.u;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    int i4 = this.t;
                    int i5 = this.s;
                    Rect rect2 = this.r;
                    String str2 = this.q;
                    RecyclerView recyclerView2 = (RecyclerView) this.p;
                    zd zdVar2 = (zd) this.o;
                    maVar2 = (ma) this.v;
                    ResultKt.throwOnFailure(obj);
                    i = i5;
                    zdVar = zdVar2;
                    rect = rect2;
                    str = str2;
                    recyclerView = recyclerView2;
                    i2 = i4;
                } else {
                    if (i3 == 2) {
                        maVar3 = (ma) this.v;
                        ResultKt.throwOnFailure(obj);
                        ma.d(maVar3);
                        ma.i.f("end capture");
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        obj3 = obj2;
                        maVar = this.w;
                        th2 = Result.exceptionOrNull-impl(obj3);
                        if (th2 != null) {
                            ma.d(maVar);
                            this.v = obj3;
                            this.o = maVar;
                            this.p = th2;
                            this.q = null;
                            this.r = null;
                            this.u = 3;
                        }
                        return Result.box-impl(obj3);
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) this.p;
                    maVar = (ma) this.o;
                    obj3 = this.v;
                    ResultKt.throwOnFailure(obj);
                }
                maVar.a.d(th2);
                return Result.box-impl(obj3);
            }
            ResultKt.throwOnFailure(obj);
            maVar2 = this.w;
            zd zdVar3 = this.x;
            Result.Companion companion = Result.Companion;
            cj.c cVar = ma.i;
            cVar.f("start capturing");
            maVar2.e = null;
            maVar2.f.clear();
            int iD = maVar2.d.d(dj.c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            View viewA = zdVar3.a();
            RecyclerView recyclerView3 = viewA instanceof RecyclerView ? (RecyclerView) viewA : null;
            if (recyclerView3 == null) {
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                obj3 = obj2;
                maVar = this.w;
                th2 = Result.exceptionOrNull-impl(obj3);
                if (th2 != null) {
                    ma.d(maVar);
                    this.v = obj3;
                    this.o = maVar;
                    this.p = th2;
                    this.q = null;
                    this.r = null;
                    this.u = 3;
                }
                return Result.box-impl(obj3);
            }
            Rect rect3 = new Rect();
            recyclerView3.getGlobalVisibleRect(rect3);
            rect3.top = Math.min(rect3.top + recyclerView3.getPaddingTop(), rect3.bottom);
            rect3.bottom = Math.max(rect3.bottom - recyclerView3.getPaddingBottom(), rect3.top);
            cVar.f("container height: " + recyclerView3.getHeight() + ", inner without padding: " + rect3.height());
            if (rect3.height() > 0) {
                int iA = ma.a(recyclerView3);
                int i10 = iA + 1;
                cVar.f("targetScrollPosition: " + iA + ", numberOfItems: " + i10);
                if (iA >= 0) {
                    CollectionsKt.addAll(maVar2.f, new IntRange(0, iA));
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    WeakReference weakReference = new WeakReference(recyclerView3);
                    RecyclerView.q layoutManager = recyclerView3.getLayoutManager();
                    maVar2.e = new af.a(weakReference, layoutManager != null ? layoutManager.onSaveInstanceState() : null);
                    af afVar = maVar2.b;
                    this.v = maVar2;
                    this.o = zdVar3;
                    this.p = recyclerView3;
                    this.q = string;
                    this.r = rect3;
                    this.s = iD;
                    this.t = i10;
                    this.u = 1;
                    if (afVar.b(recyclerView3, iD, this) != coroutine_suspended) {
                        zdVar = zdVar3;
                        str = string;
                        rect = rect3;
                        i = iD;
                        i2 = i10;
                        recyclerView = recyclerView3;
                    }
                }
            }
            ma.i.f("end capture");
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            obj3 = obj2;
            maVar = this.w;
            th2 = Result.exceptionOrNull-impl(obj3);
            if (th2 != null) {
                ma.d(maVar);
                this.v = obj3;
                this.o = maVar;
                this.p = th2;
                this.q = null;
                this.r = null;
                this.u = 3;
            }
            return Result.box-impl(obj3);
            return coroutine_suspended;
            maVar3 = maVar2;
            this.v = maVar3;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.u = 2;
            if (ma.b(maVar3, zdVar, str, recyclerView, rect, i2, i, this) != coroutine_suspended) {
                ma.d(maVar3);
                ma.i.f("end capture");
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                obj3 = obj2;
                maVar = this.w;
                th2 = Result.exceptionOrNull-impl(obj3);
                if (th2 != null) {
                    ma.d(maVar);
                    this.v = obj3;
                    this.o = maVar;
                    this.p = th2;
                    this.q = null;
                    this.r = null;
                    this.u = 3;
                }
                return Result.box-impl(obj3);
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return coroutine_suspended;
    }
}
