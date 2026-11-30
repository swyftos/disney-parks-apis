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

/* JADX INFO: compiled from: RawOn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rawOn", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RawOn", "Landroidx/compose/material/icons/Icons$Outlined;", "getRawOn", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RawOnKt {
    private static ImageVector _rawOn;

    static {
    }

    public static final ImageVector getRawOn(Icons.Outlined r19) {
        ImageVector r0 = _rawOn;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RawOn", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.5f, 9.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.9f, 2.0f);
        r12.horizontalLineTo(8.0f);
        r12.lineToRelative(-0.9f, -2.1f);
        r12.curveTo(7.6f, 12.6f, 8.0f, 12.1f, 8.0f, 11.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(8.0f, 9.7f, 7.3f, 9.0f, 6.5f, 9.0f);
        r12.close();
        r12.moveTo(6.5f, 11.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(11.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(10.25f, 9.0f);
        r2.lineToRelative(-1.5f, 6.0f);
        r2.horizontalLineToRelative(1.5f);
        r2.lineToRelative(0.38f, -1.5f);
        r2.horizontalLineToRelative(1.75f);
        r2.lineToRelative(0.37f, 1.5f);
        r2.horizontalLineToRelative(1.5f);
        r2.lineToRelative(-1.5f, -6.0f);
        r2.horizontalLineTo(10.25f);
        r2.close();
        r2.moveTo(11.0f, 12.0f);
        r2.lineToRelative(0.25f, -1.0f);
        r2.horizontalLineToRelative(0.5f);
        r2.lineTo(12.0f, 12.0f);
        r2.horizontalLineTo(11.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(19.98f, 9.0f);
        r9.lineToRelative(-0.74f, 3.0f);
        r9.lineToRelative(-0.74f, -3.0f);
        r9.lineToRelative(-1.52f, 0.0f);
        r9.lineToRelative(-0.74f, 3.0f);
        r9.lineToRelative(-0.74f, -3.0f);
        r9.lineToRelative(-1.5f, 0.0f);
        r9.lineToRelative(1.5f, 6.0f);
        r9.lineToRelative(1.48f, 0.0f);
        r9.lineToRelative(0.76f, -3.04f);
        r9.lineToRelative(0.76f, 3.04f);
        r9.lineToRelative(1.48f, 0.0f);
        r9.lineToRelative(1.5f, -6.0f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rawOn = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
