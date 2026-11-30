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

/* JADX INFO: compiled from: RawOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rawOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RawOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getRawOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RawOffKt {
    private static ImageVector _rawOff;

    static {
    }

    public static final ImageVector getRawOff(Icons.Outlined r22) {
        ImageVector r0 = _rawOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RawOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(17.15f, 14.32f);
        r2.lineToRelative(0.59f, -2.36f);
        r2.lineToRelative(0.76f, 3.04f);
        r2.lineToRelative(1.48f, 0.0f);
        r2.lineToRelative(1.5f, -6.0f);
        r2.lineToRelative(-1.5f, 0.0f);
        r2.lineToRelative(-0.74f, 3.0f);
        r2.lineToRelative(-0.74f, -3.0f);
        r2.lineToRelative(-1.52f, 0.0f);
        r2.lineToRelative(-0.74f, 3.0f);
        r2.lineToRelative(-0.74f, -3.0f);
        r2.lineToRelative(-1.5f, 0.0f);
        r2.lineToRelative(0.72f, 2.9f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(1.39f, 4.22f);
        r14.lineTo(6.17f, 9.0f);
        r14.horizontalLineTo(3.0f);
        r14.verticalLineToRelative(6.0f);
        r14.horizontalLineToRelative(1.5f);
        r14.verticalLineToRelative(-2.0f);
        r14.horizontalLineToRelative(1.1f);
        r14.lineToRelative(0.9f, 2.0f);
        r14.horizontalLineTo(8.0f);
        r14.lineToRelative(-0.9f, -2.1f);
        r14.curveTo(7.6f, 12.6f, 8.0f, 12.1f, 8.0f, 11.5f);
        r14.verticalLineToRelative(-0.67f);
        r14.lineToRelative(1.43f, 1.43f);
        r14.lineTo(8.75f, 15.0f);
        r14.horizontalLineToRelative(1.5f);
        r14.lineToRelative(0.38f, -1.5f);
        r14.horizontalLineToRelative(0.04f);
        r14.lineToRelative(9.11f, 9.11f);
        r14.lineToRelative(1.41f, -1.41f);
        r14.lineTo(2.81f, 2.81f);
        r14.lineTo(1.39f, 4.22f);
        r14.close();
        r14.moveTo(6.5f, 11.5f);
        r14.horizontalLineToRelative(-2.0f);
        r14.verticalLineToRelative(-1.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineTo(11.5f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rawOff = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
