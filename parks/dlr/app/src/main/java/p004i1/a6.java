package p004i1;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import f0.k;
import h1.RippleAlpha;
import h1.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.h;
import z2.i;
import z2.j;
import z2.k1;
import z2.l1;
import z2.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Li1/a6;", "Lz2/m;", "Lz2/h;", "Lz2/k1;", "Lf0/k;", "interactionSource", "", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "color", "<init>", "(Lf0/k;ZFLandroidx/compose/ui/graphics/l0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Y2", "()V", "V2", "X2", "v2", "p1", "c", "Lf0/k;", "d", "Z", "e", "F", "f", "Landroidx/compose/ui/graphics/l0;", "Lz2/j;", "g", "Lz2/j;", "rippleNode", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
final class a6 extends m implements h, k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k interactionSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final l0 color;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j rippleNode;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,316:1\n635#2:317\n635#2:318\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material3/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n273#1:317\n279#1:318\n*E\n"})
    static final class a implements l0 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.l0
        public final long a() {
            long jA = a6.this.color.a();
            if (jA != 16) {
                return jA;
            }
            RippleConfiguration rippleConfiguration = (RippleConfiguration) i.a(a6.this, bb.c());
            return (rippleConfiguration == null || rippleConfiguration.getColor() == 16) ? ((i0) i.a(a6.this, r2.a())).getValue() : rippleConfiguration.getColor();
        }
    }

    public /* synthetic */ a6(k kVar, boolean z5, float f6, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z5, f6, l0Var);
    }

    private final void V2() {
        this.rippleNode = M2(g.c(this.interactionSource, this.bounded, this.radius, new a(), new Function0() { // from class: i1.z5
            public final Object invoke() {
                return a6.W2(this.f15922a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleAlpha W2(a6 a6Var) {
        RippleAlpha rippleAlpha;
        RippleConfiguration rippleConfiguration = (RippleConfiguration) i.a(a6Var, bb.c());
        return (rippleConfiguration == null || (rippleAlpha = rippleConfiguration.getRippleAlpha()) == null) ? za.f15932a.a() : rippleAlpha;
    }

    private final void X2() {
        j jVar = this.rippleNode;
        if (jVar != null) {
            P2(jVar);
        }
        this.rippleNode = null;
    }

    private final void Y2() {
        l1.a(this, new Function0() { // from class: i1.y5
            public final Object invoke() {
                return a6.Z2(this.f15737a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(a6 a6Var) {
        if (((RippleConfiguration) i.a(a6Var, bb.c())) == null) {
            a6Var.X2();
        } else if (a6Var.rippleNode == null) {
            a6Var.V2();
        }
        return Unit.INSTANCE;
    }

    @Override // z2.k1
    public void p1() {
        Y2();
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        Y2();
    }

    private a6(k kVar, boolean z5, float f6, l0 l0Var) {
        this.interactionSource = kVar;
        this.bounded = z5;
        this.radius = f6;
        this.color = l0Var;
    }
}
