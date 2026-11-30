package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: Handyman.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_handyman", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Handyman", "Landroidx/compose/material/icons/Icons$Rounded;", "getHandyman", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HandymanKt {
    private static ImageVector _handyman;

    static {
    }

    public static final ImageVector getHandyman(Icons.Rounded r19) {
        ImageVector r0 = _handyman;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Handyman", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.67f, 18.17f);
        r12.lineToRelative(-4.72f, -4.72f);
        r12.curveToRelative(-0.48f, -0.48f, -0.99f, -0.59f, -1.58f, -0.59f);
        r12.lineToRelative(-2.54f, 2.54f);
        r12.curveToRelative(0.0f, 0.59f, 0.11f, 1.11f, 0.59f, 1.58f);
        r12.lineToRelative(4.72f, 4.72f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(2.12f, -2.12f);
        r12.curveTo(22.06f, 19.2f, 22.06f, 18.56f, 21.67f, 18.17f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(16.63f, 9.49f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(0.71f, -0.71f);
        r15.lineToRelative(2.12f, 2.12f);
        r15.curveToRelative(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
        r15.lineToRelative(-2.83f, -2.83f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.lineToRelative(-0.71f, 0.71f);
        r15.verticalLineTo(2.0f);
        r15.curveToRelative(0.0f, -0.62f, -0.76f, -0.95f, -1.21f, -0.5f);
        r15.lineToRelative(-2.54f, 2.54f);
        r15.curveToRelative(-0.45f, 0.45f, -0.12f, 1.21f, 0.5f, 1.21f);
        r15.horizontalLineToRelative(2.54f);
        r15.lineToRelative(-0.71f, 0.71f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(0.35f, 0.35f);
        r15.lineToRelative(-2.89f, 2.89f);
        r15.lineTo(7.85f, 6.48f);
        r15.verticalLineToRelative(-1.0f);
        r15.curveToRelative(0.0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f);
        r15.lineTo(5.54f, 2.74f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.lineTo(2.71f, 4.16f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineTo(4.73f, 7.6f);
        r15.curveToRelative(0.19f, 0.19f, 0.44f, 0.29f, 0.71f, 0.29f);
        r15.horizontalLineToRelative(1.0f);
        r15.lineToRelative(4.13f, 4.13f);
        r15.lineToRelative(-0.85f, 0.85f);
        r15.horizontalLineTo(8.42f);
        r15.curveToRelative(-0.53f, 0.0f, -1.04f, 0.21f, -1.41f, 0.59f);
        r15.lineToRelative(-4.72f, 4.72f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(2.12f, 2.12f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(4.72f, -4.72f);
        r15.curveToRelative(0.38f, -0.38f, 0.59f, -0.88f, 0.59f, -1.41f);
        r15.verticalLineToRelative(-1.29f);
        r15.lineToRelative(5.15f, -5.15f);
        r15.lineTo(16.63f, 9.49f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _handyman = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
