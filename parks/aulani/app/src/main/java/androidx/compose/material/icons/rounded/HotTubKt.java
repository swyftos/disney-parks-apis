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

/* JADX INFO: compiled from: HotTub.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hotTub", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HotTub", "Landroidx/compose/material/icons/Icons$Rounded;", "getHotTub", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HotTubKt {
    private static ImageVector _hotTub;

    static {
    }

    public static final ImageVector getHotTub(Icons.Rounded r20) {
        ImageVector r0 = _hotTub;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HotTub", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.0f, 6.0f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(21.0f, 12.0f);
        r15.horizontalLineToRelative(-9.85f);
        r15.curveToRelative(-0.31f, -0.22f, -0.59f, -0.46f, -0.82f, -0.72f);
        r15.lineToRelative(-1.4f, -1.55f);
        r15.curveToRelative(-0.19f, -0.21f, -0.43f, -0.38f, -0.69f, -0.5f);
        r15.curveToRelative(-0.29f, -0.14f, -0.62f, -0.23f, -0.96f, -0.23f);
        r15.horizontalLineToRelative(-0.03f);
        r15.curveTo(6.01f, 9.0f, 5.0f, 10.01f, 5.0f, 11.25f);
        r15.lineTo(5.0f, 12.0f);
        r15.lineTo(3.0f, 12.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(7.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineToRelative(-7.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.close();
        r15.moveTo(7.0f, 19.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r15.verticalLineToRelative(4.0f);
        r15.close();
        r15.moveTo(11.0f, 19.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r15.verticalLineToRelative(4.0f);
        r15.close();
        r15.moveTo(15.0f, 19.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r15.verticalLineToRelative(4.0f);
        r15.close();
        r15.moveTo(19.0f, 19.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r15.verticalLineToRelative(4.0f);
        r15.close();
        r15.moveTo(15.06f, 10.0f);
        r15.curveToRelative(0.5f, 0.0f, 0.93f, -0.39f, 0.94f, -0.89f);
        r15.curveToRelative(0.04f, -1.4f, -0.58f, -2.48f, -1.35f, -3.25f);
        r15.curveToRelative(-0.65f, -0.72f, -0.8f, -1.27f, -0.77f, -1.91f);
        r15.curveToRelative(0.02f, -0.52f, -0.41f, -0.95f, -0.94f, -0.95f);
        r15.curveToRelative(-0.5f, 0.0f, -0.93f, 0.4f, -0.94f, 0.9f);
        r15.curveToRelative(-0.03f, 1.29f, 0.5f, 2.43f, 1.35f, 3.25f);
        r15.curveToRelative(0.61f, 0.59f, 0.78f, 1.27f, 0.78f, 1.89f);
        r15.curveToRelative(-0.01f, 0.52f, 0.4f, 0.96f, 0.93f, 0.96f);
        r15.close();
        r15.moveTo(19.06f, 10.0f);
        r15.curveToRelative(0.5f, 0.0f, 0.93f, -0.39f, 0.94f, -0.89f);
        r15.curveToRelative(0.04f, -1.4f, -0.58f, -2.48f, -1.35f, -3.25f);
        r15.curveToRelative(-0.65f, -0.72f, -0.8f, -1.27f, -0.77f, -1.91f);
        r15.curveToRelative(0.02f, -0.52f, -0.41f, -0.95f, -0.94f, -0.95f);
        r15.curveToRelative(-0.5f, 0.0f, -0.93f, 0.4f, -0.94f, 0.9f);
        r15.curveToRelative(-0.03f, 1.29f, 0.5f, 2.43f, 1.35f, 3.25f);
        r15.curveToRelative(0.61f, 0.59f, 0.78f, 1.27f, 0.78f, 1.89f);
        r15.curveToRelative(-0.01f, 0.52f, 0.4f, 0.96f, 0.93f, 0.96f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hotTub = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
