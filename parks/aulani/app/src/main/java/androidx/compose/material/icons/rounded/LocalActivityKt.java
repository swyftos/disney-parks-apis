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

/* JADX INFO: compiled from: LocalActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_localActivity", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocalActivity", "Landroidx/compose/material/icons/Icons$Rounded;", "getLocalActivity", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocalActivityKt {
    private static ImageVector _localActivity;

    static {
    }

    public static final ImageVector getLocalActivity(Icons.Rounded r19) {
        ImageVector r0 = _localActivity;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.LocalActivity", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.76f, 0.43f, -1.42f, 1.06f, -1.76f);
        r12.curveToRelative(0.6f, -0.33f, 0.94f, -1.01f, 0.94f, -1.7f);
        r12.lineTo(22.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.lineTo(4.0f, 4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -1.99f, 0.89f, -1.99f, 1.99f);
        r12.verticalLineToRelative(2.55f);
        r12.curveToRelative(0.0f, 0.69f, 0.33f, 1.37f, 0.94f, 1.69f);
        r12.curveTo(3.58f, 10.58f, 4.0f, 11.24f, 4.0f, 12.0f);
        r12.reflectiveCurveToRelative(-0.43f, 1.43f, -1.06f, 1.76f);
        r12.curveToRelative(-0.6f, 0.33f, -0.94f, 1.01f, -0.94f, 1.7f);
        r12.lineTo(2.0f, 18.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-2.54f);
        r12.curveToRelative(0.0f, -0.69f, -0.34f, -1.37f, -0.94f, -1.7f);
        r12.curveToRelative(-0.63f, -0.34f, -1.06f, -1.0f, -1.06f, -1.76f);
        r12.close();
        r12.moveTo(14.5f, 16.1f);
        r12.lineTo(12.0f, 14.5f);
        r12.lineToRelative(-2.5f, 1.61f);
        r12.curveToRelative(-0.38f, 0.24f, -0.87f, -0.11f, -0.75f, -0.55f);
        r12.lineToRelative(0.75f, -2.88f);
        r12.lineToRelative(-2.3f, -1.88f);
        r12.curveToRelative(-0.35f, -0.29f, -0.17f, -0.86f, 0.29f, -0.89f);
        r12.lineToRelative(2.96f, -0.17f);
        r12.lineToRelative(1.08f, -2.75f);
        r12.curveToRelative(0.17f, -0.42f, 0.77f, -0.42f, 0.93f, 0.0f);
        r12.lineToRelative(1.08f, 2.76f);
        r12.lineToRelative(2.96f, 0.17f);
        r12.curveToRelative(0.45f, 0.03f, 0.64f, 0.6f, 0.29f, 0.89f);
        r12.lineToRelative(-2.3f, 1.88f);
        r12.lineToRelative(0.76f, 2.86f);
        r12.curveToRelative(0.12f, 0.45f, -0.37f, 0.8f, -0.75f, 0.55f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _localActivity = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
