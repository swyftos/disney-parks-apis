package h1;

import androidx.collection.q0;
import androidx.compose.ui.graphics.l0;
import f0.k;
import f0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.s;
import z2.d0;
import z2.t;
import z2.u;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H&¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H&¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010,\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bF\u00108\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010P\u001a\u00020*2\u0006\u0010K\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00104R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00120S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0011\u0010Y\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010O¨\u0006Z"}, d2 = {"Lh1/h;", "Landroidx/compose/ui/e$c;", "Lz2/h;", "Lz2/t;", "Lz2/d0;", "Lf0/k;", "interactionSource", "", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "color", "Lkotlin/Function0;", "Lh1/c;", "rippleAlpha", "<init>", "(Lf0/k;ZFLandroidx/compose/ui/graphics/l0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf0/o;", "pressInteraction", "", "Y2", "(Lf0/o;)V", "Lf0/j;", "interaction", "Lkotlinx/coroutines/p0;", "scope", "a3", "(Lf0/j;Lkotlinx/coroutines/p0;)V", "Lx3/r;", "size", "t", "(J)V", "v2", "()V", "Lj2/c;", "q", "(Lj2/c;)V", "Lj2/f;", "S2", "(Lj2/f;)V", "Lf0/o$b;", "Lh2/k;", "", "targetRadius", "R2", "(Lf0/o$b;JF)V", "Z2", "(Lf0/o$b;)V", "a", "Lf0/k;", "b", "Z", "T2", "()Z", "c", "F", "d", "Landroidx/compose/ui/graphics/l0;", "e", "Lkotlin/jvm/functions/Function0;", "U2", "()Lkotlin/jvm/functions/Function0;", "f", "q2", "shouldAutoInvalidate", "Lh1/j;", "g", "Lh1/j;", "stateLayer", "h", "X2", "()F", "setTargetRadius", "(F)V", "value", "i", "J", "W2", "()J", "rippleSize", "j", "hasValidSize", "Landroidx/collection/q0;", "k", "Landroidx/collection/q0;", "pendingInteractions", "Landroidx/compose/ui/graphics/i0;", "V2", "rippleColor", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,530:1\n1516#2:531\n132#3:532\n287#4,6:533\n1#5:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n*L\n338#1:531\n346#1:532\n358#1:533,6\n*E\n"})
public abstract class h extends androidx.compose.ui.e.c implements z2.h, t, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final l0 color;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<RippleAlpha> rippleAlpha;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j stateLayer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float targetRadius;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long rippleSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean hasValidSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<o> pendingInteractions;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.RippleNode$onAttach$1", f = "Ripple.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12038o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f12039p;

        /* JADX INFO: renamed from: h1.h$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode$onAttach$1$1\n+ 2 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,530:1\n919#2,2:531\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode$onAttach$1$1\n*L\n371#1:531,2\n*E\n"})
        static final class C0168a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f12041a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f12042b;

            C0168a(h hVar, p0 p0Var) {
                this.f12041a = hVar;
                this.f12042b = p0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
                if (!(jVar instanceof o)) {
                    this.f12041a.a3(jVar, this.f12042b);
                } else if (this.f12041a.hasValidSize) {
                    this.f12041a.Y2((o) jVar);
                } else {
                    this.f12041a.pendingInteractions.n(jVar);
                }
                return Unit.INSTANCE;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = h.this.new a(continuation);
            aVar.f12039p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12038o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f12039p;
                zm0.i<f0.j> iVarC = h.this.interactionSource.c();
                C0168a c0168a = new C0168a(h.this, p0Var);
                this.f12038o = 1;
                if (iVarC.collect(c0168a, this) == coroutine_suspended) {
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

    public /* synthetic */ h(k kVar, boolean z5, float f6, l0 l0Var, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z5, f6, l0Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y2(o pressInteraction) {
        if (pressInteraction instanceof o.b) {
            R2((o.b) pressInteraction, this.rippleSize, this.targetRadius);
        } else if (pressInteraction instanceof o.c) {
            Z2(((o.c) pressInteraction).getPress());
        } else if (pressInteraction instanceof o.a) {
            Z2(((o.a) pressInteraction).getPress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a3(f0.j interaction, p0 scope) {
        j jVar = this.stateLayer;
        if (jVar == null) {
            jVar = new j(this.bounded, this.rippleAlpha);
            u.a(this);
            this.stateLayer = jVar;
        }
        jVar.c(interaction, scope);
    }

    public abstract void R2(@NotNull o.b interaction, long size, float targetRadius);

    public abstract void S2(@NotNull j2.f fVar);

    /* JADX INFO: renamed from: T2, reason: from getter */
    protected final boolean getBounded() {
        return this.bounded;
    }

    @NotNull
    protected final Function0<RippleAlpha> U2() {
        return this.rippleAlpha;
    }

    public final long V2() {
        return this.color.a();
    }

    /* JADX INFO: renamed from: W2, reason: from getter */
    protected final long getRippleSize() {
        return this.rippleSize;
    }

    /* JADX INFO: renamed from: X2, reason: from getter */
    protected final float getTargetRadius() {
        return this.targetRadius;
    }

    public abstract void Z2(@NotNull o.b interaction);

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        cVar.O0();
        j jVar = this.stateLayer;
        if (jVar != null) {
            jVar.b(cVar, this.targetRadius, V2());
        }
        S2(cVar);
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // z2.d0
    public void t(long size) {
        this.hasValidSize = true;
        x3.d dVarL = z2.k.l(this);
        this.rippleSize = s.d(size);
        this.targetRadius = Float.isNaN(this.radius) ? d.a(dVarL, this.bounded, this.rippleSize) : dVarL.T1(this.radius);
        q0<o> q0Var = this.pendingInteractions;
        Object[] objArr = q0Var.content;
        int i6 = q0Var._size;
        for (int i7 = 0; i7 < i6; i7++) {
            Y2((o) objArr[i7]);
        }
        this.pendingInteractions.u();
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
    }

    private h(k kVar, boolean z5, float f6, l0 l0Var, Function0<RippleAlpha> function0) {
        this.interactionSource = kVar;
        this.bounded = z5;
        this.radius = f6;
        this.color = l0Var;
        this.rippleAlpha = function0;
        this.rippleSize = h2.k.INSTANCE.b();
        this.pendingInteractions = new q0<>(0, 1, null);
    }
}
