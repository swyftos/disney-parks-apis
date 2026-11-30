package g3;

import androidx.compose.ui.graphics.Shadow;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lg3/w2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lg3/u2;", "textLayoutResult", "", "a", "(Landroidx/compose/ui/graphics/c0;Lg3/u2;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,389:1\n54#2:390\n59#2:392\n85#3:391\n90#3:393\n53#3,3:395\n33#4:394\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n*L\n57#1:390\n58#1:392\n57#1:391\n58#1:393\n59#1:395,3\n59#1:394\n*E\n"})
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w2 f15850a = new w2();

    private w2() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    public final void a(androidx.compose.ui.graphics.c0 canvas, TextLayoutResult textLayoutResult) throws Throwable {
        androidx.compose.ui.graphics.c0 c0Var;
        Throwable th;
        androidx.compose.ui.graphics.c0 c0Var2;
        float alpha;
        boolean z6 = textLayoutResult.i() && !r3.v.g(textLayoutResult.getLayoutInput().getOverflow(), r3.v.INSTANCE.e());
        if (z6) {
            float size = (int) (textLayoutResult.getSize() >> 32);
            e2.g gVarB = e2.h.b(e2.e.INSTANCE.c(), e2.k.d((((long) Float.floatToRawIntBits((int) (textLayoutResult.getSize() & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits(size)) << 32)));
            canvas.u();
            c0Var = null;
            androidx.compose.ui.graphics.c0.g(canvas, gVarB, 0, 2, null);
        }
        SpanStyle spanStyleY = textLayoutResult.getLayoutInput().getStyle().y();
        r3.k textDecoration = spanStyleY.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = r3.k.INSTANCE.c();
        }
        r3.k kVar = textDecoration;
        Shadow shadow = spanStyleY.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.a();
        }
        Shadow shadow2 = shadow;
        g2.g drawStyle = spanStyleY.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = g2.j.f15662a;
        }
        g2.g gVar = drawStyle;
        try {
            androidx.compose.ui.graphics.a0 a0VarF = spanStyleY.f();
            try {
                if (a0VarF != null) {
                    if (spanStyleY.getTextForegroundStyle() != r3.p.b.f21364b) {
                        try {
                            alpha = spanStyleY.getTextForegroundStyle().getAlpha();
                        } catch (Throwable th2) {
                            th = th2;
                            c0Var = canvas;
                            if (z6) {
                                throw th;
                            }
                            c0Var.n();
                            throw th;
                        }
                    } else {
                        alpha = 1.0f;
                    }
                    c0Var2 = canvas;
                    o.M(textLayoutResult.getMultiParagraph(), c0Var2, a0VarF, alpha, shadow2, kVar, gVar, 0, 64, null);
                } else {
                    c0Var2 = canvas;
                    textLayoutResult.getMultiParagraph().J(c0Var2, (32 & 2) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : spanStyleY.getTextForegroundStyle() != r3.p.b.f21364b ? spanStyleY.getTextForegroundStyle().getValue() : androidx.compose.ui.graphics.i0.INSTANCE.a(), (32 & 4) != 0 ? null : shadow2, (32 & 8) != 0 ? null : kVar, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? g2.f.INSTANCE.a() : 0);
                }
                if (z6) {
                    c0Var2.n();
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                if (z6) {
                    throw th;
                }
                c0Var.n();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            c0Var = canvas;
        }
    }
}
