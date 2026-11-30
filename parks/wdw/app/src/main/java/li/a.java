package li;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001EBz\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u00126\u0010\r\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001d\u001a\u00020\u00172\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0002¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ¢\u0001\u0010*\u001a\u00020\u00172\u008c\u0001\u0010)\u001a\u0087\u0001\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\"¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170'\u0012\u0006\u0012\u0004\u0018\u00010(0\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000301H\u0002¢\u0006\u0004\b2\u00103J?\u00107\u001a\u00020\u00032\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003012\u0006\u00106\u001a\u00020\u0003H\u0002¢\u0006\u0004\b7\u00108J5\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00032\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00100\"2\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010=J¢\u0001\u0010>\u001a\u00020\u00172\u008c\u0001\u0010)\u001a\u0087\u0001\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\"¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170'\u0012\u0006\u0012\u0004\u0018\u00010(0\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b>\u0010+J\u001b\u0010@\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u0003H\u0087@ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u001b\u0010C\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\nH\u0087@ø\u0001\u0000¢\u0006\u0004\bC\u0010DR/\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FRD\u0010\r\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010GR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bE\u0010LR\u0017\u0010\u0013\u001a\u00020\u00128\u0007¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\\0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010F\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006_"}, d2 = {"Lli/a;", "Lui/b;", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ParameterName;", "name", "index", ResidentOffersDataFactory.EMPTY_STRING, "scrollToIndex", "Lkotlin/Function2;", ResidentOffersDataFactory.EMPTY_STRING, "x", "y", "scrollByAction", "Lg3/l;", "scrollRange", "Landroid/graphics/Rect;", "scrollableRect", "Lfi/d;", "container", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lg3/l;Landroid/graphics/Rect;Lfi/d;)V", "containerHeight", ResidentOffersDataFactory.EMPTY_STRING, "p", "(I)V", "Lli/a$a;", "Lkotlin/ExtensionFunctionType;", "body", "t", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function6;", "itemCount", "processedItemCount", ResidentOffersDataFactory.EMPTY_STRING, "Lui/e;", "itemsToProcess", "pageRect", "isLastPage", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "scrollerCallback", "q", "(Lkotlin/jvm/functions/Function6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()Ljava/util/List;", "node", "o", "(Lfi/d;)Z", ResidentOffersDataFactory.EMPTY_STRING, "k", "()Ljava/util/Map;", "previousItemTops", "currentItemTops", "default", "n", "(Ljava/util/Map;Ljava/util/Map;I)I", "scrollContainerRect", "scrolledBy", "itemRectangles", "m", "(Landroid/graphics/Rect;ILjava/util/List;Z)Landroid/graphics/Rect;", "b", "targetIndex", "s", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollByPx", "r", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "c", "Lg3/l;", "d", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "e", "Lfi/d;", "getContainer", "()Lfi/d;", "Lcj/c;", "f", "Lcj/c;", "logger", "Lgi/a;", "g", "Lgi/a;", "viewNodeProcessor", "h", "Lli/a$a;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, "i", "emptyBitmapProvider", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVerticalLazyScroller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalLazyScroller.kt\ncom/contentsquare/android/compose/analytics/scroller/verticalscroller/VerticalLazyScroller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n766#2:266\n857#2,2:267\n1549#2:269\n1620#2,3:270\n1549#2:273\n1620#2,3:274\n1569#2,11:278\n1864#2,2:289\n1866#2:292\n1580#2:293\n1559#2:294\n1590#2,4:295\n1#3:277\n1#3:291\n*S KotlinDebug\n*F\n+ 1 VerticalLazyScroller.kt\ncom/contentsquare/android/compose/analytics/scroller/verticalscroller/VerticalLazyScroller\n*L\n91#1:266\n91#1:267,2\n94#1:269\n94#1:270,3\n95#1:273\n95#1:274,3\n139#1:278,11\n139#1:289,2\n139#1:292\n139#1:293\n158#1:294\n158#1:295,4\n139#1:291\n*E\n"})
public final class a implements ui.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function1<Integer, Boolean> scrollToIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function2<Float, Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l scrollRange;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Rect scrollableRect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final h2.d container;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final gi.a viewNodeProcessor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private C0253a state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Function1<Rect, String> emptyBitmapProvider;

    /* JADX INFO: renamed from: li.a$a, reason: collision with other inner class name */
    public static final class C0253a {
        public final int a;
        public final int b;
        public final int c;
        public final float d;
        public final int e;

        @NotNull
        public final Map<Integer, Integer> f;

        public C0253a() {
            this(0, 0, 0, 0.0f, 63);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0253a)) {
                return false;
            }
            C0253a c0253a = (C0253a) obj;
            return this.a == c0253a.a && this.b == c0253a.b && this.c == c0253a.c && Float.compare(this.d, c0253a.d) == 0 && this.e == c0253a.e && Intrinsics.areEqual(this.f, c0253a.f);
        }

        public final int hashCode() {
            return this.f.hashCode() + ((Integer.hashCode(this.e) + ((Float.hashCode(this.d) + ((Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "ScrollState(containerHeight=" + this.a + ", finalItemIndex=" + this.b + ", initialPositionItemIndex=" + this.c + ", initialPositionItemOffset=" + this.d + ", lastProcessedItemIndex=" + this.e + ", previousItemTops=" + this.f + ')';
        }

        public C0253a(int i, int i2, int i3, float f, int i4, Map<Integer, Integer> map) {
            Intrinsics.checkNotNullParameter(map, "previousItemTops");
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = f;
            this.e = i4;
            this.f = map;
        }

        public /* synthetic */ C0253a(int i, int i2, int i3, float f, int i4) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? -1 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? 0.0f : f, -1, MapsKt.emptyMap());
        }
    }

    public static final class b extends Lambda implements Function1<Rect, String> {
        public static final b l = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((Rect) obj, "it");
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
    }

    public static final class c extends Lambda implements Function1<C0253a, C0253a> {
        public final /* synthetic */ int l;
        public final /* synthetic */ int p;
        public final /* synthetic */ int q;
        public final /* synthetic */ float r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, int i3, float f) {
            super(1);
            this.l = i;
            this.p = i2;
            this.q = i3;
            this.r = f;
        }

        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C0253a) obj, "$this$updateState");
            return new C0253a(this.l, this.p, this.q, -this.r, 48);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalLazyScroller", f = "VerticalLazyScroller.kt", i = {0, 0, 0}, l = {120}, m = "processVisibleItems", n = {"this", "currentItemsTops", "currentLastProcessingItemIndex"}, s = {"L$0", "L$1", "I$0"})
    public static final class d extends ContinuationImpl {
        public a o;
        public Map p;
        public int q;
        public /* synthetic */ Object r;
        public int t;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return a.this.q(null, this);
        }
    }

    public static final class e extends Lambda implements Function1<C0253a, C0253a> {
        public final /* synthetic */ int l;
        public final /* synthetic */ Map<Integer, Integer> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, Map<Integer, Integer> map) {
            super(1);
            this.l = i;
            this.p = map;
        }

        public final Object invoke(Object obj) {
            C0253a c0253a = (C0253a) obj;
            Intrinsics.checkNotNullParameter(c0253a, "$this$updateState");
            int i = this.l;
            Map<Integer, Integer> map = this.p;
            int i2 = c0253a.a;
            int i3 = c0253a.b;
            int i4 = c0253a.c;
            float f = c0253a.d;
            Intrinsics.checkNotNullParameter(map, "previousItemTops");
            return new C0253a(i2, i3, i4, f, i, map);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalLazyScroller", f = "VerticalLazyScroller.kt", i = {0, 0}, l = {233}, m = "scrollByAndWait", n = {"this", "lastRangeValue"}, s = {"L$0", "F$0"})
    public static final class f extends ContinuationImpl {
        public a o;
        public float p;
        public /* synthetic */ Object q;
        public int s;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return a.this.r(0.0f, this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalLazyScroller", f = "VerticalLazyScroller.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {42, 43, 45, 46, 51, 51}, m = "scrollForCapture", n = {"this", "scrollerCallback", "containerHeight", "this", "scrollerCallback", "containerHeight", "this", "scrollerCallback", "containerHeight", "this", "scrollerCallback", "containerHeight"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    public static final class g extends ContinuationImpl {
        public Object o;
        public Function6 p;
        public int q;
        public /* synthetic */ Object r;
        public int t;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return a.this.b(null, this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalLazyScroller$scrollForCapture$2", f = "VerticalLazyScroller.kt", i = {}, l = {53, 54}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public int o;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return a.this.new h((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            if (r5.r(r1, r4) == r0) goto L15;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4f
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3d
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                li.a r5 = li.a.this
                cj.c r5 = li.a.h(r5)
                java.lang.String r1 = "restoring initial state"
                r5.f(r1)
                li.a r5 = li.a.this
                li.a$a r1 = li.a.i(r5)
                int r1 = r1.c
                r4.o = r3
                java.lang.Object r5 = r5.s(r1, r4)
                if (r5 != r0) goto L3d
                goto L4e
            L3d:
                li.a r5 = li.a.this
                li.a$a r1 = li.a.i(r5)
                float r1 = r1.d
                float r1 = -r1
                r4.o = r2
                java.lang.Object r5 = r5.r(r1, r4)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                li.a r4 = li.a.this
                cj.c r4 = li.a.h(r4)
                java.lang.String r5 = "end scroller"
                kotlin.Unit r4 = r4.f(r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: li.a.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.compose.analytics.scroller.verticalscroller.VerticalLazyScroller", f = "VerticalLazyScroller.kt", i = {0, 0}, l = {218}, m = "scrollToAndWait", n = {"this", "lastRangeValue"}, s = {"L$0", "F$0"})
    public static final class i extends ContinuationImpl {
        public a o;
        public float p;
        public /* synthetic */ Object q;
        public int s;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return a.this.s(0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Function1<? super Integer, Boolean> function1, Function2<? super Float, ? super Float, Boolean> function2, l lVar, Rect rect, h2.d dVar) {
        Intrinsics.checkNotNullParameter(function1, "scrollToIndex");
        Intrinsics.checkNotNullParameter(function2, "scrollByAction");
        Intrinsics.checkNotNullParameter(lVar, "scrollRange");
        Intrinsics.checkNotNullParameter(rect, "scrollableRect");
        Intrinsics.checkNotNullParameter(dVar, "container");
        this.scrollToIndex = function1;
        this.scrollByAction = function2;
        this.scrollRange = lVar;
        this.scrollableRect = rect;
        this.container = dVar;
        this.logger = new cj.c("VerticalLazyScroller");
        h2.a aVar = null;
        this.viewNodeProcessor = new gi.a(aVar, 1, aVar);
        this.state = new C0253a(0, 0, 0, 0.0f, 63);
        this.emptyBitmapProvider = b.l;
    }

    private final Map<Integer, Integer> k() {
        List<h2.d> children = this.container.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        int i2 = 0;
        for (Object obj : children) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(z2.a.a(this.container, i2)), Integer.valueOf(MathKt.roundToInt(((h2.d) obj).getBounds().l()))));
            i2 = i3;
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<ui.e> l() throws NoWhenBranchMatchedException {
        ui.e eVarD;
        List<h2.d> children = this.container.getChildren();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : children) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            h2.d dVar = (h2.d) obj;
            int iA = z2.a.a(this.container, i2);
            ui.e eVarA = (iA <= this.state.e || !o(dVar) || (eVarD = this.viewNodeProcessor.d(dVar, false, this.emptyBitmapProvider)) == null) ? null : eVarD.a((65531 & 1) != 0 ? eVarD.id : null, (65531 & 2) != 0 ? eVarD.name : null, (65531 & 4) != 0 ? eVarD.parent : null, (65531 & 8) != 0 ? eVarD.bounds : null, (65531 & 16) != 0 ? eVarD.posZ : 0.0f, (65531 & 32) != 0 ? eVarD.isVisible : false, (65531 & 64) != 0 ? eVarD.childOrder : iA, (65531 & 128) != 0 ? eVarD.viewAlpha : 0.0f, (65531 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? eVarD.background : null, (65531 & 512) != 0 ? eVarD.bitmap : null, (65531 & 1024) != 0 ? eVarD.children : null, (65531 & RecyclerView.n.FLAG_MOVED) != 0 ? eVarD.nodeType : null, (65531 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? eVarD.isClickable : false, (65531 & 8192) != 0 ? eVarD.isEmptyOverlay : false, (65531 & 16384) != 0 ? eVarD.excludeFromGestureRecognition : false, (65531 & 32768) != 0 ? eVarD.scrollWatcher : null);
            if (eVarA != null) {
                arrayList.add(eVarA);
            }
            i2 = i3;
        }
        return arrayList;
    }

    private final Rect m(Rect scrollContainerRect, int scrolledBy, List<Rect> itemRectangles, boolean isLastPage) {
        Integer num;
        if (!isLastPage) {
            return scrollContainerRect;
        }
        Rect rect = new Rect(scrollContainerRect);
        rect.top = rect.bottom - scrolledBy;
        Iterator<T> it = itemRectangles.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((Rect) it.next()).bottom);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((Rect) it.next()).bottom);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iMin = Math.min(rect.bottom, num != null ? num.intValue() : rect.bottom);
        rect.bottom = iMin;
        rect.top = Math.min(rect.top, iMin);
        return rect;
    }

    private final int n(Map<Integer, Integer> previousItemTops, Map<Integer, Integer> currentItemTops, int i2) {
        Integer num = (Integer) CollectionsKt.firstOrNull(CollectionsKt.intersect(currentItemTops.keySet(), previousItemTops.keySet()));
        if (num == null) {
            return i2;
        }
        Integer num2 = previousItemTops.get(num);
        if (num2 != null) {
            i2 = num2.intValue();
        }
        Integer num3 = currentItemTops.get(num);
        return i2 - (num3 != null ? num3.intValue() : 0);
    }

    private final boolean o(h2.d node) {
        return node.getBounds().e() <= ((float) getScrollableRect().bottom);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void p(int containerHeight) throws NoWhenBranchMatchedException {
        h2.g bounds;
        h2.d dVar = this.container;
        int iA = z2.a.a(this.container, CollectionsKt.getLastIndex(dVar.getChildren()));
        float f2 = getScrollableRect().top;
        h2.d dVar2 = (h2.d) CollectionsKt.firstOrNull(dVar.getChildren());
        t(new c(containerHeight, iA, z2.a.a(this.container, 0), f2 - ((dVar2 == null || (bounds = dVar2.getBounds()) == null) ? 0.0f : bounds.l())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object q(Function6<? super Integer, ? super Integer, ? super List<ui.e>, ? super Rect, ? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function6, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        Integer num;
        int iMin;
        Map<Integer, Integer> map;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.t = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.t;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            List<ui.e> listL = l();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listL) {
                if (((ui.e) obj2).getChildOrder() <= this.state.b) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ui.e) it.next()).getBounds());
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Boxing.boxInt(((ui.e) it2.next()).getChildOrder()));
            }
            Set set = CollectionsKt.toSet(arrayList3);
            this.logger.f("snapshot visible items on this page: " + set);
            Iterator<T> it3 = listL.iterator();
            if (it3.hasNext()) {
                Integer numBoxInt = Boxing.boxInt(((ui.e) it3.next()).getChildOrder());
                while (it3.hasNext()) {
                    Integer numBoxInt2 = Boxing.boxInt(((ui.e) it3.next()).getChildOrder());
                    if (numBoxInt.compareTo(numBoxInt2) < 0) {
                        numBoxInt = numBoxInt2;
                    }
                }
                num = numBoxInt;
            } else {
                num = null;
            }
            iMin = num != null ? Math.min(num.intValue(), this.state.b) : this.state.e;
            this.logger.f("current last processing index: " + iMin);
            Map<Integer, Integer> mapK = k();
            C0253a c0253a = this.state;
            int iN = n(c0253a.f, mapK, c0253a.a);
            this.logger.f("scrolledBy: " + iN);
            if (iN == 0) {
                throw new IllegalStateException("Error during scroll");
            }
            boolean z = iMin >= this.state.b;
            Rect rectM = m(getScrollableRect(), iN, arrayList2, z);
            this.logger.f("page isLast: " + z + ", rect: " + rectM);
            Integer numBoxInt3 = Boxing.boxInt(this.state.b + 1);
            Integer numBoxInt4 = Boxing.boxInt(this.state.e + 1);
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            dVar2.o = this;
            dVar2.p = mapK;
            dVar2.q = iMin;
            dVar2.t = 1;
            if (function6.invoke(numBoxInt3, numBoxInt4, arrayList, rectM, boolBoxBoolean, dVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = mapK;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = dVar2.q;
            map = dVar2.p;
            a aVar = dVar2.o;
            ResultKt.throwOnFailure(obj);
            iMin = i4;
            this = aVar;
        }
        this.t(new e(iMin, map));
        return Unit.INSTANCE;
    }

    private final void t(Function1<? super C0253a, C0253a> body) {
        this.state = (C0253a) body.invoke(this.state);
        this.logger.f("new state: " + this.state);
    }

    @Override // ui.b
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public Rect getScrollableRect() {
        return this.scrollableRect;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c7 A[Catch: all -> 0x00f0, PHI: r6 r7 r8
  0x00c7: PHI (r6v12 'this' li.a) = (r6v3 'this' li.a), (r6v11 'this' li.a), (r6v16 'this' li.a) binds: [B:31:0x00c4, B:39:0x00ed, B:22:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r7v9 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r7v3 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r7v8 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r7v11 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:31:0x00c4, B:39:0x00ed, B:22:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00c7: PHI (r8v9 int) = (r8v5 int), (r8v8 int), (r8v11 int) binds: [B:31:0x00c4, B:39:0x00ed, B:22:0x0060] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x00c7, B:35:0x00cf, B:38:0x00e0, B:30:0x00b7, B:27:0x00a5), top: B:53:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x00c7, B:35:0x00cf, B:38:0x00e0, B:30:0x00b7, B:27:0x00a5), top: B:53:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0 A[Catch: all -> 0x00f0, PHI: r6 r7 r8
  0x00e0: PHI (r6v11 'this' li.a) = (r6v8 'this' li.a), (r6v12 'this' li.a) binds: [B:17:0x004e, B:36:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r7v8 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r7v6 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r7v9 kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:17:0x004e, B:36:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r8v8 int) = (r8v7 int), (r8v9 int) binds: [B:17:0x004e, B:36:0x00dd] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:33:0x00c7, B:35:0x00cf, B:38:0x00e0, B:30:0x00b7, B:27:0x00a5), top: B:53:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ed -> B:33:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ui.b
    @org.jetbrains.annotations.Nullable
    public java.lang.Object b(kotlin.jvm.functions.Function6<? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<ui.e>, ? super android.graphics.Rect, ? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: li.a.b(kotlin.jvm.functions.Function6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0080 -> B:18:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object r(float r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof li.a.f
            if (r0 == 0) goto L13
            r0 = r8
            li.a$f r0 = (li.a.f) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            li.a$f r0 = new li.a$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            float r6 = r0.p
            li.a r7 = r0.o
            kotlin.ResultKt.throwOnFailure(r8)
            goto L83
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            g3.l r8 = r6.scrollRange
            kotlin.jvm.functions.Function0 r8 = r8.c()
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            cj.c r2 = r6.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "scrollBy: "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r5 = ", start pos: "
            r4.append(r5)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r2.f(r4)
            kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, java.lang.Boolean> r2 = r6.scrollByAction
            r4 = 0
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            r2.invoke(r4, r7)
            r7 = r6
        L73:
            r6 = r8
            r0.o = r7
            r0.p = r6
            r0.s = r3
            r4 = 60
            java.lang.Object r8 = kotlinx.coroutines.z0.b(r4, r0)
            if (r8 != r1) goto L83
            return r1
        L83:
            g3.l r8 = r7.scrollRange
            kotlin.jvm.functions.Function0 r8 = r8.c()
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L73
            cj.c r6 = r7.logger
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "scrollBy end pos: "
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.f(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: li.a.r(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007b -> B:18:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object s(int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof li.a.i
            if (r0 == 0) goto L13
            r0 = r8
            li.a$i r0 = (li.a.i) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            li.a$i r0 = new li.a$i
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            float r6 = r0.p
            li.a r7 = r0.o
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            g3.l r8 = r6.scrollRange
            kotlin.jvm.functions.Function0 r8 = r8.c()
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            cj.c r2 = r6.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "scrollTo: "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r5 = ", start pos: "
            r4.append(r5)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r2.f(r4)
            kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> r2 = r6.scrollToIndex
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            r2.invoke(r7)
            r7 = r6
        L6e:
            r6 = r8
            r0.o = r7
            r0.p = r6
            r0.s = r3
            r4 = 60
            java.lang.Object r8 = kotlinx.coroutines.z0.b(r4, r0)
            if (r8 != r1) goto L7e
            return r1
        L7e:
            g3.l r8 = r7.scrollRange
            kotlin.jvm.functions.Function0 r8 = r8.c()
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L6e
            cj.c r6 = r7.logger
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "scrollTo end pos: "
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.f(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: li.a.s(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
