package ji;

import android.graphics.Rect;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.map.MapBundleKey;
import d3.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import si.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00126\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001a\u001a\u00020\u00132\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$RD\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b%\u0010(R\u001a\u0010+\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lji/b;", "Lsi/c;", "", "containerId", "Landroid/graphics/Rect;", "scrollabeRect", "Ld3/l;", "range", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "x", "y", "", "scrollByAction", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;Ld3/l;Lkotlin/jvm/functions/Function2;)V", "scrollToPos", "", "k", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lkotlin/coroutines/Continuation;", "", "scrollListener", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "b", "Landroid/graphics/Rect;", "c", "()Landroid/graphics/Rect;", "Ld3/l;", d.a, "Lkotlin/jvm/functions/Function2;", "I", "()I", "numberOfPages", "f", "initialOffset", "i", "()F", "currentPos", "j", "maxPos", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String containerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Rect scrollabeRect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final l range;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function2<Float, Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int numberOfPages;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int initialOffset;

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalScroller", f = "VerticalScroller.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {46, UIMsg.MsgDefine.V_WM_BASEINDOORMAPMODE, UIMsg.MsgDefine.V_WM_LONGLINKNETSTATE}, m = "scrollForCapture", n = {"this", "scrollListener", "startingPosition", "pageHeight", "page", "this", "scrollListener", "startingPosition", "pageHeight", "nextPagePosPos", "page", "this", "scrollListener", "startingPosition", "pageHeight", "nextPagePosPos", "page"}, s = {"L$0", "L$1", "F$0", "F$1", "I$0", "L$0", "L$1", "F$0", "F$1", "F$2", "I$0", "L$0", "L$1", "F$0", "F$1", "F$2", "I$0"})
    public static final class a extends ContinuationImpl {
        public b j;
        public Function2 k;
        public float l;
        public float m;
        public float n;
        public int o;
        public /* synthetic */ Object p;
        public int r;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= LinearLayoutManager.INVALID_OFFSET;
            return b.this.e(null, this);
        }
    }

    /* JADX INFO: renamed from: ji.b$b, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalScroller$scrollToAndWait$2", f = "VerticalScroller.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0198b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ float l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0198b(float f, Continuation<? super C0198b> continuation) {
            super(2, continuation);
            this.l = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0198b(this.l, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return b.this.new C0198b(this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0038  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r6)
                goto L25
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
            L1a:
                r5.j = r2
                r3 = 60
                java.lang.Object r6 = kotlinx.coroutines.z0.b(r3, r5)
                if (r6 != r0) goto L25
                return r0
            L25:
                ji.b r6 = ji.b.this
                float r6 = ji.b.h(r6)
                float r1 = r5.l
                float r6 = r6 - r1
                float r6 = java.lang.Math.abs(r6)
                r1 = 1065353216(0x3f800000, float:1.0)
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 >= 0) goto L1a
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ji.b.C0198b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, Rect rect, l lVar, Function2<? super Float, ? super Float, Boolean> function2) {
        Intrinsics.checkNotNullParameter(str, "containerId");
        Intrinsics.checkNotNullParameter(rect, "scrollabeRect");
        Intrinsics.checkNotNullParameter(lVar, "range");
        Intrinsics.checkNotNullParameter(function2, "scrollByAction");
        this.containerId = str;
        this.scrollabeRect = rect;
        this.range = lVar;
        this.scrollByAction = function2;
        this.numberOfPages = (int) Math.ceil((i() + getScrollabeRect().height()) / getScrollabeRect().height());
        this.initialOffset = (int) i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float i() {
        return ((Number) this.range.c().invoke()).floatValue();
    }

    private final float j() {
        return ((Number) this.range.a().invoke()).floatValue();
    }

    private final Object k(float f, Continuation<? super Unit> continuation) {
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, j());
        float fI = fCoerceIn - i();
        if (fI == 0.0f) {
            return Unit.INSTANCE;
        }
        this.scrollByAction.invoke(Boxing.boxFloat(0.0f), Boxing.boxFloat(fI));
        Object objC = m3.c(1000L, new C0198b(fCoerceIn, null), continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // si.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public Rect getScrollabeRect() {
        return this.scrollabeRect;
    }

    @Override // si.c
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getNumberOfPages() {
        return this.numberOfPages;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d7, code lost:
    
        if (r8.invoke(r13, r0) == r1) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d7 -> B:15:0x003b). Please report as a decompilation issue!!! */
    @Override // si.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        float fI;
        b bVar;
        int i;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3;
        float f;
        float f2;
        int i2;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4;
        float f3;
        float f4;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.r;
            if ((i3 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar.r = i3 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = aVar.r;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                fI = i();
                try {
                    float fHeight = getScrollabeRect().height();
                    i = 0;
                    Integer numBoxInt = Boxing.boxInt(0);
                    aVar.j = this;
                    aVar.k = function2;
                    aVar.l = fI;
                    aVar.m = fHeight;
                    aVar.o = 0;
                    aVar.r = 1;
                    if (function2.invoke(numBoxInt, aVar) != coroutine_suspended) {
                        function3 = function2;
                        f = fHeight;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    bVar = this;
                    th = th2;
                    bVar.scrollByAction.invoke(Boxing.boxFloat(0.0f), Boxing.boxFloat(fI - bVar.i()));
                    throw th;
                }
            }
            if (i4 == 1) {
                int i5 = aVar.o;
                f = aVar.m;
                fI = aVar.l;
                Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function5 = aVar.k;
                b bVar2 = aVar.j;
                try {
                    ResultKt.throwOnFailure(obj);
                    function3 = function5;
                    i = i5;
                    this = bVar2;
                } catch (Throwable th3) {
                    th = th3;
                    bVar = bVar2;
                    bVar.scrollByAction.invoke(Boxing.boxFloat(0.0f), Boxing.boxFloat(fI - bVar.i()));
                    throw th;
                }
            } else if (i4 == 2) {
                i2 = aVar.o;
                f2 = aVar.n;
                f4 = aVar.m;
                f3 = aVar.l;
                function4 = aVar.k;
                bVar = aVar.j;
                ResultKt.throwOnFailure(obj);
                Integer numBoxInt2 = Boxing.boxInt(i2);
                aVar.j = bVar;
                aVar.k = function4;
                aVar.l = f3;
                aVar.m = f4;
                aVar.n = f2;
                aVar.o = i2;
                aVar.r = 3;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = aVar.o;
                f2 = aVar.n;
                f4 = aVar.m;
                f3 = aVar.l;
                function4 = aVar.k;
                bVar = aVar.j;
                ResultKt.throwOnFailure(obj);
            }
            function3 = function4;
            int i10 = i2;
            this = bVar;
            if (f2 <= 0.0f) {
                this.scrollByAction.invoke(Boxing.boxFloat(0.0f), Boxing.boxFloat(f3 - this.i()));
                return Unit.INSTANCE;
            }
            f = f4;
            fI = f3;
            i = i10;
            int i11 = i + 1;
            float fMax = Math.max(((this.getNumberOfPages() - 1) - i11) * f, 0.0f);
            aVar.j = this;
            aVar.k = function3;
            aVar.l = fI;
            aVar.m = f;
            aVar.n = fMax;
            aVar.o = i11;
            aVar.r = 2;
            if (this.k(fMax, aVar) != coroutine_suspended) {
                bVar = this;
                i2 = i11;
                f3 = fI;
                f4 = f;
                f2 = fMax;
                function4 = function3;
                Integer numBoxInt3 = Boxing.boxInt(i2);
                aVar.j = bVar;
                aVar.k = function4;
                aVar.l = f3;
                aVar.m = f4;
                aVar.n = f2;
                aVar.o = i2;
                aVar.r = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            fI = f3;
        }
    }

    @Override // si.c
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getInitialOffset() {
        return this.initialOffset;
    }

    @Override // si.c
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getContainerId() {
        return this.containerId;
    }
}
