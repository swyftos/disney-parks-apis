package j3;

import androidx.compose.ui.graphics.Shadow;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lj3/d3;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lj3/b3;", "textLayoutResult", "", "a", "(Landroidx/compose/ui/graphics/c0;Lj3/b3;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,389:1\n54#2:390\n59#2:392\n85#3:391\n90#3:393\n53#3,3:395\n33#4:394\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n*L\n57#1:390\n58#1:392\n57#1:391\n58#1:393\n59#1:395,3\n59#1:394\n*E\n"})
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d3 f16915a = new d3();

    private d3() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    public final void a(@NotNull androidx.compose.ui.graphics.c0 canvas, @NotNull TextLayoutResult textLayoutResult) throws Throwable {
        androidx.compose.ui.graphics.c0 c0Var;
        Throwable th;
        androidx.compose.ui.graphics.c0 c0Var2;
        float alpha;
        boolean z5 = textLayoutResult.i() && !u3.v.g(textLayoutResult.getLayoutInput().getOverflow(), u3.v.INSTANCE.e());
        if (z5) {
            float size = (int) (textLayoutResult.getSize() >> 32);
            h2.g gVarC = h2.h.c(h2.e.INSTANCE.c(), h2.k.d((((long) Float.floatToRawIntBits((int) (textLayoutResult.getSize() & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits(size)) << 32)));
            canvas.u();
            c0Var = null;
            androidx.compose.ui.graphics.c0.g(canvas, gVarC, 0, 2, null);
        }
        SpanStyle spanStyleY = textLayoutResult.getLayoutInput().getStyle().y();
        u3.k textDecoration = spanStyleY.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = u3.k.INSTANCE.c();
        }
        u3.k kVar = textDecoration;
        Shadow shadow = spanStyleY.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.a();
        }
        Shadow shadow2 = shadow;
        j2.g drawStyle = spanStyleY.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = j2.j.f16865a;
        }
        j2.g gVar = drawStyle;
        try {
            androidx.compose.ui.graphics.a0 a0VarF = spanStyleY.f();
            try {
                if (a0VarF != null) {
                    if (spanStyleY.getTextForegroundStyle() != u3.p.b.f22202b) {
                        try {
                            alpha = spanStyleY.getTextForegroundStyle().getAlpha();
                        } catch (Throwable th2) {
                            th = th2;
                            c0Var = canvas;
                            if (z5) {
                                throw th;
                            }
                            c0Var.o();
                            throw th;
                        }
                    } else {
                        alpha = 1.0f;
                    }
                    c0Var2 = canvas;
                    t.M(textLayoutResult.getMultiParagraph(), c0Var2, a0VarF, alpha, shadow2, kVar, gVar, 0, 64, null);
                } else {
                    c0Var2 = canvas;
                    textLayoutResult.getMultiParagraph().J(c0Var2, (32 & 2) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.j() : spanStyleY.getTextForegroundStyle() != u3.p.b.f22202b ? spanStyleY.getTextForegroundStyle().getValue() : androidx.compose.ui.graphics.i0.INSTANCE.a(), (32 & 4) != 0 ? null : shadow2, (32 & 8) != 0 ? null : kVar, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? j2.f.INSTANCE.a() : 0);
                }
                if (z5) {
                    c0Var2.o();
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                if (z5) {
                    throw th;
                }
                c0Var.o();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            c0Var = canvas;
        }
    }
}
