package r3;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.t1;
import j3.ParagraphInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lj3/t;", "Landroidx/compose/ui/graphics/c0;", "canvas", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lu3/k;", "decoration", "Lj2/g;", "drawStyle", "Landroidx/compose/ui/graphics/x;", "blendMode", "", "a", "(Lj3/t;Landroidx/compose/ui/graphics/c0;Landroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/v1;Lu3/k;Lj2/g;I)V", "b", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMultiParagraphDraw.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,95:1\n35#2,5:96\n35#2,5:105\n35#2,5:110\n33#3:101\n53#4,3:102\n*S KotlinDebug\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n*L\n53#1:96,5\n60#1:105,5\n90#1:110,5\n57#1:101\n57#1:102,3\n*E\n"})
public final class b {
    public static final void a(@NotNull j3.t tVar, @NotNull c0 c0Var, @NotNull a0 a0Var, float f6, @Nullable Shadow shadow, @Nullable u3.k kVar, @Nullable j2.g gVar, int i6) {
        c0Var.u();
        if (tVar.C().size() <= 1 || (a0Var instanceof SolidColor)) {
            b(tVar, c0Var, a0Var, f6, shadow, kVar, gVar, i6);
        } else {
            if (!(a0Var instanceof t1)) {
                throw new NoWhenBranchMatchedException();
            }
            List<ParagraphInfo> listC = tVar.C();
            int size = listC.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i7 = 0; i7 < size; i7++) {
                ParagraphInfo paragraphInfo = listC.get(i7);
                height += paragraphInfo.getParagraph().getHeight();
                fMax = Math.max(fMax, paragraphInfo.getParagraph().getWidth());
            }
            Shader shaderB = ((t1) a0Var).b(h2.k.d((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(height)) & 4294967295L)));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            List<ParagraphInfo> listC2 = tVar.C();
            int size2 = listC2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ParagraphInfo paragraphInfo2 = listC2.get(i8);
                paragraphInfo2.getParagraph().o(c0Var, b0.a(shaderB), f6, shadow, kVar, gVar, i6);
                c0Var.d(0.0f, paragraphInfo2.getParagraph().getHeight());
                matrix.setTranslate(0.0f, -paragraphInfo2.getParagraph().getHeight());
                shaderB.setLocalMatrix(matrix);
            }
        }
        c0Var.o();
    }

    private static final void b(j3.t tVar, c0 c0Var, a0 a0Var, float f6, Shadow shadow, u3.k kVar, j2.g gVar, int i6) {
        List<ParagraphInfo> listC = tVar.C();
        int size = listC.size();
        for (int i7 = 0; i7 < size; i7++) {
            ParagraphInfo paragraphInfo = listC.get(i7);
            paragraphInfo.getParagraph().o(c0Var, a0Var, f6, shadow, kVar, gVar, i6);
            c0Var.d(0.0f, paragraphInfo.getParagraph().getHeight());
        }
    }
}
