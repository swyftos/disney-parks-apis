package d0;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.r1;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import i0.c0;
import i0.s;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.z;

/* JADX INFO: renamed from: z90.f, reason: from toString */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 <2\u00020\u0001:\u00013B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0015JD\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R+\u00102\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u0005R\"\u00107\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00100\"\u0004\b6\u0010\u0005R\u001b\u0010:\u001a\u00020\u00028GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b9\u00100R\u001b\u0010>\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010=R/\u0010D\u001a\u0004\u0018\u00010\u00022\b\u0010,\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010.\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR?\u0010K\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010E2\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010E8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010.\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010N\u001a\u0004\u0018\u00010L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010MR\u0016\u0010P\u001a\u0004\u0018\u00010L8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010MR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028G@@X\u0086\u000e¢\u0006\f\u001a\u0004\b?\u00100\"\u0004\bQ\u0010\u0005R\u0014\u0010S\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006U"}, d2 = {"Lz90/f;", "Ld0/z1;", "", "currentPage", "<init>", "(I)V", "value", "", "name", "", "n", "(ILjava/lang/String;)V", "", "o", "(FLjava/lang/String;)V", "page", "pageOffset", "d", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "w", "()V", "m", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Ld0/q1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "dispatchRawDelta", "(F)F", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/lazy/LazyListState;", "a", "Landroidx/compose/foundation/lazy/LazyListState;", "i", "()Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "<set-?>", "b", "Ln1/b2;", "l", "()I", "v", "_currentPage", "c", "I", "getAfterContentPadding$pager_release", "r", "afterContentPadding", "Ln1/v4;", "k", "pageCount", "e", "h", "()F", "currentPageOffset", "f", "getAnimationTargetPage", "()Ljava/lang/Integer;", "s", "(Ljava/lang/Integer;)V", "animationTargetPage", "Lkotlin/Function0;", "g", "getFlingAnimationTarget$pager_release", "()Lkotlin/jvm/functions/Function0;", "u", "(Lkotlin/jvm/functions/Function0;)V", "flingAnimationTarget", "Li0/s;", "()Li0/s;", "currentPageLayoutInfo", "j", "mostVisiblePageLayoutInfo", "t", "", "isScrollInProgress", "()Z", "pager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PagerState implements z1 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final z<PagerState, ?> i = x1.b.b(d0.l, b.l);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final LazyListState lazyListState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final b2 _currentPage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int afterContentPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final v4 pageCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final v4 currentPageOffset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final b2 animationTargetPage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final b2 flingAnimationTarget;

    /* JADX INFO: renamed from: z90.f$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lx1/d0;", "Lz90/f;", "it", "", "", "a", "(Lx1/d0;Lz90/f;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
    static final class d0 extends Lambda implements Function2<x1.d0, PagerState, List<? extends Object>> {
        public static final d0 l = new d0();

        d0() {
            super(2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(@NotNull x1.d0 d0Var, @NotNull PagerState pagerState) {
            Intrinsics.checkNotNullParameter(d0Var, "$this$listSaver");
            Intrinsics.checkNotNullParameter(pagerState, "it");
            return CollectionsKt.listOf(Integer.valueOf(pagerState.f()));
        }
    }

    /* JADX INFO: renamed from: z90.f$b */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "Lz90/f;", "a", "(Ljava/util/List;)Lz90/f;"}, k = 3, mv = {1, 7, 1})
    static final class b extends Lambda implements Function1<List<? extends Object>, PagerState> {
        public static final b l = new b();

        b() {
            super(1);
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PagerState invoke(@NotNull List<? extends Object> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return new PagerState(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: z90.f$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lz90/f$c;", "", "<init>", "()V", "Lx1/z;", "Lz90/f;", "Saver", "Lx1/z;", "a", "()Lx1/z;", "pager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<PagerState, ?> a() {
            return PagerState.i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: z90.f$d */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.google.accompanist.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 1, 2, 2, 2, 3, 4, 4, 4, 4, 5}, l = {217, 222, 225, 233, PsExtractor.VIDEO_STREAM_MASK, 252}, m = "animateScrollToPage", n = {"this", "page", "pageOffset", "this", "this", "page", "pageOffset", "this", "this", "page", "pageOffset", "currentSize", "this"}, s = {"L$0", "I$0", "F$0", "L$0", "L$0", "I$0", "F$0", "L$0", "L$0", "I$0", "F$0", "I$1", "L$0"})
    static final class d extends ContinuationImpl {
        Object o;
        int p;
        int q;
        float r;
        /* synthetic */ Object s;
        int u;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return PagerState.this.d(0, BitmapDescriptorFactory.HUE_RED, this);
        }
    }

    /* JADX INFO: renamed from: z90.f$e, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.google.accompanist.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class q1 extends SuspendLambda implements Function2<d0.q1, Continuation<? super Unit>, Object> {
        int o;

        q1(Continuation<? super q1> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new q1(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull d0.q1 q1Var, @Nullable Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: z90.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Float;"}, k = 3, mv = {1, 7, 1})
    static final class C0054f extends Lambda implements Function0<Float> {
        C0054f() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            s sVarG = PagerState.this.g();
            return Float.valueOf(sVarG != null ? RangesKt.coerceIn((-sVarG.getOffset()) / sVarG.getSize(), -1.0f, 1.0f) : BitmapDescriptorFactory.HUE_RED);
        }
    }

    /* JADX INFO: renamed from: z90.f$g */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "f", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
    static final class g extends Lambda implements Function0<Integer> {
        g() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(PagerState.this.getLazyListState().getLayoutInfo().c());
        }
    }

    /* JADX INFO: renamed from: z90.f$h */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.google.accompanist.pager.PagerState", f = "PagerState.kt", i = {0, 0, 1}, l = {287, 293}, m = "scrollToPage", n = {"this", "pageOffset", "this"}, s = {"L$0", "F$0", "L$0"})
    static final class h extends ContinuationImpl {
        Object o;
        float p;
        /* synthetic */ Object q;
        int s;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return PagerState.this.p(0, BitmapDescriptorFactory.HUE_RED, this);
        }
    }

    /* JADX INFO: renamed from: z90.f$i, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.google.accompanist.pager.PagerState$scrollToPage$2$1", f = "PagerState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0097i extends SuspendLambda implements Function2<d0.q1, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ s q;
        final /* synthetic */ float r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0097i(s sVar, float f, Continuation<? super C0097i> continuation) {
            super(2, continuation);
            this.q = sVar;
            this.r = f;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C0097i c0097i = new C0097i(this.q, this.r, continuation);
            c0097i.p = obj;
            return c0097i;
        }

        @Nullable
        public final Object invoke(@NotNull d0.q1 q1Var, @Nullable Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((d0.q1) this.p).e(this.q.getSize() * this.r);
            return Unit.INSTANCE;
        }
    }

    public PagerState() {
        this(0, 1, null);
    }

    public static /* synthetic */ Object e(PagerState pagerState, int i2, float f, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        return pagerState.d(i2, f, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s g() {
        Object objPrevious;
        List listH = this.lazyListState.getLayoutInfo().h();
        ListIterator listIterator = listH.listIterator(listH.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            if (((s) objPrevious).getIndex() == f()) {
                return (s) objPrevious;
            }
        }
        objPrevious = null;
        return (s) objPrevious;
    }

    private final int l() {
        return ((Number) this._currentPage.getValue()).intValue();
    }

    private final void n(int value, String name) {
        if (value >= 0) {
            return;
        }
        throw new IllegalArgumentException((name + '[' + value + "] must be >= 0").toString());
    }

    private final void o(float value, String name) {
        if (-1.0f > value || value > 1.0f) {
            throw new IllegalArgumentException((name + " must be >= 0 and <= 1").toString());
        }
    }

    public static /* synthetic */ Object q(PagerState pagerState, int i2, float f, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        return pagerState.p(i2, f, continuation);
    }

    private final void s(Integer num) {
        this.animationTargetPage.setValue(num);
    }

    private final void v(int i2) {
        this._currentPage.setValue(Integer.valueOf(i2));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c1 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x011a A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013f A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167 A[Catch: all -> 0x0038, PHI: r10 r11 r12 r13
  0x0167: PHI (r10v9 'this' z90.f) = (r10v5 'this' z90.f), (r10v12 'this' z90.f) binds: [B:66:0x0164, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r11v17 float) = (r11v11 float), (r11v20 float) binds: [B:66:0x0164, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r12v8 int) = (r12v4 int), (r12v9 int) binds: [B:66:0x0164, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r13v21 int) = (r13v19 int), (r13v23 int) binds: [B:66:0x0164, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x017d A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x018f A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:68:0x0167, B:69:0x0177, B:71:0x017d, B:74:0x018b, B:76:0x018f, B:78:0x0195, B:51:0x00f1, B:52:0x0101, B:54:0x0107, B:58:0x0116, B:60:0x011a, B:63:0x0133, B:65:0x013f, B:29:0x0070, B:42:0x00b5, B:44:0x00c1, B:47:0x00d3, B:32:0x0081, B:34:0x0096, B:36:0x009a, B:39:0x00a1, B:38:0x009e), top: B:87:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:91:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[LOOP:0: B:69:0x0177->B:92:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01aa, code lost:
    
        if (r13.animateScrollToItem(r12, r11, r4) == r0) goto L80;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i2, float f, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        d dVar;
        Throwable th;
        int i3;
        LazyListState lazyListState;
        q1 q1Var;
        int i4;
        float f2;
        LazyListState lazyListState2;
        c0 layoutInfo;
        Iterator it;
        Object next;
        s sVar;
        int size;
        LazyListState lazyListState3;
        int iRoundToInt;
        LazyListState lazyListState4;
        int iRoundToInt2;
        s sVar2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i5 = dVar.u;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dVar.u = i5 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        try {
            switch (dVar2.u) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    n(i2, "page");
                    o(f, "pageOffset");
                    s(Boxing.boxInt(i2));
                    int firstVisibleItemIndex = this.lazyListState.getFirstVisibleItemIndex();
                    if (Math.abs(i2 - firstVisibleItemIndex) > 3) {
                        LazyListState lazyListState5 = this.lazyListState;
                        int i6 = i2 > firstVisibleItemIndex ? i2 - 3 : i2 + 3;
                        dVar2.o = this;
                        dVar2.p = i2;
                        dVar2.r = f;
                        dVar2.u = 1;
                        if (LazyListState.scrollToItem$default(lazyListState5, i6, 0, dVar2, 2, (Object) null) == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    if (Math.abs(f) <= 0.005f) {
                        lazyListState2 = this.lazyListState;
                        dVar2.o = this;
                        dVar2.u = 2;
                        if (LazyListState.animateScrollToItem$default(lazyListState2, i3, 0, dVar2, 2, (Object) null) == coroutine_suspended) {
                        }
                        this.m();
                        return Unit.INSTANCE;
                    }
                    lazyListState = this.lazyListState;
                    q1Var = new q1(null);
                    dVar2.o = this;
                    dVar2.p = i3;
                    dVar2.r = f;
                    dVar2.u = 3;
                    if (z1.a(lazyListState, (r1) null, q1Var, dVar2, 1, (Object) null) == coroutine_suspended) {
                        float f3 = f;
                        i4 = i3;
                        f2 = f3;
                        layoutInfo = this.lazyListState.getLayoutInfo();
                        it = layoutInfo.h().iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            sVar = (s) next;
                            if (sVar != null) {
                                lazyListState4 = this.lazyListState;
                                iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                                dVar2.o = this;
                                dVar2.u = 4;
                                if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                                }
                                this.m();
                                return Unit.INSTANCE;
                            }
                            if (!layoutInfo.h().isEmpty()) {
                                size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                                lazyListState3 = this.lazyListState;
                                iRoundToInt = MathKt.roundToInt(size * f2);
                                dVar2.o = this;
                                dVar2.p = i4;
                                dVar2.r = f2;
                                dVar2.q = size;
                                dVar2.u = 5;
                                if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                    for (Object obj3 : this.lazyListState.getLayoutInfo().h()) {
                                        if (((s) obj3).getIndex() == i4) {
                                            obj2 = obj3;
                                            sVar2 = (s) obj2;
                                            if (sVar2 != null && sVar2.getSize() != size) {
                                                LazyListState lazyListState6 = this.lazyListState;
                                                int iRoundToInt3 = MathKt.roundToInt(sVar2.getSize() * f2);
                                                dVar2.o = this;
                                                dVar2.u = 6;
                                            }
                                            break;
                                        }
                                    }
                                    sVar2 = (s) obj2;
                                    if (sVar2 != null) {
                                        LazyListState lazyListState7 = this.lazyListState;
                                        int iRoundToInt4 = MathKt.roundToInt(sVar2.getSize() * f2);
                                        dVar2.o = this;
                                        dVar2.u = 6;
                                    }
                                    break;
                                }
                            }
                            this.m();
                            return Unit.INSTANCE;
                        } while (((s) next).getIndex() != i4);
                        sVar = (s) next;
                        if (sVar != null) {
                            lazyListState4 = this.lazyListState;
                            iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                            dVar2.o = this;
                            dVar2.u = 4;
                            if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                            }
                            this.m();
                            return Unit.INSTANCE;
                        }
                        if (!layoutInfo.h().isEmpty()) {
                            size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                            lazyListState3 = this.lazyListState;
                            iRoundToInt = MathKt.roundToInt(size * f2);
                            dVar2.o = this;
                            dVar2.p = i4;
                            dVar2.r = f2;
                            dVar2.q = size;
                            dVar2.u = 5;
                            if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                while (r1.hasNext()) {
                                    if (((s) obj3).getIndex() == i4) {
                                        obj2 = obj3;
                                        sVar2 = (s) obj2;
                                        if (sVar2 != null) {
                                            LazyListState lazyListState8 = this.lazyListState;
                                            int iRoundToInt5 = MathKt.roundToInt(sVar2.getSize() * f2);
                                            dVar2.o = this;
                                            dVar2.u = 6;
                                        }
                                        break;
                                    }
                                }
                                sVar2 = (s) obj2;
                                if (sVar2 != null) {
                                    LazyListState lazyListState9 = this.lazyListState;
                                    int iRoundToInt6 = MathKt.roundToInt(sVar2.getSize() * f2);
                                    dVar2.o = this;
                                    dVar2.u = 6;
                                }
                                break;
                            }
                        }
                        this.m();
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 1:
                    f = dVar2.r;
                    i2 = dVar2.p;
                    this = (PagerState) dVar2.o;
                    ResultKt.throwOnFailure(obj);
                    i3 = i2;
                    if (Math.abs(f) <= 0.005f) {
                        lazyListState2 = this.lazyListState;
                        dVar2.o = this;
                        dVar2.u = 2;
                        if (LazyListState.animateScrollToItem$default(lazyListState2, i3, 0, dVar2, 2, (Object) null) == coroutine_suspended) {
                        }
                        this.m();
                        return Unit.INSTANCE;
                    }
                    lazyListState = this.lazyListState;
                    q1Var = new q1(null);
                    dVar2.o = this;
                    dVar2.p = i3;
                    dVar2.r = f;
                    dVar2.u = 3;
                    if (z1.a(lazyListState, (r1) null, q1Var, dVar2, 1, (Object) null) == coroutine_suspended) {
                        float f4 = f;
                        i4 = i3;
                        f2 = f4;
                        layoutInfo = this.lazyListState.getLayoutInfo();
                        it = layoutInfo.h().iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            sVar = (s) next;
                            if (sVar != null) {
                                lazyListState4 = this.lazyListState;
                                iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                                dVar2.o = this;
                                dVar2.u = 4;
                                if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                                }
                                this.m();
                                return Unit.INSTANCE;
                            }
                            if (!layoutInfo.h().isEmpty()) {
                                size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                                lazyListState3 = this.lazyListState;
                                iRoundToInt = MathKt.roundToInt(size * f2);
                                dVar2.o = this;
                                dVar2.p = i4;
                                dVar2.r = f2;
                                dVar2.q = size;
                                dVar2.u = 5;
                                if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                    while (r1.hasNext()) {
                                        if (((s) obj3).getIndex() == i4) {
                                            obj2 = obj3;
                                            sVar2 = (s) obj2;
                                            if (sVar2 != null) {
                                                LazyListState lazyListState10 = this.lazyListState;
                                                int iRoundToInt7 = MathKt.roundToInt(sVar2.getSize() * f2);
                                                dVar2.o = this;
                                                dVar2.u = 6;
                                            }
                                            break;
                                        }
                                    }
                                    sVar2 = (s) obj2;
                                    if (sVar2 != null) {
                                        LazyListState lazyListState11 = this.lazyListState;
                                        int iRoundToInt8 = MathKt.roundToInt(sVar2.getSize() * f2);
                                        dVar2.o = this;
                                        dVar2.u = 6;
                                    }
                                    break;
                                }
                            }
                            this.m();
                            return Unit.INSTANCE;
                        } while (((s) next).getIndex() != i4);
                        sVar = (s) next;
                        if (sVar != null) {
                            lazyListState4 = this.lazyListState;
                            iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                            dVar2.o = this;
                            dVar2.u = 4;
                            if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                            }
                            this.m();
                            return Unit.INSTANCE;
                        }
                        if (!layoutInfo.h().isEmpty()) {
                            size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                            lazyListState3 = this.lazyListState;
                            iRoundToInt = MathKt.roundToInt(size * f2);
                            dVar2.o = this;
                            dVar2.p = i4;
                            dVar2.r = f2;
                            dVar2.q = size;
                            dVar2.u = 5;
                            if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                while (r1.hasNext()) {
                                    if (((s) obj3).getIndex() == i4) {
                                        obj2 = obj3;
                                        sVar2 = (s) obj2;
                                        if (sVar2 != null) {
                                            LazyListState lazyListState12 = this.lazyListState;
                                            int iRoundToInt9 = MathKt.roundToInt(sVar2.getSize() * f2);
                                            dVar2.o = this;
                                            dVar2.u = 6;
                                        }
                                        break;
                                    }
                                }
                                sVar2 = (s) obj2;
                                if (sVar2 != null) {
                                    LazyListState lazyListState13 = this.lazyListState;
                                    int iRoundToInt10 = MathKt.roundToInt(sVar2.getSize() * f2);
                                    dVar2.o = this;
                                    dVar2.u = 6;
                                }
                                break;
                            }
                        }
                        this.m();
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 2:
                case 4:
                case 6:
                    this = (PagerState) dVar2.o;
                    ResultKt.throwOnFailure(obj);
                    this.m();
                    return Unit.INSTANCE;
                case 3:
                    float f5 = dVar2.r;
                    int i7 = dVar2.p;
                    PagerState pagerState = (PagerState) dVar2.o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        f2 = f5;
                        this = pagerState;
                        i4 = i7;
                        layoutInfo = this.lazyListState.getLayoutInfo();
                        it = layoutInfo.h().iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            sVar = (s) next;
                            if (sVar != null) {
                                lazyListState4 = this.lazyListState;
                                iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                                dVar2.o = this;
                                dVar2.u = 4;
                                if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.m();
                                return Unit.INSTANCE;
                            }
                            if (!layoutInfo.h().isEmpty()) {
                                size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                                lazyListState3 = this.lazyListState;
                                iRoundToInt = MathKt.roundToInt(size * f2);
                                dVar2.o = this;
                                dVar2.p = i4;
                                dVar2.r = f2;
                                dVar2.q = size;
                                dVar2.u = 5;
                                if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                    while (r1.hasNext()) {
                                        if (((s) obj3).getIndex() == i4) {
                                            obj2 = obj3;
                                            sVar2 = (s) obj2;
                                            if (sVar2 != null) {
                                                LazyListState lazyListState14 = this.lazyListState;
                                                int iRoundToInt11 = MathKt.roundToInt(sVar2.getSize() * f2);
                                                dVar2.o = this;
                                                dVar2.u = 6;
                                            }
                                            break;
                                        }
                                    }
                                    sVar2 = (s) obj2;
                                    if (sVar2 != null) {
                                        LazyListState lazyListState15 = this.lazyListState;
                                        int iRoundToInt12 = MathKt.roundToInt(sVar2.getSize() * f2);
                                        dVar2.o = this;
                                        dVar2.u = 6;
                                    }
                                    break;
                                }
                                return coroutine_suspended;
                            }
                            this.m();
                            return Unit.INSTANCE;
                        } while (((s) next).getIndex() != i4);
                        sVar = (s) next;
                        if (sVar != null) {
                            lazyListState4 = this.lazyListState;
                            iRoundToInt2 = MathKt.roundToInt(sVar.getSize() * f2);
                            dVar2.o = this;
                            dVar2.u = 4;
                            if (lazyListState4.animateScrollToItem(i4, iRoundToInt2, dVar2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.m();
                            return Unit.INSTANCE;
                        }
                        if (!layoutInfo.h().isEmpty()) {
                            size = ((s) CollectionsKt.first(layoutInfo.h())).getSize();
                            lazyListState3 = this.lazyListState;
                            iRoundToInt = MathKt.roundToInt(size * f2);
                            dVar2.o = this;
                            dVar2.p = i4;
                            dVar2.r = f2;
                            dVar2.q = size;
                            dVar2.u = 5;
                            if (lazyListState3.animateScrollToItem(i4, iRoundToInt, dVar2) == coroutine_suspended) {
                                while (r1.hasNext()) {
                                    if (((s) obj3).getIndex() == i4) {
                                        obj2 = obj3;
                                        sVar2 = (s) obj2;
                                        if (sVar2 != null) {
                                            LazyListState lazyListState16 = this.lazyListState;
                                            int iRoundToInt13 = MathKt.roundToInt(sVar2.getSize() * f2);
                                            dVar2.o = this;
                                            dVar2.u = 6;
                                        }
                                        break;
                                    }
                                }
                                sVar2 = (s) obj2;
                                if (sVar2 != null) {
                                    LazyListState lazyListState17 = this.lazyListState;
                                    int iRoundToInt14 = MathKt.roundToInt(sVar2.getSize() * f2);
                                    dVar2.o = this;
                                    dVar2.u = 6;
                                }
                                break;
                            }
                            return coroutine_suspended;
                        }
                        this.m();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        this = pagerState;
                        this.m();
                        throw th;
                    }
                case 5:
                    int i8 = dVar2.q;
                    f2 = dVar2.r;
                    i4 = dVar2.p;
                    PagerState pagerState2 = (PagerState) dVar2.o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        size = i8;
                        this = pagerState2;
                        while (r1.hasNext()) {
                            if (((s) obj3).getIndex() == i4) {
                                obj2 = obj3;
                                sVar2 = (s) obj2;
                                if (sVar2 != null) {
                                    LazyListState lazyListState18 = this.lazyListState;
                                    int iRoundToInt15 = MathKt.roundToInt(sVar2.getSize() * f2);
                                    dVar2.o = this;
                                    dVar2.u = 6;
                                    break;
                                }
                                this.m();
                                return Unit.INSTANCE;
                            }
                        }
                        sVar2 = (s) obj2;
                        if (sVar2 != null) {
                            LazyListState lazyListState19 = this.lazyListState;
                            int iRoundToInt16 = MathKt.roundToInt(sVar2.getSize() * f2);
                            dVar2.o = this;
                            dVar2.u = 6;
                            break;
                        }
                        this.m();
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        this = pagerState2;
                        this.m();
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public float dispatchRawDelta(float delta) {
        return this.lazyListState.dispatchRawDelta(delta);
    }

    public final int f() {
        return l();
    }

    public final float h() {
        return ((Number) this.currentPageOffset.getValue()).floatValue();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final LazyListState getLazyListState() {
        return this.lazyListState;
    }

    public boolean isScrollInProgress() {
        return this.lazyListState.isScrollInProgress();
    }

    @Nullable
    public final s j() {
        Object obj;
        c0 layoutInfo = this.lazyListState.getLayoutInfo();
        Iterator it = layoutInfo.h().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                s sVar = (s) next;
                int iMin = Math.min(sVar.getOffset() + sVar.getSize(), layoutInfo.e() - this.afterContentPadding) - Math.max(sVar.getOffset(), 0);
                do {
                    Object next2 = it.next();
                    s sVar2 = (s) next2;
                    int iMin2 = Math.min(sVar2.getOffset() + sVar2.getSize(), layoutInfo.e() - this.afterContentPadding) - Math.max(sVar2.getOffset(), 0);
                    if (iMin < iMin2) {
                        next = next2;
                        iMin = iMin2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (s) obj;
    }

    public final int k() {
        return ((Number) this.pageCount.getValue()).intValue();
    }

    public final void m() {
        s(null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object p(int i2, float f, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        h hVar;
        Throwable th;
        PagerState pagerState;
        s sVarG;
        PagerState pagerState2;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i3 = hVar.s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hVar.s = i3 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        h hVar2 = hVar;
        Object obj = hVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = hVar2.s;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    n(i2, "page");
                    o(f, "pageOffset");
                    s(Boxing.boxInt(i2));
                    LazyListState lazyListState = this.lazyListState;
                    hVar2.o = this;
                    hVar2.p = f;
                    hVar2.s = 1;
                    if (LazyListState.scrollToItem$default(lazyListState, i2, 0, hVar2, 2, (Object) null) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i4 == 1) {
                    f = hVar2.p;
                    this = (PagerState) hVar2.o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pagerState2 = (PagerState) hVar2.o;
                    ResultKt.throwOnFailure(obj);
                }
                pagerState = pagerState2;
                pagerState.m();
                return Unit.INSTANCE;
                pagerState.w();
                if (Math.abs(f) > 1.0E-4f && (sVarG = pagerState.g()) != null) {
                    C0097i c0097i = new C0097i(sVarG, f, null);
                    hVar2.o = pagerState;
                    hVar2.s = 2;
                    if (z1.a(pagerState, (r1) null, c0097i, hVar2, 1, (Object) null) != coroutine_suspended) {
                        pagerState2 = pagerState;
                        pagerState = pagerState2;
                    }
                    return coroutine_suspended;
                }
                pagerState.m();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                this = pagerState;
                this.m();
                throw th;
            }
            pagerState = this;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void r(int i2) {
        this.afterContentPadding = i2;
    }

    @Nullable
    public Object scroll(@NotNull r1 r1Var, @NotNull Function2<? super d0.q1, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.lazyListState.scroll(r1Var, function2, continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final void t(int i2) {
        if (i2 != l()) {
            v(i2);
        }
    }

    @NotNull
    public String toString() {
        return "PagerState(pageCount=" + k() + ", currentPage=" + f() + ", currentPageOffset=" + h() + ')';
    }

    public final void u(@Nullable Function0<Integer> function0) {
        this.flingAnimationTarget.setValue(function0);
    }

    public final void w() {
        s sVarJ = j();
        if (sVarJ != null) {
            t(sVarJ.getIndex());
        }
    }

    public PagerState(int i2) {
        this.lazyListState = new LazyListState(i2, 0, 2, (DefaultConstructorMarker) null);
        this._currentPage = j4.i(Integer.valueOf(i2), (i4) null, 2, (Object) null);
        this.pageCount = j4.d(new g());
        this.currentPageOffset = j4.d(new C0054f());
        this.animationTargetPage = j4.i((Object) null, (i4) null, 2, (Object) null);
        this.flingAnimationTarget = j4.i((Object) null, (i4) null, 2, (Object) null);
    }

    public /* synthetic */ PagerState(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2);
    }
}
