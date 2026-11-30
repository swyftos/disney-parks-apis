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

/* JADX INFO: compiled from: Troubleshoot.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_troubleshoot", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Troubleshoot", "Landroidx/compose/material/icons/Icons$Rounded;", "getTroubleshoot", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TroubleshootKt {
    private static ImageVector _troubleshoot;

    static {
    }

    public static final ImageVector getTroubleshoot(Icons.Rounded r19) {
        ImageVector r0 = _troubleshoot;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Troubleshoot", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.29f, 19.88f);
        r12.lineToRelative(-3.98f, -3.98f);
        r12.curveToRelative(1.3f, -1.67f, 1.96f, -3.85f, 1.58f, -6.2f);
        r12.curveToRelative(-0.54f, -3.41f, -3.33f, -6.14f, -6.75f, -6.62f);
        r12.curveTo(7.57f, 2.44f, 3.61f, 5.69f, 3.07f, 10.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(0.53f, -3.13f, 3.48f, -5.44f, 6.85f, -4.93f);
        r12.curveToRelative(2.61f, 0.4f, 4.7f, 2.57f, 5.02f, 5.2f);
        r12.curveTo(17.39f, 13.9f, 14.55f, 17.0f, 11.0f, 17.0f);
        r12.curveToRelative(-2.42f, 0.0f, -4.5f, -1.44f, -5.45f, -3.5f);
        r12.horizontalLineTo(3.4f);
        r12.curveTo(4.45f, 16.69f, 7.46f, 19.0f, 11.0f, 19.0f);
        r12.curveToRelative(1.85f, 0.0f, 3.55f, -0.63f, 4.9f, -1.69f);
        r12.lineToRelative(3.98f, 3.98f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(21.68f, 20.9f, 21.68f, 20.27f, 21.29f, 19.88f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(8.43f, 9.69f);
        r15.lineToRelative(1.03f, 4.47f);
        r15.curveTo(9.57f, 14.65f, 10.01f, 15.0f, 10.51f, 15.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.46f, 0.0f, 0.87f, -0.3f, 1.02f, -0.74f);
        r15.lineToRelative(1.01f, -3.04f);
        r15.lineToRelative(0.69f, 1.66f);
        r15.curveToRelative(0.16f, 0.37f, 0.52f, 0.62f, 0.92f, 0.62f);
        r15.horizontalLineToRelative(0.58f);
        r15.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r15.horizontalLineTo(14.5f);
        r15.lineToRelative(-0.97f, -2.34f);
        r15.curveTo(13.36f, 9.26f, 12.97f, 9.0f, 12.53f, 9.0f);
        r15.horizontalLineToRelative(-0.05f);
        r15.curveToRelative(-0.46f, 0.0f, -0.87f, 0.3f, -1.02f, 0.74f);
        r15.lineToRelative(-0.88f, 2.63f);
        r15.lineTo(9.54f, 7.83f);
        r15.curveTo(9.43f, 7.35f, 8.99f, 7.0f, 8.49f, 7.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveTo(8.02f, 7.0f, 7.6f, 7.31f, 7.46f, 7.76f);
        r15.lineTo(6.45f, 11.0f);
        r15.horizontalLineToRelative(-4.7f);
        r15.curveTo(1.34f, 11.0f, 1.0f, 11.34f, 1.0f, 11.75f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r15.horizontalLineToRelative(5.07f);
        r15.curveToRelative(0.44f, 0.0f, 0.82f, -0.28f, 0.95f, -0.7f);
        r15.lineTo(8.43f, 9.69f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _troubleshoot = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
