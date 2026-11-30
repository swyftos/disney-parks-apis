package p005g1;

import a1.SelectionColors;
import a1.q2;
import androidx.compose.foundation.h1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.d3;
import p008k1.g2;
import p008k1.h2;
import p008k1.k2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\" \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\" \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00128\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lg1/a2;", "colorScheme", "Lg1/zb;", "shapes", "Lg1/xh;", "typography", "Lkotlin/Function0;", "", "content", "g", "(Lg1/a2;Lg1/zb;Lg1/xh;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lg1/m9;", "motionScheme", "f", "(Lg1/a2;Lg1/m9;Lg1/zb;Lg1/xh;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "La1/o2;", "l", "(Lg1/a2;Landroidx/compose/runtime/Composer;I)La1/o2;", "Lk1/g2;", "", "a", "Lk1/g2;", "getLocalUsingExpressiveTheme", "()Lk1/g2;", "LocalUsingExpressiveTheme", "b", "get_localMotionScheme$annotations", "()V", "_localMotionScheme", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,234:1\n75#2:235\n1282#3,6:236\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n*L\n192#1:235\n220#1:236,6\n*E\n"})
public final class z7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<Boolean> f15568a = b0.j(new Function0() { // from class: g1.w7
        public final Object invoke() {
            return Boolean.valueOf(z7.e());
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g2<m9> f15569b = b0.j(new Function0() { // from class: g1.x7
        public final Object invoke() {
            return z7.j();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Typography f15570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f15571b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Typography xhVar, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f15570a = xhVar;
            this.f15571b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1750539308, i6, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:106)");
            }
            af.e(this.f15570a.getBodyLarge(), this.f15571b, composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e() {
        return false;
    }

    public static final void f(ColorScheme colorScheme, m9 m9Var, Shapes shapes, Typography xhVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        ColorScheme colorSchemeA;
        int i8;
        m9 m9VarC;
        Shapes shapesD;
        Typography xhVarE;
        Composer composerD = composer.D(904511636);
        if ((i6 & 6) == 0) {
            if ((i7 & 1) == 0) {
                colorSchemeA = colorScheme;
                int i9 = composerD.changed(colorSchemeA) ? 4 : 2;
                i8 = i9 | i6;
            } else {
                colorSchemeA = colorScheme;
            }
            i8 = i9 | i6;
        } else {
            colorSchemeA = colorScheme;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                m9VarC = m9Var;
                int i10 = composerD.changed(m9VarC) ? 32 : 16;
                i8 |= i10;
            } else {
                m9VarC = m9Var;
            }
            i8 |= i10;
        } else {
            m9VarC = m9Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                shapesD = shapes;
                int i11 = composerD.changed(shapesD) ? 256 : 128;
                i8 |= i11;
            } else {
                shapesD = shapes;
            }
            i8 |= i11;
        } else {
            shapesD = shapes;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                xhVarE = xhVar;
                int i12 = composerD.changed(xhVarE) ? 2048 : 1024;
                i8 |= i12;
            } else {
                xhVarE = xhVar;
            }
            i8 |= i12;
        } else {
            xhVarE = xhVar;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            i8 |= composerD.R(function2) ? 16384 : 8192;
        }
        if (composerD.g((i8 & 9363) != 9362, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) == 0 || composerD.s()) {
                if ((i7 & 1) != 0) {
                    colorSchemeA = u7.f14993a.a(composerD, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    m9VarC = u7.f14993a.c(composerD, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    shapesD = u7.f14993a.d(composerD, 6);
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    xhVarE = u7.f14993a.e(composerD, 6);
                    i8 &= -7169;
                }
            } else {
                composerD.r();
                if ((i7 & 1) != 0) {
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(904511636, i8, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:95)");
            }
            b0.d(new h2[]{d2.m().d(colorSchemeA), f15569b.d(m9VarC), h1.c().d(wa.e(false, 0.0f, 0L, 7, null)), bc.h().d(shapesD), q2.c().d(l(colorSchemeA, composerD, i8 & 14)), zh.d().d(xhVarE)}, v.e(-1750539308, true, new a(xhVarE, function2), composerD, 54), composerD, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final Shapes shapes2 = shapesD;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final ColorScheme colorScheme2 = colorSchemeA;
            final m9 m9Var2 = m9VarC;
            final Typography xhVar2 = xhVarE;
            d3VarF.a(new Function2() { // from class: g1.y7
                public final Object invoke(Object obj, Object obj2) {
                    return z7.i(colorScheme2, m9Var2, shapes2, xhVar2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void g(ColorScheme colorScheme, Shapes shapes, Typography xhVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        final Typography xhVar2;
        final Shapes shapes2;
        final ColorScheme colorScheme2;
        Composer composerD = composer.D(-449719819);
        if ((i6 & 6) == 0) {
            i8 = (((i7 & 1) == 0 && composerD.changed(colorScheme)) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= ((i7 & 2) == 0 && composerD.changed(shapes)) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= ((i7 & 4) == 0 && composerD.changed(xhVar)) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) == 0 || composerD.s()) {
                if ((i7 & 1) != 0) {
                    colorScheme = u7.f14993a.a(composerD, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    shapes = u7.f14993a.d(composerD, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    xhVar = u7.f14993a.e(composerD, 6);
                    i8 &= -897;
                }
            } else {
                composerD.r();
                if ((i7 & 1) != 0) {
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                }
            }
            ColorScheme colorScheme3 = colorScheme;
            Shapes shapes3 = shapes;
            Typography xhVar3 = xhVar;
            composerD.J();
            if (d.P()) {
                d.Y(-449719819, i8, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:59)");
            }
            int i9 = i8 << 3;
            f(colorScheme3, u7.f14993a.c(composerD, 6), shapes3, xhVar3, function2, composerD, (i8 & 14) | (i9 & 896) | (i9 & 7168) | (i9 & 57344), 0);
            function3 = function2;
            if (d.P()) {
                d.X();
            }
            colorScheme2 = colorScheme3;
            shapes2 = shapes3;
            xhVar2 = xhVar3;
        } else {
            function3 = function2;
            composerD.r();
            xhVar2 = xhVar;
            shapes2 = shapes;
            colorScheme2 = colorScheme;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.v7
                public final Object invoke(Object obj, Object obj2) {
                    return z7.h(colorScheme2, shapes2, xhVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ColorScheme colorScheme, Shapes shapes, Typography xhVar, Function2 function2, int i6, int i7, Composer composer, int i8) {
        g(colorScheme, shapes, xhVar, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ColorScheme colorScheme, m9 m9Var, Shapes shapes, Typography xhVar, Function2 function2, int i6, int i7, Composer composer, int i8) {
        f(colorScheme, m9Var, shapes, xhVar, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m9 j() {
        return m9.INSTANCE.a();
    }

    public static final SelectionColors l(ColorScheme colorScheme, Composer composer, int i6) {
        if (d.P()) {
            d.Y(1866455512, i6, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:217)");
        }
        long primary = colorScheme.getPrimary();
        boolean zA = composer.A(primary);
        Object objO = composer.O();
        if (zA || objO == Composer.INSTANCE.a()) {
            SelectionColors selectionColors = new SelectionColors(primary, i0.p(primary, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            composer.I(selectionColors);
            objO = selectionColors;
        }
        SelectionColors selectionColors2 = (SelectionColors) objO;
        if (d.P()) {
            d.X();
        }
        return selectionColors2;
    }
}
