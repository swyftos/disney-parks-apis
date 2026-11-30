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

/* JADX INFO: compiled from: AutoDelete.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoDelete", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoDelete", "Landroidx/compose/material/icons/Icons$Outlined;", "getAutoDelete", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoDeleteKt {
    private static ImageVector _autoDelete;

    static {
    }

    public static final ImageVector getAutoDelete(Icons.Outlined r19) {
        ImageVector r0 = _autoDelete;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AutoDelete", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(15.0f, 2.0f);
        r2.lineToRelative(-3.5f, 0.0f);
        r2.lineToRelative(-1.0f, -1.0f);
        r2.lineToRelative(-5.0f, 0.0f);
        r2.lineToRelative(-1.0f, 1.0f);
        r2.lineToRelative(-3.5f, 0.0f);
        r2.lineToRelative(0.0f, 2.0f);
        r2.lineToRelative(14.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(16.0f, 9.0f);
        r14.curveToRelative(-0.7f, 0.0f, -1.37f, 0.1f, -2.0f, 0.29f);
        r14.verticalLineTo(5.0f);
        r14.horizontalLineTo(2.0f);
        r14.verticalLineToRelative(12.0f);
        r14.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r14.horizontalLineToRelative(5.68f);
        r14.curveToRelative(1.12f, 2.36f, 3.53f, 4.0f, 6.32f, 4.0f);
        r14.curveToRelative(3.87f, 0.0f, 7.0f, -3.13f, 7.0f, -7.0f);
        r14.curveTo(23.0f, 12.13f, 19.87f, 9.0f, 16.0f, 9.0f);
        r14.close();
        r14.moveTo(9.0f, 16.0f);
        r14.curveToRelative(0.0f, 0.34f, 0.03f, 0.67f, 0.08f, 1.0f);
        r14.horizontalLineTo(4.0f);
        r14.verticalLineTo(7.0f);
        r14.horizontalLineToRelative(8.0f);
        r14.verticalLineToRelative(3.26f);
        r14.curveTo(10.19f, 11.53f, 9.0f, 13.62f, 9.0f, 16.0f);
        r14.close();
        r14.moveTo(16.0f, 21.0f);
        r14.curveToRelative(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        r14.reflectiveCurveToRelative(2.24f, -5.0f, 5.0f, -5.0f);
        r14.reflectiveCurveToRelative(5.0f, 2.24f, 5.0f, 5.0f);
        r14.reflectiveCurveTo(18.76f, 21.0f, 16.0f, 21.0f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(16.5f, 12.0f);
        r9.lineToRelative(-1.5f, 0.0f);
        r9.lineToRelative(0.0f, 5.0f);
        r9.lineToRelative(3.6f, 2.1f);
        r9.lineToRelative(0.8f, -1.2f);
        r9.lineToRelative(-2.9f, -1.7f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoDelete = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
