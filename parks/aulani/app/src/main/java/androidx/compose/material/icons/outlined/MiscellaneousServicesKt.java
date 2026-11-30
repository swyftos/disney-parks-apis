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

/* JADX INFO: compiled from: MiscellaneousServices.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_miscellaneousServices", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MiscellaneousServices", "Landroidx/compose/material/icons/Icons$Outlined;", "getMiscellaneousServices", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MiscellaneousServicesKt {
    private static ImageVector _miscellaneousServices;

    static {
    }

    public static final ImageVector getMiscellaneousServices(Icons.Outlined r19) {
        ImageVector r0 = _miscellaneousServices;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MiscellaneousServices", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.17f, 13.71f);
        r12.lineToRelative(1.4f, -2.42f);
        r12.curveToRelative(0.09f, -0.15f, 0.05f, -0.34f, -0.08f, -0.45f);
        r12.lineToRelative(-1.48f, -1.16f);
        r12.curveToRelative(0.03f, -0.22f, 0.05f, -0.45f, 0.05f, -0.68f);
        r12.reflectiveCurveToRelative(-0.02f, -0.46f, -0.05f, -0.69f);
        r12.lineToRelative(1.48f, -1.16f);
        r12.curveToRelative(0.13f, -0.11f, 0.17f, -0.3f, 0.08f, -0.45f);
        r12.lineToRelative(-1.4f, -2.42f);
        r12.curveToRelative(-0.09f, -0.15f, -0.27f, -0.21f, -0.43f, -0.15f);
        r12.lineTo(12.0f, 4.83f);
        r12.curveToRelative(-0.36f, -0.28f, -0.75f, -0.51f, -1.18f, -0.69f);
        r12.lineToRelative(-0.26f, -1.85f);
        r12.curveTo(10.53f, 2.13f, 10.38f, 2.0f, 10.21f, 2.0f);
        r12.horizontalLineToRelative(-2.8f);
        r12.curveTo(7.24f, 2.0f, 7.09f, 2.13f, 7.06f, 2.3f);
        r12.lineTo(6.8f, 4.15f);
        r12.curveTo(6.38f, 4.33f, 5.98f, 4.56f, 5.62f, 4.84f);
        r12.lineToRelative(-1.74f, -0.7f);
        r12.curveToRelative(-0.16f, -0.06f, -0.34f, 0.0f, -0.43f, 0.15f);
        r12.lineToRelative(-1.4f, 2.42f);
        r12.curveTo(1.96f, 6.86f, 2.0f, 7.05f, 2.13f, 7.16f);
        r12.lineToRelative(1.48f, 1.16f);
        r12.curveTo(3.58f, 8.54f, 3.56f, 8.77f, 3.56f, 9.0f);
        r12.reflectiveCurveToRelative(0.02f, 0.46f, 0.05f, 0.69f);
        r12.lineToRelative(-1.48f, 1.16f);
        r12.curveTo(2.0f, 10.96f, 1.96f, 11.15f, 2.05f, 11.3f);
        r12.lineToRelative(1.4f, 2.42f);
        r12.curveToRelative(0.09f, 0.15f, 0.27f, 0.21f, 0.43f, 0.15f);
        r12.lineToRelative(1.74f, -0.7f);
        r12.curveToRelative(0.36f, 0.28f, 0.75f, 0.51f, 1.18f, 0.69f);
        r12.lineToRelative(0.26f, 1.85f);
        r12.curveTo(7.09f, 15.87f, 7.24f, 16.0f, 7.41f, 16.0f);
        r12.horizontalLineToRelative(2.8f);
        r12.curveToRelative(0.17f, 0.0f, 0.32f, -0.13f, 0.35f, -0.3f);
        r12.lineToRelative(0.26f, -1.85f);
        r12.curveToRelative(0.42f, -0.18f, 0.82f, -0.41f, 1.18f, -0.69f);
        r12.lineToRelative(1.74f, 0.7f);
        r12.curveTo(13.9f, 13.92f, 14.08f, 13.86f, 14.17f, 13.71f);
        r12.close();
        r12.moveTo(8.81f, 11.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(10.81f, 10.1f, 9.91f, 11.0f, 8.81f, 11.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(21.92f, 18.67f);
        r15.lineToRelative(-0.96f, -0.74f);
        r15.curveToRelative(0.02f, -0.14f, 0.04f, -0.29f, 0.04f, -0.44f);
        r15.curveToRelative(0.0f, -0.15f, -0.01f, -0.3f, -0.04f, -0.44f);
        r15.lineToRelative(0.95f, -0.74f);
        r15.curveToRelative(0.08f, -0.07f, 0.11f, -0.19f, 0.05f, -0.29f);
        r15.lineToRelative(-0.9f, -1.55f);
        r15.curveToRelative(-0.05f, -0.1f, -0.17f, -0.13f, -0.28f, -0.1f);
        r15.lineToRelative(-1.11f, 0.45f);
        r15.curveToRelative(-0.23f, -0.18f, -0.48f, -0.33f, -0.76f, -0.44f);
        r15.lineToRelative(-0.17f, -1.18f);
        r15.curveTo(18.73f, 13.08f, 18.63f, 13.0f, 18.53f, 13.0f);
        r15.horizontalLineToRelative(-1.79f);
        r15.curveToRelative(-0.11f, 0.0f, -0.21f, 0.08f, -0.22f, 0.19f);
        r15.lineToRelative(-0.17f, 1.18f);
        r15.curveToRelative(-0.27f, 0.12f, -0.53f, 0.26f, -0.76f, 0.44f);
        r15.lineToRelative(-1.11f, -0.45f);
        r15.curveToRelative(-0.1f, -0.04f, -0.22f, 0.0f, -0.28f, 0.1f);
        r15.lineToRelative(-0.9f, 1.55f);
        r15.curveToRelative(-0.05f, 0.1f, -0.04f, 0.22f, 0.05f, 0.29f);
        r15.lineToRelative(0.95f, 0.74f);
        r15.curveToRelative(-0.02f, 0.14f, -0.03f, 0.29f, -0.03f, 0.44f);
        r15.curveToRelative(0.0f, 0.15f, 0.01f, 0.3f, 0.03f, 0.44f);
        r15.lineToRelative(-0.95f, 0.74f);
        r15.curveToRelative(-0.08f, 0.07f, -0.11f, 0.19f, -0.05f, 0.29f);
        r15.lineToRelative(0.9f, 1.55f);
        r15.curveToRelative(0.05f, 0.1f, 0.17f, 0.13f, 0.28f, 0.1f);
        r15.lineToRelative(1.11f, -0.45f);
        r15.curveToRelative(0.23f, 0.18f, 0.48f, 0.33f, 0.76f, 0.44f);
        r15.lineToRelative(0.17f, 1.18f);
        r15.curveToRelative(0.02f, 0.11f, 0.11f, 0.19f, 0.22f, 0.19f);
        r15.horizontalLineToRelative(1.79f);
        r15.curveToRelative(0.11f, 0.0f, 0.21f, -0.08f, 0.22f, -0.19f);
        r15.lineToRelative(0.17f, -1.18f);
        r15.curveToRelative(0.27f, -0.12f, 0.53f, -0.26f, 0.75f, -0.44f);
        r15.lineToRelative(1.12f, 0.45f);
        r15.curveToRelative(0.1f, 0.04f, 0.22f, 0.0f, 0.28f, -0.1f);
        r15.lineToRelative(0.9f, -1.55f);
        r15.curveTo(22.03f, 18.86f, 22.0f, 18.74f, 21.92f, 18.67f);
        r15.close();
        r15.moveTo(17.63f, 18.83f);
        r15.curveToRelative(-0.74f, 0.0f, -1.35f, -0.6f, -1.35f, -1.35f);
        r15.reflectiveCurveToRelative(0.6f, -1.35f, 1.35f, -1.35f);
        r15.reflectiveCurveToRelative(1.35f, 0.6f, 1.35f, 1.35f);
        r15.reflectiveCurveTo(18.37f, 18.83f, 17.63f, 18.83f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _miscellaneousServices = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
