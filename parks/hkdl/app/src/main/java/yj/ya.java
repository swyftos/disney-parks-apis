package yj;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase$capture$2", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 2}, l = {BmTrackAnimation.TRACK_BACKWARD, 65, 81}, m = "invokeSuspend", n = {"recyclerView", "snapshotId", "scrollRect", "delayAfterScrollMilliseconds", "numberOfItems", "throwable"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "L$2"})
public final class ya extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public Object j;
    public Object k;
    public String l;
    public Rect m;
    public int n;
    public int o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ ma r;
    public final /* synthetic */ zd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(ma maVar, zd zdVar, Continuation<? super ya> continuation) {
        super(2, continuation);
        this.r = maVar;
        this.s = zdVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ya yaVar = new ya(this.r, this.s, continuation);
        yaVar.q = obj;
        return yaVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x018a  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019e, code lost:
    
        if (kotlinx.coroutines.s3.a(r17) == r8) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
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
        int i3 = this.p;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    int i4 = this.o;
                    int i5 = this.n;
                    Rect rect2 = this.m;
                    String str2 = this.l;
                    RecyclerView recyclerView2 = (RecyclerView) this.k;
                    zd zdVar2 = (zd) this.j;
                    maVar2 = (ma) this.q;
                    ResultKt.throwOnFailure(obj);
                    i = i5;
                    zdVar = zdVar2;
                    rect = rect2;
                    str = str2;
                    recyclerView = recyclerView2;
                    i2 = i4;
                } else {
                    if (i3 == 2) {
                        maVar3 = (ma) this.q;
                        ResultKt.throwOnFailure(obj);
                        ma.d(maVar3);
                        ma.i.f("end capture");
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        obj3 = obj2;
                        maVar = this.r;
                        th2 = Result.exceptionOrNull-impl(obj3);
                        if (th2 != null) {
                            ma.d(maVar);
                            this.q = obj3;
                            this.j = maVar;
                            this.k = th2;
                            this.l = null;
                            this.m = null;
                            this.p = 3;
                        }
                        return Result.box-impl(obj3);
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) this.k;
                    maVar = (ma) this.j;
                    obj3 = this.q;
                    ResultKt.throwOnFailure(obj);
                }
                maVar.a.c(th2);
                return Result.box-impl(obj3);
            }
            ResultKt.throwOnFailure(obj);
            maVar2 = this.r;
            zd zdVar3 = this.s;
            Result.Companion companion = Result.Companion;
            aj.c cVar = ma.i;
            cVar.f("start capturing");
            maVar2.e = null;
            maVar2.f.clear();
            int iD = maVar2.d.d(bj.c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            View viewA = zdVar3.a();
            RecyclerView recyclerView3 = viewA instanceof RecyclerView ? (RecyclerView) viewA : null;
            if (recyclerView3 == null) {
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                obj3 = obj2;
                maVar = this.r;
                th2 = Result.exceptionOrNull-impl(obj3);
                if (th2 != null) {
                    ma.d(maVar);
                    this.q = obj3;
                    this.j = maVar;
                    this.k = th2;
                    this.l = null;
                    this.m = null;
                    this.p = 3;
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
                    this.q = maVar2;
                    this.j = zdVar3;
                    this.k = recyclerView3;
                    this.l = string;
                    this.m = rect3;
                    this.n = iD;
                    this.o = i10;
                    this.p = 1;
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
            maVar = this.r;
            th2 = Result.exceptionOrNull-impl(obj3);
            if (th2 != null) {
                ma.d(maVar);
                this.q = obj3;
                this.j = maVar;
                this.k = th2;
                this.l = null;
                this.m = null;
                this.p = 3;
            }
            return Result.box-impl(obj3);
            return coroutine_suspended;
            maVar3 = maVar2;
            this.q = maVar3;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.p = 2;
            if (ma.b(maVar3, zdVar, str, recyclerView, rect, i2, i, this) != coroutine_suspended) {
                ma.d(maVar3);
                ma.i.f("end capture");
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                obj3 = obj2;
                maVar = this.r;
                th2 = Result.exceptionOrNull-impl(obj3);
                if (th2 != null) {
                    ma.d(maVar);
                    this.q = obj3;
                    this.j = maVar;
                    this.k = th2;
                    this.l = null;
                    this.m = null;
                    this.p = 3;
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
