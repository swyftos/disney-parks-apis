package h1;

import a0.g0;
import a0.v2;
import androidx.compose.ui.graphics.l0;
import f0.k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0013\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lf0/k;", "interactionSource", "", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "color", "Lkotlin/Function0;", "Lh1/c;", "rippleAlpha", "Lz2/j;", "c", "(Lf0/k;ZFLandroidx/compose/ui/graphics/l0;Lkotlin/jvm/functions/Function0;)Lz2/j;", "Lf0/j;", "interaction", "La0/k;", "", "d", "(Lf0/j;)La0/k;", "e", "La0/v2;", "a", "La0/v2;", "DefaultTweenSpec", "material-ripple"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,530:1\n1282#2,6:531\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleKt\n*L\n147#1:531,6\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final v2<Float> f12026a = new v2<>(15, 0, g0.e(), 2, null);

    @NotNull
    public static final z2.j c(@NotNull k kVar, boolean z5, float f6, @NotNull l0 l0Var, @NotNull Function0<RippleAlpha> function0) {
        return i.d(kVar, z5, f6, l0Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0.k<Float> d(f0.j jVar) {
        if (jVar instanceof f0.g) {
            return f12026a;
        }
        if (!(jVar instanceof f0.d) && !(jVar instanceof f0.b)) {
            return f12026a;
        }
        return new v2(45, 0, g0.e(), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0.k<Float> e(f0.j jVar) {
        if (!(jVar instanceof f0.g) && !(jVar instanceof f0.d) && (jVar instanceof f0.b)) {
            return new v2(150, 0, g0.e(), 2, null);
        }
        return f12026a;
    }
}
