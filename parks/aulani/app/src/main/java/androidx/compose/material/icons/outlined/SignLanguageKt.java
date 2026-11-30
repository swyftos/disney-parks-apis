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

/* JADX INFO: compiled from: SignLanguage.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_signLanguage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SignLanguage", "Landroidx/compose/material/icons/Icons$Outlined;", "getSignLanguage", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SignLanguageKt {
    private static ImageVector _signLanguage;

    static {
    }

    public static final ImageVector getSignLanguage(Icons.Outlined r19) {
        ImageVector r0 = _signLanguage;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SignLanguage", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.49f, 13.0f);
        r12.lineToRelative(-0.93f, -1.86f);
        r12.curveToRelative(-0.37f, -0.74f, -0.07f, -1.64f, 0.67f, -2.01f);
        r12.lineTo(12.49f, 9.0f);
        r12.lineToRelative(5.73f, 5.46f);
        r12.curveToRelative(0.5f, 0.47f, 0.78f, 1.13f, 0.78f, 1.81f);
        r12.verticalLineToRelative(5.23f);
        r12.curveToRelative(0.0f, 1.38f, -1.12f, 2.5f, -2.5f, 2.5f);
        r12.horizontalLineToRelative(-11.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(4.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineTo(12.49f);
        r12.close();
        r12.moveTo(14.0f, 13.2f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-4.53f);
        r12.curveToRelative(0.0f, -0.27f, -0.11f, -0.54f, -0.31f, -0.73f);
        r12.lineTo(14.0f, 13.2f);
        r12.close();
        r12.moveTo(11.78f, 7.12f);
        r12.curveToRelative(-0.84f, 0.4f, -1.17f, 0.62f, -1.63f, 1.19f);
        r12.lineToRelative(-2.7f, -2.85f);
        r12.curveToRelative(-0.38f, -0.4f, -0.36f, -1.03f, 0.04f, -1.41f);
        r12.curveToRelative(0.4f, -0.38f, 1.03f, -0.36f, 1.41f, 0.04f);
        r12.lineTo(11.78f, 7.12f);
        r12.close();
        r12.moveTo(9.64f, 9.21f);
        r12.curveTo(9.41f, 9.76f, 9.35f, 10.45f, 9.44f, 11.0f);
        r12.horizontalLineTo(8.58f);
        r12.lineTo(6.31f, 8.61f);
        r12.curveTo(5.93f, 8.21f, 5.94f, 7.58f, 6.35f, 7.2f);
        r12.curveToRelative(0.4f, -0.38f, 1.03f, -0.36f, 1.41f, 0.04f);
        r12.lineTo(9.64f, 9.21f);
        r12.close();
        r12.moveTo(20.33f, 13.91f);
        r12.lineToRelative(0.88f, -0.83f);
        r12.curveToRelative(0.5f, -0.47f, 0.79f, -1.13f, 0.79f, -1.82f);
        r12.verticalLineTo(3.35f);
        r12.lineToRelative(-0.27f, -0.1f);
        r12.curveToRelative(-0.78f, -0.28f, -1.64f, 0.12f, -1.92f, 0.9f);
        r12.lineTo(19.1f, 6.11f);
        r12.lineToRelative(-5.5f, -5.8f);
        r12.curveToRelative(-0.38f, -0.4f, -1.01f, -0.42f, -1.41f, -0.04f);
        r12.curveToRelative(-0.4f, 0.38f, -0.42f, 1.01f, -0.04f, 1.41f);
        r12.lineToRelative(3.79f, 3.99f);
        r12.lineToRelative(-0.73f, 0.69f);
        r12.lineToRelative(-4.82f, -5.08f);
        r12.curveToRelative(-0.38f, -0.4f, -1.01f, -0.42f, -1.41f, -0.04f);
        r12.curveToRelative(-0.4f, 0.38f, -0.42f, 1.01f, -0.04f, 1.41f);
        r12.lineToRelative(3.78f, 3.98f);
        r12.lineTo(15.38f, 9.0f);
        r12.lineToRelative(1.93f, -1.87f);
        r12.lineToRelative(1.38f, 1.45f);
        r12.lineTo(20.0f, 7.34f);
        r12.verticalLineToRelative(3.7f);
        r12.curveToRelative(0.0f, 0.28f, -0.11f, 0.54f, -0.31f, 0.73f);
        r12.lineToRelative(-0.7f, 0.66f);
        r12.lineToRelative(0.61f, 0.58f);
        r12.curveTo(19.89f, 13.28f, 20.13f, 13.58f, 20.33f, 13.91f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _signLanguage = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
