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

/* JADX INFO: compiled from: FamilyRestroom.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_familyRestroom", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FamilyRestroom", "Landroidx/compose/material/icons/Icons$Rounded;", "getFamilyRestroom", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FamilyRestroomKt {
    private static ImageVector _familyRestroom;

    static {
    }

    public static final ImageVector getFamilyRestroom(Icons.Rounded r19) {
        ImageVector r0 = _familyRestroom;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FamilyRestroom", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 4.0f);
        r12.curveToRelative(0.0f, -1.11f, 0.89f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.89f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.89f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(16.0f, 5.11f, 16.0f, 4.0f);
        r12.close();
        r12.moveTo(20.0f, 21.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.horizontalLineToRelative(1.11f);
        r12.curveToRelative(0.68f, 0.0f, 1.16f, -0.67f, 0.95f, -1.32f);
        r12.lineToRelative(-2.1f, -6.31f);
        r12.curveTo(19.68f, 7.55f, 18.92f, 7.0f, 18.06f, 7.0f);
        r12.horizontalLineToRelative(-0.12f);
        r12.curveToRelative(-0.86f, 0.0f, -1.63f, 0.55f, -1.9f, 1.37f);
        r12.lineToRelative(-0.86f, 2.58f);
        r12.curveTo(16.26f, 11.55f, 17.0f, 12.68f, 17.0f, 14.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(19.55f, 22.0f, 20.0f, 21.55f, 20.0f, 21.0f);
        r12.close();
        r12.moveTo(12.5f, 11.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f);
        r12.reflectiveCurveTo(11.0f, 9.17f, 11.0f, 10.0f);
        r12.reflectiveCurveTo(11.67f, 11.5f, 12.5f, 11.5f);
        r12.close();
        r12.moveTo(5.5f, 6.0f);
        r12.curveToRelative(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.89f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.89f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(4.39f, 6.0f, 5.5f, 6.0f);
        r12.close();
        r12.moveTo(7.5f, 21.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.5f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(7.05f, 22.0f, 7.5f, 21.55f, 7.5f, 21.0f);
        r12.close();
        r12.moveTo(10.0f, 14.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.82f, -0.68f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveTo(10.68f, 12.5f, 10.0f, 13.18f, 10.0f, 14.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _familyRestroom = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
