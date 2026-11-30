package p004i1;

import androidx.compose.foundation.h1;
import androidx.compose.ui.graphics.i0;
import b1.SelectionColors;
import b1.q2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h0;
import p008n1.m;
import p008n1.w;
import p008n1.w2;
import p008n1.w3;
import p008n1.x2;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\" \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\" \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00128\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Li1/e2;", "colorScheme", "Li1/tc;", "shapes", "Li1/fj;", "typography", "Lkotlin/Function0;", "", "content", "g", "(Li1/e2;Li1/tc;Li1/fj;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Li1/r9;", "motionScheme", "f", "(Li1/e2;Li1/r9;Li1/tc;Li1/fj;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lb1/o2;", "l", "(Li1/e2;Ln1/m;I)Lb1/o2;", "Ln1/w2;", "", "a", "Ln1/w2;", "getLocalUsingExpressiveTheme", "()Ln1/w2;", "LocalUsingExpressiveTheme", "b", "get_localMotionScheme$annotations", "()V", "_localMotionScheme", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,234:1\n75#2:235\n1282#3,6:236\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n*L\n192#1:235\n220#1:236,6\n*E\n"})
public final class e8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Boolean> f13179a = h0.j(new Function0() { // from class: i1.b8
        public final Object invoke() {
            return Boolean.valueOf(e8.e());
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final w2<r9> f13180b = h0.j(new Function0() { // from class: i1.c8
        public final Object invoke() {
            return e8.j();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Typography f13181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13182b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Typography fjVar, Function2<? super m, ? super Integer, Unit> function2) {
            this.f13181a = fjVar;
            this.f13182b = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1750539308, i6, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:106)");
            }
            jg.h(this.f13181a.getBodyLarge(), this.f13182b, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e() {
        return false;
    }

    public static final void f(@Nullable ColorScheme colorScheme, @Nullable r9 r9Var, @Nullable Shapes shapes, @Nullable Typography fjVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        ColorScheme colorSchemeA;
        int i8;
        r9 r9VarC;
        Shapes shapesD;
        Typography fjVarE;
        m mVarA = mVar.A(904511636);
        if ((i6 & 6) == 0) {
            if ((i7 & 1) == 0) {
                colorSchemeA = colorScheme;
                int i9 = mVarA.changed(colorSchemeA) ? 4 : 2;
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
                r9VarC = r9Var;
                int i10 = mVarA.changed(r9VarC) ? 32 : 16;
                i8 |= i10;
            } else {
                r9VarC = r9Var;
            }
            i8 |= i10;
        } else {
            r9VarC = r9Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                shapesD = shapes;
                int i11 = mVarA.changed(shapesD) ? 256 : 128;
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
                fjVarE = fjVar;
                int i12 = mVarA.changed(fjVarE) ? 2048 : 1024;
                i8 |= i12;
            } else {
                fjVarE = fjVar;
            }
            i8 |= i12;
        } else {
            fjVarE = fjVar;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            i8 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if (mVarA.e((i8 & 9363) != 9362, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) == 0 || mVarA.p()) {
                if ((i7 & 1) != 0) {
                    colorSchemeA = z7.f15925a.a(mVarA, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    r9VarC = z7.f15925a.c(mVarA, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    shapesD = z7.f15925a.d(mVarA, 6);
                    i8 &= -897;
                }
                if ((i7 & 8) != 0) {
                    fjVarE = z7.f15925a.e(mVarA, 6);
                    i8 &= -7169;
                }
            } else {
                mVarA.n();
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
            mVarA.H();
            if (w.P()) {
                w.Y(904511636, i8, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:95)");
            }
            h0.d(new x2[]{h2.m().d(colorSchemeA), f13180b.d(r9VarC), h1.c().d(bb.e(false, 0.0f, 0L, 7, null)), vc.h().d(shapesD), q2.c().d(l(colorSchemeA, mVarA, i8 & 14)), hj.d().d(fjVarE)}, v.e(-1750539308, true, new a(fjVarE, function2), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final Shapes shapes2 = shapesD;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final ColorScheme colorScheme2 = colorSchemeA;
            final r9 r9Var2 = r9VarC;
            final Typography fjVar2 = fjVarE;
            w3VarC.a(new Function2() { // from class: i1.d8
                public final Object invoke(Object obj, Object obj2) {
                    return e8.i(colorScheme2, r9Var2, shapes2, fjVar2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void g(@Nullable ColorScheme colorScheme, @Nullable Shapes shapes, @Nullable Typography fjVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        final Function2<? super m, ? super Integer, Unit> function3;
        final Typography fjVar2;
        final Shapes shapes2;
        final ColorScheme colorScheme2;
        m mVarA = mVar.A(-449719819);
        if ((i6 & 6) == 0) {
            i8 = (((i7 & 1) == 0 && mVarA.changed(colorScheme)) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= ((i7 & 2) == 0 && mVarA.changed(shapes)) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= ((i7 & 4) == 0 && mVarA.changed(fjVar)) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) == 0 || mVarA.p()) {
                if ((i7 & 1) != 0) {
                    colorScheme = z7.f15925a.a(mVarA, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    shapes = z7.f15925a.d(mVarA, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    fjVar = z7.f15925a.e(mVarA, 6);
                    i8 &= -897;
                }
            } else {
                mVarA.n();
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
            Typography fjVar3 = fjVar;
            mVarA.H();
            if (w.P()) {
                w.Y(-449719819, i8, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:59)");
            }
            int i9 = i8 << 3;
            f(colorScheme3, z7.f15925a.c(mVarA, 6), shapes3, fjVar3, function2, mVarA, (i8 & 14) | (i9 & 896) | (i9 & 7168) | (i9 & 57344), 0);
            function3 = function2;
            if (w.P()) {
                w.X();
            }
            colorScheme2 = colorScheme3;
            shapes2 = shapes3;
            fjVar2 = fjVar3;
        } else {
            function3 = function2;
            mVarA.n();
            fjVar2 = fjVar;
            shapes2 = shapes;
            colorScheme2 = colorScheme;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.a8
                public final Object invoke(Object obj, Object obj2) {
                    return e8.h(colorScheme2, shapes2, fjVar2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ColorScheme colorScheme, Shapes shapes, Typography fjVar, Function2 function2, int i6, int i7, m mVar, int i8) {
        g(colorScheme, shapes, fjVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ColorScheme colorScheme, r9 r9Var, Shapes shapes, Typography fjVar, Function2 function2, int i6, int i7, m mVar, int i8) {
        f(colorScheme, r9Var, shapes, fjVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r9 j() {
        return r9.INSTANCE.a();
    }

    @NotNull
    public static final SelectionColors l(@NotNull ColorScheme colorScheme, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1866455512, i6, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:217)");
        }
        long primary = colorScheme.getPrimary();
        boolean zX = mVar.x(primary);
        Object objN = mVar.N();
        if (zX || objN == m.INSTANCE.a()) {
            SelectionColors selectionColors = new SelectionColors(primary, i0.q(primary, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            mVar.G(selectionColors);
            objN = selectionColors;
        }
        SelectionColors selectionColors2 = (SelectionColors) objN;
        if (w.P()) {
            w.X();
        }
        return selectionColors2;
    }
}
