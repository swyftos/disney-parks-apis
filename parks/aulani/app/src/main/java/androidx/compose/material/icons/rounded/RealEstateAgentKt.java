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

/* JADX INFO: compiled from: RealEstateAgent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_realEstateAgent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RealEstateAgent", "Landroidx/compose/material/icons/Icons$Rounded;", "getRealEstateAgent", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RealEstateAgentKt {
    private static ImageVector _realEstateAgent;

    static {
    }

    public static final ImageVector getRealEstateAgent(Icons.Rounded r19) {
        ImageVector r0 = _realEstateAgent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RealEstateAgent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 22.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.curveTo(1.0f, 21.1f, 1.9f, 22.0f, 3.0f, 22.0f);
        r12.close();
        r12.moveTo(11.37f, 16.43f);
        r12.lineToRelative(1.47f, 0.51f);
        r12.curveToRelative(0.11f, 0.04f, 0.22f, 0.06f, 0.33f, 0.06f);
        r12.horizontalLineToRelative(6.83f);
        r12.curveToRelative(1.11f, 0.0f, 2.0f, 0.89f, 2.01f, 2.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(-7.39f, 2.77f);
        r12.curveToRelative(-0.4f, 0.15f, -0.84f, 0.17f, -1.25f, 0.05f);
        r12.lineTo(7.0f, 20.02f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineTo(8.6f);
        r12.curveToRelative(0.24f, 0.0f, 0.48f, 0.04f, 0.7f, 0.13f);
        r12.lineToRelative(6.93f, 2.59f);
        r12.curveToRelative(0.46f, 0.17f, 0.77f, 0.61f, 0.77f, 1.11f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.65f, -0.53f, 1.18f, -1.18f, 1.18f);
        r12.horizontalLineToRelative(-2.63f);
        r12.curveToRelative(-0.12f, 0.0f, -0.24f, -0.02f, -0.36f, -0.07f);
        r12.lineToRelative(-1.12f, -0.43f);
        r12.curveToRelative(-0.26f, -0.1f, -0.55f, 0.04f, -0.64f, 0.3f);
        r12.curveTo(10.98f, 16.06f, 11.11f, 16.34f, 11.37f, 16.43f);
        r12.close();
        r12.moveTo(20.16f, 5.9f);
        r12.lineToRelative(-5.0f, -3.57f);
        r12.curveToRelative(-0.7f, -0.5f, -1.63f, -0.5f, -2.32f, 0.0f);
        r12.lineToRelative(-5.0f, 3.57f);
        r12.curveTo(7.31f, 6.28f, 7.0f, 6.88f, 7.0f, 7.53f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(1.61f);
        r12.curveToRelative(0.25f, 0.0f, 0.51f, 0.05f, 0.74f, 0.14f);
        r12.lineToRelative(7.79f, 3.11f);
        r12.curveTo(18.26f, 12.71f, 19.0f, 13.79f, 19.0f, 15.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.53f);
        r12.curveTo(21.0f, 6.88f, 20.69f, 6.28f, 20.16f, 5.9f);
        r12.close();
        r12.moveTo(13.0f, 10.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveTo(12.5f, 9.22f, 12.72f, 9.0f, 13.0f, 9.0f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(13.5f, 9.78f, 13.28f, 10.0f, 13.0f, 10.0f);
        r12.close();
        r12.moveTo(13.0f, 8.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveTo(12.5f, 7.22f, 12.72f, 7.0f, 13.0f, 7.0f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(13.5f, 7.78f, 13.28f, 8.0f, 13.0f, 8.0f);
        r12.close();
        r12.moveTo(15.0f, 10.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveTo(14.5f, 9.22f, 14.72f, 9.0f, 15.0f, 9.0f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(15.5f, 9.78f, 15.28f, 10.0f, 15.0f, 10.0f);
        r12.close();
        r12.moveTo(15.0f, 8.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveTo(14.5f, 7.22f, 14.72f, 7.0f, 15.0f, 7.0f);
        r12.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(15.5f, 7.78f, 15.28f, 8.0f, 15.0f, 8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _realEstateAgent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
