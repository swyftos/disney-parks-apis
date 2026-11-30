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

/* JADX INFO: compiled from: Troubleshoot.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_troubleshoot", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Troubleshoot", "Landroidx/compose/material/icons/Icons$Outlined;", "getTroubleshoot", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TroubleshootKt {
    private static ImageVector _troubleshoot;

    static {
    }

    public static final ImageVector getTroubleshoot(Icons.Outlined r19) {
        ImageVector r0 = _troubleshoot;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Troubleshoot", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 20.59f);
        r12.lineToRelative(-4.69f, -4.69f);
        r12.curveTo(18.37f, 14.55f, 19.0f, 12.85f, 19.0f, 11.0f);
        r12.curveToRelative(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        r12.curveToRelative(-4.08f, 0.0f, -7.44f, 3.05f, -7.93f, 7.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveTo(5.57f, 7.17f, 8.03f, 5.0f, 11.0f, 5.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(-2.69f, 6.0f, -6.0f, 6.0f);
        r12.curveToRelative(-2.42f, 0.0f, -4.5f, -1.44f, -5.45f, -3.5f);
        r12.horizontalLineTo(3.4f);
        r12.curveTo(4.45f, 16.69f, 7.46f, 19.0f, 11.0f, 19.0f);
        r12.curveToRelative(1.85f, 0.0f, 3.55f, -0.63f, 4.9f, -1.69f);
        r12.lineTo(20.59f, 22.0f);
        r12.lineTo(22.0f, 20.59f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.43f, 9.69f);
        r2.lineToRelative(1.22f, 5.31f);
        r2.lineToRelative(1.64f, 0.0f);
        r2.lineToRelative(1.26f, -3.78f);
        r2.lineToRelative(0.95f, 2.28f);
        r2.lineToRelative(2.0f, 0.0f);
        r2.lineToRelative(0.0f, -1.5f);
        r2.lineToRelative(-1.0f, 0.0f);
        r2.lineToRelative(-1.25f, -3.0f);
        r2.lineToRelative(-1.54f, 0.0f);
        r2.lineToRelative(-1.12f, 3.37f);
        r2.lineToRelative(-1.24f, -5.37f);
        r2.lineToRelative(-1.65f, 0.0f);
        r2.lineToRelative(-1.25f, 4.0f);
        r2.lineToRelative(-5.45f, 0.0f);
        r2.lineToRelative(0.0f, 1.5f);
        r2.lineToRelative(6.55f, 0.0f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _troubleshoot = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
