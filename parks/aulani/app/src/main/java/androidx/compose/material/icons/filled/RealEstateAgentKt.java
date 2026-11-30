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

/* JADX INFO: compiled from: RealEstateAgent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_realEstateAgent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RealEstateAgent", "Landroidx/compose/material/icons/Icons$Filled;", "getRealEstateAgent", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RealEstateAgentKt {
    private static ImageVector _realEstateAgent;

    static {
    }

    public static final ImageVector getRealEstateAgent(Icons.Filled r19) {
        ImageVector r0 = _realEstateAgent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.RealEstateAgent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 22.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineTo(22.0f);
        r12.close();
        r12.moveTo(20.0f, 17.0f);
        r12.horizontalLineToRelative(-7.0f);
        r12.lineToRelative(-2.09f, -0.73f);
        r12.lineToRelative(0.33f, -0.94f);
        r12.lineTo(13.0f, 16.0f);
        r12.horizontalLineToRelative(2.82f);
        r12.curveToRelative(0.65f, 0.0f, 1.18f, -0.53f, 1.18f, -1.18f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f);
        r12.lineTo(8.97f, 11.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(9.02f);
        r12.lineTo(14.0f, 22.0f);
        r12.lineToRelative(8.0f, -3.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(21.99f, 17.9f, 21.11f, 17.0f, 20.0f, 17.0f);
        r12.close();
        r12.moveTo(14.0f, 1.5f);
        r12.lineToRelative(-7.0f, 5.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(8.14f, 3.26f);
        r12.curveTo(18.26f, 12.71f, 19.0f, 13.79f, 19.0f, 15.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(6.5f);
        r12.lineTo(14.0f, 1.5f);
        r12.close();
        r12.moveTo(13.5f, 10.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(13.5f, 8.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        r12.moveTo(15.5f, 10.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(15.5f, 8.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _realEstateAgent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
