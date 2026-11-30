package androidx.compose.material.icons.outlined;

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

/* JADX INFO: compiled from: ContentCut.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_contentCut", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ContentCut", "Landroidx/compose/material/icons/Icons$Outlined;", "getContentCut", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentCutKt {
    private static ImageVector _contentCut;

    static {
    }

    public static final ImageVector getContentCut(Icons.Outlined r19) {
        ImageVector r0 = _contentCut;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ContentCut", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.64f, 7.64f);
        r12.curveToRelative(0.23f, -0.5f, 0.36f, -1.05f, 0.36f, -1.64f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.reflectiveCurveTo(2.0f, 3.79f, 2.0f, 6.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(0.59f, 0.0f, 1.14f, -0.13f, 1.64f, -0.36f);
        r12.lineTo(10.0f, 12.0f);
        r12.lineToRelative(-2.36f, 2.36f);
        r12.curveTo(7.14f, 14.13f, 6.59f, 14.0f, 6.0f, 14.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveToRelative(0.0f, -0.59f, -0.13f, -1.14f, -0.36f, -1.64f);
        r12.lineTo(12.0f, 14.0f);
        r12.lineToRelative(7.0f, 7.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.lineTo(9.64f, 7.64f);
        r12.close();
        r12.moveTo(6.0f, 8.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.89f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.close();
        r12.moveTo(6.0f, 20.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.89f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 12.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.reflectiveCurveToRelative(0.22f, -0.5f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f);
        r12.close();
        r12.moveTo(19.0f, 3.0f);
        r12.lineToRelative(-6.0f, 6.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineToRelative(7.0f, -7.0f);
        r12.lineTo(22.0f, 3.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _contentCut = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
