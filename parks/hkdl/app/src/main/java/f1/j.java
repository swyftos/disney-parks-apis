package f1;

import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import z.k;
import z.o;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lf1/j;", "", "", "bounded", "Lkotlin/Function0;", "Lf1/c;", "rippleAlpha", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "Le0/j;", "interaction", "Lkotlinx/coroutines/p0;", "scope", "", "c", "(Le0/j;Lkotlinx/coroutines/p0;)V", "Lg2/f;", "", "radius", "Landroidx/compose/ui/graphics/i0;", "color", "b", "(Lg2/f;FJ)V", "a", "Z", "Lkotlin/jvm/functions/Function0;", "Lz/b;", "Lz/o;", "Lz/b;", "animatedAlpha", "", "d", "Ljava/util/List;", "interactions", "e", "Le0/j;", "currentInteraction", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/StateLayer\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,530:1\n225#2,8:531\n272#2,14:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/StateLayer\n*L\n497#1:531,8\n497#1:539,14\n*E\n"})
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function0<RippleAlpha> rippleAlpha;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z.b<Float, o> animatedAlpha = z.c.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<e0.j> interactions = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private e0.j currentInteraction;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12290j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f12292l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f12293m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, k<Float> kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12292l = f6;
            this.f12293m = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new a(this.f12292l, this.f12293m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12290j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = j.this.animatedAlpha;
                Float fBoxFloat = Boxing.boxFloat(this.f12292l);
                k<Float> kVar = this.f12293m;
                this.f12290j = 1;
                if (z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", f = "Ripple.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12294j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<Float> f12296l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k<Float> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12296l = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new b(this.f12296l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12294j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z.b bVar = j.this.animatedAlpha;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                k<Float> kVar = this.f12296l;
                this.f12294j = 1;
                if (z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null) == coroutine_suspended) {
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

    public j(boolean z6, Function0<RippleAlpha> function0) {
        this.bounded = z6;
        this.rippleAlpha = function0;
    }

    public final void b(g2.f fVar, float f6, long j6) {
        float fFloatValue = this.animatedAlpha.m().floatValue();
        if (fFloatValue > 0.0f) {
            long jP = i0.p(j6, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!this.bounded) {
                g2.f.g2(fVar, jP, f6, 0L, 0.0f, null, null, 0, 124, null);
                return;
            }
            float fI = e2.k.i(fVar.b());
            float fG = e2.k.g(fVar.b());
            int iB = h0.INSTANCE.b();
            g2.d drawContext = fVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.e().u();
            try {
                drawContext.getTransform().c(0.0f, 0.0f, fI, fG, iB);
                g2.f.g2(fVar, jP, f6, 0L, 0.0f, null, null, 0, 124, null);
            } finally {
                drawContext.e().n();
                drawContext.f(jB);
            }
        }
    }

    public final void c(e0.j interaction, p0 scope) {
        float draggedAlpha;
        if (interaction instanceof e0.g) {
            this.interactions.add(interaction);
        } else if (interaction instanceof e0.h) {
            this.interactions.remove(((e0.h) interaction).getEnter());
        } else if (interaction instanceof e0.d) {
            this.interactions.add(interaction);
        } else if (interaction instanceof e0.e) {
            this.interactions.remove(((e0.e) interaction).getFocus());
        } else if (interaction instanceof e0.b) {
            this.interactions.add(interaction);
        } else if (interaction instanceof e0.c) {
            this.interactions.remove(((e0.c) interaction).getStart());
        } else if (!(interaction instanceof e0.a)) {
            return;
        } else {
            this.interactions.remove(((e0.a) interaction).getStart());
        }
        e0.j jVar = (e0.j) CollectionsKt.lastOrNull(this.interactions);
        if (Intrinsics.areEqual(this.currentInteraction, jVar)) {
            return;
        }
        if (jVar != null) {
            RippleAlpha rippleAlpha = (RippleAlpha) this.rippleAlpha.invoke();
            if (jVar instanceof e0.g) {
                draggedAlpha = rippleAlpha.getHoveredAlpha();
            } else if (jVar instanceof e0.d) {
                draggedAlpha = rippleAlpha.getFocusedAlpha();
            } else {
                draggedAlpha = jVar instanceof e0.b ? rippleAlpha.getDraggedAlpha() : 0.0f;
            }
            kotlinx.coroutines.i.d(scope, (CoroutineContext) null, (r0) null, new a(draggedAlpha, g.d(jVar), null), 3, (Object) null);
        } else {
            kotlinx.coroutines.i.d(scope, (CoroutineContext) null, (r0) null, new b(g.e(this.currentInteraction), null), 3, (Object) null);
        }
        this.currentInteraction = jVar;
    }
}
