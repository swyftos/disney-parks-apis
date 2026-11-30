package a0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import d0.q1;
import d0.w0;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u007f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012<\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013Bo\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012>\b\u0002\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\u0014J'\u0010\u0018\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001e\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010 \u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!JR\u0010'\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\n2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00050\u0010H\u0002¢\u0006\u0004\b'\u0010(J)\u0010*\u001a\u00020\u001c*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010)\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00102R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106RJ\u0010\u000f\u001a8\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R/\u0010B\u001a\u0004\u0018\u00010\n2\b\u0010;\u001a\u0004\u0018\u00010\n8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006C"}, d2 = {"Luk0/e;", "Ld0/w0;", "Luk0/h;", "layoutInfo", "La0/a0;", Utils.Str.EMPTY_STRING, "decayAnimationSpec", "La0/k;", "springAnimationSpec", "Lkotlin/Function3;", Utils.Str.EMPTY_STRING, "Lkotlin/ParameterName;", "name", SpellCheckPlugin.START_INDEX_KEY, "targetIndex", "snapIndex", "Lkotlin/Function1;", "maximumFlingDistance", "<init>", "(Luk0/h;La0/a0;La0/k;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "(Luk0/h;La0/a0;La0/k;Lkotlin/jvm/functions/Function3;)V", "Ld0/q1;", "index", "initialVelocity", "l", "(Ld0/q1;IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luk0/i;", "initialItem", Utils.Str.EMPTY_STRING, "flingThenSpring", "n", "(Ld0/q1;Luk0/i;IFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Ld0/q1;Luk0/i;IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/j;", "La0/o;", "currentItem", "pixels", "scrollBy", "p", "(La0/j;Luk0/i;ILkotlin/jvm/functions/Function1;)Z", "velocity", "j", "(La0/a0;FLuk0/i;)Z", "i", "(FLuk0/i;I)I", "k", "(F)F", "a", "(Ld0/q1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luk0/h;", "b", "La0/a0;", "c", "La0/k;", "d", "Lkotlin/jvm/functions/Function3;", "e", "Lkotlin/jvm/functions/Function1;", "<set-?>", "f", "Ln1/b2;", "m", "()Ljava/lang/Integer;", "r", "(Ljava/lang/Integer;)V", "animationTarget", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class e implements w0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final h layoutInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a0<Float> decayAnimationSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final k<Float> springAnimationSpec;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function3<h, Integer, Integer, Integer> snapIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function1<h, Float> maximumFlingDistance;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final b2 animationTarget;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @DebugMetadata(c = "dev.chrisbanes.snapper.SnapperFlingBehavior", f = "SnapperFlingBehavior.kt", i = {0, 0, 0, 0, 1}, l = {406, 416}, m = "flingToIndex", n = {"this", "$this$flingToIndex", "index", "initialVelocity", "this"}, s = {"L$0", "L$1", "I$0", "F$0", "L$0"})
    static final class a extends ContinuationImpl {
        Object o;
        Object p;
        int q;
        float r;
        /* synthetic */ Object s;
        int u;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= IntCompanionObject.MIN_VALUE;
            return e.this.l(null, 0, 0.0f, this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @DebugMetadata(c = "dev.chrisbanes.snapper.SnapperFlingBehavior", f = "SnapperFlingBehavior.kt", i = {0, 0}, l = {n36.CAMERA_KIT_WEB_LENS_SWIPE_FIELD_NUMBER}, m = "performDecayFling", n = {"this", "velocityLeft"}, s = {"L$0", "L$1"})
    static final class b extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= IntCompanionObject.MIN_VALUE;
            return e.this.n(null, null, 0, 0.0f, false, this);
        }
    }

    /* JADX INFO: renamed from: uk0.e$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/j;", Utils.Str.EMPTY_STRING, "La0/o;", Utils.Str.EMPTY_STRING, "a", "(La0/j;)V"}, k = 3, mv = {1, 6, 0})
    static final class j extends Lambda implements Function1<a0.j<Float, o>, Unit> {
        final /* synthetic */ Ref.FloatRef l;
        final /* synthetic */ q1 p;
        final /* synthetic */ Ref.FloatRef q;
        final /* synthetic */ e r;
        final /* synthetic */ boolean s;
        final /* synthetic */ int t;

        /* JADX INFO: renamed from: uk0.e$c$a */
        @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
            a(Object obj) {
                super(1, obj, q1.class, "scrollBy", "scrollBy(F)F", 0);
            }

            @NotNull
            public final Float a(float f) {
                return Float.valueOf(((q1) this.receiver).e(f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f) {
                return a(f.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Ref.FloatRef floatRef, q1 q1Var, Ref.FloatRef floatRef2, e eVar, boolean z, int i) {
            super(1);
            this.l = floatRef;
            this.p = q1Var;
            this.q = floatRef2;
            this.r = eVar;
            this.s = z;
            this.t = i;
        }

        public final void a(@NotNull a0.j<Float, o> animateDecay) {
            Intrinsics.checkNotNullParameter(animateDecay, "$this$animateDecay");
            float fFloatValue = ((Number) animateDecay.e()).floatValue() - this.l.element;
            float fE = this.p.e(fFloatValue);
            this.l.element = ((Number) animateDecay.e()).floatValue();
            this.q.element = ((Number) animateDecay.f()).floatValue();
            if (Math.abs(fFloatValue - fE) > 0.5f) {
                animateDecay.a();
            }
            SnapperLayoutItemInfo snapperLayoutItemInfoE = this.r.layoutInfo.e();
            if (snapperLayoutItemInfoE == null) {
                animateDecay.a();
                return;
            }
            if (animateDecay.h() && this.s) {
                if (((Number) animateDecay.f()).floatValue() > 0.0f && snapperLayoutItemInfoE.a() == this.t - 1) {
                    animateDecay.a();
                } else if (((Number) animateDecay.f()).floatValue() < 0.0f && snapperLayoutItemInfoE.a() == this.t) {
                    animateDecay.a();
                }
            }
            if (animateDecay.h() && this.r.p(animateDecay, snapperLayoutItemInfoE, this.t, new a(this.p))) {
                animateDecay.a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a0.j<Float, o> jVar) {
            a(jVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @DebugMetadata(c = "dev.chrisbanes.snapper.SnapperFlingBehavior", f = "SnapperFlingBehavior.kt", i = {0, 0}, l = {n36.SIZE_RECOMMENDATION_QUERY_FIELD_NUMBER}, m = "performSpringFling", n = {"this", "velocityLeft"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= IntCompanionObject.MIN_VALUE;
            return e.this.q(null, null, 0, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: uk0.e$e, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/j;", Utils.Str.EMPTY_STRING, "La0/o;", Utils.Str.EMPTY_STRING, "a", "(La0/j;)V"}, k = 3, mv = {1, 6, 0})
    static final class C0090e extends Lambda implements Function1<a0.j<Float, o>, Unit> {
        final /* synthetic */ Ref.FloatRef l;
        final /* synthetic */ q1 p;
        final /* synthetic */ Ref.FloatRef q;
        final /* synthetic */ e r;
        final /* synthetic */ int s;

        /* JADX INFO: renamed from: uk0.e$e$a */
        @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
            a(Object obj) {
                super(1, obj, q1.class, "scrollBy", "scrollBy(F)F", 0);
            }

            @NotNull
            public final Float a(float f) {
                return Float.valueOf(((q1) this.receiver).e(f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f) {
                return a(f.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0090e(Ref.FloatRef floatRef, q1 q1Var, Ref.FloatRef floatRef2, e eVar, int i) {
            super(1);
            this.l = floatRef;
            this.p = q1Var;
            this.q = floatRef2;
            this.r = eVar;
            this.s = i;
        }

        public final void a(@NotNull a0.j<Float, o> animateTo) {
            Intrinsics.checkNotNullParameter(animateTo, "$this$animateTo");
            float fFloatValue = ((Number) animateTo.e()).floatValue() - this.l.element;
            float fE = this.p.e(fFloatValue);
            this.l.element = ((Number) animateTo.e()).floatValue();
            this.q.element = ((Number) animateTo.f()).floatValue();
            SnapperLayoutItemInfo snapperLayoutItemInfoE = this.r.layoutInfo.e();
            if (snapperLayoutItemInfoE == null) {
                animateTo.a();
            } else if (this.r.p(animateTo, snapperLayoutItemInfoE, this.s, new a(this.p))) {
                animateTo.a();
            } else if (Math.abs(fFloatValue - fE) > 0.5f) {
                animateTo.a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a0.j<Float, o> jVar) {
            a(jVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private e(h hVar, a0<Float> a0Var, k<Float> kVar, Function3<? super h, ? super Integer, ? super Integer, Integer> function3, Function1<? super h, Float> function1) {
        this.layoutInfo = hVar;
        this.decayAnimationSpec = a0Var;
        this.springAnimationSpec = kVar;
        this.snapIndex = function3;
        this.maximumFlingDistance = function1;
        this.animationTarget = j4.i((Object) null, (i4) null, 2, (Object) null);
    }

    private final int i(float initialVelocity, SnapperLayoutItemInfo currentItem, int targetIndex) {
        if (initialVelocity > 0.0f && currentItem.a() >= targetIndex) {
            return this.layoutInfo.d(currentItem.a());
        }
        if (initialVelocity >= 0.0f || currentItem.a() > targetIndex - 1) {
            return 0;
        }
        return this.layoutInfo.d(currentItem.a() + 1);
    }

    private final boolean j(a0<Float> a0Var, float f, SnapperLayoutItemInfo snapperLayoutItemInfo) {
        if (Math.abs(f) < 0.5f) {
            return false;
        }
        float fA = c0.a(a0Var, 0.0f, f);
        a0.j jVar = a0.j.a;
        if (f < 0.0f) {
            return fA <= ((float) this.layoutInfo.d(snapperLayoutItemInfo.a()));
        }
        return fA >= ((float) this.layoutInfo.d(snapperLayoutItemInfo.a() + 1));
    }

    private final float k(float velocity) {
        if ((velocity >= 0.0f || this.layoutInfo.b()) && (velocity <= 0.0f || this.layoutInfo.a())) {
            return 0.0f;
        }
        return velocity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(q1 q1Var, int i, float f, Continuation<? super Float> continuation) throws Throwable {
        a aVar;
        float fFloatValue;
        a aVar2;
        e eVar;
        q1 q1Var2;
        int i2;
        SnapperLayoutItemInfo snapperLayoutItemInfoE;
        e eVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.u;
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.u = i3 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar3 = aVar;
        Object objO = aVar3.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = aVar3.u;
        if (i4 != 0) {
            if (i4 == 1) {
                f = aVar3.r;
                i = aVar3.q;
                q1Var = (q1) aVar3.p;
                this = (e) aVar3.o;
                ResultKt.throwOnFailure(objO);
                aVar2 = aVar3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar2 = (e) aVar3.o;
                ResultKt.throwOnFailure(objO);
            }
            fFloatValue = ((Number) objO).floatValue();
            eVar = eVar2;
            return Boxing.boxFloat(eVar.k(fFloatValue));
        }
        ResultKt.throwOnFailure(objO);
        SnapperLayoutItemInfo snapperLayoutItemInfoE2 = this.layoutInfo.e();
        if (snapperLayoutItemInfoE2 == null) {
            return Boxing.boxFloat(f);
        }
        if (snapperLayoutItemInfoE2.a() == i && this.layoutInfo.d(snapperLayoutItemInfoE2.a()) == 0) {
            a0.j jVar = a0.j.a;
            return Boxing.boxFloat(k(f));
        }
        if (!j(this.decayAnimationSpec, f, snapperLayoutItemInfoE2)) {
            fFloatValue = f;
            aVar2 = aVar3;
            eVar = this;
            q1Var2 = q1Var;
            i2 = i;
            snapperLayoutItemInfoE = eVar.layoutInfo.e();
            if (snapperLayoutItemInfoE == null) {
                return Boxing.boxFloat(f);
            }
            if (snapperLayoutItemInfoE.a() == i2 || eVar.layoutInfo.d(i2) != 0) {
                aVar2.o = eVar;
                aVar2.p = null;
                aVar2.u = 2;
                objO = eVar.q(q1Var2, snapperLayoutItemInfoE, i2, fFloatValue, aVar2);
                if (objO != coroutine_suspended) {
                    eVar2 = eVar;
                    fFloatValue = ((Number) objO).floatValue();
                    eVar = eVar2;
                }
            }
            return Boxing.boxFloat(eVar.k(fFloatValue));
        }
        aVar3.o = this;
        aVar3.p = q1Var;
        aVar3.q = i;
        aVar3.r = f;
        aVar3.u = 1;
        aVar2 = aVar3;
        objO = o(this, q1Var, snapperLayoutItemInfoE2, i, f, false, aVar2, 8, null);
        if (objO != coroutine_suspended) {
            this = this;
            q1Var = q1Var;
            i = i;
            f = f;
        }
        return coroutine_suspended;
        fFloatValue = ((Number) objO).floatValue();
        eVar = this;
        q1Var2 = q1Var;
        i2 = i;
        snapperLayoutItemInfoE = eVar.layoutInfo.e();
        if (snapperLayoutItemInfoE == null) {
            return Boxing.boxFloat(f);
        }
        if (snapperLayoutItemInfoE.a() == i2) {
        }
        aVar2.o = eVar;
        aVar2.p = null;
        aVar2.u = 2;
        objO = eVar.q(q1Var2, snapperLayoutItemInfoE, i2, fFloatValue, aVar2);
        if (objO != coroutine_suspended) {
            eVar2 = eVar;
            fFloatValue = ((Number) objO).floatValue();
            eVar = eVar2;
            return Boxing.boxFloat(eVar.k(fFloatValue));
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object n(q1 q1Var, SnapperLayoutItemInfo snapperLayoutItemInfo, int i, float f, boolean z, Continuation<? super Float> continuation) throws Throwable {
        b bVar;
        e eVar;
        Integer num;
        Ref.FloatRef floatRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.s;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.s = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar2.s;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) bVar2.p;
            e eVar2 = (e) bVar2.o;
            try {
                ResultKt.throwOnFailure(obj);
                eVar = eVar2;
                num = null;
                eVar.r(num);
                a0.j jVar = a0.j.a;
                return Boxing.boxFloat(floatRef.element);
            } catch (Throwable th) {
                th = th;
                eVar = eVar2;
                num = null;
                eVar.r(num);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        if (snapperLayoutItemInfo.a() == i && this.layoutInfo.d(snapperLayoutItemInfo.a()) == 0) {
            a0.j jVar2 = a0.j.a;
            return Boxing.boxFloat(k(f));
        }
        a0.j jVar3 = a0.j.a;
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = f;
        Ref.FloatRef floatRef3 = new Ref.FloatRef();
        boolean z2 = z && Math.abs(i - snapperLayoutItemInfo.a()) >= 2;
        try {
            r(Boxing.boxInt(i));
            m mVarC = n.c(0.0f, f, 0L, 0L, false, 28, (Object) null);
            a0<Float> a0Var = this.decayAnimationSpec;
            num = null;
            try {
                j jVar4 = new j(floatRef3, q1Var, floatRef2, this, z2, i);
                eVar = this;
                try {
                    bVar2.o = eVar;
                    bVar2.p = floatRef2;
                    bVar2.s = 1;
                    if (c2.v(mVarC, a0Var, false, jVar4, bVar2, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    floatRef = floatRef2;
                    eVar.r(num);
                    a0.j jVar5 = a0.j.a;
                    return Boxing.boxFloat(floatRef.element);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                eVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
            eVar = this;
            num = null;
        }
        eVar.r(num);
        throw th;
    }

    static /* synthetic */ Object o(e eVar, q1 q1Var, SnapperLayoutItemInfo snapperLayoutItemInfo, int i, float f, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        return eVar.n(q1Var, snapperLayoutItemInfo, i, f, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(a0.j<Float, o> jVar, SnapperLayoutItemInfo snapperLayoutItemInfo, int i, Function1<? super Float, Float> function1) {
        a0.j jVar2 = a0.j.a;
        int i2 = i(((Number) jVar.f()).floatValue(), snapperLayoutItemInfo, i);
        if (i2 == 0) {
            return false;
        }
        function1.invoke(Float.valueOf(i2));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object q(q1 q1Var, SnapperLayoutItemInfo snapperLayoutItemInfo, int i, float f, Continuation<? super Float> continuation) throws Throwable {
        d dVar;
        e eVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.s;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.s = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.s;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) dVar2.p;
            e eVar2 = (e) dVar2.o;
            try {
                ResultKt.throwOnFailure(obj);
                eVar = eVar2;
                eVar.r(null);
                a0.j jVar = a0.j.a;
                return Boxing.boxFloat(floatRef.element);
            } catch (Throwable th) {
                th = th;
                eVar = eVar2;
                eVar.r(null);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        a0.j jVar2 = a0.j.a;
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        float f2 = 0.0f;
        if ((i > snapperLayoutItemInfo.a() && f > 0.0f) || (i <= snapperLayoutItemInfo.a() && f < 0.0f)) {
            f2 = f;
        }
        floatRef2.element = f2;
        Ref.FloatRef floatRef3 = new Ref.FloatRef();
        try {
            r(Boxing.boxInt(i));
            m mVarC = n.c(floatRef3.element, floatRef2.element, 0L, 0L, false, 28, (Object) null);
            Float fBoxFloat = Boxing.boxFloat(this.layoutInfo.d(i));
            k<Float> kVar = this.springAnimationSpec;
            C0090e c0090e = new C0090e(floatRef3, q1Var, floatRef2, this, i);
            floatRef = floatRef2;
            eVar = this;
            try {
                dVar2.o = eVar;
                dVar2.p = floatRef;
                dVar2.s = 1;
                if (c2.y(mVarC, fBoxFloat, kVar, false, c0090e, dVar2, 4, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                eVar.r(null);
                a0.j jVar3 = a0.j.a;
                return Boxing.boxFloat(floatRef.element);
            } catch (Throwable th2) {
                th = th2;
                eVar.r(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            eVar = this;
        }
    }

    private final void r(Integer num) {
        this.animationTarget.setValue(num);
    }

    @Nullable
    public Object a(@NotNull q1 q1Var, float f, @NotNull Continuation<? super Float> continuation) {
        if (!this.layoutInfo.b() || !this.layoutInfo.a()) {
            return Boxing.boxFloat(f);
        }
        a0.j jVar = a0.j.a;
        float fFloatValue = this.maximumFlingDistance.invoke(this.layoutInfo).floatValue();
        if (fFloatValue <= 0.0f) {
            throw new IllegalArgumentException("Distance returned by maximumFlingDistance should be greater than 0");
        }
        SnapperLayoutItemInfo snapperLayoutItemInfoE = this.layoutInfo.e();
        if (snapperLayoutItemInfoE == null) {
            return Boxing.boxFloat(f);
        }
        int iIntValue = this.snapIndex.invoke(this.layoutInfo, Boxing.boxInt(f < 0.0f ? snapperLayoutItemInfoE.a() + 1 : snapperLayoutItemInfoE.a()), Boxing.boxInt(this.layoutInfo.c(f, this.decayAnimationSpec, fFloatValue))).intValue();
        if (iIntValue < 0 || iIntValue >= this.layoutInfo.h()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return l(q1Var, iIntValue, f, continuation);
    }

    @Nullable
    public final Integer m() {
        return (Integer) this.animationTarget.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull h layoutInfo, @NotNull a0<Float> decayAnimationSpec, @NotNull k<Float> springAnimationSpec, @NotNull Function3<? super h, ? super Integer, ? super Integer, Integer> snapIndex) {
        this(layoutInfo, decayAnimationSpec, springAnimationSpec, snapIndex, f.a.a());
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        Intrinsics.checkNotNullParameter(decayAnimationSpec, "decayAnimationSpec");
        Intrinsics.checkNotNullParameter(springAnimationSpec, "springAnimationSpec");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
    }
}
