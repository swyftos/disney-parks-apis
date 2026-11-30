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

/* JADX INFO: compiled from: ManageAccounts.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_manageAccounts", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ManageAccounts", "Landroidx/compose/material/icons/Icons$Outlined;", "getManageAccounts", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ManageAccountsKt {
    private static ImageVector _manageAccounts;

    static {
    }

    public static final ImageVector getManageAccounts(Icons.Outlined r19) {
        ImageVector r0 = _manageAccounts;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ManageAccounts", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.0f, 18.0f);
        r12.verticalLineToRelative(-0.65f);
        r12.curveToRelative(0.0f, -0.34f, 0.16f, -0.66f, 0.41f, -0.81f);
        r12.curveTo(6.1f, 15.53f, 8.03f, 15.0f, 10.0f, 15.0f);
        r12.curveToRelative(0.03f, 0.0f, 0.05f, 0.0f, 0.08f, 0.01f);
        r12.curveToRelative(0.1f, -0.7f, 0.3f, -1.37f, 0.59f, -1.98f);
        r12.curveTo(10.45f, 13.01f, 10.23f, 13.0f, 10.0f, 13.0f);
        r12.curveToRelative(-2.42f, 0.0f, -4.68f, 0.67f, -6.61f, 1.82f);
        r12.curveTo(2.51f, 15.34f, 2.0f, 16.32f, 2.0f, 17.35f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(9.26f);
        r12.curveToRelative(-0.42f, -0.6f, -0.75f, -1.28f, -0.97f, -2.0f);
        r12.horizontalLineTo(4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.0f, 12.0f);
        r15.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r15.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
        r15.curveTo(7.79f, 4.0f, 6.0f, 5.79f, 6.0f, 8.0f);
        r15.reflectiveCurveTo(7.79f, 12.0f, 10.0f, 12.0f);
        r15.close();
        r15.moveTo(10.0f, 6.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r15.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r15.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r15.reflectiveCurveTo(8.9f, 6.0f, 10.0f, 6.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(20.75f, 16.0f);
        r18.curveToRelative(0.0f, -0.22f, -0.03f, -0.42f, -0.06f, -0.63f);
        r18.lineToRelative(1.14f, -1.01f);
        r18.lineToRelative(-1.0f, -1.73f);
        r18.lineToRelative(-1.45f, 0.49f);
        r18.curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f);
        r18.lineTo(18.0f, 11.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.lineToRelative(-0.3f, 1.49f);
        r18.curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f);
        r18.lineToRelative(-1.45f, -0.49f);
        r18.lineToRelative(-1.0f, 1.73f);
        r18.lineToRelative(1.14f, 1.01f);
        r18.curveToRelative(-0.03f, 0.21f, -0.06f, 0.41f, -0.06f, 0.63f);
        r18.reflectiveCurveToRelative(0.03f, 0.42f, 0.06f, 0.63f);
        r18.lineToRelative(-1.14f, 1.01f);
        r18.lineToRelative(1.0f, 1.73f);
        r18.lineToRelative(1.45f, -0.49f);
        r18.curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f);
        r18.lineTo(16.0f, 21.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.lineToRelative(0.3f, -1.49f);
        r18.curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f);
        r18.lineToRelative(1.45f, 0.49f);
        r18.lineToRelative(1.0f, -1.73f);
        r18.lineToRelative(-1.14f, -1.01f);
        r18.curveTo(20.72f, 16.42f, 20.75f, 16.22f, 20.75f, 16.0f);
        r18.close();
        r18.moveTo(17.0f, 18.0f);
        r18.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r18.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r18.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r18.reflectiveCurveTo(18.1f, 18.0f, 17.0f, 18.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _manageAccounts = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
