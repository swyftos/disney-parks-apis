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

/* JADX INFO: compiled from: HistoryEdu.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_historyEdu", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HistoryEdu", "Landroidx/compose/material/icons/Icons$Rounded;", "getHistoryEdu", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HistoryEduKt {
    private static ImageVector _historyEdu;

    static {
    }

    public static final ImageVector getHistoryEdu(Icons.Rounded r19) {
        ImageVector r0 = _historyEdu;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HistoryEdu", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 5.0f);
        r12.verticalLineToRelative(0.38f);
        r12.curveToRelative(-0.83f, -0.33f, -1.72f, -0.5f, -2.61f, -0.5f);
        r12.curveToRelative(-1.42f, 0.0f, -2.84f, 0.43f, -4.05f, 1.29f);
        r12.curveTo(1.83f, 6.53f, 1.77f, 7.26f, 2.21f, 7.7f);
        r12.lineToRelative(2.57f, 2.57f);
        r12.horizontalLineToRelative(1.11f);
        r12.verticalLineToRelative(1.11f);
        r12.curveToRelative(0.86f, 0.86f, 1.98f, 1.31f, 3.11f, 1.36f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveTo(9.45f, 4.0f, 9.0f, 4.45f, 9.0f, 5.0f);
        r12.close();
        r12.moveTo(7.89f, 10.41f);
        r12.verticalLineTo(8.26f);
        r12.horizontalLineTo(5.61f);
        r12.lineTo(4.57f, 7.22f);
        r12.curveTo(5.14f, 7.0f, 5.76f, 6.88f, 6.39f, 6.88f);
        r12.curveToRelative(1.34f, 0.0f, 2.59f, 0.52f, 3.54f, 1.46f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(-0.2f, 0.2f);
        r12.curveToRelative(-0.51f, 0.51f, -1.19f, 0.8f, -1.92f, 0.8f);
        r12.curveTo(8.75f, 10.75f, 8.29f, 10.63f, 7.89f, 10.41f);
        r12.close();
        r12.moveTo(19.0f, 17.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.verticalLineToRelative(-2.59f);
        r12.curveToRelative(0.57f, -0.23f, 1.1f, -0.57f, 1.56f, -1.03f);
        r12.lineToRelative(0.2f, -0.2f);
        r12.lineTo(15.59f, 14.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineToRelative(-1.41f);
        r12.lineToRelative(-6.0f, -5.97f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _historyEdu = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
