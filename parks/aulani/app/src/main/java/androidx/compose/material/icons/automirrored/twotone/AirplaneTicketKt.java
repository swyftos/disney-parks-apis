package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: AirplaneTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_airplaneTicket", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AirplaneTicket", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getAirplaneTicket", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AirplaneTicketKt {
    private static ImageVector _airplaneTicket;

    static {
    }

    public static final ImageVector getAirplaneTicket(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _airplaneTicket;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.AirplaneTicket", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.01f, 8.54f);
        r12.curveTo(5.2f, 9.23f, 6.0f, 10.52f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.47f, -0.81f, 2.77f, -2.0f, 3.46f);
        r12.verticalLineTo(18.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineTo(4.0f);
        r12.lineTo(4.01f, 8.54f);
        r12.close();
        r12.moveTo(8.14f, 12.53f);
        r12.lineToRelative(1.26f, 0.99f);
        r12.lineToRelative(2.39f, -0.64f);
        r12.lineToRelative(-2.4f, -4.16f);
        r12.lineToRelative(1.4f, -0.38f);
        r12.lineToRelative(4.01f, 3.74f);
        r12.lineToRelative(2.44f, -0.65f);
        r12.curveToRelative(0.51f, -0.14f, 1.04f, 0.17f, 1.18f, 0.68f);
        r12.curveToRelative(0.13f, 0.51f, -0.17f, 1.04f, -0.69f, 1.19f);
        r12.lineToRelative(-8.86f, 2.36f);
        r12.lineToRelative(-1.66f, -2.88f);
        r12.lineTo(8.14f, 12.53f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.19f, 4.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveTo(2.9f, 4.0f, 2.01f, 4.9f, 2.01f, 6.0f);
        r15.verticalLineToRelative(4.0f);
        r15.curveTo(3.11f, 10.0f, 4.0f, 10.9f, 4.0f, 12.0f);
        r15.reflectiveCurveToRelative(-0.89f, 2.0f, -2.0f, 2.0f);
        r15.verticalLineToRelative(4.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineTo(6.0f);
        r15.curveTo(22.0f, 4.9f, 21.19f, 4.0f, 20.19f, 4.0f);
        r15.close();
        r15.moveTo(20.0f, 18.0f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(-2.54f);
        r15.curveToRelative(1.19f, -0.69f, 2.0f, -1.99f, 2.0f, -3.46f);
        r15.curveToRelative(0.0f, -1.48f, -0.8f, -2.77f, -1.99f, -3.46f);
        r15.lineTo(4.0f, 6.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.verticalLineTo(18.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(17.73f, 13.3f);
        r18.curveToRelative(0.52f, -0.15f, 0.82f, -0.68f, 0.69f, -1.19f);
        r18.curveToRelative(-0.14f, -0.51f, -0.67f, -0.82f, -1.18f, -0.68f);
        r18.lineToRelative(-2.44f, 0.65f);
        r18.lineToRelative(-4.01f, -3.74f);
        r18.lineToRelative(-1.4f, 0.38f);
        r18.lineToRelative(2.4f, 4.16f);
        r18.lineTo(9.4f, 13.52f);
        r18.lineToRelative(-1.26f, -0.99f);
        r18.lineToRelative(-0.93f, 0.25f);
        r18.lineToRelative(1.66f, 2.88f);
        r18.lineTo(17.73f, 13.3f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _airplaneTicket = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
