package p001d0;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.PointerInputChange;
import t2.j0;
import t2.o;
import t2.o0;
import t2.p;
import t2.q;
import t2.r;
import t2.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u008d\u0001\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u0003*\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0016\u001a\u00020\u0003*\u00020\u00002/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u001c\u001a\u00020\u0012*\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010 \u001a\u00020\u0018*\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u0018H\u0000¢\u0006\u0004\b \u0010!\u001a \u0010\"\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\"\u0010#\u001a\u001e\u0010%\u001a\u00020$*\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b%\u0010#\u001aN\u0010-\u001a\u00020'*\u00020&2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0+¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b-\u0010.\";\u00101\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u001a\u00106\u001a\u00020)8BX\u0082\u0004¢\u0006\f\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lt2/j0;", "Lkotlin/Function1;", "Lh2/e;", "", "onDoubleTap", "onLongPress", "Lkotlin/Function3;", "Ld0/k1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onPress", "onTap", "j", "(Lt2/j0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/c;", "h", "(Lt2/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/a0;", "firstUp", "g", "(Lt2/c;Lt2/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lt2/j0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireUnconsumed", "Lt2/q;", "pass", "e", "(Lt2/c;ZLt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/o;", "onlyPrimaryMouseButton", "m", "(Lt2/o;ZZ)Z", "s", "(Lt2/c;Lt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld0/z0;", "q", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "resetJob", "Lkotlinx/coroutines/r0;", "start", "Lkotlin/Function2;", "block", "o", "(Lkotlinx/coroutines/p0;Lkotlinx/coroutines/f2;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "a", "Lkotlin/jvm/functions/Function3;", "NoPressGesture", "l", "()Lkotlinx/coroutines/r0;", "getCoroutineStartForCurrentDispatchBehavior$annotations", "()V", "coroutineStartForCurrentDispatchBehavior", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n35#2,5:547\n103#2:552\n35#2,5:553\n104#2:558\n88#2:559\n35#2,5:560\n89#2:565\n88#2:566\n35#2,5:567\n89#2:572\n88#2:573\n35#2,5:574\n89#2:579\n103#2:580\n35#2,5:581\n104#2:586\n103#2:587\n35#2,5:588\n104#2:593\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n210#1:547,5\n211#1:552\n211#1:553,5\n211#1:558\n321#1:559\n321#1:560,5\n321#1:565\n324#1:566\n324#1:567,5\n324#1:572\n353#1:573\n353#1:574,5\n353#1:579\n359#1:580\n359#1:581,5\n359#1:586\n367#1:587\n367#1:588,5\n367#1:593\n*E\n"})
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function3<k1, h2.e, Continuation<? super Unit>, Object> f10660a = new a(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<k1, h2.e, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10661o;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m58invoked4ec7I((k1) obj, ((h2.e) obj2).getPackedValue(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m58invoked4ec7I(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
            return new a(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10661o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {291}, m = "awaitFirstDown", n = {"$this$awaitFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10662o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10663p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f10664q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f10665r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f10666s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10665r = obj;
            this.f10666s |= androidx.customview.widget.a.INVALID_ID;
            return e2.e(null, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "Lt2/a0;", "<anonymous>", "(Lt2/c;)Lt2/a0;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {227}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    static final class c extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super PointerInputChange>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f10667o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10668p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f10669q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ PointerInputChange f10670r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10670r = pointerInputChange;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f10670r, continuation);
            cVar.f10669q = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0047 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0052 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0053  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0045 -> B:12:0x0048). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0053
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.f10668p
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                long r3 = r11.f10667o
                java.lang.Object r1 = r11.f10669q
                t2.c r1 = (t2.c) r1
                kotlin.ResultKt.throwOnFailure(r12)
                r8 = r11
                r5 = r1
                goto L48
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.f10669q
                t2.c r12 = (t2.c) r12
                t2.a0 r1 = r11.f10670r
                long r3 = r1.getUptimeMillis()
                androidx.compose.ui.platform.j3 r1 = r12.getViewConfiguration()
                long r5 = r1.a()
                long r3 = r3 + r5
                r5 = r12
            L36:
                r11.f10669q = r5
                r11.f10667o = r3
                r11.f10668p = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r8 = r11
                java.lang.Object r12 = p001d0.e2.f(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L48
                return r0
            L48:
                t2.a0 r12 = (t2.PointerInputChange) r12
                long r6 = r12.getUptimeMillis()
                int r11 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r11 < 0) goto L53
                return r12
            L53:
                r11 = r8
                goto L36
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.e2.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(t2.c cVar, Continuation<? super PointerInputChange> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {209}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10671o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10672p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10673q;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10672p = obj;
            this.f10673q |= androidx.customview.widget.a.INVALID_ID;
            return e2.h(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10674o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10675p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j0 f10676q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10677r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10678s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l1 f10679t;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0, 0, 1}, l = {251, 257}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "resetJob", "resetJob"}, s = {"L$0", "L$1", "L$0"})
        @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f10680o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f10681p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private /* synthetic */ Object f10682q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p0 f10683r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10684s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10685t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ l1 f10686u;

            /* JADX INFO: renamed from: d0.e2$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
            static final class C0139a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10687o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10688p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10689q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10690r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0139a(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0139a> continuation) {
                    super(2, continuation);
                    this.f10688p = function3;
                    this.f10689q = l1Var;
                    this.f10690r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0139a(this.f10688p, this.f10689q, this.f10690r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10687o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10688p;
                        l1 l1Var = this.f10689q;
                        h2.e eVarD = h2.e.d(this.f10690r.getPosition());
                        this.f10687o = 1;
                        if (function3.invoke(l1Var, eVarD, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10691o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10692p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(l1 l1Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f10692p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f10692p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10691o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10692p.g();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10693o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10694p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(l1 l1Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f10694p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f10694p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10693o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10694p.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1", f = "TapGestureDetector.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10695o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10696p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(l1 l1Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f10696p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f10696p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10695o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        l1 l1Var = this.f10696p;
                        this.f10695o = 1;
                        if (l1Var.q(this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p0 p0Var, Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super h2.e, Unit> function1, l1 l1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10683r = p0Var;
                this.f10684s = function3;
                this.f10685t = function1;
                this.f10686u = l1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10683r, this.f10684s, this.f10685t, this.f10686u, continuation);
                aVar.f10682q = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0092  */
            /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:26:0x00b9  */
            public final Object invokeSuspend(Object obj) {
                t2.c cVar;
                Object objF;
                f2 f2Var;
                Object objT;
                f2 f2Var2;
                PointerInputChange pointerInputChange;
                Function1<h2.e, Unit> function1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10681p;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    cVar = (t2.c) this.f10682q;
                    f2 f2VarD = kotlinx.coroutines.i.d(this.f10683r, (CoroutineContext) null, e2.l(), new d(this.f10686u, null), 1, (Object) null);
                    this.f10682q = cVar;
                    this.f10680o = f2VarD;
                    this.f10681p = 1;
                    objF = e2.f(cVar, false, null, this, 3, null);
                    if (objF != coroutine_suspended) {
                        f2Var = f2VarD;
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    f2 f2Var3 = (f2) this.f10680o;
                    t2.c cVar2 = (t2.c) this.f10682q;
                    ResultKt.throwOnFailure(obj);
                    f2Var = f2Var3;
                    cVar = cVar2;
                    objF = obj;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f2 f2Var4 = (f2) this.f10682q;
                    ResultKt.throwOnFailure(obj);
                    f2Var2 = f2Var4;
                    objT = obj;
                }
                pointerInputChange = (PointerInputChange) objT;
                if (pointerInputChange == null) {
                    e2.p(this.f10683r, f2Var2, null, new b(this.f10686u, null), 2, null);
                } else {
                    pointerInputChange.a();
                    e2.p(this.f10683r, f2Var2, null, new c(this.f10686u, null), 2, null);
                    function1 = this.f10685t;
                    if (function1 != null) {
                        function1.invoke(h2.e.d(pointerInputChange.getPosition()));
                    }
                }
                return Unit.INSTANCE;
                PointerInputChange pointerInputChange2 = (PointerInputChange) objF;
                pointerInputChange2.a();
                if (this.f10684s != e2.f10660a) {
                    e2.p(this.f10683r, f2Var, null, new C0139a(this.f10684s, this.f10686u, pointerInputChange2, null), 2, null);
                }
                this.f10682q = f2Var;
                this.f10680o = null;
                this.f10681p = 2;
                objT = e2.t(cVar, null, this, 1, null);
                if (objT != coroutine_suspended) {
                    f2Var2 = f2Var;
                    pointerInputChange = (PointerInputChange) objT;
                    if (pointerInputChange == null) {
                        e2.p(this.f10683r, f2Var2, null, new b(this.f10686u, null), 2, null);
                    } else {
                        pointerInputChange.a();
                        e2.p(this.f10683r, f2Var2, null, new c(this.f10686u, null), 2, null);
                        function1 = this.f10685t;
                        if (function1 != null) {
                            function1.invoke(h2.e.d(pointerInputChange.getPosition()));
                        }
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }

            public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(j0 j0Var, Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super h2.e, Unit> function1, l1 l1Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10676q = j0Var;
            this.f10677r = function3;
            this.f10678s = function1;
            this.f10679t = l1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f10676q, this.f10677r, this.f10678s, this.f10679t, continuation);
            eVar.f10675p = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10674o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f10675p;
                j0 j0Var = this.f10676q;
                a aVar = new a(p0Var, this.f10677r, this.f10678s, this.f10679t, null);
                this.f10674o = 1;
                if (y0.d(j0Var, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10697o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10698p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j0 f10699q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10700r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10701s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10702t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10703u;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 2, 2, 2, 3, 4, 4, 4, 5, 5, 6, 6, 6, 6, 7}, l = {105, 116, 119, 122, 149, 167, 169, 180}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "resetJob", "$this$awaitEachGesture", "down", "resetJob", "resetJob", "$this$awaitEachGesture", "upOrCancel", "cancelOrReleaseJob", "resetJob", "upOrCancel", "$this$awaitEachGesture", "resetJob", "upOrCancel", "secondDown", "resetJob"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f10704o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f10705p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Object f10706q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f10707r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private /* synthetic */ Object f10708s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p0 f10709t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10710u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10711v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10712w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10713x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ l1 f10714y;

            /* JADX INFO: renamed from: d0.e2$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
            static final class C0140a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10715o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10716p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10717q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10718r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0140a(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0140a> continuation) {
                    super(2, continuation);
                    this.f10716p = function3;
                    this.f10717q = l1Var;
                    this.f10718r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0140a(this.f10716p, this.f10717q, this.f10718r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10715o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10716p;
                        l1 l1Var = this.f10717q;
                        h2.e eVarD = h2.e.d(this.f10718r.getPosition());
                        this.f10715o = 1;
                        if (function3.invoke(l1Var, eVarD, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10719o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10720p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(l1 l1Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f10720p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f10720p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10719o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10720p.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10721o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10722p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(l1 l1Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f10722p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f10722p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10721o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10722p.g();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10723o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10724p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(l1 l1Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f10724p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f10724p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10723o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10724p.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", i = {}, l = {157, 158}, m = "invokeSuspend", n = {}, s = {})
            static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10725o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ f2 f10726p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10727q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(f2 f2Var, l1 l1Var, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.f10726p = f2Var;
                    this.f10727q = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.f10726p, this.f10727q, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
                
                    if (r5.q(r4) == r0) goto L15;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10725o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        f2 f2Var = this.f10726p;
                        this.f10725o = 1;
                        if (f2Var.join(this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i6 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                    l1 l1Var = this.f10727q;
                    this.f10725o = 2;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: d0.e2$f$a$f, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
            static final class C0141f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10728o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10729p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10730q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10731r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0141f(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0141f> continuation) {
                    super(2, continuation);
                    this.f10729p = function3;
                    this.f10730q = l1Var;
                    this.f10731r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0141f(this.f10729p, this.f10730q, this.f10731r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10728o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10729p;
                        l1 l1Var = this.f10730q;
                        h2.e eVarD = h2.e.d(this.f10731r.getPosition());
                        this.f10728o = 1;
                        if (function3.invoke(l1Var, eVarD, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10732o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10733p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(l1 l1Var, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.f10733p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new g(this.f10733p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10732o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10733p.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10734o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10735p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(l1 l1Var, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.f10735p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new h(this.f10735p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10734o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10735p.g();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$resetJob$1", f = "TapGestureDetector.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
            static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10736o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10737p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(l1 l1Var, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.f10737p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new i(this.f10737p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10736o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        l1 l1Var = this.f10737p;
                        this.f10736o = 1;
                        if (l1Var.q(this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$secondUp$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10738o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10739p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(l1 l1Var, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.f10739p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new j(this.f10739p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10738o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10739p.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p0 p0Var, Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super h2.e, Unit> function1, Function1<? super h2.e, Unit> function2, Function1<? super h2.e, Unit> function4, l1 l1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10709t = p0Var;
                this.f10710u = function3;
                this.f10711v = function1;
                this.f10712w = function2;
                this.f10713x = function4;
                this.f10714y = l1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10709t, this.f10710u, this.f10711v, this.f10712w, this.f10713x, this.f10714y, continuation);
                aVar.f10708s = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:21:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:24:0x00e3  */
            /* JADX WARN: Code duplicated, block: B:29:0x00f6  */
            /* JADX WARN: Code duplicated, block: B:32:0x0107 A[PHI: r0 r1 r2 r4
  0x0107: PHI (r0v20 kotlinx.coroutines.f2) = (r0v6 kotlinx.coroutines.f2), (r0v23 kotlinx.coroutines.f2) binds: [B:30:0x0103, B:12:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r1v15 t2.a0) = (r1v3 t2.a0), (r1v24 t2.a0) binds: [B:30:0x0103, B:12:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r2v5 t2.c) = (r2v1 t2.c), (r2v7 t2.c) binds: [B:30:0x0103, B:12:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r4v9 java.lang.Object) = (r4v4 java.lang.Object), (r4v13 java.lang.Object) binds: [B:30:0x0103, B:12:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:34:0x0111  */
            /* JADX WARN: Code duplicated, block: B:39:0x0141  */
            /* JADX WARN: Code duplicated, block: B:41:0x0145  */
            /* JADX WARN: Code duplicated, block: B:42:0x014c  */
            /* JADX WARN: Code duplicated, block: B:44:0x0150  */
            /* JADX WARN: Code duplicated, block: B:46:0x0154  */
            /* JADX WARN: Code duplicated, block: B:47:0x0165  */
            /* JADX WARN: Code duplicated, block: B:49:0x017a  */
            /* JADX WARN: Code duplicated, block: B:51:0x017e  */
            /* JADX WARN: Code duplicated, block: B:53:0x0182  */
            /* JADX WARN: Code duplicated, block: B:54:0x018f  */
            /* JADX WARN: Code duplicated, block: B:57:0x01a0 A[PHI: r0 r1 r2 r4
  0x01a0: PHI (r0v29 kotlinx.coroutines.f2) = (r0v16 kotlinx.coroutines.f2), (r0v37 kotlinx.coroutines.f2) binds: [B:55:0x019c, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r1v25 t2.a0) = (r1v12 t2.a0), (r1v30 t2.a0) binds: [B:55:0x019c, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r2v8 t2.c) = (r2v4 t2.c), (r2v12 t2.c) binds: [B:55:0x019c, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r4v14 java.lang.Object) = (r4v8 java.lang.Object), (r4v18 java.lang.Object) binds: [B:55:0x019c, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
            /* JADX WARN: Code duplicated, block: B:61:0x01a8  */
            /* JADX WARN: Code duplicated, block: B:62:0x01b5  */
            /* JADX WARN: Code duplicated, block: B:64:0x01d1  */
            /* JADX WARN: Code duplicated, block: B:67:0x01ed  */
            /* JADX WARN: Code duplicated, block: B:70:0x01fd  */
            /* JADX WARN: Code duplicated, block: B:72:0x0207  */
            /* JADX WARN: Code duplicated, block: B:75:0x0219  */
            /* JADX WARN: Code duplicated, block: B:78:0x0229  */
            /* JADX WARN: Code duplicated, block: B:81:0x0249  */
            /* JADX WARN: Code duplicated, block: B:84:0x025c  */
            /* JADX WARN: Code duplicated, block: B:86:0x0260  */
            /* JADX WARN: Code duplicated, block: B:87:0x026a  */
            /* JADX WARN: Code duplicated, block: B:89:0x026e  */
            /* JADX WARN: Code duplicated, block: B:91:0x0273  */
            /* JADX WARN: Code duplicated, block: B:92:0x0293  */
            /* JADX WARN: Code duplicated, block: B:94:0x02a6  */
            /* JADX WARN: Code duplicated, block: B:95:0x02b2  */
            /* JADX WARN: Code duplicated, block: B:99:0x02bb  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00ee, code lost:
            
                if (r1 == r6) goto L80;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x012b, code lost:
            
                if (p001d0.e2.h(r2, r22) == r6) goto L80;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                t2.c cVar;
                Object objF;
                t2.c cVar2;
                PointerInputChange pointerInputChange;
                f2 f2VarD;
                f2 f2Var;
                Object objR;
                Object objT;
                PointerInputChange finalUpChange;
                f2 f2Var2;
                f2 f2VarP;
                Object objG;
                Function1<h2.e, Unit> function1;
                z0 z0Var;
                PointerInputChange pointerInputChange2;
                f2 f2VarD2;
                Object objR2;
                f2 f2Var3;
                PointerInputChange pointerInputChange3;
                t2.c cVar3;
                Object objT2;
                f2 f2Var4;
                PointerInputChange pointerInputChange4;
                Function1<h2.e, Unit> function2;
                PointerInputChange finalUpChange2;
                f2 f2Var5;
                Function1<h2.e, Unit> function3;
                z0 z0Var2;
                f2 f2Var6;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.f10707r) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        cVar = (t2.c) this.f10708s;
                        this.f10708s = cVar;
                        this.f10707r = 1;
                        objF = e2.f(cVar, false, null, this, 3, null);
                        if (objF != coroutine_suspended) {
                            cVar2 = cVar;
                            pointerInputChange = (PointerInputChange) objF;
                            pointerInputChange.a();
                            f2VarD = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new i(this.f10714y, null), 1, (Object) null);
                            if (this.f10710u != e2.f10660a) {
                                e2.p(this.f10709t, f2VarD, null, new C0140a(this.f10710u, this.f10714y, pointerInputChange, null), 2, null);
                            }
                            f2Var = f2VarD;
                            if (this.f10711v != null) {
                                this.f10708s = cVar2;
                                this.f10704o = f2Var;
                                this.f10707r = 2;
                                objT = e2.t(cVar2, null, this, 1, null);
                            } else {
                                this.f10708s = cVar2;
                                this.f10704o = pointerInputChange;
                                this.f10705p = f2Var;
                                this.f10707r = 3;
                                objR = e2.r(cVar2, null, this, 1, null);
                                if (objR != coroutine_suspended) {
                                    z0Var = (z0) objR;
                                    if (!Intrinsics.areEqual(z0Var, z0.c.f11007a)) {
                                        if (z0Var instanceof z0.b) {
                                            finalUpChange = ((z0.b) z0Var).getFinalUpChange();
                                        } else {
                                            if (!(z0Var instanceof z0.a)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            finalUpChange = null;
                                        }
                                        f2Var2 = f2Var;
                                        if (finalUpChange == null) {
                                            f2VarP = e2.p(this.f10709t, f2Var2, null, new c(this.f10714y, null), 2, null);
                                        } else {
                                            finalUpChange.a();
                                            f2VarP = e2.p(this.f10709t, f2Var2, null, new d(this.f10714y, null), 2, null);
                                        }
                                        if (finalUpChange != null) {
                                            if (this.f10712w != null) {
                                                function1 = this.f10713x;
                                                if (function1 != null) {
                                                    function1.invoke(h2.e.d(finalUpChange.getPosition()));
                                                }
                                            } else {
                                                this.f10708s = cVar2;
                                                this.f10704o = finalUpChange;
                                                this.f10705p = f2VarP;
                                                this.f10707r = 5;
                                                objG = e2.g(cVar2, finalUpChange, this);
                                                if (objG != coroutine_suspended) {
                                                    pointerInputChange2 = (PointerInputChange) objG;
                                                    if (pointerInputChange2 != null) {
                                                        function2 = this.f10713x;
                                                        if (function2 != null) {
                                                            function2.invoke(h2.e.d(finalUpChange.getPosition()));
                                                        }
                                                    } else {
                                                        f2VarD2 = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new e(f2VarP, this.f10714y, null), 1, (Object) null);
                                                        if (this.f10710u != e2.f10660a) {
                                                            e2.p(this.f10709t, f2VarD2, null, new C0141f(this.f10710u, this.f10714y, pointerInputChange2, null), 2, null);
                                                        }
                                                        if (this.f10711v == null) {
                                                            this.f10708s = f2VarD2;
                                                            this.f10704o = finalUpChange;
                                                            this.f10705p = null;
                                                            this.f10707r = 6;
                                                            objT2 = e2.t(cVar2, null, this, 1, null);
                                                            if (objT2 != coroutine_suspended) {
                                                                PointerInputChange pointerInputChange5 = finalUpChange;
                                                                f2Var4 = f2VarD2;
                                                                pointerInputChange4 = pointerInputChange5;
                                                                finalUpChange2 = (PointerInputChange) objT2;
                                                                f2Var5 = f2Var4;
                                                                if (finalUpChange2 != null) {
                                                                    finalUpChange2.a();
                                                                    e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                                    this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                                } else {
                                                                    e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                                    function3 = this.f10713x;
                                                                    if (function3 != null) {
                                                                        function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            this.f10708s = cVar2;
                                                            this.f10704o = f2VarD2;
                                                            this.f10705p = finalUpChange;
                                                            this.f10706q = pointerInputChange2;
                                                            this.f10707r = 7;
                                                            objR2 = e2.r(cVar2, null, this, 1, null);
                                                            if (objR2 != coroutine_suspended) {
                                                                t2.c cVar4 = cVar2;
                                                                f2Var3 = f2VarD2;
                                                                pointerInputChange3 = pointerInputChange2;
                                                                cVar3 = cVar4;
                                                                z0Var2 = (z0) objR2;
                                                                if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                                                                    this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                                                                    this.f10708s = f2Var3;
                                                                    this.f10704o = null;
                                                                    this.f10705p = null;
                                                                    this.f10706q = null;
                                                                    this.f10707r = 8;
                                                                    if (e2.h(cVar3, this) != coroutine_suspended) {
                                                                        f2Var6 = f2Var3;
                                                                        e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                } else {
                                                                    if (z0Var2 instanceof z0.b) {
                                                                        f2Var5 = f2Var3;
                                                                        finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                                                                        pointerInputChange4 = finalUpChange;
                                                                    } else {
                                                                        if (z0Var2 instanceof z0.a) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        pointerInputChange4 = finalUpChange;
                                                                        f2Var5 = f2Var3;
                                                                        finalUpChange2 = null;
                                                                    }
                                                                    if (finalUpChange2 != null) {
                                                                        finalUpChange2.a();
                                                                        e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                                        this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                                    } else {
                                                                        e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                                        function3 = this.f10713x;
                                                                        if (function3 != null) {
                                                                            function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    this.f10711v.invoke(h2.e.d(pointerInputChange.getPosition()));
                                    this.f10708s = f2Var;
                                    this.f10704o = null;
                                    this.f10705p = null;
                                    this.f10707r = 4;
                                }
                            }
                            break;
                        }
                        return coroutine_suspended;
                    case 1:
                        cVar = (t2.c) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        objF = obj;
                        cVar2 = cVar;
                        pointerInputChange = (PointerInputChange) objF;
                        pointerInputChange.a();
                        f2VarD = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new i(this.f10714y, null), 1, (Object) null);
                        if (this.f10710u != e2.f10660a) {
                            e2.p(this.f10709t, f2VarD, null, new C0140a(this.f10710u, this.f10714y, pointerInputChange, null), 2, null);
                        }
                        f2Var = f2VarD;
                        if (this.f10711v != null) {
                            this.f10708s = cVar2;
                            this.f10704o = pointerInputChange;
                            this.f10705p = f2Var;
                            this.f10707r = 3;
                            objR = e2.r(cVar2, null, this, 1, null);
                            if (objR != coroutine_suspended) {
                                z0Var = (z0) objR;
                                if (!Intrinsics.areEqual(z0Var, z0.c.f11007a)) {
                                    if (z0Var instanceof z0.b) {
                                        finalUpChange = ((z0.b) z0Var).getFinalUpChange();
                                    } else {
                                        if (!(z0Var instanceof z0.a)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        finalUpChange = null;
                                    }
                                    f2Var2 = f2Var;
                                    if (finalUpChange == null) {
                                        f2VarP = e2.p(this.f10709t, f2Var2, null, new c(this.f10714y, null), 2, null);
                                    } else {
                                        finalUpChange.a();
                                        f2VarP = e2.p(this.f10709t, f2Var2, null, new d(this.f10714y, null), 2, null);
                                    }
                                    if (finalUpChange != null) {
                                        if (this.f10712w != null) {
                                            function1 = this.f10713x;
                                            if (function1 != null) {
                                                function1.invoke(h2.e.d(finalUpChange.getPosition()));
                                            }
                                        } else {
                                            this.f10708s = cVar2;
                                            this.f10704o = finalUpChange;
                                            this.f10705p = f2VarP;
                                            this.f10707r = 5;
                                            objG = e2.g(cVar2, finalUpChange, this);
                                            if (objG != coroutine_suspended) {
                                                pointerInputChange2 = (PointerInputChange) objG;
                                                if (pointerInputChange2 != null) {
                                                    function2 = this.f10713x;
                                                    if (function2 != null) {
                                                        function2.invoke(h2.e.d(finalUpChange.getPosition()));
                                                    }
                                                } else {
                                                    f2VarD2 = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new e(f2VarP, this.f10714y, null), 1, (Object) null);
                                                    if (this.f10710u != e2.f10660a) {
                                                        e2.p(this.f10709t, f2VarD2, null, new C0141f(this.f10710u, this.f10714y, pointerInputChange2, null), 2, null);
                                                    }
                                                    if (this.f10711v == null) {
                                                        this.f10708s = f2VarD2;
                                                        this.f10704o = finalUpChange;
                                                        this.f10705p = null;
                                                        this.f10707r = 6;
                                                        objT2 = e2.t(cVar2, null, this, 1, null);
                                                        if (objT2 != coroutine_suspended) {
                                                            PointerInputChange pointerInputChange6 = finalUpChange;
                                                            f2Var4 = f2VarD2;
                                                            pointerInputChange4 = pointerInputChange6;
                                                            finalUpChange2 = (PointerInputChange) objT2;
                                                            f2Var5 = f2Var4;
                                                            if (finalUpChange2 != null) {
                                                                finalUpChange2.a();
                                                                e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                                this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                            } else {
                                                                e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                                function3 = this.f10713x;
                                                                if (function3 != null) {
                                                                    function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        this.f10708s = cVar2;
                                                        this.f10704o = f2VarD2;
                                                        this.f10705p = finalUpChange;
                                                        this.f10706q = pointerInputChange2;
                                                        this.f10707r = 7;
                                                        objR2 = e2.r(cVar2, null, this, 1, null);
                                                        if (objR2 != coroutine_suspended) {
                                                            t2.c cVar5 = cVar2;
                                                            f2Var3 = f2VarD2;
                                                            pointerInputChange3 = pointerInputChange2;
                                                            cVar3 = cVar5;
                                                            z0Var2 = (z0) objR2;
                                                            if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                                                                this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                                                                this.f10708s = f2Var3;
                                                                this.f10704o = null;
                                                                this.f10705p = null;
                                                                this.f10706q = null;
                                                                this.f10707r = 8;
                                                                if (e2.h(cVar3, this) != coroutine_suspended) {
                                                                    f2Var6 = f2Var3;
                                                                    e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                                                    return Unit.INSTANCE;
                                                                }
                                                            } else {
                                                                if (z0Var2 instanceof z0.b) {
                                                                    f2Var5 = f2Var3;
                                                                    finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                                                                    pointerInputChange4 = finalUpChange;
                                                                } else {
                                                                    if (z0Var2 instanceof z0.a) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    pointerInputChange4 = finalUpChange;
                                                                    f2Var5 = f2Var3;
                                                                    finalUpChange2 = null;
                                                                }
                                                                if (finalUpChange2 != null) {
                                                                    finalUpChange2.a();
                                                                    e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                                    this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                                } else {
                                                                    e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                                    function3 = this.f10713x;
                                                                    if (function3 != null) {
                                                                        function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                                this.f10711v.invoke(h2.e.d(pointerInputChange.getPosition()));
                                this.f10708s = f2Var;
                                this.f10704o = null;
                                this.f10705p = null;
                                this.f10707r = 4;
                            }
                            break;
                        } else {
                            this.f10708s = cVar2;
                            this.f10704o = f2Var;
                            this.f10707r = 2;
                            objT = e2.t(cVar2, null, this, 1, null);
                            break;
                        }
                        return coroutine_suspended;
                    case 2:
                        f2Var = (f2) this.f10704o;
                        t2.c cVar6 = (t2.c) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        cVar2 = cVar6;
                        objT = obj;
                        finalUpChange = (PointerInputChange) objT;
                        f2Var2 = f2Var;
                        if (finalUpChange == null) {
                            f2VarP = e2.p(this.f10709t, f2Var2, null, new c(this.f10714y, null), 2, null);
                        } else {
                            finalUpChange.a();
                            f2VarP = e2.p(this.f10709t, f2Var2, null, new d(this.f10714y, null), 2, null);
                        }
                        if (finalUpChange != null) {
                            if (this.f10712w != null) {
                                this.f10708s = cVar2;
                                this.f10704o = finalUpChange;
                                this.f10705p = f2VarP;
                                this.f10707r = 5;
                                objG = e2.g(cVar2, finalUpChange, this);
                                if (objG != coroutine_suspended) {
                                    pointerInputChange2 = (PointerInputChange) objG;
                                    if (pointerInputChange2 != null) {
                                        function2 = this.f10713x;
                                        if (function2 != null) {
                                            function2.invoke(h2.e.d(finalUpChange.getPosition()));
                                        }
                                    } else {
                                        f2VarD2 = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new e(f2VarP, this.f10714y, null), 1, (Object) null);
                                        if (this.f10710u != e2.f10660a) {
                                            e2.p(this.f10709t, f2VarD2, null, new C0141f(this.f10710u, this.f10714y, pointerInputChange2, null), 2, null);
                                        }
                                        if (this.f10711v == null) {
                                            this.f10708s = f2VarD2;
                                            this.f10704o = finalUpChange;
                                            this.f10705p = null;
                                            this.f10707r = 6;
                                            objT2 = e2.t(cVar2, null, this, 1, null);
                                            if (objT2 != coroutine_suspended) {
                                                PointerInputChange pointerInputChange7 = finalUpChange;
                                                f2Var4 = f2VarD2;
                                                pointerInputChange4 = pointerInputChange7;
                                                finalUpChange2 = (PointerInputChange) objT2;
                                                f2Var5 = f2Var4;
                                                if (finalUpChange2 != null) {
                                                    finalUpChange2.a();
                                                    e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                    this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                } else {
                                                    e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                    function3 = this.f10713x;
                                                    if (function3 != null) {
                                                        function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f10708s = cVar2;
                                            this.f10704o = f2VarD2;
                                            this.f10705p = finalUpChange;
                                            this.f10706q = pointerInputChange2;
                                            this.f10707r = 7;
                                            objR2 = e2.r(cVar2, null, this, 1, null);
                                            if (objR2 != coroutine_suspended) {
                                                t2.c cVar7 = cVar2;
                                                f2Var3 = f2VarD2;
                                                pointerInputChange3 = pointerInputChange2;
                                                cVar3 = cVar7;
                                                z0Var2 = (z0) objR2;
                                                if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                                                    this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                                                    this.f10708s = f2Var3;
                                                    this.f10704o = null;
                                                    this.f10705p = null;
                                                    this.f10706q = null;
                                                    this.f10707r = 8;
                                                    if (e2.h(cVar3, this) != coroutine_suspended) {
                                                        f2Var6 = f2Var3;
                                                        e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                                        return Unit.INSTANCE;
                                                    }
                                                } else {
                                                    if (z0Var2 instanceof z0.b) {
                                                        f2Var5 = f2Var3;
                                                        finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                                                        pointerInputChange4 = finalUpChange;
                                                    } else {
                                                        if (z0Var2 instanceof z0.a) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        pointerInputChange4 = finalUpChange;
                                                        f2Var5 = f2Var3;
                                                        finalUpChange2 = null;
                                                    }
                                                    if (finalUpChange2 != null) {
                                                        finalUpChange2.a();
                                                        e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                        this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                    } else {
                                                        e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                        function3 = this.f10713x;
                                                        if (function3 != null) {
                                                            function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            }
                            function1 = this.f10713x;
                            if (function1 != null) {
                                function1.invoke(h2.e.d(finalUpChange.getPosition()));
                            }
                        }
                        return Unit.INSTANCE;
                    case 3:
                        f2Var = (f2) this.f10705p;
                        pointerInputChange = (PointerInputChange) this.f10704o;
                        cVar2 = (t2.c) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        objR = obj;
                        z0Var = (z0) objR;
                        if (!Intrinsics.areEqual(z0Var, z0.c.f11007a)) {
                            if (z0Var instanceof z0.b) {
                                finalUpChange = ((z0.b) z0Var).getFinalUpChange();
                            } else {
                                if (!(z0Var instanceof z0.a)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                finalUpChange = null;
                            }
                            f2Var2 = f2Var;
                            if (finalUpChange == null) {
                                f2VarP = e2.p(this.f10709t, f2Var2, null, new c(this.f10714y, null), 2, null);
                            } else {
                                finalUpChange.a();
                                f2VarP = e2.p(this.f10709t, f2Var2, null, new d(this.f10714y, null), 2, null);
                            }
                            if (finalUpChange != null) {
                                if (this.f10712w != null) {
                                    function1 = this.f10713x;
                                    if (function1 != null) {
                                        function1.invoke(h2.e.d(finalUpChange.getPosition()));
                                    }
                                } else {
                                    this.f10708s = cVar2;
                                    this.f10704o = finalUpChange;
                                    this.f10705p = f2VarP;
                                    this.f10707r = 5;
                                    objG = e2.g(cVar2, finalUpChange, this);
                                    if (objG != coroutine_suspended) {
                                        pointerInputChange2 = (PointerInputChange) objG;
                                        if (pointerInputChange2 != null) {
                                            function2 = this.f10713x;
                                            if (function2 != null) {
                                                function2.invoke(h2.e.d(finalUpChange.getPosition()));
                                            }
                                        } else {
                                            f2VarD2 = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new e(f2VarP, this.f10714y, null), 1, (Object) null);
                                            if (this.f10710u != e2.f10660a) {
                                                e2.p(this.f10709t, f2VarD2, null, new C0141f(this.f10710u, this.f10714y, pointerInputChange2, null), 2, null);
                                            }
                                            if (this.f10711v == null) {
                                                this.f10708s = f2VarD2;
                                                this.f10704o = finalUpChange;
                                                this.f10705p = null;
                                                this.f10707r = 6;
                                                objT2 = e2.t(cVar2, null, this, 1, null);
                                                if (objT2 != coroutine_suspended) {
                                                    PointerInputChange pointerInputChange8 = finalUpChange;
                                                    f2Var4 = f2VarD2;
                                                    pointerInputChange4 = pointerInputChange8;
                                                    finalUpChange2 = (PointerInputChange) objT2;
                                                    f2Var5 = f2Var4;
                                                    if (finalUpChange2 != null) {
                                                        finalUpChange2.a();
                                                        e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                        this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                    } else {
                                                        e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                        function3 = this.f10713x;
                                                        if (function3 != null) {
                                                            function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.f10708s = cVar2;
                                                this.f10704o = f2VarD2;
                                                this.f10705p = finalUpChange;
                                                this.f10706q = pointerInputChange2;
                                                this.f10707r = 7;
                                                objR2 = e2.r(cVar2, null, this, 1, null);
                                                if (objR2 != coroutine_suspended) {
                                                    t2.c cVar8 = cVar2;
                                                    f2Var3 = f2VarD2;
                                                    pointerInputChange3 = pointerInputChange2;
                                                    cVar3 = cVar8;
                                                    z0Var2 = (z0) objR2;
                                                    if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                                                        this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                                                        this.f10708s = f2Var3;
                                                        this.f10704o = null;
                                                        this.f10705p = null;
                                                        this.f10706q = null;
                                                        this.f10707r = 8;
                                                        if (e2.h(cVar3, this) != coroutine_suspended) {
                                                            f2Var6 = f2Var3;
                                                            e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                                            return Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        if (z0Var2 instanceof z0.b) {
                                                            f2Var5 = f2Var3;
                                                            finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                                                            pointerInputChange4 = finalUpChange;
                                                        } else {
                                                            if (z0Var2 instanceof z0.a) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            pointerInputChange4 = finalUpChange;
                                                            f2Var5 = f2Var3;
                                                            finalUpChange2 = null;
                                                        }
                                                        if (finalUpChange2 != null) {
                                                            finalUpChange2.a();
                                                            e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                                            this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                                        } else {
                                                            e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                                            function3 = this.f10713x;
                                                            if (function3 != null) {
                                                                function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        this.f10711v.invoke(h2.e.d(pointerInputChange.getPosition()));
                        this.f10708s = f2Var;
                        this.f10704o = null;
                        this.f10705p = null;
                        this.f10707r = 4;
                        break;
                        return coroutine_suspended;
                    case 4:
                        f2Var = (f2) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        e2.p(this.f10709t, f2Var, null, new b(this.f10714y, null), 2, null);
                        return Unit.INSTANCE;
                    case 5:
                        f2VarP = (f2) this.f10705p;
                        finalUpChange = (PointerInputChange) this.f10704o;
                        cVar2 = (t2.c) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        objG = obj;
                        pointerInputChange2 = (PointerInputChange) objG;
                        if (pointerInputChange2 != null) {
                            f2VarD2 = kotlinx.coroutines.i.d(this.f10709t, (CoroutineContext) null, e2.l(), new e(f2VarP, this.f10714y, null), 1, (Object) null);
                            if (this.f10710u != e2.f10660a) {
                                e2.p(this.f10709t, f2VarD2, null, new C0141f(this.f10710u, this.f10714y, pointerInputChange2, null), 2, null);
                            }
                            if (this.f10711v == null) {
                                this.f10708s = f2VarD2;
                                this.f10704o = finalUpChange;
                                this.f10705p = null;
                                this.f10707r = 6;
                                objT2 = e2.t(cVar2, null, this, 1, null);
                                if (objT2 != coroutine_suspended) {
                                    PointerInputChange pointerInputChange9 = finalUpChange;
                                    f2Var4 = f2VarD2;
                                    pointerInputChange4 = pointerInputChange9;
                                    finalUpChange2 = (PointerInputChange) objT2;
                                    f2Var5 = f2Var4;
                                    if (finalUpChange2 != null) {
                                        finalUpChange2.a();
                                        e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                        this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                    } else {
                                        e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                        function3 = this.f10713x;
                                        if (function3 != null) {
                                            function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                        }
                                    }
                                }
                            } else {
                                this.f10708s = cVar2;
                                this.f10704o = f2VarD2;
                                this.f10705p = finalUpChange;
                                this.f10706q = pointerInputChange2;
                                this.f10707r = 7;
                                objR2 = e2.r(cVar2, null, this, 1, null);
                                if (objR2 != coroutine_suspended) {
                                    t2.c cVar9 = cVar2;
                                    f2Var3 = f2VarD2;
                                    pointerInputChange3 = pointerInputChange2;
                                    cVar3 = cVar9;
                                    z0Var2 = (z0) objR2;
                                    if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                                        this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                                        this.f10708s = f2Var3;
                                        this.f10704o = null;
                                        this.f10705p = null;
                                        this.f10706q = null;
                                        this.f10707r = 8;
                                        if (e2.h(cVar3, this) != coroutine_suspended) {
                                            f2Var6 = f2Var3;
                                            e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                            return Unit.INSTANCE;
                                        }
                                    } else {
                                        if (z0Var2 instanceof z0.b) {
                                            f2Var5 = f2Var3;
                                            finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                                            pointerInputChange4 = finalUpChange;
                                        } else {
                                            if (z0Var2 instanceof z0.a) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            pointerInputChange4 = finalUpChange;
                                            f2Var5 = f2Var3;
                                            finalUpChange2 = null;
                                        }
                                        if (finalUpChange2 != null) {
                                            finalUpChange2.a();
                                            e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                                            this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                                        } else {
                                            e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                                            function3 = this.f10713x;
                                            if (function3 != null) {
                                                function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        function2 = this.f10713x;
                        if (function2 != null) {
                            function2.invoke(h2.e.d(finalUpChange.getPosition()));
                        }
                        return Unit.INSTANCE;
                    case 6:
                        pointerInputChange4 = (PointerInputChange) this.f10704o;
                        f2Var4 = (f2) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        objT2 = obj;
                        finalUpChange2 = (PointerInputChange) objT2;
                        f2Var5 = f2Var4;
                        if (finalUpChange2 != null) {
                            finalUpChange2.a();
                            e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                            this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                        } else {
                            e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                            function3 = this.f10713x;
                            if (function3 != null) {
                                function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                            }
                        }
                        return Unit.INSTANCE;
                    case 7:
                        pointerInputChange3 = (PointerInputChange) this.f10706q;
                        finalUpChange = (PointerInputChange) this.f10705p;
                        f2Var3 = (f2) this.f10704o;
                        cVar3 = (t2.c) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        objR2 = obj;
                        z0Var2 = (z0) objR2;
                        if (Intrinsics.areEqual(z0Var2, z0.c.f11007a)) {
                            this.f10711v.invoke(h2.e.d(pointerInputChange3.getPosition()));
                            this.f10708s = f2Var3;
                            this.f10704o = null;
                            this.f10705p = null;
                            this.f10706q = null;
                            this.f10707r = 8;
                            if (e2.h(cVar3, this) != coroutine_suspended) {
                                f2Var6 = f2Var3;
                                e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        if (z0Var2 instanceof z0.b) {
                            f2Var5 = f2Var3;
                            finalUpChange2 = ((z0.b) z0Var2).getFinalUpChange();
                            pointerInputChange4 = finalUpChange;
                        } else {
                            if (z0Var2 instanceof z0.a) {
                                throw new NoWhenBranchMatchedException();
                            }
                            pointerInputChange4 = finalUpChange;
                            f2Var5 = f2Var3;
                            finalUpChange2 = null;
                        }
                        if (finalUpChange2 != null) {
                            finalUpChange2.a();
                            e2.p(this.f10709t, f2Var5, null, new g(this.f10714y, null), 2, null);
                            this.f10712w.invoke(h2.e.d(finalUpChange2.getPosition()));
                        } else {
                            e2.p(this.f10709t, f2Var5, null, new h(this.f10714y, null), 2, null);
                            function3 = this.f10713x;
                            if (function3 != null) {
                                function3.invoke(h2.e.d(pointerInputChange4.getPosition()));
                            }
                        }
                        return Unit.INSTANCE;
                    case 8:
                        f2 f2Var7 = (f2) this.f10708s;
                        ResultKt.throwOnFailure(obj);
                        f2Var6 = f2Var7;
                        e2.p(this.f10709t, f2Var6, null, new j(this.f10714y, null), 2, null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(j0 j0Var, Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super h2.e, Unit> function1, Function1<? super h2.e, Unit> function2, Function1<? super h2.e, Unit> function4, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f10699q = j0Var;
            this.f10700r = function3;
            this.f10701s = function1;
            this.f10702t = function2;
            this.f10703u = function4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f10699q, this.f10700r, this.f10701s, this.f10702t, this.f10703u, continuation);
            fVar.f10698p = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10697o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f10698p;
                l1 l1Var = new l1(this.f10699q);
                j0 j0Var = this.f10699q;
                a aVar = new a(p0Var, this.f10700r, this.f10701s, this.f10702t, this.f10703u, l1Var, null);
                this.f10697o = 1;
                if (y0.d(j0Var, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", i = {0}, l = {498, 500}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10740o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10741p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f2 f10742q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> f10743r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(f2 f2Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f10742q = f2Var;
            this.f10743r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f10742q, this.f10743r, continuation);
            gVar.f10741p = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10740o;
            if (i6 != 0) {
                if (i6 == 1) {
                    p0Var = (p0) this.f10741p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            p0Var = (p0) this.f10741p;
            if (androidx.compose.foundation.j0.isDetectTapGesturesImmediateCoroutineDispatchEnabled) {
                f2 f2Var = this.f10742q;
                this.f10741p = p0Var;
                this.f10740o = 1;
                if (f2Var.join(this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            Function2<p0, Continuation<? super Unit>, Object> function2 = this.f10743r;
            this.f10741p = null;
            this.f10740o = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {384}, m = "waitForLongPress", n = {"result"}, s = {"L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10744o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10745p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10746q;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10745p = obj;
            this.f10746q |= androidx.customview.widget.a.INVALID_ID;
            return e2.q(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", i = {0, 1}, l = {386, 409}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n88#2:547\n35#2,5:548\n89#2:553\n103#2:554\n35#2,5:555\n104#2:560\n103#2:561\n35#2,5:562\n104#2:567\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n*L\n387#1:547\n387#1:548,5\n387#1:553\n399#1:554\n399#1:555,5\n399#1:560\n410#1:561\n410#1:562,5\n410#1:567\n*E\n"})
    static final class i extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10747o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10748p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f10749q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<z0> f10750r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(q qVar, Ref.ObjectRef<z0> objectRef, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f10749q = qVar;
            this.f10750r = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f10749q, this.f10750r, continuation);
            iVar.f10748p = obj;
            return iVar;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0050  */
        /* JADX WARN: Code duplicated, block: B:21:0x0062  */
        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d3 A[LOOP:1: B:16:0x004e->B:41:0x00d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:48:0x005c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:0x0096 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a7 -> B:34:0x00aa). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.e2.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 1, 1}, l = {352, 366}, m = "waitForUpOrCancellation", n = {"$this$waitForUpOrCancellation", "pass", "$this$waitForUpOrCancellation", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10751o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10752p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f10753q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10754r;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10753q = obj;
            this.f10754r |= androidx.customview.widget.a.INVALID_ID;
            return e2.s(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object e(@org.jetbrains.annotations.NotNull t2.c r7, boolean r8, @org.jetbrains.annotations.NotNull t2.q r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t2.PointerInputChange> r10) {
        /*
            boolean r0 = r10 instanceof d0.e2.b
            if (r0 == 0) goto L13
            r0 = r10
            d0.e2$b r0 = (d0.e2.b) r0
            int r1 = r0.f10666s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10666s = r1
            goto L18
        L13:
            d0.e2$b r0 = new d0.e2$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f10665r
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10666s
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r7 = r0.f10664q
            java.lang.Object r8 = r0.f10663p
            t2.q r8 = (t2.q) r8
            java.lang.Object r9 = r0.f10662o
            t2.c r9 = (t2.c) r9
            kotlin.ResultKt.throwOnFailure(r10)
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L51
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r10)
        L42:
            r0.f10662o = r7
            r0.f10663p = r9
            r0.f10664q = r8
            r0.f10666s = r3
            java.lang.Object r10 = r7.W1(r9, r0)
            if (r10 != r1) goto L51
            return r1
        L51:
            t2.o r10 = (t2.o) r10
            r2 = 2
            r4 = 0
            r5 = 0
            boolean r2 = n(r10, r8, r5, r2, r4)
            if (r2 == 0) goto L42
            java.util.List r7 = r10.c()
            java.lang.Object r7 = r7.get(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.e2.e(t2.c, boolean, t2.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object f(t2.c cVar, boolean z5, q qVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            qVar = q.Main;
        }
        return e(cVar, z5, qVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(t2.c cVar, PointerInputChange pointerInputChange, Continuation<? super PointerInputChange> continuation) {
        return cVar.e1(cVar.getViewConfiguration().e(), new c(pointerInputChange, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[LOOP:0: B:19:0x0053->B:20:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b A[LOOP:1: B:22:0x006c->B:26:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x006e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(t2.c r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof d0.e2.d
            if (r0 == 0) goto L13
            r0 = r9
            d0.e2$d r0 = (d0.e2.d) r0
            int r1 = r0.f10673q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10673q = r1
            goto L18
        L13:
            d0.e2$d r0 = new d0.e2$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f10672p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10673q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f10671o
            t2.c r8 = (t2.c) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
        L38:
            r0.f10671o = r8
            r0.f10673q = r3
            r9 = 0
            java.lang.Object r9 = t2.c.D1(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            t2.o r9 = (t2.o) r9
            java.util.List r2 = r9.c()
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L53:
            if (r6 >= r4) goto L61
            java.lang.Object r7 = r2.get(r6)
            t2.a0 r7 = (t2.PointerInputChange) r7
            r7.a()
            int r6 = r6 + 1
            goto L53
        L61:
            java.util.List r9 = r9.c()
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L6c:
            if (r5 >= r2) goto L7e
            java.lang.Object r4 = r9.get(r5)
            t2.a0 r4 = (t2.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L7b
            goto L38
        L7b:
            int r5 = r5 + 1
            goto L6c
        L7e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.e2.h(t2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final Object i(@NotNull j0 j0Var, @NotNull Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, @Nullable Function1<? super h2.e, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new e(j0Var, function3, function1, new l1(j0Var), null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Nullable
    public static final Object j(@NotNull j0 j0Var, @Nullable Function1<? super h2.e, Unit> function1, @Nullable Function1<? super h2.e, Unit> function2, @NotNull Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, @Nullable Function1<? super h2.e, Unit> function4, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new f(j0Var, function3, function2, function1, function4, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public static /* synthetic */ Object k(j0 j0Var, Function1 function1, Function1 function2, Function3 function3, Function1 function4, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = null;
        }
        if ((i6 & 2) != 0) {
            function2 = null;
        }
        if ((i6 & 4) != 0) {
            function3 = f10660a;
        }
        if ((i6 & 8) != 0) {
            function4 = null;
        }
        return j(j0Var, function1, function2, function3, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 l() {
        return androidx.compose.foundation.j0.isDetectTapGesturesImmediateCoroutineDispatchEnabled ? r0.UNDISPATCHED : r0.DEFAULT;
    }

    public static final boolean m(@NotNull o oVar, boolean z5, boolean z6) {
        if (z6) {
            List<PointerInputChange> listC = oVar.c();
            int size = listC.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    if (t.b(oVar.getButtons())) {
                        break;
                    }
                    return false;
                }
                if (!o0.g(listC.get(i6).getType(), o0.INSTANCE.b())) {
                    break;
                }
                i6++;
            }
        }
        List<PointerInputChange> listC2 = oVar.c();
        int size2 = listC2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            PointerInputChange pointerInputChange = listC2.get(i7);
            if (!(z5 ? p.a(pointerInputChange) : p.b(pointerInputChange))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean n(o oVar, boolean z5, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = f2.a();
        }
        return m(oVar, z5, z6);
    }

    private static final f2 o(p0 p0Var, f2 f2Var, r0 r0Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, r0Var, new g(f2Var, function2, null), 1, (Object) null);
    }

    static /* synthetic */ f2 p(p0 p0Var, f2 f2Var, r0 r0Var, Function2 function2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            r0Var = l();
        }
        return o(p0Var, f2Var, r0Var, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object q(@NotNull t2.c cVar, @NotNull q qVar, @NotNull Continuation<? super z0> continuation) {
        h hVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i6 = hVar.f10746q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f10746q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.f10745p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f10746q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = z0.a.f11005a;
                long jF = cVar.getViewConfiguration().f();
                i iVar = new i(qVar, objectRef2, null);
                hVar.f10744o = objectRef2;
                hVar.f10746q = 1;
                if (cVar.f0(jF, iVar, hVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) hVar.f10744o;
                ResultKt.throwOnFailure(obj);
            }
            return objectRef.element;
        } catch (r unused) {
            return z0.c.f11007a;
        }
    }

    public static /* synthetic */ Object r(t2.c cVar, q qVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            qVar = q.Main;
        }
        return q(cVar, qVar, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec A[LOOP:1: B:23:0x007f->B:45:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c6 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object s(@org.jetbrains.annotations.NotNull t2.c r17, @org.jetbrains.annotations.NotNull t2.q r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t2.PointerInputChange> r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.e2.s(t2.c, t2.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object t(t2.c cVar, q qVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            qVar = q.Main;
        }
        return s(cVar, qVar, continuation);
    }
}
