package kotlin;

import androidx.compose.foundation.h1;
import androidx.core.app.NotificationCompat;
import b1.q2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lc1/l0;", "colors", "Lc1/qa;", "typography", "Lc1/s6;", "shapes", "Lkotlin/Function0;", "", "content", "b", "(Lc1/l0;Lc1/qa;Lc1/s6;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1282#2,6:113\n1#3:119\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialThemeKt\n*L\n65#1:113,6\n*E\n"})
public final class b4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Typography f8761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f8762b;

        /* JADX INFO: renamed from: c1.b4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0114a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f8763a;

            /* JADX WARN: Multi-variable type inference failed */
            C0114a(Function2<? super m, ? super Integer, Unit> function2) {
                this.f8763a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(905505767, i6, -1, "androidx.compose.material.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:80)");
                }
                C0298d4.b(this.f8763a, mVar, 0);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Typography typography, Function2<? super m, ? super Integer, Unit> function2) {
            this.f8761a = typography;
            this.f8762b = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(496803446, i6, -1, "androidx.compose.material.MaterialTheme.<anonymous> (MaterialTheme.kt:80)");
            }
            oa.j(this.f8761a.getBody1(), v.e(905505767, true, new C0114a(this.f8762b), mVar, 54), mVar, 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void b(@Nullable Colors colors, @Nullable Typography typography, @Nullable Shapes shapes, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        Colors colorsA;
        int i8;
        Typography typographyC;
        Shapes shapesB;
        Colors colors2;
        m mVarA = mVar.A(53836214);
        if ((i6 & 6) == 0) {
            if ((i7 & 1) == 0) {
                colorsA = colors;
                int i9 = mVarA.changed(colorsA) ? 4 : 2;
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
                int i10 = mVarA.changed(typographyC) ? 32 : 16;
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
                int i11 = mVarA.changed(shapesB) ? 256 : 128;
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
            i8 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) == 0 || mVarA.p()) {
                if ((i7 & 1) != 0) {
                    colorsA = z3.f10204a.a(mVarA, 6);
                    i8 &= -15;
                }
                if ((i7 & 2) != 0) {
                    typographyC = z3.f10204a.c(mVarA, 6);
                    i8 &= -113;
                }
                if ((i7 & 4) != 0) {
                    shapesB = z3.f10204a.b(mVarA, 6);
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
            colors2 = colorsA;
            mVarA.H();
            if (w.P()) {
                w.Y(53836214, i8, -1, "androidx.compose.material.MaterialTheme (MaterialTheme.kt:62)");
            }
            Object objN = mVarA.N();
            if (objN == m.INSTANCE.a()) {
                objN = colors2.a((8191 & 1) != 0 ? colors2.j() : 0L, (8191 & 2) != 0 ? colors2.k() : 0L, (8191 & 4) != 0 ? colors2.l() : 0L, (8191 & 8) != 0 ? colors2.m() : 0L, (8191 & 16) != 0 ? colors2.c() : 0L, (8191 & 32) != 0 ? colors2.n() : 0L, (8191 & 64) != 0 ? colors2.d() : 0L, (8191 & 128) != 0 ? colors2.g() : 0L, (8191 & 256) != 0 ? colors2.h() : 0L, (8191 & 512) != 0 ? colors2.e() : 0L, (8191 & 1024) != 0 ? colors2.i() : 0L, (8191 & 2048) != 0 ? colors2.f() : 0L, (8191 & NotificationCompat.FLAG_BUBBLE) != 0 ? colors2.o() : false);
                mVarA.G(objN);
            }
            Colors colors3 = (Colors) objN;
            n0.k(colors3, colors2);
            h0.d(new x2[]{n0.g().d(colors3), u0.c().d(Float.valueOf(s0.f9796a.c(mVarA, 6))), h1.c().d(g6.h(false, 0.0f, 0L, 7, null)), u6.c().d(shapesB), q2.c().d(y3.e(colors3, mVarA, 0)), sa.e().d(typographyC)}, v.e(496803446, true, new a(typographyC, function2), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            colors2 = colorsA;
        }
        final Typography typography2 = typographyC;
        final Shapes shapes2 = shapesB;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final Colors colors4 = colors2;
            w3VarC.a(new Function2() { // from class: c1.a4
                public final Object invoke(Object obj, Object obj2) {
                    return b4.c(colors4, typography2, shapes2, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Colors colors, Typography typography, Shapes shapes, Function2 function2, int i6, int i7, m mVar, int i8) {
        b(colors, typography, shapes, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
