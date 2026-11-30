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

/* JADX INFO: compiled from: RealEstateAgent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_realEstateAgent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RealEstateAgent", "Landroidx/compose/material/icons/Icons$Outlined;", "getRealEstateAgent", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RealEstateAgentKt {
    private static ImageVector _realEstateAgent;

    static {
    }

    public static final ImageVector getRealEstateAgent(Icons.Outlined r19) {
        ImageVector r0 = _realEstateAgent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RealEstateAgent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 6.5f);
        r12.verticalLineTo(14.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.5f);
        r12.lineTo(14.0f, 4.0f);
        r12.lineTo(9.0f, 7.5f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(6.5f);
        r12.lineToRelative(7.0f, -5.0f);
        r12.lineTo(21.0f, 6.5f);
        r12.close();
        r12.moveTo(15.5f, 7.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(13.5f, 7.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(15.5f, 9.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(13.5f, 9.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(19.0f, 16.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -1.2f, -0.75f, -2.28f, -1.87f, -2.7f);
        r12.lineTo(8.97f, 11.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(11.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-1.44f);
        r12.lineToRelative(7.0f, 1.94f);
        r12.lineToRelative(8.0f, -2.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(22.0f, 17.34f, 20.66f, 16.0f, 19.0f, 16.0f);
        r12.close();
        r12.moveTo(3.0f, 20.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineTo(3.0f);
        r12.close();
        r12.moveTo(13.97f, 20.41f);
        r12.lineTo(7.0f, 18.48f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(1.61f);
        r12.lineToRelative(5.82f, 2.17f);
        r12.curveTo(14.77f, 15.3f, 15.0f, 15.63f, 15.0f, 16.0f);
        r12.curveToRelative(0.0f, 0.0f, -1.99f, -0.05f, -2.3f, -0.15f);
        r12.lineToRelative(-2.38f, -0.79f);
        r12.lineToRelative(-0.63f, 1.9f);
        r12.lineToRelative(2.38f, 0.79f);
        r12.curveToRelative(0.51f, 0.17f, 1.04f, 0.26f, 1.58f, 0.26f);
        r12.horizontalLineTo(19.0f);
        r12.curveToRelative(0.39f, 0.0f, 0.74f, 0.23f, 0.9f, 0.56f);
        r12.lineTo(13.97f, 20.41f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _realEstateAgent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
