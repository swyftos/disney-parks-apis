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

/* JADX INFO: compiled from: Handyman.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_handyman", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Handyman", "Landroidx/compose/material/icons/Icons$Outlined;", "getHandyman", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HandymanKt {
    private static ImageVector _handyman;

    static {
    }

    public static final ImageVector getHandyman(Icons.Outlined r19) {
        ImageVector r0 = _handyman;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Handyman", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.67f, 18.17f);
        r12.lineToRelative(-5.3f, -5.3f);
        r12.horizontalLineToRelative(-0.99f);
        r12.lineToRelative(-2.54f, 2.54f);
        r12.verticalLineToRelative(0.99f);
        r12.lineToRelative(5.3f, 5.3f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(2.12f, -2.12f);
        r12.curveTo(22.06f, 19.2f, 22.06f, 18.56f, 21.67f, 18.17f);
        r12.close();
        r12.moveTo(18.84f, 19.59f);
        r12.lineToRelative(-4.24f, -4.24f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineToRelative(4.24f, 4.24f);
        r12.lineTo(18.84f, 19.59f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.34f, 10.19f);
        r15.lineToRelative(1.41f, -1.41f);
        r15.lineToRelative(2.12f, 2.12f);
        r15.curveToRelative(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
        r15.lineToRelative(-3.54f, -3.54f);
        r15.lineToRelative(-1.41f, 1.41f);
        r15.verticalLineTo(1.71f);
        r15.lineTo(15.22f, 1.0f);
        r15.lineToRelative(-3.54f, 3.54f);
        r15.lineToRelative(0.71f, 0.71f);
        r15.horizontalLineToRelative(2.83f);
        r15.lineToRelative(-1.41f, 1.41f);
        r15.lineToRelative(1.06f, 1.06f);
        r15.lineToRelative(-2.89f, 2.89f);
        r15.lineTo(7.85f, 6.48f);
        r15.verticalLineTo(5.06f);
        r15.lineTo(4.83f, 2.04f);
        r15.lineTo(2.0f, 4.87f);
        r15.lineToRelative(3.03f, 3.03f);
        r15.horizontalLineToRelative(1.41f);
        r15.lineToRelative(4.13f, 4.13f);
        r15.lineToRelative(-0.85f, 0.85f);
        r15.horizontalLineTo(7.6f);
        r15.lineToRelative(-5.3f, 5.3f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(2.12f, 2.12f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(5.3f, -5.3f);
        r15.verticalLineToRelative(-2.12f);
        r15.lineToRelative(5.15f, -5.15f);
        r15.lineTo(17.34f, 10.19f);
        r15.close();
        r15.moveTo(9.36f, 15.34f);
        r15.lineToRelative(-4.24f, 4.24f);
        r15.lineToRelative(-0.71f, -0.71f);
        r15.lineToRelative(4.24f, -4.24f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.lineTo(9.36f, 15.34f);
        r15.lineTo(9.36f, 15.34f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _handyman = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
