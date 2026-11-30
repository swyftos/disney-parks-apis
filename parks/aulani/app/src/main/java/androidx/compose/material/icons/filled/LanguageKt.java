package androidx.compose.material.icons.filled;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Language.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_language", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Language", "Landroidx/compose/material/icons/Icons$Filled;", "getLanguage", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LanguageKt {
    private static ImageVector _language;

    static {
    }

    public static final ImageVector getLanguage(Icons.Filled r19) {
        ImageVector r0 = _language;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Language", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.99f, 2.0f);
        r12.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
        r12.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
        r12.close();
        r12.moveTo(18.92f, 8.0f);
        r12.horizontalLineToRelative(-2.95f);
        r12.curveToRelative(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        r12.curveToRelative(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        r12.close();
        r12.moveTo(12.0f, 4.04f);
        r12.curveToRelative(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        r12.horizontalLineToRelative(-3.82f);
        r12.curveToRelative(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        r12.close();
        r12.moveTo(4.26f, 14.0f);
        r12.curveTo(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.1f, -1.36f, 0.26f, -2.0f);
        r12.horizontalLineToRelative(3.38f);
        r12.curveToRelative(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        r12.curveToRelative(0.0f, 0.68f, 0.06f, 1.34f, 0.14f, 2.0f);
        r12.lineTo(4.26f, 14.0f);
        r12.close();
        r12.moveTo(5.08f, 16.0f);
        r12.horizontalLineToRelative(2.95f);
        r12.curveToRelative(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        r12.curveToRelative(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        r12.close();
        r12.moveTo(8.03f, 8.0f);
        r12.lineTo(5.08f, 8.0f);
        r12.curveToRelative(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        r12.curveTo(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        r12.close();
        r12.moveTo(12.0f, 19.96f);
        r12.curveToRelative(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        r12.horizontalLineToRelative(3.82f);
        r12.curveToRelative(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        r12.close();
        r12.moveTo(14.34f, 14.0f);
        r12.lineTo(9.66f, 14.0f);
        r12.curveToRelative(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        r12.curveToRelative(0.0f, -0.68f, 0.07f, -1.35f, 0.16f, -2.0f);
        r12.horizontalLineToRelative(4.68f);
        r12.curveToRelative(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        r12.curveToRelative(0.0f, 0.68f, -0.07f, 1.34f, -0.16f, 2.0f);
        r12.close();
        r12.moveTo(14.59f, 19.56f);
        r12.curveToRelative(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        r12.horizontalLineToRelative(2.95f);
        r12.curveToRelative(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        r12.close();
        r12.moveTo(16.36f, 14.0f);
        r12.curveToRelative(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        r12.curveToRelative(0.0f, -0.68f, -0.06f, -1.34f, -0.14f, -2.0f);
        r12.horizontalLineToRelative(3.38f);
        r12.curveToRelative(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        r12.reflectiveCurveToRelative(-0.1f, 1.36f, -0.26f, 2.0f);
        r12.horizontalLineToRelative(-3.38f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _language = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
