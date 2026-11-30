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

/* JADX INFO: compiled from: Sanitizer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sanitizer", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sanitizer", "Landroidx/compose/material/icons/Icons$Outlined;", "getSanitizer", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SanitizerKt {
    private static ImageVector _sanitizer;

    static {
    }

    public static final ImageVector getSanitizer(Icons.Outlined r19) {
        ImageVector r0 = _sanitizer;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Sanitizer", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.5f, 6.5f);
        r12.curveTo(15.5f, 5.66f, 17.0f, 4.0f, 17.0f, 4.0f);
        r12.reflectiveCurveToRelative(1.5f, 1.66f, 1.5f, 2.5f);
        r12.curveTo(18.5f, 7.33f, 17.83f, 8.0f, 17.0f, 8.0f);
        r12.reflectiveCurveTo(15.5f, 7.33f, 15.5f, 6.5f);
        r12.close();
        r12.moveTo(19.5f, 15.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        r12.curveToRelative(0.0f, -1.67f, -2.5f, -4.5f, -2.5f, -4.5f);
        r12.reflectiveCurveTo(17.0f, 10.83f, 17.0f, 12.5f);
        r12.curveTo(17.0f, 13.88f, 18.12f, 15.0f, 19.5f, 15.0f);
        r12.close();
        r12.moveTo(13.0f, 14.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(16.0f, 12.0f);
        r12.verticalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.curveToRelative(0.0f, -2.97f, 2.16f, -5.43f, 5.0f, -5.91f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(1.13f, 0.0f, 2.15f, 0.39f, 2.99f, 1.01f);
        r12.lineToRelative(-1.43f, 1.43f);
        r12.curveTo(14.1f, 4.17f, 13.57f, 4.0f, 13.0f, 4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.09f);
        r12.curveTo(13.84f, 6.57f, 16.0f, 9.03f, 16.0f, 12.0f);
        r12.close();
        r12.moveTo(14.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.reflectiveCurveToRelative(-4.0f, 1.79f, -4.0f, 4.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sanitizer = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
