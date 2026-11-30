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

/* JADX INFO: compiled from: IntegrationInstructions.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_integrationInstructions", "Landroidx/compose/ui/graphics/vector/ImageVector;", "IntegrationInstructions", "Landroidx/compose/material/icons/Icons$Outlined;", "getIntegrationInstructions", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IntegrationInstructionsKt {
    private static ImageVector _integrationInstructions;

    static {
    }

    public static final ImageVector getIntegrationInstructions(Icons.Outlined r19) {
        ImageVector r0 = _integrationInstructions;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.IntegrationInstructions", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.0f, 14.17f);
        r2.lineToRelative(-2.17f, -2.17f);
        r2.lineToRelative(2.17f, -2.17f);
        r2.lineToRelative(-1.41f, -1.42f);
        r2.lineToRelative(-3.59f, 3.59f);
        r2.lineToRelative(3.59f, 3.59f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(14.41f, 15.59f);
        r7.lineToRelative(3.59f, -3.59f);
        r7.lineToRelative(-3.59f, -3.59f);
        r7.lineToRelative(-1.41f, 1.42f);
        r7.lineToRelative(2.17f, 2.17f);
        r7.lineToRelative(-2.17f, 2.17f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(19.0f, 3.0f);
        r16.horizontalLineToRelative(-4.18f);
        r16.curveTo(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
        r16.reflectiveCurveTo(9.6f, 1.84f, 9.18f, 3.0f);
        r16.horizontalLineTo(5.0f);
        r16.curveTo(4.86f, 3.0f, 4.73f, 3.01f, 4.6f, 3.04f);
        r16.curveTo(4.21f, 3.12f, 3.86f, 3.32f, 3.59f, 3.59f);
        r16.curveToRelative(-0.18f, 0.18f, -0.33f, 0.4f, -0.43f, 0.64f);
        r16.curveTo(3.06f, 4.46f, 3.0f, 4.72f, 3.0f, 5.0f);
        r16.verticalLineToRelative(10.0f);
        r16.verticalLineToRelative(1.0f);
        r16.verticalLineToRelative(3.0f);
        r16.curveToRelative(0.0f, 0.27f, 0.06f, 0.54f, 0.16f, 0.78f);
        r16.curveToRelative(0.1f, 0.24f, 0.25f, 0.45f, 0.43f, 0.64f);
        r16.curveToRelative(0.27f, 0.27f, 0.62f, 0.47f, 1.01f, 0.55f);
        r16.curveTo(4.73f, 20.99f, 4.86f, 21.0f, 5.0f, 21.0f);
        r16.horizontalLineToRelative(14.0f);
        r16.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r16.verticalLineToRelative(-3.0f);
        r16.verticalLineToRelative(-1.0f);
        r16.verticalLineTo(5.0f);
        r16.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r16.close();
        r16.moveTo(12.0f, 2.75f);
        r16.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r16.reflectiveCurveTo(12.41f, 4.25f, 12.0f, 4.25f);
        r16.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r16.reflectiveCurveTo(11.59f, 2.75f, 12.0f, 2.75f);
        r16.close();
        r16.moveTo(19.0f, 15.0f);
        r16.verticalLineToRelative(1.0f);
        r16.verticalLineToRelative(3.0f);
        r16.horizontalLineTo(5.0f);
        r16.verticalLineToRelative(-3.0f);
        r16.verticalLineToRelative(-1.0f);
        r16.verticalLineTo(5.0f);
        r16.horizontalLineToRelative(14.0f);
        r16.verticalLineTo(15.0f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _integrationInstructions = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
