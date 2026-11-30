package p001d0;

import java.util.List;
import kotlin.Metadata;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u008d\u0001\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u0003*\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0016\u001a\u00020\u0003*\u00020\u00002/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u001c\u001a\u00020\u0012*\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010 \u001a\u00020\u0018*\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u0018H\u0000¢\u0006\u0004\b \u0010!\u001a \u0010\"\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\"\u0010#\u001a\u001e\u0010%\u001a\u00020$*\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b%\u0010#\u001aN\u0010-\u001a\u00020'*\u00020&2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0+¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b-\u0010.\";\u00101\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u001a\u00106\u001a\u00020)8BX\u0082\u0004¢\u0006\f\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lt2/j0;", "Lkotlin/Function1;", "Lh2/e;", "", "onDoubleTap", "onLongPress", "Lkotlin/Function3;", "Ld0/k1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onPress", "onTap", "j", "(Lt2/j0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/c;", "h", "(Lt2/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/a0;", "firstUp", "g", "(Lt2/c;Lt2/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lt2/j0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireUnconsumed", "Lt2/q;", "pass", "e", "(Lt2/c;ZLt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/o;", "onlyPrimaryMouseButton", "m", "(Lt2/o;ZZ)Z", "s", "(Lt2/c;Lt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld0/z0;", "q", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "resetJob", "Lkotlinx/coroutines/r0;", "start", "Lkotlin/Function2;", "block", "o", "(Lkotlinx/coroutines/p0;Lkotlinx/coroutines/f2;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "a", "Lkotlin/jvm/functions/Function3;", "NoPressGesture", "l", "()Lkotlinx/coroutines/r0;", "getCoroutineStartForCurrentDispatchBehavior$annotations", "()V", "coroutineStartForCurrentDispatchBehavior", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n35#2,5:547\n103#2:552\n35#2,5:553\n104#2:558\n88#2:559\n35#2,5:560\n89#2:565\n88#2:566\n35#2,5:567\n89#2:572\n88#2:573\n35#2,5:574\n89#2:579\n103#2:580\n35#2,5:581\n104#2:586\n103#2:587\n35#2,5:588\n104#2:593\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n210#1:547,5\n211#1:552\n211#1:553,5\n211#1:558\n321#1:559\n321#1:560,5\n321#1:565\n324#1:566\n324#1:567,5\n324#1:572\n353#1:573\n353#1:574,5\n353#1:579\n359#1:580\n359#1:581,5\n359#1:586\n367#1:587\n367#1:588,5\n367#1:593\n*E\n"})
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function3<k1, h2.e, Continuation<? super Unit>, Object> f10429a = new a(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<k1, h2.e, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10430o;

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
            if (this.f10430o != 0) {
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
        Object f10431o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10432p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f10433q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f10434r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f10435s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10434r = obj;
            this.f10435s |= androidx.customview.widget.a.INVALID_ID;
            return e2.e(null, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "Lt2/a0;", "<anonymous>", "(Lt2/c;)Lt2/a0;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {227}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    static final class c extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super PointerInputChange>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f10436o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10437p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f10438q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ PointerInputChange f10439r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10439r = pointerInputChange;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f10439r, continuation);
            cVar.f10438q = obj;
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
                int r1 = r11.f10437p
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                long r3 = r11.f10436o
                java.lang.Object r1 = r11.f10438q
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
                java.lang.Object r12 = r11.f10438q
                t2.c r12 = (t2.c) r12
                t2.a0 r1 = r11.f10439r
                long r3 = r1.getUptimeMillis()
                androidx.compose.ui.platform.j3 r1 = r12.getViewConfiguration()
                long r5 = r1.a()
                long r3 = r3 + r5
                r5 = r12
            L36:
                r11.f10438q = r5
                r11.f10436o = r3
                r11.f10437p = r2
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
        Object f10440o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10441p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10442q;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10441p = obj;
            this.f10442q |= androidx.customview.widget.a.INVALID_ID;
            return e2.h(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10443o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10444p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j0 f10445q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10446r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10447s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l1 f10448t;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0, 0, 1}, l = {251, 257}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "resetJob", "resetJob"}, s = {"L$0", "L$1", "L$0"})
        @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f10449o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f10450p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private /* synthetic */ Object f10451q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p0 f10452r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10453s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10454t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ l1 f10455u;

            /* JADX INFO: renamed from: d0.e2$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
            static final class C0139a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10456o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10457p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10458q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10459r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0139a(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0139a> continuation) {
                    super(2, continuation);
                    this.f10457p = function3;
                    this.f10458q = l1Var;
                    this.f10459r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0139a(this.f10457p, this.f10458q, this.f10459r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10456o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10457p;
                        l1 l1Var = this.f10458q;
                        h2.e eVarD = h2.e.d(this.f10459r.getPosition());
                        this.f10456o = 1;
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
                int f10460o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10461p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(l1 l1Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f10461p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f10461p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10460o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10461p.g();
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
                int f10462o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10463p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(l1 l1Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f10463p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f10463p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10462o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10463p.j();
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
                int f10464o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10465p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(l1 l1Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f10465p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f10465p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10464o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        l1 l1Var = this.f10465p;
                        this.f10464o = 1;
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
                this.f10452r = p0Var;
                this.f10453s = function3;
                this.f10454t = function1;
                this.f10455u = l1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10452r, this.f10453s, this.f10454t, this.f10455u, continuation);
                aVar.f10451q = obj;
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
                int i6 = this.f10450p;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    cVar = (t2.c) this.f10451q;
                    f2 f2VarD = kotlinx.coroutines.i.d(this.f10452r, (CoroutineContext) null, e2.l(), new d(this.f10455u, null), 1, (Object) null);
                    this.f10451q = cVar;
                    this.f10449o = f2VarD;
                    this.f10450p = 1;
                    objF = e2.f(cVar, false, null, this, 3, null);
                    if (objF != coroutine_suspended) {
                        f2Var = f2VarD;
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    f2 f2Var3 = (f2) this.f10449o;
                    t2.c cVar2 = (t2.c) this.f10451q;
                    ResultKt.throwOnFailure(obj);
                    f2Var = f2Var3;
                    cVar = cVar2;
                    objF = obj;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f2 f2Var4 = (f2) this.f10451q;
                    ResultKt.throwOnFailure(obj);
                    f2Var2 = f2Var4;
                    objT = obj;
                }
                pointerInputChange = (PointerInputChange) objT;
                if (pointerInputChange == null) {
                    e2.p(this.f10452r, f2Var2, null, new b(this.f10455u, null), 2, null);
                } else {
                    pointerInputChange.a();
                    e2.p(this.f10452r, f2Var2, null, new c(this.f10455u, null), 2, null);
                    function1 = this.f10454t;
                    if (function1 != null) {
                        function1.invoke(h2.e.d(pointerInputChange.getPosition()));
                    }
                }
                return Unit.INSTANCE;
                PointerInputChange pointerInputChange2 = (PointerInputChange) objF;
                pointerInputChange2.a();
                if (this.f10453s != e2.f10429a) {
                    e2.p(this.f10452r, f2Var, null, new C0139a(this.f10453s, this.f10455u, pointerInputChange2, null), 2, null);
                }
                this.f10451q = f2Var;
                this.f10449o = null;
                this.f10450p = 2;
                objT = e2.t(cVar, null, this, 1, null);
                if (objT != coroutine_suspended) {
                    f2Var2 = f2Var;
                    pointerInputChange = (PointerInputChange) objT;
                    if (pointerInputChange == null) {
                        e2.p(this.f10452r, f2Var2, null, new b(this.f10455u, null), 2, null);
                    } else {
                        pointerInputChange.a();
                        e2.p(this.f10452r, f2Var2, null, new c(this.f10455u, null), 2, null);
                        function1 = this.f10454t;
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
            this.f10445q = j0Var;
            this.f10446r = function3;
            this.f10447s = function1;
            this.f10448t = l1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f10445q, this.f10446r, this.f10447s, this.f10448t, continuation);
            eVar.f10444p = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10443o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f10444p;
                j0 j0Var = this.f10445q;
                a aVar = new a(p0Var, this.f10446r, this.f10447s, this.f10448t, null);
                this.f10443o = 1;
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
        int f10466o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10467p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j0 f10468q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10469r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10470s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10471t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10472u;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 2, 2, 2, 3, 4, 4, 4, 5, 5, 6, 6, 6, 6, 7}, l = {105, 116, 119, 122, 149, 167, 169, 180}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "resetJob", "$this$awaitEachGesture", "down", "resetJob", "resetJob", "$this$awaitEachGesture", "upOrCancel", "cancelOrReleaseJob", "resetJob", "upOrCancel", "$this$awaitEachGesture", "resetJob", "upOrCancel", "secondDown", "resetJob"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f10473o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f10474p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            Object f10475q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f10476r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private /* synthetic */ Object f10477s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p0 f10478t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10479u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10480v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10481w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Function1<h2.e, Unit> f10482x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ l1 f10483y;

            /* JADX INFO: renamed from: d0.e2$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
            static final class C0140a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10484o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10485p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10486q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10487r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0140a(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0140a> continuation) {
                    super(2, continuation);
                    this.f10485p = function3;
                    this.f10486q = l1Var;
                    this.f10487r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0140a(this.f10485p, this.f10486q, this.f10487r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10484o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10485p;
                        l1 l1Var = this.f10486q;
                        h2.e eVarD = h2.e.d(this.f10487r.getPosition());
                        this.f10484o = 1;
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
                int f10488o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10489p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(l1 l1Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f10489p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f10489p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10488o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10489p.j();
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
                int f10490o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10491p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(l1 l1Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f10491p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f10491p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10490o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10491p.g();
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
                int f10492o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10493p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(l1 l1Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f10493p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f10493p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10492o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10493p.j();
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
                int f10494o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ f2 f10495p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10496q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(f2 f2Var, l1 l1Var, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.f10495p = f2Var;
                    this.f10496q = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.f10495p, this.f10496q, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
                
                    if (r5.q(r4) == r0) goto L15;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r4.f10494o
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L37
                    L12:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L1a:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L2c
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r5)
                        kotlinx.coroutines.f2 r5 = r4.f10495p
                        r4.f10494o = r3
                        java.lang.Object r5 = r5.join(r4)
                        if (r5 != r0) goto L2c
                        goto L36
                    L2c:
                        d0.l1 r5 = r4.f10496q
                        r4.f10494o = r2
                        java.lang.Object r4 = r5.q(r4)
                        if (r4 != r0) goto L37
                    L36:
                        return r0
                    L37:
                        kotlin.Unit r4 = kotlin.Unit.INSTANCE
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: d0.e2.f.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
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
                int f10497o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function3<k1, h2.e, Continuation<? super Unit>, Object> f10498p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ l1 f10499q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ PointerInputChange f10500r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0141f(Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, l1 l1Var, PointerInputChange pointerInputChange, Continuation<? super C0141f> continuation) {
                    super(2, continuation);
                    this.f10498p = function3;
                    this.f10499q = l1Var;
                    this.f10500r = pointerInputChange;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0141f(this.f10498p, this.f10499q, this.f10500r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10497o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<k1, h2.e, Continuation<? super Unit>, Object> function3 = this.f10498p;
                        l1 l1Var = this.f10499q;
                        h2.e eVarD = h2.e.d(this.f10500r.getPosition());
                        this.f10497o = 1;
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
                int f10501o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10502p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(l1 l1Var, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.f10502p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new g(this.f10502p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10501o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10502p.j();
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
                int f10503o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10504p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(l1 l1Var, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.f10504p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new h(this.f10504p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10503o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10504p.g();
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
                int f10505o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10506p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(l1 l1Var, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.f10506p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new i(this.f10506p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10505o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        l1 l1Var = this.f10506p;
                        this.f10505o = 1;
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
                int f10507o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ l1 f10508p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(l1 l1Var, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.f10508p = l1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new j(this.f10508p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10507o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f10508p.j();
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
                this.f10478t = p0Var;
                this.f10479u = function3;
                this.f10480v = function1;
                this.f10481w = function2;
                this.f10482x = function4;
                this.f10483y = l1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10478t, this.f10479u, this.f10480v, this.f10481w, this.f10482x, this.f10483y, continuation);
                aVar.f10477s = obj;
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
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r23) throws kotlin.NoWhenBranchMatchedException {
                /*
                    Method dump skipped, instruction units count: 728
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: d0.e2.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(j0 j0Var, Function3<? super k1, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super h2.e, Unit> function1, Function1<? super h2.e, Unit> function2, Function1<? super h2.e, Unit> function4, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f10468q = j0Var;
            this.f10469r = function3;
            this.f10470s = function1;
            this.f10471t = function2;
            this.f10472u = function4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f10468q, this.f10469r, this.f10470s, this.f10471t, this.f10472u, continuation);
            fVar.f10467p = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10466o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f10467p;
                l1 l1Var = new l1(this.f10468q);
                j0 j0Var = this.f10468q;
                a aVar = new a(p0Var, this.f10469r, this.f10470s, this.f10471t, this.f10472u, l1Var, null);
                this.f10466o = 1;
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
        int f10509o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10510p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f2 f10511q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> f10512r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(f2 f2Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f10511q = f2Var;
            this.f10512r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f10511q, this.f10512r, continuation);
            gVar.f10510p = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f10509o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L49
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                java.lang.Object r1 = r4.f10510p
                kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3b
            L22:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.f10510p
                r1 = r5
                kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
                boolean r5 = androidx.compose.foundation.j0.isDetectTapGesturesImmediateCoroutineDispatchEnabled
                if (r5 == 0) goto L3b
                kotlinx.coroutines.f2 r5 = r4.f10511q
                r4.f10510p = r1
                r4.f10509o = r3
                java.lang.Object r5 = r5.join(r4)
                if (r5 != r0) goto L3b
                goto L48
            L3b:
                kotlin.jvm.functions.Function2<kotlinx.coroutines.p0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.f10512r
                r3 = 0
                r4.f10510p = r3
                r4.f10509o = r2
                java.lang.Object r4 = r5.invoke(r1, r4)
                if (r4 != r0) goto L49
            L48:
                return r0
            L49:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.e2.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {384}, m = "waitForLongPress", n = {"result"}, s = {"L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10513o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10514p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10515q;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10514p = obj;
            this.f10515q |= androidx.customview.widget.a.INVALID_ID;
            return e2.q(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", i = {0, 1}, l = {386, 409}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,546:1\n88#2:547\n35#2,5:548\n89#2:553\n103#2:554\n35#2,5:555\n104#2:560\n103#2:561\n35#2,5:562\n104#2:567\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n*L\n387#1:547\n387#1:548,5\n387#1:553\n399#1:554\n399#1:555,5\n399#1:560\n410#1:561\n410#1:562,5\n410#1:567\n*E\n"})
    static final class i extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10516o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10517p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f10518q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<z0> f10519r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(q qVar, Ref.ObjectRef<z0> objectRef, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f10518q = qVar;
            this.f10519r = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f10518q, this.f10519r, continuation);
            iVar.f10517p = obj;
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
        Object f10520o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10521p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f10522q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10523r;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10522q = obj;
            this.f10523r |= androidx.customview.widget.a.INVALID_ID;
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
            int r1 = r0.f10435s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10435s = r1
            goto L18
        L13:
            d0.e2$b r0 = new d0.e2$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f10434r
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10435s
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r7 = r0.f10433q
            java.lang.Object r8 = r0.f10432p
            t2.q r8 = (t2.q) r8
            java.lang.Object r9 = r0.f10431o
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
            r0.f10431o = r7
            r0.f10432p = r9
            r0.f10433q = r8
            r0.f10435s = r3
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
            int r1 = r0.f10442q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10442q = r1
            goto L18
        L13:
            d0.e2$d r0 = new d0.e2$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f10441p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10442q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f10440o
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
            r0.f10440o = r8
            r0.f10442q = r3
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
            function3 = f10429a;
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
            int i6 = hVar.f10515q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f10515q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.f10514p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f10515q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = z0.a.f10774a;
                long jF = cVar.getViewConfiguration().f();
                i iVar = new i(qVar, objectRef2, null);
                hVar.f10513o = objectRef2;
                hVar.f10515q = 1;
                if (cVar.f0(jF, iVar, hVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) hVar.f10513o;
                ResultKt.throwOnFailure(obj);
            }
            return objectRef.element;
        } catch (r unused) {
            return z0.c.f10776a;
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
