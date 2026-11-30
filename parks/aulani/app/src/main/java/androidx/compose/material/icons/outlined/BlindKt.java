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

/* JADX INFO: compiled from: Blind.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_blind", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Blind", "Landroidx/compose/material/icons/Icons$Outlined;", "getBlind", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BlindKt {
    private static ImageVector _blind;

    static {
    }

    public static final ImageVector getBlind(Icons.Outlined r20) {
        ImageVector r0 = _blind;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Blind", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.5f, 3.5f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.13f, 7.12f);
        r15.curveToRelative(-0.17f, -0.35f, -0.44f, -0.65f, -0.8f, -0.85f);
        r15.curveTo(10.72f, 5.91f, 9.99f, 5.93f, 9.4f, 6.24f);
        r15.lineToRelative(0.0f, -0.01f);
        r15.lineTo(4.0f, 9.3f);
        r15.verticalLineTo(14.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(-3.54f);
        r15.lineToRelative(1.5f, -0.85f);
        r15.curveTo(7.18f, 10.71f, 7.0f, 11.85f, 7.0f, 13.0f);
        r15.verticalLineToRelative(5.33f);
        r15.lineTo(4.4f, 21.8f);
        r15.lineTo(6.0f, 23.0f);
        r15.lineToRelative(3.0f, -4.0f);
        r15.lineToRelative(0.22f, -3.54f);
        r15.lineTo(11.0f, 18.0f);
        r15.verticalLineToRelative(5.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(-6.5f);
        r15.lineToRelative(-1.97f, -2.81f);
        r15.curveToRelative(-0.04f, -0.52f, -0.14f, -1.76f, 0.45f, -3.4f);
        r15.curveToRelative(0.75f, 1.14f, 1.88f, 1.98f, 3.2f, 2.41f);
        r15.lineTo(20.63f, 23.0f);
        r15.lineToRelative(0.87f, -0.5f);
        r15.lineTo(16.02f, 13.0f);
        r15.horizontalLineTo(17.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.curveToRelative(-0.49f, 0.0f, -2.88f, 0.17f, -4.08f, -2.21f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _blind = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
