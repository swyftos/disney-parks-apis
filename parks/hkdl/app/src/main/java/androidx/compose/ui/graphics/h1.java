package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aK\u0010\u0011\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001aK\u0010\u0015\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001b*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001f\u001a!\u0010$\u001a\u00020\u0003*\u00020!2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/ui/graphics/k1;", "Landroidx/compose/ui/graphics/g1;", "outline", "", "a", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/g1;)V", "Lg2/f;", "Landroidx/compose/ui/graphics/i0;", "color", "", "alpha", "Lg2/g;", "style", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "e", "(Lg2/f;Landroidx/compose/ui/graphics/g1;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/a0;", "brush", "c", "(Lg2/f;Landroidx/compose/ui/graphics/g1;Landroidx/compose/ui/graphics/a0;FLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Le2/g;", "Le2/e;", "i", "(Le2/g;)J", "Le2/k;", "g", "Le2/i;", "j", "(Le2/i;)J", "h", "Landroidx/compose/ui/graphics/c0;", "Landroidx/compose/ui/graphics/i1;", "paint", "b", "(Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/g1;Landroidx/compose/ui/graphics/i1;)V", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,291:1\n226#1,12:292\n240#1,2:311\n226#1,12:313\n240#1,2:332\n48#2:304\n48#2:325\n48#2:356\n53#2:359\n48#2:362\n48#2:365\n48#2:368\n53#2:371\n53#2:374\n53#2:377\n60#3:305\n53#3,3:308\n60#3:326\n53#3,3:329\n53#3,3:335\n53#3,3:345\n53#3,3:349\n53#3,3:353\n60#3:357\n70#3:360\n60#3:363\n60#3:366\n60#3:369\n70#3:372\n70#3:375\n70#3:378\n22#4:306\n22#4:327\n22#4:358\n22#4:361\n22#4:364\n22#4:367\n22#4:370\n22#4:373\n22#4:376\n22#4:379\n33#5:307\n33#5:328\n30#6:334\n30#6:348\n57#7,6:338\n33#8:344\n33#8:352\n*S KotlinDebug\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n*L\n143#1:292,12\n143#1:311,2\n183#1:313,12\n183#1:332,2\n149#1:304\n189#1:325\n266#1:356\n267#1:359\n282#1:362\n283#1:365\n284#1:368\n286#1:371\n287#1:374\n288#1:377\n149#1:305\n154#1:308,3\n189#1:326\n194#1:329,3\n205#1:335,3\n208#1:345,3\n211#1:349,3\n214#1:353,3\n266#1:357\n267#1:360\n282#1:363\n283#1:366\n284#1:369\n286#1:372\n287#1:375\n288#1:378\n149#1:306\n189#1:327\n266#1:358\n267#1:361\n282#1:364\n283#1:367\n284#1:370\n286#1:373\n287#1:376\n288#1:379\n154#1:307\n194#1:328\n205#1:334\n211#1:348\n208#1:338,6\n208#1:344\n214#1:352\n*E\n"})
public final class h1 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(k1 k1Var, g1 g1Var) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.b) {
            k1.r(k1Var, ((g1.b) g1Var).b(), null, 2, null);
        } else if (g1Var instanceof g1.c) {
            k1.t(k1Var, ((g1.c) g1Var).getRoundRect(), null, 2, null);
        } else {
            if (!(g1Var instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            k1.k(k1Var, ((g1.a) g1Var).getPath(), 0L, 2, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void b(c0 c0Var, g1 g1Var, i1 i1Var) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.b) {
            c0Var.m(((g1.b) g1Var).b(), i1Var);
            return;
        }
        if (!(g1Var instanceof g1.c)) {
            if (!(g1Var instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            c0Var.x(((g1.a) g1Var).getPath(), i1Var);
        } else {
            g1.c cVar = (g1.c) g1Var;
            k1 roundRectPath = cVar.getRoundRectPath();
            if (roundRectPath != null) {
                c0Var.x(roundRectPath, i1Var);
            } else {
                c0Var.z(cVar.getRoundRect().getLeft(), cVar.getRoundRect().getTop(), cVar.getRoundRect().getRight(), cVar.getRoundRect().getBottom(), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() & 4294967295L)), i1Var);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(g2.f fVar, g1 g1Var, a0 a0Var, float f6, g2.g gVar, j0 j0Var, int i6) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.b) {
            e2.g gVarB = ((g1.b) g1Var).b();
            fVar.G0(a0Var, i(gVarB), g(gVarB), f6, gVar, j0Var, i6);
            return;
        }
        if (!(g1Var instanceof g1.c)) {
            if (!(g1Var instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.s0(((g1.a) g1Var).getPath(), a0Var, f6, gVar, j0Var, i6);
            return;
        }
        g1.c cVar = (g1.c) g1Var;
        k1 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            fVar.s0(roundRectPath, a0Var, f6, gVar, j0Var, i6);
            return;
        }
        e2.i roundRect = cVar.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        fVar.D1(a0Var, j(roundRect), h(roundRect), e2.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), f6, gVar, j0Var, i6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void d(g2.f fVar, g1 g1Var, a0 a0Var, float f6, g2.g gVar, j0 j0Var, int i6, int i7, Object obj) throws NoWhenBranchMatchedException {
        if ((i7 & 4) != 0) {
            f6 = 1.0f;
        }
        float f7 = f6;
        if ((i7 & 8) != 0) {
            gVar = g2.j.f15662a;
        }
        g2.g gVar2 = gVar;
        if ((i7 & 16) != 0) {
            j0Var = null;
        }
        j0 j0Var2 = j0Var;
        if ((i7 & 32) != 0) {
            i6 = g2.f.INSTANCE.a();
        }
        c(fVar, g1Var, a0Var, f7, gVar2, j0Var2, i6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void e(g2.f fVar, g1 g1Var, long j6, float f6, g2.g gVar, j0 j0Var, int i6) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.b) {
            e2.g gVarB = ((g1.b) g1Var).b();
            fVar.S1(j6, i(gVarB), g(gVarB), f6, gVar, j0Var, i6);
            return;
        }
        if (!(g1Var instanceof g1.c)) {
            if (!(g1Var instanceof g1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.X(((g1.a) g1Var).getPath(), j6, f6, gVar, j0Var, i6);
            return;
        }
        g1.c cVar = (g1.c) g1Var;
        k1 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            fVar.X(roundRectPath, j6, f6, gVar, j0Var, i6);
            return;
        }
        e2.i roundRect = cVar.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        fVar.k1(j6, j(roundRect), h(roundRect), e2.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), gVar, f6, j0Var, i6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void f(g2.f fVar, g1 g1Var, long j6, float f6, g2.g gVar, j0 j0Var, int i6, int i7, Object obj) throws NoWhenBranchMatchedException {
        if ((i7 & 4) != 0) {
            f6 = 1.0f;
        }
        float f7 = f6;
        if ((i7 & 8) != 0) {
            gVar = g2.j.f15662a;
        }
        g2.g gVar2 = gVar;
        if ((i7 & 16) != 0) {
            j0Var = null;
        }
        e(fVar, g1Var, j6, f7, gVar2, j0Var, (i7 & 32) != 0 ? g2.f.INSTANCE.a() : i6);
    }

    private static final long g(e2.g gVar) {
        float right = gVar.getRight() - gVar.getLeft();
        return e2.k.d((((long) Float.floatToRawIntBits(gVar.getBottom() - gVar.getTop())) & 4294967295L) | (Float.floatToRawIntBits(right) << 32));
    }

    private static final long h(e2.i iVar) {
        float fJ = iVar.j();
        float fD = iVar.d();
        return e2.k.d((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    private static final long i(e2.g gVar) {
        float left = gVar.getLeft();
        float top = gVar.getTop();
        return e2.e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L));
    }

    private static final long j(e2.i iVar) {
        float left = iVar.getLeft();
        float top = iVar.getTop();
        return e2.e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L));
    }
}
