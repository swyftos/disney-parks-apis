package kotlin;

import a1.q2;
import androidx.compose.foundation.h1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb1/d0;", "colors", "Lb1/z5;", "typography", "Lb1/w3;", "shapes", "Lkotlin/Function0;", "", "content", "b", "(Lb1/d0;Lb1/z5;Lb1/w3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1282#2,6:113\n1#3:119\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n*L\n65#1:113,6\n*E\n"})
public final class u2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Typography f9773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9774b;

        /* JADX INFO: renamed from: b1.u2$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0139a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f9775a;

            /* JADX WARN: Multi-variable type inference failed */
            C0139a(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f9775a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(905505767, i6, -1, "androidx.compose.material.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:80)");
                }
                C0332w2.b(this.f9775a, composer, 0);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Typography typography, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f9773a = typography;
            this.f9774b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(496803446, i6, -1, "androidx.compose.material.MaterialTheme.<anonymous> (MaterialTheme.kt:80)");
            }
            y5.j(this.f9773a.getBody1(), v.e(905505767, true, new C0139a(this.f9774b), composer, 54), composer, 48);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void b(Colors colors, Typography typography, Shapes shapes, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        Colors colorsA;
        int i8;
        Typography typographyC;
        Shapes shapesB;
        Colors colors2;
        Composer composerD = composer.D(53836214);
        if ((i6 & 6) == 0) {
            if ((i7 & 1) == 0) {
                colorsA = colors;
                int i9 = composerD.changed(colorsA) ? 4 : 2;
                i8 = i9 | i6;
            } else {
                colorsA = colors;
            }
            i8 = i9 | i6;
        } else {
            colorsA = colors;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                typographyC = typography;
                int i10 = composerD.changed(typographyC) ? 32 : 16;
                i8 |= i10;
            } else {
                typographyC = typography;
            }
            i8 |= i10;
        } else {
            typographyC = typography;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                shapesB = shapes;
                int i11 = composerD.changed(shapesB) ? 256 : 128;
                i8 |= i11;
            } else {
                shapesB = shapes;
            }
            i8 |= i11;
        } else {
            shapesB = shapes;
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
                    colorsA = s2.f9692a.a(composerD, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    typographyC = s2.f9692a.c(composerD, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    shapesB = s2.f9692a.b(composerD, 6);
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
            colors2 = colorsA;
            composerD.J();
            if (d.P()) {
                d.Y(53836214, i8, -1, "androidx.compose.material.MaterialTheme (MaterialTheme.kt:62)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = colors2.a((8191 & 1) != 0 ? colors2.j() : 0L, (8191 & 2) != 0 ? colors2.k() : 0L, (8191 & 4) != 0 ? colors2.l() : 0L, (8191 & 8) != 0 ? colors2.m() : 0L, (8191 & 16) != 0 ? colors2.c() : 0L, (8191 & 32) != 0 ? colors2.n() : 0L, (8191 & 64) != 0 ? colors2.d() : 0L, (8191 & 128) != 0 ? colors2.g() : 0L, (8191 & 256) != 0 ? colors2.h() : 0L, (8191 & 512) != 0 ? colors2.e() : 0L, (8191 & 1024) != 0 ? colors2.i() : 0L, (8191 & 2048) != 0 ? colors2.f() : 0L, (8191 & 4096) != 0 ? colors2.o() : false);
                composerD.I(objO);
            }
            Colors colors3 = (Colors) objO;
            f0.k(colors3, colors2);
            b0.d(new h2[]{f0.g().d(colors3), l0.c().d(Float.valueOf(j0.f9263a.c(composerD, 6))), h1.c().d(k3.h(false, 0.0f, 0L, 7, null)), y3.c().d(shapesB), q2.c().d(r2.e(colors3, composerD, 0)), b6.e().d(typographyC)}, v.e(496803446, true, new a(typographyC, function2), composerD, 54), composerD, h2.f19058i | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            colors2 = colorsA;
        }
        final Typography typography2 = typographyC;
        final Shapes shapes2 = shapesB;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Colors colors4 = colors2;
            d3VarF.a(new Function2() { // from class: b1.t2
                public final Object invoke(Object obj, Object obj2) {
                    return u2.c(colors4, typography2, shapes2, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Colors colors, Typography typography, Shapes shapes, Function2 function2, int i6, int i7, Composer composer, int i8) {
        b(colors, typography, shapes, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
