package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: Sledding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sledding", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sledding", "Landroidx/compose/material/icons/Icons$Rounded;", "getSledding", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SleddingKt {
    private static ImageVector _sledding;

    static {
    }

    public static final ImageVector getSledding(Icons.Rounded r19) {
        ImageVector r0 = _sledding;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Sledding", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 4.5f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(14.0f, 3.4f, 14.0f, 4.5f);
        r12.close();
        r12.moveTo(18.92f, 19.24f);
        r12.curveToRelative(-0.13f, 0.39f, -0.55f, 0.61f, -0.95f, 0.48f);
        r12.lineToRelative(-2.61f, -0.85f);
        r12.lineTo(14.9f, 20.3f);
        r12.lineToRelative(3.32f, 1.08f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(1.31f, 0.43f, 2.72f, -0.29f, 3.15f, -1.61f);
        r12.curveToRelative(0.36f, -1.12f, -0.11f, -2.32f, -1.07f, -2.91f);
        r12.curveToRelative(-0.32f, -0.2f, -0.45f, -0.6f, -0.3f, -0.95f);
        r12.curveToRelative(0.2f, -0.44f, 0.71f, -0.57f, 1.12f, -0.31f);
        r12.curveToRelative(1.52f, 0.95f, 2.25f, 2.85f, 1.68f, 4.62f);
        r12.curveToRelative(-0.68f, 2.1f, -2.94f, 3.25f, -5.04f, 2.57f);
        r12.horizontalLineToRelative(0.0f);
        r12.lineTo(1.74f, 17.6f);
        r12.curveToRelative(-0.39f, -0.13f, -0.63f, -0.54f, -0.52f, -0.93f);
        r12.curveToRelative(0.12f, -0.41f, 0.55f, -0.63f, 0.95f, -0.5f);
        r12.lineToRelative(3.22f, 1.05f);
        r12.lineToRelative(0.46f, -1.43f);
        r12.lineToRelative(-3.19f, -1.04f);
        r12.curveToRelative(-0.39f, -0.13f, -0.63f, -0.54f, -0.52f, -0.93f);
        r12.curveToRelative(0.12f, -0.41f, 0.55f, -0.63f, 0.95f, -0.5f);
        r12.lineTo(4.0f, 13.6f);
        r12.verticalLineToRelative(-2.78f);
        r12.curveToRelative(0.0f, -0.8f, 0.48f, -1.52f, 1.21f, -1.84f);
        r12.curveToRelative(0.75f, -0.32f, 4.11f, -1.76f, 4.26f, -1.83f);
        r12.curveToRelative(0.41f, -0.18f, 0.89f, -0.21f, 1.35f, -0.04f);
        r12.curveToRelative(0.91f, 0.34f, 1.37f, 1.36f, 1.07f, 2.28f);
        r12.lineToRelative(-1.04f, 3.2f);
        r12.lineTo(13.0f, 12.25f);
        r12.curveToRelative(0.89f, -0.15f, 1.76f, 0.32f, 2.14f, 1.14f);
        r12.lineToRelative(2.08f, 4.51f);
        r12.lineToRelative(1.22f, 0.4f);
        r12.curveTo(18.84f, 18.42f, 19.05f, 18.84f, 18.92f, 19.24f);
        r12.close();
        r12.moveTo(6.0f, 14.25f);
        r12.lineToRelative(1.01f, 0.33f);
        r12.curveToRelative(-0.22f, -0.42f, -0.28f, -0.92f, -0.12f, -1.4f);
        r12.lineTo(7.92f, 10.0f);
        r12.lineTo(6.0f, 10.82f);
        r12.verticalLineTo(14.25f);
        r12.close();
        r12.moveTo(13.94f, 18.41f);
        r12.lineToRelative(-6.66f, -2.16f);
        r12.lineToRelative(-0.46f, 1.43f);
        r12.lineToRelative(6.66f, 2.16f);
        r12.lineTo(13.94f, 18.41f);
        r12.close();
        r12.moveTo(14.63f, 17.05f);
        r12.lineToRelative(-1.18f, -2.56f);
        r12.lineToRelative(-3.97f, 0.89f);
        r12.lineTo(14.63f, 17.05f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sledding = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
