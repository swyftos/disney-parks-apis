package p005g1;

import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p008k1.o1;
import u3.d;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010!\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006\""}, d2 = {"Lg1/bh;", "Landroidx/compose/ui/graphics/x1;", "Lk1/o1;", "Landroidx/compose/ui/graphics/e1;", "transformationMatrix", "tooltipShape", "caretShape", "<init>", "(Lk1/o1;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;)V", "Le2/k;", "size", "Lu3/t;", "layoutDirection", "Lu3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLu3/t;Lu3/d;)Landroidx/compose/ui/graphics/g1;", "Lk1/o1;", "b", "Landroidx/compose/ui/graphics/x1;", "c", "Landroidx/compose/ui/graphics/k1;", "d", "Landroidx/compose/ui/graphics/k1;", "getTooltipPath", "()Landroidx/compose/ui/graphics/k1;", "tooltipPath", "e", "getCombinedPath", "combinedPath", "f", "getCaretPath", "caretPath", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class bh implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o1<e1> transformationMatrix;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x1 tooltipShape;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x1 caretShape;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k1 tooltipPath = s.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k1 combinedPath = s.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k1 caretPath = s.a();

    public bh(o1<e1> o1Var, x1 x1Var, x1 x1Var2) {
        this.transformationMatrix = o1Var;
        this.tooltipShape = x1Var;
        this.caretShape = x1Var2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.compose.ui.graphics.x1
    public g1 a(long size, t layoutDirection, d density) throws NoWhenBranchMatchedException {
        this.tooltipPath.reset();
        this.combinedPath.reset();
        this.caretPath.reset();
        g1 g1VarA = this.tooltipShape.a(size, layoutDirection, density);
        g1 g1VarA2 = this.caretShape.a(size, layoutDirection, density);
        if (g1VarA instanceof g1.a) {
            k1.k(this.tooltipPath, ((g1.a) g1VarA).getPath(), 0L, 2, null);
        } else if (g1VarA instanceof g1.c) {
            k1.t(this.tooltipPath, ((g1.c) g1VarA).getRoundRect(), null, 2, null);
        } else {
            if (!(g1VarA instanceof g1.b)) {
                throw new NoWhenBranchMatchedException();
            }
            k1.r(this.tooltipPath, ((g1.b) g1VarA).b(), null, 2, null);
        }
        if (g1VarA2 instanceof g1.a) {
            k1.k(this.caretPath, ((g1.a) g1VarA2).getPath(), 0L, 2, null);
        } else if (g1VarA2 instanceof g1.c) {
            k1.t(this.caretPath, ((g1.c) g1VarA2).getRoundRect(), null, 2, null);
        } else {
            if (!(g1VarA2 instanceof g1.b)) {
                throw new NoWhenBranchMatchedException();
            }
            k1.r(this.caretPath, ((g1.b) g1VarA2).b(), null, 2, null);
        }
        this.caretPath.a(this.transformationMatrix.getValue().getValues());
        this.combinedPath.v(this.tooltipPath, this.caretPath, androidx.compose.ui.graphics.o1.INSTANCE.d());
        return new g1.a(this.combinedPath);
    }
}
