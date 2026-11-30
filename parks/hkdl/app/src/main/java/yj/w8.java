package yj;

import android.graphics.Rect;
import android.graphics.RectF;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2", f = "VerticalComposeLazyUseCase.kt", i = {1}, l = {MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE, UIMsg.MsgDefine.V_WM_LONGLINKNETSTATE}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class w8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public h9 j;
    public Throwable k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ h9 n;
    public final /* synthetic */ si.b o;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2$1$1", f = "VerticalComposeLazyUseCase.kt", i = {0, 0, 0, 0, 0, 1}, l = {MapBundleKey.MapLayerType.EMAP_STREET_POPUP, 41, 48}, m = "invokeSuspend", n = {"itemsToProcess", "pageRect", "itemsCount", "processedItemsCount", "isLastPage", "context"}, s = {"L$0", "L$1", "I$0", "I$1", "Z$0", "L$0"})
    @SourceDebugExtension({"SMAP\nVerticalComposeLazyUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,56:1\n337#2,10:57\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n*L\n36#1:57,10\n*E\n"})
    public static final class a extends SuspendLambda implements Function6<Integer, Integer, List<? extends si.e>, Rect, Boolean, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ int k;
        public /* synthetic */ int l;
        public /* synthetic */ Object m;
        public /* synthetic */ Rect n;
        public /* synthetic */ boolean o;
        public final /* synthetic */ long p;
        public final /* synthetic */ String q;
        public final /* synthetic */ si.b r;
        public final /* synthetic */ h9 s;

        /* JADX INFO: renamed from: yj.w8$a$a, reason: collision with other inner class name */
        public static final class C0326a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ h9 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0326a(h9 h9Var) {
                super(0);
                this.a = h9Var;
            }

            public final Object invoke() {
                this.a.a.a.h(t1.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, String str, si.b bVar, h9 h9Var, Continuation<? super a> continuation) {
            super(6, continuation);
            this.p = j;
            this.q = str;
            this.r = bVar;
            this.s = h9Var;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            a aVar = new a(this.p, this.q, this.r, this.s, (Continuation) obj6);
            aVar.k = iIntValue;
            aVar.l = iIntValue2;
            aVar.m = (List) obj3;
            aVar.n = (Rect) obj4;
            aVar.o = zBooleanValue;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
        
            if (r5.b(r2, r20) == r1) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            List list;
            Rect rect;
            int i2;
            boolean z;
            k7.a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.j;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                i = this.k;
                int i4 = this.l;
                list = (List) this.m;
                rect = this.n;
                boolean z2 = this.o;
                long j = this.p;
                this.m = list;
                this.n = rect;
                this.k = i;
                this.l = i4;
                this.o = z2;
                this.j = 1;
                if (kotlinx.coroutines.z0.c(j, this) != coroutine_suspended) {
                    i2 = i4;
                    z = z2;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                boolean z3 = this.o;
                int i5 = this.l;
                i = this.k;
                rect = this.n;
                list = (List) this.m;
                ResultKt.throwOnFailure(obj);
                z = z3;
                i2 = i5;
            } else if (i3 == 2) {
                aVar = (k7.a) this.m;
                ResultKt.throwOnFailure(obj);
                this.s.a.a.h(new t1.e(aVar.d, aVar.c));
                r5 r5Var = this.s.a;
                this.m = null;
                this.j = 3;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            int i10 = i;
            Rect rect2 = rect;
            List list2 = list;
            String str = this.q;
            si.b bVar = this.r;
            RectF rectF = new RectF(bVar.getScrollableRect());
            Rect rect3 = new Rect();
            rectF.roundOut(rect3);
            k7.a aVar2 = new k7.a(str, bVar, i10, i2, rect3, list2, rect2, z);
            h9 h9Var = this.s;
            i8 i8Var = h9Var.b;
            C0326a c0326a = new C0326a(h9Var);
            this.m = aVar2;
            this.n = null;
            this.j = 2;
            if (i8Var.a(c0326a, this) != coroutine_suspended) {
                aVar = aVar2;
                this.s.a.a.h(new t1.e(aVar.d, aVar.c));
                r5 r5Var2 = this.s.a;
                this.m = null;
                this.j = 3;
            }
            return coroutine_suspended;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(h9 h9Var, si.b bVar, Continuation<? super w8> continuation) {
        super(2, continuation);
        this.n = h9Var;
        this.o = bVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        w8 w8Var = new w8(this.n, this.o, continuation);
        w8Var.m = obj;
        return w8Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        h9 h9Var;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.l;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.k;
                    h9Var = this.j;
                    obj3 = this.m;
                    ResultKt.throwOnFailure(obj);
                }
                h9Var.a.c(th2);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            h9 h9Var2 = this.n;
            si.b bVar = this.o;
            Result.Companion companion = Result.Companion;
            Duration.Companion companion2 = Duration.Companion;
            long duration = DurationKt.toDuration(h9Var2.c.d(bj.c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0), DurationUnit.MILLISECONDS);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(duration, string, bVar, h9Var2, null);
            this.l = 1;
            if (bVar.b(aVar, this) == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        h9 h9Var3 = this.n;
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.m = obj2;
            this.j = h9Var3;
            this.k = th4;
            this.l = 2;
            if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                obj3 = obj2;
                h9Var = h9Var3;
                th2 = th4;
                h9Var.a.c(th2);
                obj2 = obj3;
            }
            return coroutine_suspended;
        }
        return Result.box-impl(obj2);
    }
}
