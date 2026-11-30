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

/* JADX INFO: compiled from: Password.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_password", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Password", "Landroidx/compose/material/icons/Icons$Rounded;", "getPassword", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PasswordKt {
    private static ImageVector _password;

    static {
    }

    public static final ImageVector getPassword(Icons.Rounded r19) {
        ImageVector r0 = _password;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Password", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 17.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(2.0f, 17.45f, 2.45f, 17.0f, 3.0f, 17.0f);
        r12.close();
        r12.moveTo(2.5f, 12.57f);
        r12.curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f);
        r12.lineTo(4.0f, 11.47f);
        r12.lineToRelative(0.48f, 0.83f);
        r12.curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f);
        r12.lineTo(5.3f, 10.72f);
        r12.horizontalLineToRelative(0.95f);
        r12.curveTo(6.66f, 10.72f, 7.0f, 10.38f, 7.0f, 9.97f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.horizontalLineTo(5.3f);
        r12.lineTo(5.77f, 8.4f);
        r12.curveTo(5.98f, 8.04f, 5.86f, 7.58f, 5.5f, 7.37f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(5.14f, 7.17f, 4.68f, 7.29f, 4.47f, 7.65f);
        r12.lineTo(4.0f, 8.47f);
        r12.lineTo(3.53f, 7.65f);
        r12.curveTo(3.32f, 7.29f, 2.86f, 7.17f, 2.5f, 7.37f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(2.14f, 7.58f, 2.02f, 8.04f, 2.23f, 8.4f);
        r12.lineTo(2.7f, 9.22f);
        r12.horizontalLineTo(1.75f);
        r12.curveTo(1.34f, 9.22f, 1.0f, 9.56f, 1.0f, 9.97f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.horizontalLineTo(2.7f);
        r12.lineToRelative(-0.48f, 0.83f);
        r12.curveTo(2.02f, 11.91f, 2.14f, 12.37f, 2.5f, 12.57f);
        r12.lineTo(2.5f, 12.57f);
        r12.close();
        r12.moveTo(10.5f, 12.57f);
        r12.lineTo(10.5f, 12.57f);
        r12.curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f);
        r12.lineTo(12.0f, 11.47f);
        r12.lineToRelative(0.48f, 0.83f);
        r12.curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f);
        r12.lineToRelative(-0.48f, -0.83f);
        r12.horizontalLineToRelative(0.95f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.horizontalLineTo(13.3f);
        r12.lineToRelative(0.47f, -0.82f);
        r12.curveToRelative(0.21f, -0.36f, 0.08f, -0.82f, -0.27f, -1.03f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.36f, -0.21f, -0.82f, -0.08f, -1.02f, 0.27f);
        r12.lineTo(12.0f, 8.47f);
        r12.lineToRelative(-0.47f, -0.82f);
        r12.curveToRelative(-0.21f, -0.36f, -0.67f, -0.48f, -1.02f, -0.27f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.36f, 0.21f, -0.48f, 0.67f, -0.27f, 1.03f);
        r12.lineToRelative(0.47f, 0.82f);
        r12.horizontalLineTo(9.75f);
        r12.curveTo(9.34f, 9.22f, 9.0f, 9.56f, 9.0f, 9.97f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.horizontalLineToRelative(0.95f);
        r12.lineToRelative(-0.48f, 0.83f);
        r12.curveTo(10.02f, 11.91f, 10.14f, 12.37f, 10.5f, 12.57f);
        r12.close();
        r12.moveTo(23.0f, 9.97f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.horizontalLineTo(21.3f);
        r12.lineToRelative(0.47f, -0.82f);
        r12.curveToRelative(0.21f, -0.36f, 0.08f, -0.82f, -0.27f, -1.03f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.36f, -0.21f, -0.82f, -0.08f, -1.02f, 0.27f);
        r12.lineTo(20.0f, 8.47f);
        r12.lineToRelative(-0.47f, -0.82f);
        r12.curveToRelative(-0.21f, -0.36f, -0.67f, -0.48f, -1.02f, -0.27f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.36f, 0.21f, -0.48f, 0.67f, -0.27f, 1.03f);
        r12.lineToRelative(0.47f, 0.82f);
        r12.horizontalLineToRelative(-0.95f);
        r12.curveTo(17.34f, 9.22f, 17.0f, 9.56f, 17.0f, 9.97f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.horizontalLineToRelative(0.95f);
        r12.lineToRelative(-0.48f, 0.83f);
        r12.curveToRelative(-0.21f, 0.36f, -0.08f, 0.82f, 0.28f, 1.02f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.36f, 0.21f, 0.82f, 0.08f, 1.03f, -0.28f);
        r12.lineTo(20.0f, 11.47f);
        r12.lineToRelative(0.48f, 0.83f);
        r12.curveToRelative(0.21f, 0.36f, 0.67f, 0.48f, 1.03f, 0.28f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.36f, -0.21f, 0.48f, -0.66f, 0.28f, -1.02f);
        r12.lineToRelative(-0.48f, -0.83f);
        r12.horizontalLineToRelative(0.95f);
        r12.curveTo(22.66f, 10.72f, 23.0f, 10.38f, 23.0f, 9.97f);
        r12.lineTo(23.0f, 9.97f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _password = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
