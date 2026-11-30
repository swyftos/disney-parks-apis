package m2;

import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\n\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020#*\u00020#2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lm2/d;", "image", "Lm2/q;", "g", "(Lm2/d;Ln1/m;I)Lm2/q;", "Lx3/d;", "Lx3/h;", "defaultWidth", "defaultHeight", "Lh2/k;", "e", "(Lx3/d;FF)J", "defaultSize", "", "viewportWidth", "viewportHeight", "f", "(JFF)J", "Landroidx/compose/ui/graphics/i0;", "tintColor", "Landroidx/compose/ui/graphics/x;", "tintBlendMode", "Landroidx/compose/ui/graphics/j0;", "b", "(JI)Landroidx/compose/ui/graphics/j0;", "viewportSize", "", "name", "intrinsicColorFilter", "", "autoMirror", "a", "(Lm2/q;JJLjava/lang/String;Landroidx/compose/ui/graphics/j0;Z)Lm2/q;", "density", "imageVector", "Lm2/c;", "root", "d", "(Lx3/d;Lm2/d;Lm2/c;)Lm2/q;", "Lm2/n;", "currentGroup", "c", "(Lm2/c;Lm2/n;)Lm2/c;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,474:1\n75#2:475\n75#2:500\n1282#3,6:476\n1282#3,6:482\n1282#3,6:488\n1282#3,6:494\n1282#3,3:504\n1285#3,3:508\n53#4,3:501\n53#4,3:532\n60#4:536\n70#4:539\n53#4,3:542\n1#5:507\n167#6,6:511\n249#6,14:517\n33#7:531\n33#7:541\n57#8:535\n61#8:538\n22#9:537\n22#9:540\n635#10:545\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n*L\n131#1:475\n171#1:500\n135#1:476,6\n136#1:482,6\n147#1:488,6\n159#1:494,6\n173#1:504,3\n173#1:508,3\n172#1:501,3\n317#1:532,3\n325#1:536\n326#1:539\n324#1:542,3\n262#1:511,6\n262#1:517,14\n317#1:531\n324#1:541\n325#1:535\n326#1:538\n325#1:537\n326#1:540\n334#1:545\n*E\n"})
public final class r {
    @NotNull
    public static final q a(@NotNull q qVar, long j6, long j7, @NotNull String str, @Nullable j0 j0Var, boolean z5) {
        qVar.x(j6);
        qVar.t(z5);
        qVar.u(j0Var);
        qVar.y(j7);
        qVar.w(str);
        return qVar;
    }

    private static final j0 b(long j6, int i6) {
        if (j6 != 16) {
            return j0.INSTANCE.a(j6, i6);
        }
        return null;
    }

    @NotNull
    public static final c c(@NotNull c cVar, @NotNull n nVar) {
        int iO = nVar.o();
        for (int i6 = 0; i6 < iO; i6++) {
            p pVarE = nVar.e(i6);
            if (pVarE instanceof s) {
                g gVar = new g();
                s sVar = (s) pVarE;
                gVar.k(sVar.h());
                gVar.l(sVar.getPathFillType());
                gVar.j(sVar.getName());
                gVar.h(sVar.getFill());
                gVar.i(sVar.getFillAlpha());
                gVar.m(sVar.getStroke());
                gVar.n(sVar.getStrokeAlpha());
                gVar.r(sVar.getStrokeLineWidth());
                gVar.o(sVar.getStrokeLineCap());
                gVar.p(sVar.getStrokeLineJoin());
                gVar.q(sVar.getStrokeLineMiter());
                gVar.u(sVar.getTrimPathStart());
                gVar.s(sVar.getTrimPathEnd());
                gVar.t(sVar.getTrimPathOffset());
                cVar.i(i6, gVar);
            } else if (pVarE instanceof n) {
                c cVar2 = new c();
                n nVar2 = (n) pVarE;
                cVar2.p(nVar2.getName());
                cVar2.s(nVar2.getRotation());
                cVar2.t(nVar2.getScaleX());
                cVar2.u(nVar2.getScaleY());
                cVar2.v(nVar2.getTranslationX());
                cVar2.w(nVar2.getTranslationY());
                cVar2.q(nVar2.getPivotX());
                cVar2.r(nVar2.getPivotY());
                cVar2.o(nVar2.g());
                c(cVar2, nVar2);
                cVar.i(i6, cVar2);
            }
        }
        return cVar;
    }

    @NotNull
    public static final q d(@NotNull x3.d dVar, @NotNull d dVar2, @NotNull c cVar) {
        long jE = e(dVar, dVar2.getDefaultWidth(), dVar2.getDefaultHeight());
        return a(new q(cVar), jE, f(jE, dVar2.getViewportWidth(), dVar2.getViewportHeight()), dVar2.getName(), b(dVar2.getTintColor(), dVar2.getTintBlendMode()), dVar2.getAutoMirror());
    }

    private static final long e(x3.d dVar, float f6, float f7) {
        float fT1 = dVar.T1(f6);
        float fT2 = dVar.T1(f7);
        return h2.k.d((((long) Float.floatToRawIntBits(fT1)) << 32) | (((long) Float.floatToRawIntBits(fT2)) & 4294967295L));
    }

    private static final long f(long j6, float f6, float f7) {
        if (Float.isNaN(f6)) {
            f6 = Float.intBitsToFloat((int) (j6 >> 32));
        }
        if (Float.isNaN(f7)) {
            f7 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        }
        return h2.k.d((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
    }

    @NotNull
    public static final q g(@NotNull d dVar, @Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(1413834416, i6, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:169)");
        }
        x3.d dVar2 = (x3.d) mVar.l(g1.f());
        float genId = dVar.getGenId();
        boolean zX = mVar.x((((long) Float.floatToRawIntBits(dVar2.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(genId) << 32));
        Object objN = mVar.N();
        if (zX || objN == p008n1.m.INSTANCE.a()) {
            c cVar = new c();
            c(cVar, dVar.getRoot());
            Unit unit = Unit.INSTANCE;
            objN = d(dVar2, dVar, cVar);
            mVar.G(objN);
        }
        q qVar = (q) objN;
        if (w.P()) {
            w.X();
        }
        return qVar;
    }
}
