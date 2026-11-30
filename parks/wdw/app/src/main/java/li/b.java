package li;

import android.graphics.Rect;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.l;
import kotlin.Metadata;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ui.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00126\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001a\u001a\u00020\u00132\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$RD\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b%\u0010(R\u001a\u0010+\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lli/b;", "Lui/c;", ResidentOffersDataFactory.EMPTY_STRING, "containerId", "Landroid/graphics/Rect;", "scrollabeRect", "Lg3/l;", "range", "Lkotlin/Function2;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ParameterName;", "name", "x", "y", ResidentOffersDataFactory.EMPTY_STRING, "scrollByAction", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;Lg3/l;Lkotlin/jvm/functions/Function2;)V", "scrollToPos", ResidentOffersDataFactory.EMPTY_STRING, "k", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "scrollListener", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "b", "Landroid/graphics/Rect;", "c", "()Landroid/graphics/Rect;", "Lg3/l;", "d", "Lkotlin/jvm/functions/Function2;", "I", "()I", "numberOfPages", "f", "initialOffset", "i", "()F", "currentPos", "j", "maxPos", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String containerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Rect scrollabeRect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l range;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function2<Float, Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int numberOfPages;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int initialOffset;

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalScroller", f = "VerticalScroller.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {46, 50, 51}, m = "scrollForCapture", n = {"this", "scrollListener", "startingPosition", "pageHeight", "page", "this", "scrollListener", "startingPosition", "pageHeight", "nextPagePosPos", "page", "this", "scrollListener", "startingPosition", "pageHeight", "nextPagePosPos", "page"}, s = {"L$0", "L$1", "F$0", "F$1", "I$0", "L$0", "L$1", "F$0", "F$1", "F$2", "I$0", "L$0", "L$1", "F$0", "F$1", "F$2", "I$0"})
    public static final class a extends ContinuationImpl {
        public b o;
        public Function2 p;
        public float q;
        public float r;
        public float s;
        public int t;
        public /* synthetic */ Object u;
        public int w;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return b.this.e(null, this);
        }
    }

    /* JADX INFO: renamed from: li.b$b, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalScroller$scrollToAndWait$2", f = "VerticalScroller.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0254b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ float q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0254b(float f, Continuation<? super C0254b> continuation) {
            super(2, continuation);
            this.q = f;
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0254b(this.q, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return b.this.new C0254b(this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.o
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
                r5.o = r2
                r3 = 60
                java.lang.Object r6 = kotlinx.coroutines.z0.b(r3, r5)
                if (r6 != r0) goto L25
                return r0
            L25:
                li.b r6 = li.b.this
                float r6 = li.b.h(r6)
                float r1 = r5.q
                float r6 = r6 - r1
                float r6 = java.lang.Math.abs(r6)
                r1 = 1065353216(0x3f800000, float:1.0)
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 >= 0) goto L1a
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: li.b.C0254b.invokeSuspend(java.lang.Object):java.lang.Object");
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
        Object objC = m3.c(1000L, new C0254b(fCoerceIn, null), continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // ui.c
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public Rect getScrollabeRect() {
        return this.scrollabeRect;
    }

    @Override // ui.c
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getNumberOfPages() {
        return this.numberOfPages;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d7, code lost:
    
        if (r8.invoke(r13, r0) == r1) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d7 -> B:15:0x003b). Please report as a decompilation issue!!! */
    @Override // ui.c
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: li.b.e(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ui.c
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getInitialOffset() {
        return this.initialOffset;
    }

    @Override // ui.c
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getContainerId() {
        return this.containerId;
    }
}
