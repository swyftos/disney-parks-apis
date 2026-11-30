package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00102\u001a\u0002018\u0016X\u0096D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u00106\u001a\u0002018\u0016X\u0096D¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u001dR\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010,R\u0018\u0010@\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006A"}, d2 = {"Landroidx/compose/foundation/BackgroundNode;", "Lz2/t;", "Landroidx/compose/ui/e$c;", "Lz2/k1;", "Lz2/c2;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/x1;", "shape", "<init>", "(JLandroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lj2/c;", "", "O2", "(Lj2/c;)V", "N2", "Landroidx/compose/ui/graphics/g1;", "P2", "(Lj2/c;)Landroidx/compose/ui/graphics/g1;", "q", "p1", "()V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "J", "getColor-0d7_KjU", "()J", "S2", "(J)V", "Landroidx/compose/ui/graphics/a0;", "getBrush", "()Landroidx/compose/ui/graphics/a0;", "R2", "(Landroidx/compose/ui/graphics/a0;)V", "F", "getAlpha", "()F", "c", "(F)V", "Landroidx/compose/ui/graphics/x1;", "getShape", "()Landroidx/compose/ui/graphics/x1;", "z0", "(Landroidx/compose/ui/graphics/x1;)V", "", "shouldAutoInvalidate", "Z", "q2", "()Z", "isImportantForBounds", "S0", "Lh2/k;", "lastSize", "Lx3/t;", "lastLayoutDirection", "Lx3/t;", "lastOutline", "Landroidx/compose/ui/graphics/g1;", "lastShape", "tmpOutline", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
final class BackgroundNode extends androidx.compose.ui.e.c implements z2.t, z2.k1, z2.c2 {
    private float alpha;

    @Nullable
    private androidx.compose.ui.graphics.a0 brush;
    private long color;
    private final boolean isImportantForBounds;

    @Nullable
    private x3.t lastLayoutDirection;

    @Nullable
    private androidx.compose.ui.graphics.g1 lastOutline;

    @Nullable
    private androidx.compose.ui.graphics.x1 lastShape;
    private long lastSize;

    @NotNull
    private androidx.compose.ui.graphics.x1 shape;
    private final boolean shouldAutoInvalidate;

    @Nullable
    private androidx.compose.ui.graphics.g1 tmpOutline;

    public /* synthetic */ BackgroundNode(long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, androidx.compose.ui.graphics.x1 x1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, a0Var, f6, x1Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void N2(j2.c cVar) throws NoWhenBranchMatchedException {
        j2.c cVar2;
        androidx.compose.ui.graphics.g1 g1VarP2 = P2(cVar);
        if (androidx.compose.ui.graphics.i0.s(this.color, androidx.compose.ui.graphics.i0.INSTANCE.j())) {
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            androidx.compose.ui.graphics.h1.e(cVar2, g1VarP2, this.color, 0.0f, null, null, 0, 60, null);
        }
        androidx.compose.ui.graphics.a0 a0Var = this.brush;
        if (a0Var != null) {
            androidx.compose.ui.graphics.h1.c(cVar2, g1VarP2, a0Var, this.alpha, null, null, 0, 56, null);
        }
    }

    private final void O2(j2.c cVar) {
        if (!androidx.compose.ui.graphics.i0.s(this.color, androidx.compose.ui.graphics.i0.INSTANCE.j())) {
            j2.f.O1(cVar, this.color, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        androidx.compose.ui.graphics.a0 a0Var = this.brush;
        if (a0Var != null) {
            j2.f.d2(cVar, a0Var, 0L, 0L, this.alpha, null, null, 0, 118, null);
        }
    }

    private final androidx.compose.ui.graphics.g1 P2(final j2.c cVar) {
        androidx.compose.ui.graphics.g1 g1Var;
        if (h2.k.h(cVar.b(), this.lastSize) && cVar.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.areEqual(this.lastShape, this.shape)) {
            g1Var = this.lastOutline;
            Intrinsics.checkNotNull(g1Var);
        } else {
            z2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.i
                public final Object invoke() {
                    return BackgroundNode.Q2(this.f3386a, cVar);
                }
            });
            g1Var = this.tmpOutline;
            this.tmpOutline = null;
        }
        this.lastOutline = g1Var;
        this.lastSize = cVar.b();
        this.lastLayoutDirection = cVar.getLayoutDirection();
        this.lastShape = this.shape;
        Intrinsics.checkNotNull(g1Var);
        return g1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(BackgroundNode backgroundNode, j2.c cVar) {
        backgroundNode.tmpOutline = backgroundNode.shape.a(cVar.b(), cVar.getLayoutDirection(), cVar);
        return Unit.INSTANCE;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
    }

    public final void R2(@Nullable androidx.compose.ui.graphics.a0 a0Var) {
        this.brush = a0Var;
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: S0, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    public final void S2(long j6) {
        this.color = j6;
    }

    public final void c(float f6) {
        this.alpha = f6;
    }

    @Override // z2.k1
    public void p1() {
        this.lastSize = h2.k.INSTANCE.a();
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        z2.u.a(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // z2.t
    public void q(@NotNull j2.c cVar) throws NoWhenBranchMatchedException {
        if (this.shape == androidx.compose.ui.graphics.q1.a()) {
            O2(cVar);
        } else {
            N2(cVar);
        }
        cVar.O0();
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    public final void z0(@NotNull androidx.compose.ui.graphics.x1 x1Var) {
        this.shape = x1Var;
    }

    private BackgroundNode(long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, androidx.compose.ui.graphics.x1 x1Var) {
        this.color = j6;
        this.brush = a0Var;
        this.alpha = f6;
        this.shape = x1Var;
        this.lastSize = h2.k.INSTANCE.a();
    }
}
