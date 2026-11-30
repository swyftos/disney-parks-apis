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

/* JADX INFO: compiled from: BrunchDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_brunchDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BrunchDining", "Landroidx/compose/material/icons/Icons$Outlined;", "getBrunchDining", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BrunchDiningKt {
    private static ImageVector _brunchDining;

    static {
    }

    public static final ImageVector getBrunchDining(Icons.Outlined r19) {
        ImageVector r0 = _brunchDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BrunchDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(2.0f, 21.5f);
        r12.curveTo(2.0f, 21.78f, 2.22f, 22.0f, 2.49f, 22.0f);
        r12.horizontalLineToRelative(13.02f);
        r12.curveToRelative(0.27f, 0.0f, 0.49f, -0.22f, 0.49f, -0.5f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineTo(21.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.5f, 16.0f);
        r15.horizontalLineTo(11.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineTo(7.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineTo(2.5f);
        r15.curveTo(2.22f, 16.0f, 2.0f, 16.22f, 2.0f, 16.5f);
        r15.verticalLineTo(18.0f);
        r15.horizontalLineToRelative(14.0f);
        r15.verticalLineToRelative(-1.5f);
        r15.curveTo(16.0f, 16.22f, 15.78f, 16.0f, 15.5f, 16.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(20.47f, 15.45f);
        r18.curveToRelative(0.99f, -1.07f, 1.53f, -2.48f, 1.53f, -3.94f);
        r18.verticalLineTo(2.0f);
        r18.horizontalLineToRelative(-6.0f);
        r18.verticalLineToRelative(9.47f);
        r18.curveToRelative(0.0f, 1.48f, 0.58f, 2.92f, 1.6f, 4.0f);
        r18.lineToRelative(0.4f, 0.42f);
        r18.verticalLineTo(22.0f);
        r18.horizontalLineToRelative(4.0f);
        r18.verticalLineToRelative(-2.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.verticalLineToRelative(-4.03f);
        r18.lineTo(20.47f, 15.45f);
        r18.close();
        r18.moveTo(18.0f, 4.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineToRelative(4.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.verticalLineTo(4.0f);
        r18.close();
        r18.moveTo(19.03f, 14.07f);
        r18.curveToRelative(-0.65f, -0.71f, -1.03f, -1.65f, -1.03f, -2.6f);
        r18.verticalLineTo(10.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineToRelative(1.51f);
        r18.curveTo(20.0f, 12.46f, 19.66f, 13.36f, 19.03f, 14.07f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _brunchDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
