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

/* JADX INFO: compiled from: AppBlocking.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_appBlocking", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AppBlocking", "Landroidx/compose/material/icons/Icons$Outlined;", "getAppBlocking", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AppBlockingKt {
    private static ImageVector _appBlocking;

    static {
    }

    public static final ImageVector getAppBlocking(Icons.Outlined r19) {
        ImageVector r0 = _appBlocking;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AppBlocking", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 8.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveTo(22.0f, 9.79f, 20.21f, 8.0f, 18.0f, 8.0f);
        r12.close();
        r12.moveTo(15.5f, 12.0f);
        r12.curveToRelative(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        r12.curveToRelative(0.42f, 0.0f, 0.8f, 0.11f, 1.15f, 0.29f);
        r12.lineToRelative(-3.36f, 3.36f);
        r12.curveTo(15.61f, 12.8f, 15.5f, 12.42f, 15.5f, 12.0f);
        r12.close();
        r12.moveTo(18.0f, 14.5f);
        r12.curveToRelative(-0.42f, 0.0f, -0.8f, -0.11f, -1.15f, -0.29f);
        r12.lineToRelative(3.36f, -3.36f);
        r12.curveToRelative(0.18f, 0.35f, 0.29f, 0.73f, 0.29f, 1.15f);
        r12.curveTo(20.5f, 13.38f, 19.38f, 14.5f, 18.0f, 14.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.0f, 18.0f);
        r15.horizontalLineTo(7.0f);
        r15.verticalLineTo(6.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.verticalLineToRelative(1.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(6.0f);
        r15.verticalLineTo(5.0f);
        r15.verticalLineTo(3.0f);
        r15.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r15.horizontalLineTo(7.0f);
        r15.curveTo(5.9f, 1.0f, 5.0f, 1.9f, 5.0f, 3.0f);
        r15.verticalLineToRelative(18.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineTo(18.0f);
        r15.close();
        r15.moveTo(7.0f, 3.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.verticalLineToRelative(1.0f);
        r15.horizontalLineTo(7.0f);
        r15.verticalLineTo(3.0f);
        r15.close();
        r15.moveTo(17.0f, 21.0f);
        r15.horizontalLineTo(7.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(10.0f);
        r15.verticalLineTo(21.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _appBlocking = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
