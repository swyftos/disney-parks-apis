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

/* JADX INFO: compiled from: Tonality.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tonality", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tonality", "Landroidx/compose/material/icons/Icons$Outlined;", "getTonality", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TonalityKt {
    private static ImageVector _tonality;

    static {
    }

    public static final ImageVector getTonality(Icons.Outlined r19) {
        ImageVector r0 = _tonality;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Tonality", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(11.0f, 19.93f);
        r12.curveToRelative(-3.94f, -0.49f, -7.0f, -3.85f, -7.0f, -7.93f);
        r12.reflectiveCurveToRelative(3.05f, -7.44f, 7.0f, -7.93f);
        r12.verticalLineToRelative(15.86f);
        r12.close();
        r12.moveTo(13.0f, 4.07f);
        r12.curveToRelative(1.03f, 0.13f, 2.0f, 0.45f, 2.87f, 0.93f);
        r12.lineTo(13.0f, 5.0f);
        r12.verticalLineToRelative(-0.93f);
        r12.close();
        r12.moveTo(13.0f, 7.0f);
        r12.horizontalLineToRelative(5.24f);
        r12.curveToRelative(0.25f, 0.31f, 0.48f, 0.65f, 0.68f, 1.0f);
        r12.lineTo(13.0f, 8.0f);
        r12.lineTo(13.0f, 7.0f);
        r12.close();
        r12.moveTo(13.0f, 10.0f);
        r12.horizontalLineToRelative(6.74f);
        r12.curveToRelative(0.08f, 0.33f, 0.15f, 0.66f, 0.19f, 1.0f);
        r12.lineTo(13.0f, 11.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.close();
        r12.moveTo(13.0f, 19.93f);
        r12.lineTo(13.0f, 19.0f);
        r12.horizontalLineToRelative(2.87f);
        r12.curveToRelative(-0.87f, 0.48f, -1.84f, 0.8f, -2.87f, 0.93f);
        r12.close();
        r12.moveTo(18.24f, 17.0f);
        r12.lineTo(13.0f, 17.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(5.92f);
        r12.curveToRelative(-0.2f, 0.35f, -0.43f, 0.69f, -0.68f, 1.0f);
        r12.close();
        r12.moveTo(19.74f, 14.0f);
        r12.lineTo(13.0f, 14.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(6.93f);
        r12.curveToRelative(-0.04f, 0.34f, -0.11f, 0.67f, -0.19f, 1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tonality = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
