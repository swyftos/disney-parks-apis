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

/* JADX INFO: compiled from: SmartScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_smartScreen", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SmartScreen", "Landroidx/compose/material/icons/Icons$Outlined;", "getSmartScreen", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SmartScreenKt {
    private static ImageVector _smartScreen;

    static {
    }

    public static final ImageVector getSmartScreen(Icons.Outlined r19) {
        ImageVector r0 = _smartScreen;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SmartScreen", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.5f, 11.25f);
        r2.horizontalLineToRelative(1.5f);
        r2.verticalLineToRelative(1.5f);
        r2.horizontalLineToRelative(-1.5f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(15.0f, 11.25f);
        r7.horizontalLineToRelative(1.5f);
        r7.verticalLineToRelative(1.5f);
        r7.horizontalLineToRelative(-1.5f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(10.0f, 11.25f);
        r16.horizontalLineToRelative(1.5f);
        r16.verticalLineToRelative(1.5f);
        r16.horizontalLineToRelative(-1.5f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(7.5f, 11.25f);
        r20.horizontalLineToRelative(1.5f);
        r20.verticalLineToRelative(1.5f);
        r20.horizontalLineToRelative(-1.5f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r114 = new PathBuilder();
        r114.moveTo(21.0f, 5.0f);
        r114.horizontalLineTo(3.0f);
        r114.curveTo(1.9f, 5.0f, 1.0f, 5.9f, 1.0f, 7.0f);
        r114.verticalLineToRelative(10.0f);
        r114.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r114.horizontalLineToRelative(18.0f);
        r114.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r114.verticalLineTo(7.0f);
        r114.curveTo(23.0f, 5.9f, 22.1f, 5.0f, 21.0f, 5.0f);
        r114.close();
        r114.moveTo(4.0f, 17.0f);
        r114.horizontalLineTo(3.0f);
        r114.verticalLineTo(7.0f);
        r114.horizontalLineToRelative(1.0f);
        r114.verticalLineTo(17.0f);
        r114.close();
        r114.moveTo(18.0f, 17.0f);
        r114.horizontalLineTo(6.0f);
        r114.verticalLineTo(7.0f);
        r114.horizontalLineToRelative(12.0f);
        r114.verticalLineTo(17.0f);
        r114.close();
        r114.moveTo(21.0f, 17.0f);
        r114.horizontalLineToRelative(-1.0f);
        r114.verticalLineTo(7.0f);
        r114.horizontalLineToRelative(1.0f);
        r114.verticalLineTo(17.0f);
        r114.close();
        ImageVector r23 = ImageVector.Builder.addPath-oIyEayM$default(r1, r114.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _smartScreen = r23;
        Intrinsics.checkNotNull(r23);
        return r23;
    }
}
