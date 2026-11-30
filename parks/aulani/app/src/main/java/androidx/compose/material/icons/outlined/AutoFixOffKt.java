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

/* JADX INFO: compiled from: AutoFixOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoFixOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoFixOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getAutoFixOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoFixOffKt {
    private static ImageVector _autoFixOff;

    static {
    }

    public static final ImageVector getAutoFixOff(Icons.Outlined r19) {
        ImageVector r0 = _autoFixOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AutoFixOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(20.0f, 7.0f);
        r2.lineToRelative(0.94f, -2.06f);
        r2.lineToRelative(2.06f, -0.94f);
        r2.lineToRelative(-2.06f, -0.94f);
        r2.lineToRelative(-0.94f, -2.06f);
        r2.lineToRelative(-0.94f, 2.06f);
        r2.lineToRelative(-2.06f, 0.94f);
        r2.lineToRelative(2.06f, 0.94f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(14.17f, 8.42f);
        r14.lineToRelative(1.41f, 1.41f);
        r14.lineToRelative(-1.46f, 1.46f);
        r14.lineToRelative(1.41f, 1.41f);
        r14.lineToRelative(2.17f, -2.17f);
        r14.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r14.lineToRelative(-2.83f, -2.83f);
        r14.curveTo(14.68f, 6.1f, 14.43f, 6.0f, 14.17f, 6.0f);
        r14.curveToRelative(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
        r14.lineToRelative(-2.17f, 2.17f);
        r14.lineToRelative(1.41f, 1.41f);
        r14.lineTo(14.17f, 8.42f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(1.39f, 4.22f);
        r17.lineToRelative(7.07f, 7.07f);
        r17.lineToRelative(-6.17f, 6.17f);
        r17.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r17.lineToRelative(2.83f, 2.83f);
        r17.curveTo(5.32f, 21.9f, 5.57f, 22.0f, 5.83f, 22.0f);
        r17.reflectiveCurveToRelative(0.51f, -0.1f, 0.71f, -0.29f);
        r17.lineToRelative(6.17f, -6.17f);
        r17.lineToRelative(7.07f, 7.07f);
        r17.lineToRelative(1.41f, -1.41f);
        r17.lineTo(2.81f, 2.81f);
        r17.lineTo(1.39f, 4.22f);
        r17.close();
        r17.moveTo(11.29f, 14.12f);
        r17.lineToRelative(-5.46f, 5.46f);
        r17.lineToRelative(-1.41f, -1.41f);
        r17.lineToRelative(5.46f, -5.46f);
        r17.lineTo(11.29f, 14.12f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoFixOff = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
