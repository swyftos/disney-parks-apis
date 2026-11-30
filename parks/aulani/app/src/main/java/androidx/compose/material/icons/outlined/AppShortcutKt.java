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

/* JADX INFO: compiled from: AppShortcut.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_appShortcut", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AppShortcut", "Landroidx/compose/material/icons/Icons$Outlined;", "getAppShortcut", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AppShortcutKt {
    private static ImageVector _appShortcut;

    static {
    }

    public static final ImageVector getAppShortcut(Icons.Outlined r19) {
        ImageVector r0 = _appShortcut;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AppShortcut", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 18.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveTo(5.9f, 1.0f, 5.0f, 1.9f, 5.0f, 3.0f);
        r12.verticalLineToRelative(18.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(7.0f, 3.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(3.0f);
        r12.close();
        r12.moveTo(17.0f, 21.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(20.38f, 9.62f);
        r2.lineToRelative(0.62f, 1.38f);
        r2.lineToRelative(0.62f, -1.38f);
        r2.lineToRelative(1.38f, -0.62f);
        r2.lineToRelative(-1.38f, -0.62f);
        r2.lineToRelative(-0.62f, -1.38f);
        r2.lineToRelative(-0.62f, 1.38f);
        r2.lineToRelative(-1.38f, 0.62f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(16.0f, 8.0f);
        r9.lineToRelative(-1.25f, 2.75f);
        r9.lineToRelative(-2.75f, 1.25f);
        r9.lineToRelative(2.75f, 1.25f);
        r9.lineToRelative(1.25f, 2.75f);
        r9.lineToRelative(1.25f, -2.75f);
        r9.lineToRelative(2.75f, -1.25f);
        r9.lineToRelative(-2.75f, -1.25f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(21.0f, 13.0f);
        r20.lineToRelative(-0.62f, 1.38f);
        r20.lineToRelative(-1.38f, 0.62f);
        r20.lineToRelative(1.38f, 0.62f);
        r20.lineToRelative(0.62f, 1.38f);
        r20.lineToRelative(0.62f, -1.38f);
        r20.lineToRelative(1.38f, -0.62f);
        r20.lineToRelative(-1.38f, -0.62f);
        r20.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _appShortcut = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
