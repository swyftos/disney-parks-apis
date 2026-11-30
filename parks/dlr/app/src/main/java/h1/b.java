package h1;

import android.view.View;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import f0.k;
import f0.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.u;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010-\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lh1/b;", "Lh1/h;", "Lh1/e;", "Lf0/k;", "interactionSource", "", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "color", "Lkotlin/Function0;", "Lh1/c;", "rippleAlpha", "<init>", "(Lf0/k;ZFLandroidx/compose/ui/graphics/l0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/material/ripple/RippleContainer;", "d3", "()Landroidx/compose/material/ripple/RippleContainer;", "Lj2/f;", "", "S2", "(Lj2/f;)V", "Lf0/o$b;", "interaction", "Lh2/k;", "size", "", "targetRadius", "R2", "(Lf0/o$b;JF)V", "Z2", "(Lf0/o$b;)V", "w2", "()V", "L1", "l", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "value", "m", "Landroidx/compose/material/ripple/RippleHostView;", "e3", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleNode\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n256#2:363\n1#3:364\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleNode\n*L\n120#1:363\n*E\n"})
public final class b extends h implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private RippleContainer rippleContainer;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private RippleHostView rippleHostView;

    public /* synthetic */ b(k kVar, boolean z5, float f6, l0 l0Var, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z5, f6, l0Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(b bVar) {
        u.a(bVar);
        return Unit.INSTANCE;
    }

    private final RippleContainer d3() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            Intrinsics.checkNotNull(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerC = i.c(i.e((View) z2.i.a(this, AndroidCompositionLocals_androidKt.k())));
        this.rippleContainer = rippleContainerC;
        Intrinsics.checkNotNull(rippleContainerC);
        return rippleContainerC;
    }

    private final void e3(RippleHostView rippleHostView) {
        this.rippleHostView = rippleHostView;
        u.a(this);
    }

    @Override // h1.e
    public void L1() {
        e3(null);
    }

    @Override // h1.h
    public void R2(@NotNull o.b interaction, long size, float targetRadius) {
        RippleHostView rippleHostViewB = d3().b(this);
        rippleHostViewB.b(interaction, getBounded(), size, MathKt.roundToInt(targetRadius), V2(), ((RippleAlpha) U2().invoke()).getPressedAlpha(), new Function0() { // from class: h1.a
            public final Object invoke() {
                return b.c3(this.f12017a);
            }
        });
        e3(rippleHostViewB);
    }

    @Override // h1.h
    public void S2(@NotNull j2.f fVar) {
        c0 c0VarD = fVar.getDrawContext().d();
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.f(getRippleSize(), MathKt.roundToInt(getTargetRadius()), V2(), ((RippleAlpha) U2().invoke()).getPressedAlpha());
            rippleHostView.draw(androidx.compose.ui.graphics.c.d(c0VarD));
        }
    }

    @Override // h1.h
    public void Z2(@NotNull o.b interaction) {
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.e();
        }
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.a(this);
        }
    }

    private b(k kVar, boolean z5, float f6, l0 l0Var, Function0<RippleAlpha> function0) {
        super(kVar, z5, f6, l0Var, function0, null);
    }
}
