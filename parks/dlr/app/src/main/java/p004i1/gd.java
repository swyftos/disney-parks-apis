package p004i1;

import a0.c2;
import a0.h0;
import a0.k;
import a0.l;
import j1.e1;
import j1.s;
import j1.x;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.c0;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u001fBU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0016\u0010\u0013J0\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00020\b018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u00109\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R\u0011\u0010D\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0011\u0010\u0017\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bE\u0010CR\u0011\u0010G\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bF\u0010\"R\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010\"R\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010\"R\u0014\u0010M\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0010¨\u0006N"}, d2 = {"Li1/gd;", "", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Li1/id;", "initialValue", "Lkotlin/Function1;", "confirmValueChange", "skipHiddenState", "<init>", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Li1/id;Lkotlin/jvm/functions/Function1;Z)V", "r", "()F", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "w", "o", "targetValue", "La0/h0;", "animationSpec", "velocity", "e", "(Li1/id;La0/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "m", "()Z", "b", "Lkotlin/jvm/functions/Function1;", "getConfirmValueChange$material3", "()Lkotlin/jvm/functions/Function1;", "c", "getSkipHiddenState$material3", "La0/k;", "d", "La0/k;", "getAnchoredDraggableMotionSpec$material3", "()La0/k;", "s", "(La0/k;)V", "anchoredDraggableMotionSpec", "Lj1/x;", "Lj1/x;", "h", "()Lj1/x;", "setAnchoredDraggableState$material3", "(Lj1/x;)V", "anchoredDraggableState", "f", "La0/h0;", "getShowMotionSpec$material3", "()La0/h0;", "u", "(La0/h0;)V", "showMotionSpec", "getHideMotionSpec$material3", "t", "hideMotionSpec", "i", "()Li1/id;", "currentValue", "n", "p", "isVisible", "j", "hasExpandedState", "k", "hasPartiallyExpandedState", "l", "offset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n1#2:549\n*E\n"})
public final class gd {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean skipPartiallyExpanded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<id, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean skipHiddenState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k<Float> anchoredDraggableMotionSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x<id> anchoredDraggableState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h0<Float> showMotionSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h0<Float> hideMotionSpec;

    /* JADX INFO: renamed from: i1.gd$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Li1/gd$a;", "", "<init>", "()V", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Lkotlin/Function1;", "Li1/id;", "confirmValueChange", "skipHiddenState", "Lx1/z;", "Li1/gd;", "c", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Z)Lx1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n1#2:549\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final id d(d0 d0Var, gd gdVar) {
            return gdVar.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final gd e(boolean z5, Function0 function0, Function0 function1, Function1 function2, boolean z6, id idVar) {
            return new gd(z5, function0, function1, idVar, function2, z6);
        }

        @NotNull
        public final z<gd, id> c(final boolean skipPartiallyExpanded, @NotNull final Function0<Float> positionalThreshold, @NotNull final Function0<Float> velocityThreshold, @NotNull final Function1<? super id, Boolean> confirmValueChange, final boolean skipHiddenState) {
            return c0.e(new Function2() { // from class: i1.ed
                public final Object invoke(Object obj, Object obj2) {
                    return gd.Companion.d((d0) obj, (gd) obj2);
                }
            }, new Function1() { // from class: i1.fd
                public final Object invoke(Object obj) {
                    return gd.Companion.e(skipPartiallyExpanded, positionalThreshold, velocityThreshold, confirmValueChange, skipHiddenState, (id) obj);
                }
            });
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lj1/s;", "Lj1/e1;", "Li1/id;", "anchors", "latestTarget", "", "<anonymous>", "(Lj1/s;Lj1/e1;Li1/id;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SheetState$animateTo$2", f = "SheetDefaults.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function4<s, e1<id>, id, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13482o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f13483p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f13484q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f13485r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f13487t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ h0<Float> f13488u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f6, h0<Float> h0Var, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f13487t = f6;
            this.f13488u = h0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(s sVar, Ref.FloatRef floatRef, float f6, float f7) {
            sVar.a(f6, f7);
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, e1<id> e1Var, id idVar, Continuation<? super Unit> continuation) {
            b bVar = gd.this.new b(this.f13487t, this.f13488u, continuation);
            bVar.f13483p = sVar;
            bVar.f13484q = e1Var;
            bVar.f13485r = idVar;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13482o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final s sVar = (s) this.f13483p;
                float fC = ((e1) this.f13484q).c((id) this.f13485r);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fL = Float.isNaN(gd.this.l()) ? 0.0f : gd.this.l();
                    floatRef.element = fL;
                    float f6 = this.f13487t;
                    h0<Float> h0Var = this.f13488u;
                    Function2 function2 = new Function2() { // from class: i1.hd
                        public final Object invoke(Object obj2, Object obj3) {
                            return gd.b.d(sVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f13483p = null;
                    this.f13484q = null;
                    this.f13482o = 1;
                    if (c2.j(fL, fC, f6, h0Var, function2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public gd(boolean z5, @NotNull final Function0<Float> function0, @NotNull Function0<Float> function1, @NotNull id idVar, @NotNull Function1<? super id, Boolean> function2, boolean z6) {
        this.skipPartiallyExpanded = z5;
        this.confirmValueChange = function2;
        this.skipHiddenState = z6;
        if (z5 && idVar == id.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z6 && idVar == id.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.anchoredDraggableMotionSpec = bd.f12824b;
        this.anchoredDraggableState = new x<>(idVar, new Function1() { // from class: i1.cd
            public final Object invoke(Object obj) {
                return Float.valueOf(gd.c(function0, ((Float) obj).floatValue()));
            }
        }, function1, new Function0() { // from class: i1.dd
            public final Object invoke() {
                return gd.d(this.f13060a);
            }
        }, function2);
        this.showMotionSpec = l.h(0, 1, null);
        this.hideMotionSpec = l.h(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(Function0 function0, float f6) {
        return ((Number) function0.invoke()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k d(gd gdVar) {
        return gdVar.anchoredDraggableMotionSpec;
    }

    public static /* synthetic */ Object f(gd gdVar, id idVar, h0 h0Var, float f6, Continuation continuation, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            f6 = gdVar.anchoredDraggableState.w();
        }
        return gdVar.e(idVar, h0Var, f6, continuation);
    }

    @Nullable
    public final Object e(@NotNull id idVar, @NotNull h0<Float> h0Var, float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objK = x.k(this.anchoredDraggableState, idVar, null, new b(f6, h0Var, null), continuation, 2, null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    @Nullable
    public final Object g(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        Function1<id, Boolean> function1 = this.confirmValueChange;
        id idVar = id.Expanded;
        return (((Boolean) function1.invoke(idVar)).booleanValue() && (objF = f(this, idVar, this.showMotionSpec, 0.0f, continuation, 4, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }

    @NotNull
    public final x<id> h() {
        return this.anchoredDraggableState;
    }

    @NotNull
    public final id i() {
        return this.anchoredDraggableState.t();
    }

    public final boolean j() {
        return this.anchoredDraggableState.p().d(id.Expanded);
    }

    public final boolean k() {
        return this.anchoredDraggableState.p().d(id.PartiallyExpanded);
    }

    public final float l() {
        return this.anchoredDraggableState.x();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getSkipPartiallyExpanded() {
        return this.skipPartiallyExpanded;
    }

    @NotNull
    public final id n() {
        return this.anchoredDraggableState.y();
    }

    @Nullable
    public final Object o(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        if (this.skipHiddenState) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Function1<id, Boolean> function1 = this.confirmValueChange;
        id idVar = id.Hidden;
        return (((Boolean) function1.invoke(idVar)).booleanValue() && (objF = f(this, idVar, this.hideMotionSpec, 0.0f, continuation, 4, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }

    public final boolean p() {
        return this.anchoredDraggableState.t() != id.Hidden;
    }

    @Nullable
    public final Object q(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        if (this.skipPartiallyExpanded) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Function1<id, Boolean> function1 = this.confirmValueChange;
        id idVar = id.PartiallyExpanded;
        return (((Boolean) function1.invoke(idVar)).booleanValue() && (objF = f(this, idVar, this.hideMotionSpec, 0.0f, continuation, 4, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }

    public final float r() {
        return this.anchoredDraggableState.C();
    }

    public final void s(@NotNull k<Float> kVar) {
        this.anchoredDraggableMotionSpec = kVar;
    }

    public final void t(@NotNull h0<Float> h0Var) {
        this.hideMotionSpec = h0Var;
    }

    public final void u(@NotNull h0<Float> h0Var) {
        this.showMotionSpec = h0Var;
    }

    @Nullable
    public final Object v(float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objI = this.anchoredDraggableState.I(f6, continuation);
        return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
    }

    @Nullable
    public final Object w(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        id idVar = k() ? id.PartiallyExpanded : id.Expanded;
        return (((Boolean) this.confirmValueChange.invoke(idVar)).booleanValue() && (objF = f(this, idVar, this.showMotionSpec, 0.0f, continuation, 4, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }
}
