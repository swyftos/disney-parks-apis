package androidx.compose.animation;

import a0.AnimationResult;
import a0.p;
import a0.q3;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import p010z.q;
import x2.c0;
import x2.e0;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001:\u0001HB[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u001e\u001a\u00020\u001b*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,RT\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u0010:\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00108\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00104\"\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R/\u0010G\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006I"}, d2 = {"Landroidx/compose/animation/l;", "Lz/q;", "La0/k;", "Lx3/r;", "animationSpec", "Lb2/e;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startSize", "endSize", "", "listener", "<init>", "(La0/k;Lb2/e;Lkotlin/jvm/functions/Function2;)V", "Lx3/b;", "default", "W2", "(J)J", "x2", "()V", "v2", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "targetSize", "M2", "b", "La0/k;", "P2", "()La0/k;", "T2", "(La0/k;)V", "c", "Lb2/e;", "N2", "()Lb2/e;", "R2", "(Lb2/e;)V", "d", "Lkotlin/jvm/functions/Function2;", "Q2", "()Lkotlin/jvm/functions/Function2;", "U2", "(Lkotlin/jvm/functions/Function2;)V", "e", "J", "lookaheadSize", "value", "f", "V2", "(J)V", "lookaheadConstraints", "", "g", "Z", "lookaheadConstraintsAvailable", "Landroidx/compose/animation/l$a;", "<set-?>", "h", "Ln1/b2;", "O2", "()Landroidx/compose/animation/l$a;", "S2", "(Landroidx/compose/animation/l$a;)V", "animData", "a", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,269:1\n85#2:270\n117#2,2:271\n30#3:273\n30#3:281\n80#4:274\n85#4:277\n90#4:280\n80#4:282\n61#5:275\n54#5:276\n63#5:278\n59#5:279\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n*L\n168#1:270\n168#1:271,2\n196#1:273\n238#1:281\n196#1:274\n197#1:277\n197#1:280\n238#1:282\n197#1:275\n197#1:276\n197#1:278\n197#1:279\n*E\n"})
final class l extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a0.k<r> animationSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2.e alignment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super r, ? super r, Unit> listener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long lookaheadSize = e.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long lookaheadConstraints = x3.c.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 animData = q4.d(null, null, 2, null);

    /* JADX INFO: renamed from: androidx.compose.animation.l$a, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/l$a;", "", "La0/b;", "Lx3/r;", "La0/p;", "anim", "startSize", "<init>", "(La0/b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "La0/b;", "()La0/b;", "b", "J", "()J", "c", "(J)V", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AnimData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final a0.b<r, p> anim;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private long startSize;

        public /* synthetic */ AnimData(a0.b bVar, long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, j6);
        }

        @NotNull
        public final a0.b<r, p> a() {
            return this.anim;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getStartSize() {
            return this.startSize;
        }

        public final void c(long j6) {
            this.startSize = j6;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) other;
            return Intrinsics.areEqual(this.anim, animData.anim) && r.e(this.startSize, animData.startSize);
        }

        public int hashCode() {
            return (this.anim.hashCode() * 31) + r.h(this.startSize);
        }

        @NotNull
        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) r.i(this.startSize)) + ')';
        }

        private AnimData(a0.b<r, p> bVar, long j6) {
            this.anim = bVar;
            this.startSize = j6;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f2916o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ AnimData f2917p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f2918q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l f2919r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AnimData animData, long j6, l lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2917p = animData;
            this.f2918q = j6;
            this.f2919r = lVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2917p, this.f2918q, this.f2919r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            b bVar;
            Function2<r, r, Unit> function2Q2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2916o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a0.b<r, p> bVarA = this.f2917p.a();
                r rVarB = r.b(this.f2918q);
                a0.k<r> kVarP2 = this.f2919r.P2();
                this.f2916o = 1;
                bVar = this;
                obj = a0.b.g(bVarA, rVarB, kVarP2, null, null, bVar, 12, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                bVar = this;
            }
            AnimationResult animationResult = (AnimationResult) obj;
            if (animationResult.getEndReason() == a0.g.Finished && (function2Q2 = bVar.f2919r.Q2()) != null) {
                function2Q2.invoke(r.b(bVar.f2917p.getStartSize()), animationResult.b().getValue());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,269:1\n30#2:270\n80#3:271\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n*L\n212#1:270\n212#1:271\n*E\n"})
    static final class c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f2921p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2922q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f2923r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.m f2924s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ v f2925t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j6, int i6, int i7, androidx.compose.ui.layout.m mVar, v vVar) {
            super(1);
            this.f2921p = j6;
            this.f2922q = i6;
            this.f2923r = i7;
            this.f2924s = mVar;
            this.f2925t = vVar;
        }

        public final void a(v.a aVar) {
            v.a.M(aVar, this.f2925t, l.this.getAlignment().a(this.f2921p, r.c((((long) this.f2922q) << 32) | (((long) this.f2923r) & 4294967295L)), this.f2924s.getLayoutDirection()), 0.0f, 2, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public l(@NotNull a0.k<r> kVar, @NotNull b2.e eVar, @Nullable Function2<? super r, ? super r, Unit> function2) {
        this.animationSpec = kVar;
        this.alignment = eVar;
        this.listener = function2;
    }

    private final void V2(long j6) {
        this.lookaheadConstraints = j6;
        this.lookaheadConstraintsAvailable = true;
    }

    private final long W2(long j6) {
        return this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j6;
    }

    public final long M2(long targetSize) {
        AnimData animDataO2 = O2();
        if (animDataO2 != null) {
            boolean z5 = (r.e(targetSize, animDataO2.a().n().getPackedValue()) || animDataO2.a().q()) ? false : true;
            if (!r.e(targetSize, animDataO2.a().l().getPackedValue()) || z5) {
                animDataO2.c(animDataO2.a().n().getPackedValue());
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new b(animDataO2, targetSize, this, null), 3, (Object) null);
            }
        } else {
            long j6 = 1;
            animDataO2 = new AnimData(new a0.b(r.b(targetSize), q3.T(r.INSTANCE), r.b(r.c((j6 & 4294967295L) | (j6 << 32))), null, 8, null), targetSize, null);
        }
        S2(animDataO2);
        return animDataO2.a().n().getPackedValue();
    }

    @NotNull
    /* JADX INFO: renamed from: N2, reason: from getter */
    public final b2.e getAlignment() {
        return this.alignment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final AnimData O2() {
        return (AnimData) this.animData.getValue();
    }

    @NotNull
    public final a0.k<r> P2() {
        return this.animationSpec;
    }

    @Nullable
    public final Function2<r, r, Unit> Q2() {
        return this.listener;
    }

    public final void R2(@NotNull b2.e eVar) {
        this.alignment = eVar;
    }

    public final void S2(@Nullable AnimData animData) {
        this.animData.setValue(animData);
    }

    public final void T2(@NotNull a0.k<r> kVar) {
        this.animationSpec = kVar;
    }

    public final void U2(@Nullable Function2<? super r, ? super r, Unit> function2) {
        this.listener = function2;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        v vVarU0;
        long jD;
        if (mVar.m1()) {
            V2(j6);
            vVarU0 = c0Var.u0(j6);
        } else {
            vVarU0 = c0Var.u0(W2(j6));
        }
        v vVar = vVarU0;
        long jC = r.c((((long) vVar.getWidth()) << 32) | (((long) vVar.getHeight()) & 4294967295L));
        if (mVar.m1()) {
            this.lookaheadSize = jC;
            jD = jC;
        } else {
            jD = x3.c.d(j6, M2(e.d(this.lookaheadSize) ? this.lookaheadSize : jC));
        }
        int i6 = (int) (jD >> 32);
        int i7 = (int) (jD & 4294967295L);
        return androidx.compose.ui.layout.m.s1(mVar, i6, i7, null, new c(jC, i6, i7, mVar, vVar), 4, null);
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        super.v2();
        this.lookaheadSize = e.c();
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // androidx.compose.ui.e.c
    public void x2() {
        super.x2();
        S2(null);
    }
}
