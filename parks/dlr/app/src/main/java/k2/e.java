package k2;

import androidx.compose.ui.graphics.g1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lj2/f;", "Lk2/c;", "graphicsLayer", "", "a", "(Lj2/f;Lk2/c;)V", "Landroidx/compose/ui/graphics/g1;", "outline", "b", "(Lk2/c;Landroidx/compose/ui/graphics/g1;)V", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,415:1\n233#2:416\n30#3:417\n30#3:431\n53#4,3:418\n53#4,3:428\n53#4,3:432\n53#4,3:436\n60#4:440\n57#5,6:421\n33#6:427\n33#6:435\n48#7:439\n22#8:441\n*S KotlinDebug\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n*L\n51#1:416\n393#1:417\n407#1:431\n393#1:418,3\n394#1:428,3\n407#1:432,3\n408#1:436,3\n409#1:440\n394#1:421,6\n394#1:427\n408#1:435\n409#1:439\n409#1:441\n*E\n"})
public final class e {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(@NotNull j2.f fVar, @NotNull c cVar) throws NoWhenBranchMatchedException {
        cVar.h(fVar.getDrawContext().d(), fVar.getDrawContext().getGraphicsLayer());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void b(@NotNull c cVar, @NotNull g1 g1Var) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.b) {
            g1.b bVar = (g1.b) g1Var;
            long jE = h2.e.e((((long) Float.floatToRawIntBits(bVar.b().getLeft())) << 32) | (((long) Float.floatToRawIntBits(bVar.b().getTop())) & 4294967295L));
            h2.g gVarB = bVar.b();
            float right = gVarB.getRight() - gVarB.getLeft();
            h2.g gVarB2 = bVar.b();
            cVar.U(jE, h2.k.d((((long) Float.floatToRawIntBits(gVarB2.getBottom() - gVarB2.getTop())) & 4294967295L) | (Float.floatToRawIntBits(right) << 32)));
            return;
        }
        if (g1Var instanceof g1.a) {
            cVar.R(((g1.a) g1Var).getPath());
            return;
        }
        if (!(g1Var instanceof g1.c)) {
            throw new NoWhenBranchMatchedException();
        }
        g1.c cVar2 = (g1.c) g1Var;
        if (cVar2.getRoundRectPath() != null) {
            cVar.R(cVar2.getRoundRectPath());
            return;
        }
        h2.i roundRect = cVar2.getRoundRect();
        long jE2 = h2.e.e((((long) Float.floatToRawIntBits(roundRect.getLeft())) << 32) | (((long) Float.floatToRawIntBits(roundRect.getTop())) & 4294967295L));
        float fJ = roundRect.j();
        cVar.Z(jE2, h2.k.d((((long) Float.floatToRawIntBits(roundRect.d())) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32)), Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32)));
    }
}
