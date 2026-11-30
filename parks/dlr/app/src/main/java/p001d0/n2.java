package p001d0;

import a0.k;
import a0.o;
import a0.q3;
import a0.r3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 $2\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JL\u0010\u000f\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ld0/n2;", "", "La0/k;", "", "animationSpec", "<init>", "(La0/k;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "valueDelta", "", "beforeFrame", "Lkotlin/Function0;", "afterFrame", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/r3;", "La0/o;", "a", "La0/r3;", "vectorizedSpec", "", "b", "J", "lastFrameTime", "La0/o;", "lastVelocity", "", "d", "Z", "isRunning", "e", "F", "getValue", "()F", "f", "(F)V", "value", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdatableAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,174:1\n51#2,4:175\n*S KotlinDebug\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n*L\n90#1:175,4\n*E\n"})
public final class n2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final a f10900f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10901g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final o f10902h = new o(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r3<o> vectorizedSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long lastFrameTime = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o lastVelocity = f10902h;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isRunning;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ld0/n2$a;", "", "<init>", "()V", "", "", "a", "(F)Z", "VisibilityThreshold", "F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(float f6) {
            return Math.abs(f6) < 0.01f;
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", i = {0, 0, 0, 1}, l = {100, 151}, m = "animateToZero", n = {"beforeFrame", "afterFrame", "durationScale", "afterFrame"}, s = {"L$0", "L$1", "F$0", "L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10908o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10909p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f10910q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f10911r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f10913t;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10911r = obj;
            this.f10913t |= androidx.customview.widget.a.INVALID_ID;
            return n2.this.c(null, null, this);
        }
    }

    public n2(@NotNull k<Float> kVar) {
        this.vectorizedSpec = kVar.a(q3.O(FloatCompanionObject.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(n2 n2Var, float f6, Function1 function1, long j6) {
        if (n2Var.lastFrameTime == Long.MIN_VALUE) {
            n2Var.lastFrameTime = j6;
        }
        o oVar = new o(n2Var.value);
        long jB = f6 == 0.0f ? n2Var.vectorizedSpec.b(new o(n2Var.value), f10902h, n2Var.lastVelocity) : MathKt.roundToLong((j6 - n2Var.lastFrameTime) / f6);
        r3<o> r3Var = n2Var.vectorizedSpec;
        o oVar2 = f10902h;
        float value = ((o) r3Var.c(jB, oVar, oVar2, n2Var.lastVelocity)).getValue();
        n2Var.lastVelocity = (o) n2Var.vectorizedSpec.d(jB, oVar, oVar2, n2Var.lastVelocity);
        n2Var.lastFrameTime = j6;
        float f7 = n2Var.value - value;
        n2Var.value = value;
        function1.invoke(Float.valueOf(f7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(n2 n2Var, Function1 function1, long j6) {
        float f6 = n2Var.value;
        n2Var.value = 0.0f;
        function1.invoke(Float.valueOf(f6));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x0035, PHI: r12 r13 r14
  0x0077: PHI (r12v4 float) = (r12v2 float), (r12v5 float) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r13v6 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
  (r13v2 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
  (r13v7 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
 binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r14v16 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r14v8 kotlin.jvm.functions.Function0<kotlin.Unit>), (r14v17 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[Catch: all -> 0x0035, PHI: r12 r13 r14
  0x0095: PHI (r12v5 float) = (r12v4 float), (r12v8 float) binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r13v7 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
  (r13v6 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
  (r13v10 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
 binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r14v17 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r14v16 kotlin.jvm.functions.Function0<kotlin.Unit>), (r14v18 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0035, PHI: r13 r14
  0x009c: PHI (r13v3 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
  (r13v6 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
  (r13v7 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
 binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r14v11 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r14v16 kotlin.jvm.functions.Function0<kotlin.Unit>), (r14v17 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0092 -> B:35:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.n2.c(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(float f6) {
        this.value = f6;
    }
}
