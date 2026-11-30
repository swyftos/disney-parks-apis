package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/g1;", "outline", "", "x", "y", "Landroidx/compose/ui/graphics/k1;", "tmpTouchPointPath", "tmpOpPath", "", "b", "(Landroidx/compose/ui/graphics/g1;FFLandroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/k1;)Z", "Lh2/g;", "rect", "e", "(Lh2/g;FF)Z", "Landroidx/compose/ui/graphics/g1$c;", "touchPointPath", "opPath", "f", "(Landroidx/compose/ui/graphics/g1$c;FFLandroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/k1;)Z", "Lh2/i;", "a", "(Lh2/i;)Z", "Lh2/a;", "cornerRadius", "centerX", "centerY", "g", "(FFJFF)Z", "path", "d", "(Landroidx/compose/ui/graphics/k1;FFLandroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/k1;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShapeContainingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShapeContainingUtil.kt\nandroidx/compose/ui/platform/ShapeContainingUtilKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,160:1\n48#2:161\n53#2:164\n48#2:167\n53#2:170\n48#2:173\n53#2:176\n53#2:179\n48#2:182\n48#2:185\n48#2:188\n53#2:191\n53#2:194\n48#2:197\n53#2:200\n60#3:162\n70#3:165\n60#3:168\n70#3:171\n60#3:174\n70#3:177\n70#3:180\n60#3:183\n60#3:186\n60#3:189\n70#3:192\n70#3:195\n60#3:198\n70#3:201\n22#4:163\n22#4:166\n22#4:169\n22#4:172\n22#4:175\n22#4:178\n22#4:181\n22#4:184\n22#4:187\n22#4:190\n22#4:193\n22#4:196\n22#4:199\n22#4:202\n*S KotlinDebug\n*F\n+ 1 ShapeContainingUtil.kt\nandroidx/compose/ui/platform/ShapeContainingUtilKt\n*L\n76#1:161\n77#1:164\n79#1:167\n80#1:170\n82#1:173\n83#1:176\n85#1:179\n86#1:182\n110#1:185\n111#1:188\n112#1:191\n113#1:194\n129#1:197\n130#1:200\n76#1:162\n77#1:165\n79#1:168\n80#1:171\n82#1:174\n83#1:177\n85#1:180\n86#1:183\n110#1:186\n111#1:189\n112#1:192\n113#1:195\n129#1:198\n130#1:201\n76#1:163\n77#1:166\n79#1:169\n80#1:172\n82#1:175\n83#1:178\n85#1:181\n86#1:184\n110#1:187\n111#1:190\n112#1:193\n113#1:196\n129#1:199\n130#1:202\n*E\n"})
public final class u2 {
    private static final boolean a(h2.i iVar) {
        return Float.intBitsToFloat((int) (iVar.getTopLeftCornerRadius() >> 32)) + Float.intBitsToFloat((int) (iVar.getTopRightCornerRadius() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.getBottomLeftCornerRadius() >> 32)) + Float.intBitsToFloat((int) (iVar.getBottomRightCornerRadius() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.getTopLeftCornerRadius() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.getBottomLeftCornerRadius() & 4294967295L)) <= iVar.d() && Float.intBitsToFloat((int) (iVar.getTopRightCornerRadius() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.getBottomRightCornerRadius() & 4294967295L)) <= iVar.d();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean b(@NotNull androidx.compose.ui.graphics.g1 g1Var, float f6, float f7, @Nullable androidx.compose.ui.graphics.k1 k1Var, @Nullable androidx.compose.ui.graphics.k1 k1Var2) throws NoWhenBranchMatchedException {
        if (g1Var instanceof androidx.compose.ui.graphics.g1.b) {
            return e(((androidx.compose.ui.graphics.g1.b) g1Var).b(), f6, f7);
        }
        if (g1Var instanceof androidx.compose.ui.graphics.g1.c) {
            return f((androidx.compose.ui.graphics.g1.c) g1Var, f6, f7, k1Var, k1Var2);
        }
        if (g1Var instanceof androidx.compose.ui.graphics.g1.a) {
            return d(((androidx.compose.ui.graphics.g1.a) g1Var).getPath(), f6, f7, k1Var, k1Var2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ boolean c(androidx.compose.ui.graphics.g1 g1Var, float f6, float f7, androidx.compose.ui.graphics.k1 k1Var, androidx.compose.ui.graphics.k1 k1Var2, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            k1Var = null;
        }
        if ((i6 & 16) != 0) {
            k1Var2 = null;
        }
        return b(g1Var, f6, f7, k1Var, k1Var2);
    }

    private static final boolean d(androidx.compose.ui.graphics.k1 k1Var, float f6, float f7, androidx.compose.ui.graphics.k1 k1Var2, androidx.compose.ui.graphics.k1 k1Var3) {
        h2.g gVar = new h2.g(f6 - 0.005f, f7 - 0.005f, f6 + 0.005f, f7 + 0.005f);
        if (k1Var2 == null) {
            k1Var2 = androidx.compose.ui.graphics.s.a();
        }
        androidx.compose.ui.graphics.k1.e(k1Var2, gVar, null, 2, null);
        if (k1Var3 == null) {
            k1Var3 = androidx.compose.ui.graphics.s.a();
        }
        k1Var3.w(k1Var, k1Var2, androidx.compose.ui.graphics.o1.INSTANCE.b());
        boolean zIsEmpty = k1Var3.isEmpty();
        k1Var3.reset();
        k1Var2.reset();
        return !zIsEmpty;
    }

    private static final boolean e(h2.g gVar, float f6, float f7) {
        return gVar.getLeft() <= f6 && f6 < gVar.getRight() && gVar.getTop() <= f7 && f7 < gVar.getBottom();
    }

    private static final boolean f(androidx.compose.ui.graphics.g1.c cVar, float f6, float f7, androidx.compose.ui.graphics.k1 k1Var, androidx.compose.ui.graphics.k1 k1Var2) {
        h2.i roundRect = cVar.getRoundRect();
        if (f6 < roundRect.getLeft() || f6 >= roundRect.getRight() || f7 < roundRect.getTop() || f7 >= roundRect.getBottom()) {
            return false;
        }
        if (!a(roundRect)) {
            androidx.compose.ui.graphics.k1 k1VarA = k1Var2 == null ? androidx.compose.ui.graphics.s.a() : k1Var2;
            androidx.compose.ui.graphics.k1.r(k1VarA, roundRect, null, 2, null);
            return d(k1VarA, f6, f7, k1Var, k1Var2);
        }
        float left = roundRect.getLeft() + Float.intBitsToFloat((int) (roundRect.getTopLeftCornerRadius() >> 32));
        float top = roundRect.getTop() + Float.intBitsToFloat((int) (roundRect.getTopLeftCornerRadius() & 4294967295L));
        float right = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.getTopRightCornerRadius() >> 32));
        float top2 = roundRect.getTop() + Float.intBitsToFloat((int) (roundRect.getTopRightCornerRadius() & 4294967295L));
        float right2 = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.getBottomRightCornerRadius() >> 32));
        float bottom = roundRect.getBottom() - Float.intBitsToFloat((int) (roundRect.getBottomRightCornerRadius() & 4294967295L));
        float bottom2 = roundRect.getBottom() - Float.intBitsToFloat((int) (4294967295L & roundRect.getBottomLeftCornerRadius()));
        float left2 = roundRect.getLeft() + Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        if (f6 < left && f7 < top) {
            return g(f6, f7, roundRect.getTopLeftCornerRadius(), left, top);
        }
        if (f6 < left2 && f7 > bottom2) {
            return g(f6, f7, roundRect.getBottomLeftCornerRadius(), left2, bottom2);
        }
        if (f6 > right && f7 < top2) {
            return g(f6, f7, roundRect.getTopRightCornerRadius(), right, top2);
        }
        if (f6 <= right2 || f7 <= bottom) {
            return true;
        }
        return g(f6, f7, roundRect.getBottomRightCornerRadius(), right2, bottom);
    }

    private static final boolean g(float f6, float f7, long j6, float f8, float f9) {
        float f10 = f6 - f8;
        float f11 = f7 - f9;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        return ((f10 * f10) / (fIntBitsToFloat * fIntBitsToFloat)) + ((f11 * f11) / (fIntBitsToFloat2 * fIntBitsToFloat2)) <= 1.0f;
    }
}
