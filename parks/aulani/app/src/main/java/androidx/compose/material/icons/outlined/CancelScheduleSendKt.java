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

/* JADX INFO: compiled from: CancelScheduleSend.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cancelScheduleSend", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CancelScheduleSend", "Landroidx/compose/material/icons/Icons$Outlined;", "getCancelScheduleSend", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CancelScheduleSendKt {
    private static ImageVector _cancelScheduleSend;

    static {
    }

    public static final ImageVector getCancelScheduleSend(Icons.Outlined r19) {
        ImageVector r0 = _cancelScheduleSend;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.CancelScheduleSend", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.5f, 9.0f);
        r12.curveToRelative(-0.42f, 0.0f, -0.83f, 0.04f, -1.24f, 0.11f);
        r12.lineTo(1.01f, 3.0f);
        r12.lineTo(1.0f, 10.0f);
        r12.lineToRelative(10.06f, 1.34f);
        r12.curveToRelative(-0.42f, 0.44f, -0.78f, 0.93f, -1.09f, 1.46f);
        r12.lineTo(1.0f, 14.0f);
        r12.lineToRelative(0.01f, 7.0f);
        r12.lineToRelative(8.07f, -3.46f);
        r12.curveTo(9.59f, 21.19f, 12.71f, 24.0f, 16.5f, 24.0f);
        r12.curveToRelative(4.14f, 0.0f, 7.5f, -3.36f, 7.5f, -7.5f);
        r12.reflectiveCurveTo(20.64f, 9.0f, 16.5f, 9.0f);
        r12.close();
        r12.moveTo(3.0f, 8.25f);
        r12.lineToRelative(0.01f, -2.22f);
        r12.lineToRelative(7.51f, 3.22f);
        r12.lineTo(3.0f, 8.25f);
        r12.close();
        r12.moveTo(9.1f, 15.36f);
        r12.lineTo(3.0f, 17.97f);
        r12.verticalLineToRelative(-2.22f);
        r12.lineToRelative(6.17f, -0.82f);
        r12.curveTo(9.14f, 15.07f, 9.12f, 15.21f, 9.1f, 15.36f);
        r12.close();
        r12.moveTo(16.5f, 22.0f);
        r12.curveToRelative(-3.03f, 0.0f, -5.5f, -2.47f, -5.5f, -5.5f);
        r12.reflectiveCurveToRelative(2.47f, -5.5f, 5.5f, -5.5f);
        r12.reflectiveCurveToRelative(5.5f, 2.47f, 5.5f, 5.5f);
        r12.reflectiveCurveTo(19.53f, 22.0f, 16.5f, 22.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(18.27f, 14.03f);
        r2.lineToRelative(-1.77f, 1.76f);
        r2.lineToRelative(-1.77f, -1.76f);
        r2.lineToRelative(-0.7f, 0.7f);
        r2.lineToRelative(1.76f, 1.77f);
        r2.lineToRelative(-1.76f, 1.77f);
        r2.lineToRelative(0.7f, 0.7f);
        r2.lineToRelative(1.77f, -1.76f);
        r2.lineToRelative(1.77f, 1.76f);
        r2.lineToRelative(0.7f, -0.7f);
        r2.lineToRelative(-1.76f, -1.77f);
        r2.lineToRelative(1.76f, -1.77f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cancelScheduleSend = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
