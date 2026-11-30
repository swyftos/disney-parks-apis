package p001d0;

import androidx.compose.foundation.r1;
import androidx.compose.ui.e;
import h2.g;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.r;
import x3.s;
import z2.d0;
import z2.h;
import z2.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001:B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\t*\u00020\u00112\b\b\u0002\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u001c\u0010(\u001a\u00020'*\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0082\u0002¢\u0006\u0004\b(\u0010)J\u001c\u0010+\u001a\u00020'*\u00020*2\u0006\u0010&\u001a\u00020*H\u0082\u0002¢\u0006\u0004\b+\u0010)J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J \u00100\u001a\u00020\u00142\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110/H\u0096@¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00142\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b8\u00109R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010E\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010?R\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010?R$\u0010V\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010?¨\u0006Y"}, d2 = {"Ld0/v;", "Landroidx/compose/ui/e$c;", "Lm0/c;", "Lz2/h;", "Lz2/d0;", "Ld0/j1;", "orientation", "Ld0/d2;", "scrollingLogic", "", "reverseDirection", "Ld0/s;", "bringIntoViewSpec", "<init>", "(Ld0/j1;Ld0/d2;ZLd0/s;)V", "i3", "()Ld0/s;", "Lh2/g;", "b3", "()Lh2/g;", "", "f3", "()V", "", "W2", "(Ld0/s;)F", "a3", "childBounds", "Lx3/r;", "containerSize", "Z2", "(Lh2/g;J)Lh2/g;", "size", "d3", "(Lh2/g;J)Z", "Lh2/e;", "h3", "(Lh2/g;J)J", "other", "", "X2", "(JJ)I", "Lh2/k;", "Y2", "localRect", "k1", "(Lh2/g;)Lh2/g;", "Lkotlin/Function0;", "U1", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx2/r;", "newBounds", "g3", "(Lx2/r;)V", "t", "(J)V", "j3", "(Ld0/j1;ZLd0/s;)V", "a", "Ld0/j1;", "b", "Ld0/d2;", "c", "Z", "d", "Ld0/s;", "e", "q2", "()Z", "shouldAutoInvalidate", "Ld0/r;", "f", "Ld0/r;", "bringIntoViewRequests", "g", "Lx2/r;", "focusedChild", "h", "trackingFocusedChild", "i", "childWasMaxVisibleBeforeViewportShrunk", "value", "j", "J", "c3", "()J", "viewportSize", "k", "isAnimationRunning", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,471:1\n51#2,4:472\n51#2,4:488\n318#3,11:476\n1#4:487\n61#5:492\n57#5:495\n61#5:515\n57#5:522\n57#5:533\n61#5:536\n70#6:493\n60#6:496\n60#6:510\n70#6:513\n70#6:516\n53#6,3:519\n60#6:523\n53#6,3:526\n85#6:530\n90#6:532\n60#6:534\n70#6:537\n22#7:494\n22#7:497\n22#7:511\n22#7:514\n22#7:517\n22#7:524\n22#7:535\n22#7:538\n108#8:498\n109#8:507\n448#9,8:499\n150#10:508\n65#10:509\n69#10:512\n30#11:518\n30#11:525\n54#12:529\n59#12:531\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n*L\n119#1:472,4\n203#1:488,4\n135#1:476,11\n345#1:492\n351#1:495\n410#1:515\n420#1:522\n435#1:533\n436#1:536\n345#1:493\n351#1:496\n395#1:510\n396#1:513\n410#1:516\n403#1:519,3\n420#1:523\n414#1:526,3\n429#1:530\n430#1:532\n435#1:534\n436#1:537\n345#1:494\n351#1:497\n395#1:511\n396#1:514\n410#1:517\n420#1:524\n435#1:535\n436#1:538\n359#1:498\n359#1:507\n359#1:499,8\n385#1:508\n395#1:509\n396#1:512\n403#1:518\n414#1:525\n429#1:529\n430#1:531\n*E\n"})
public final class v extends e.c implements m0.c, h, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d2 scrollingLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s bringIntoViewSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r focusedChild;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean trackingFocusedChild;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean childWasMaxVisibleBeforeViewportShrunk;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimationRunning;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r bringIntoViewRequests = new r();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long viewportSize = x3.r.INSTANCE.a();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Ld0/v$a;", "", "Lkotlin/Function0;", "Lh2/g;", "currentBounds", "Lkotlinx/coroutines/n;", "", "continuation", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/n;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/n;", "()Lkotlinx/coroutines/n;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$Request\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,471:1\n1#2:472\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Function0<g> currentBounds;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final n<Unit> continuation;

        public a(@NotNull Function0<g> function0, @NotNull n<? super Unit> nVar) {
            this.currentBounds = function0;
            this.continuation = nVar;
        }

        @NotNull
        public final n<Unit> a() {
            return this.continuation;
        }

        @NotNull
        public final Function0<g> b() {
            return this.currentBounds;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0051  */
        @NotNull
        public String toString() {
            String str;
            o0 o0Var = this.continuation.getContext().get(o0.g);
            String strK = o0Var != null ? o0Var.K() : null;
            StringBuilder sb = new StringBuilder();
            sb.append("Request@");
            String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            if (strK != null) {
                str = '[' + strK + "](";
                if (str == null) {
                    str = "(";
                }
            } else {
                str = "(";
            }
            sb.append(str);
            sb.append("currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(this.continuation);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10957a;

        static {
            int[] iArr = new int[j1.values().length];
            try {
                iArr[j1.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j1.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10957a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10958o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10959p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n2 f10961r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ s f10962s;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n+ 2 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,471:1\n120#2:472\n121#2,2:474\n124#2,4:477\n519#3:473\n44#3:476\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n*L\n269#1:472\n269#1:474,2\n269#1:477,4\n269#1:473\n269#1:476\n*E\n"})
        static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f10963o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f10964p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ n2 f10965q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ v f10966r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ s f10967s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ f2 f10968t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n2 n2Var, v vVar, s sVar, f2 f2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10965q = n2Var;
                this.f10966r = vVar;
                this.f10967s = sVar;
                this.f10968t = f2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit e(v vVar, n2 n2Var, f2 f2Var, h1 h1Var, float f6) {
                float f7 = vVar.reverseDirection ? 1.0f : -1.0f;
                d2 d2Var = vVar.scrollingLogic;
                float fI = f7 * d2Var.I(d2Var.B(h1Var.b(d2Var.B(d2Var.J(f7 * f6)), s2.e.INSTANCE.c())));
                if (Math.abs(fI) < Math.abs(f6)) {
                    i2.f(f2Var, "Scroll animation cancelled because scroll was not consumed (" + fI + " < " + f6 + ')', (Throwable) null, 2, (Object) null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit f(v vVar, n2 n2Var, s sVar) {
                v vVar2;
                boolean zE3;
                r rVar = vVar.bringIntoViewRequests;
                while (true) {
                    if (rVar.requests.getSize() == 0) {
                        vVar2 = vVar;
                        break;
                    }
                    g gVar = (g) ((a) rVar.requests.q()).b().invoke();
                    if (gVar == null) {
                        vVar2 = vVar;
                        zE3 = true;
                    } else {
                        vVar2 = vVar;
                        zE3 = v.e3(vVar2, gVar, 0L, 1, null);
                    }
                    if (!zE3) {
                        break;
                    }
                    ((a) rVar.requests.u(rVar.requests.getSize() - 1)).a().resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    vVar = vVar2;
                }
                if (vVar2.trackingFocusedChild) {
                    g gVarB3 = vVar2.b3();
                    if (gVarB3 != null && v.e3(vVar2, gVarB3, 0L, 1, null)) {
                        vVar2.trackingFocusedChild = false;
                    }
                }
                n2Var.f(vVar2.W2(sVar));
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10965q, this.f10966r, this.f10967s, this.f10968t, continuation);
                aVar.f10964p = obj;
                return aVar;
            }

            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
                return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10963o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final h1 h1Var = (h1) this.f10964p;
                    this.f10965q.f(this.f10966r.W2(this.f10967s));
                    final n2 n2Var = this.f10965q;
                    final v vVar = this.f10966r;
                    final f2 f2Var = this.f10968t;
                    Function1<? super Float, Unit> function1 = new Function1() { // from class: d0.w
                        public final Object invoke(Object obj2) {
                            return v.c.a.e(vVar, n2Var, f2Var, h1Var, ((Float) obj2).floatValue());
                        }
                    };
                    final v vVar2 = this.f10966r;
                    final n2 n2Var2 = this.f10965q;
                    final s sVar = this.f10967s;
                    Function0<Unit> function0 = new Function0() { // from class: d0.x
                        public final Object invoke() {
                            return v.c.a.f(vVar2, n2Var2, sVar);
                        }
                    };
                    this.f10963o = 1;
                    if (n2Var.c(function1, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n2 n2Var, s sVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10961r = n2Var;
            this.f10962s = sVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = v.this.new c(this.f10961r, this.f10962s, continuation);
            cVar.f10959p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10958o;
            try {
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        f2 f2VarM = i2.m(((p0) this.f10959p).getCoroutineContext());
                        v.this.isAnimationRunning = true;
                        d2 d2Var = v.this.scrollingLogic;
                        r1 r1Var = r1.Default;
                        a aVar = new a(this.f10961r, v.this, this.f10962s, f2VarM, null);
                        this.f10958o = 1;
                        if (d2Var.C(r1Var, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    v.this.bringIntoViewRequests.f();
                    v.this.isAnimationRunning = false;
                    v.this.bringIntoViewRequests.c(null);
                    v.this.trackingFocusedChild = false;
                    return Unit.INSTANCE;
                } catch (CancellationException e6) {
                    throw e6;
                }
            } catch (Throwable th) {
                v.this.isAnimationRunning = false;
                v.this.bringIntoViewRequests.c(null);
                v.this.trackingFocusedChild = false;
                throw th;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public v(@NotNull j1 j1Var, @NotNull d2 d2Var, boolean z5, @Nullable s sVar) {
        this.orientation = j1Var;
        this.scrollingLogic = d2Var;
        this.reverseDirection = z5;
        this.bringIntoViewSpec = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final float W2(s bringIntoViewSpec) throws NoWhenBranchMatchedException {
        if (x3.r.e(this.viewportSize, x3.r.INSTANCE.a())) {
            return 0.0f;
        }
        g gVarA3 = a3();
        if (gVarA3 == null) {
            gVarA3 = this.trackingFocusedChild ? b3() : null;
            if (gVarA3 == null) {
                return 0.0f;
            }
        }
        long jD = s.d(this.viewportSize);
        int i6 = b.f10957a[this.orientation.ordinal()];
        if (i6 == 1) {
            return bringIntoViewSpec.b(gVarA3.getTop(), gVarA3.getBottom() - gVarA3.getTop(), Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
        if (i6 == 2) {
            return bringIntoViewSpec.b(gVarA3.getLeft(), gVarA3.getRight() - gVarA3.getLeft(), Float.intBitsToFloat((int) (jD >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int X2(long j6, long j7) throws NoWhenBranchMatchedException {
        int i6 = b.f10957a[this.orientation.ordinal()];
        if (i6 == 1) {
            return Intrinsics.compare((int) (j6 & 4294967295L), (int) (j7 & 4294967295L));
        }
        if (i6 == 2) {
            return Intrinsics.compare((int) (j6 >> 32), (int) (j7 >> 32));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int Y2(long j6, long j7) throws NoWhenBranchMatchedException {
        int i6 = b.f10957a[this.orientation.ordinal()];
        if (i6 == 1) {
            return Float.compare(Float.intBitsToFloat((int) (j6 & 4294967295L)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
        }
        if (i6 == 2) {
            return Float.compare(Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j7 >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final g Z2(g childBounds, long containerSize) {
        return childBounds.t(h2.e.e(h3(childBounds, containerSize) ^ (-9223372034707292160L)));
    }

    private final g a3() {
        p1.c cVar = this.bringIntoViewRequests.requests;
        int size = cVar.getSize() - 1;
        Object[] objArr = cVar.content;
        g gVar = null;
        if (size < objArr.length) {
            while (size >= 0) {
                g gVar2 = (g) ((a) objArr[size]).b().invoke();
                if (gVar2 != null) {
                    if (Y2(gVar2.k(), s.d(this.viewportSize)) > 0) {
                        return gVar == null ? gVar2 : gVar;
                    }
                    gVar = gVar2;
                }
                size--;
            }
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g b3() {
        if (!getIsAttached()) {
            return null;
        }
        r rVarN = k.n(this);
        r rVar = this.focusedChild;
        if (rVar != null) {
            if (!rVar.t()) {
                rVar = null;
            }
            if (rVar != null) {
                return rVarN.M(rVar, false);
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean d3(g gVar, long j6) throws NoWhenBranchMatchedException {
        long jH3 = h3(gVar, j6);
        return Math.abs(Float.intBitsToFloat((int) (jH3 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jH3 & 4294967295L))) <= 0.5f;
    }

    static /* synthetic */ boolean e3(v vVar, g gVar, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = vVar.viewportSize;
        }
        return vVar.d3(gVar, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f3() {
        s sVarI3 = i3();
        if (this.isAnimationRunning) {
            g0.e.c("launchAnimation called when previous animation was running");
        }
        i.d(l2(), (CoroutineContext) null, r0.UNDISPATCHED, new c(new n2(i3().a()), sVarI3, null), 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final long h3(g childBounds, long containerSize) throws NoWhenBranchMatchedException {
        long jD = s.d(containerSize);
        int i6 = b.f10957a[this.orientation.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return h2.e.e((((long) Float.floatToRawIntBits(i3().b(childBounds.getLeft(), childBounds.getRight() - childBounds.getLeft(), Float.intBitsToFloat((int) (jD >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        float fB = i3().b(childBounds.getTop(), childBounds.getBottom() - childBounds.getTop(), Float.intBitsToFloat((int) (jD & 4294967295L)));
        return h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
    }

    private final s i3() {
        s sVar = this.bringIntoViewSpec;
        return sVar == null ? (s) z2.i.a(this, u.c()) : sVar;
    }

    @Override // m0.c
    @Nullable
    public Object U1(@NotNull Function0<g> function0, @NotNull Continuation<? super Unit> continuation) {
        g gVar = (g) function0.invoke();
        if (gVar == null || e3(this, gVar, 0L, 1, null)) {
            return Unit.INSTANCE;
        }
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        if (this.bringIntoViewRequests.d(new a(function0, pVar)) && !this.isAnimationRunning) {
            f3();
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: c3, reason: from getter */
    public final long getViewportSize() {
        return this.viewportSize;
    }

    public final void g3(@Nullable r newBounds) {
        g gVarB3;
        this.focusedChild = newBounds;
        if (this.childWasMaxVisibleBeforeViewportShrunk && (gVarB3 = b3()) != null && !d3(gVarB3, this.viewportSize)) {
            this.trackingFocusedChild = true;
            f3();
        }
        this.childWasMaxVisibleBeforeViewportShrunk = false;
    }

    public final void j3(@NotNull j1 orientation, boolean reverseDirection, @Nullable s bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = reverseDirection;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    @Override // m0.c
    @NotNull
    public g k1(@NotNull g localRect) {
        if (x3.r.e(this.viewportSize, x3.r.INSTANCE.a())) {
            g0.e.c("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return Z2(localRect, this.viewportSize);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // z2.d0
    public void t(long size) {
        g gVarB3;
        long j6 = this.viewportSize;
        this.viewportSize = size;
        if (X2(size, j6) >= 0 || this.isAnimationRunning || this.trackingFocusedChild || (gVarB3 = b3()) == null || !d3(gVarB3, j6)) {
            return;
        }
        this.childWasMaxVisibleBeforeViewportShrunk = true;
    }
}
