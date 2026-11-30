package androidx.compose.material.icons.sharp;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_signLanguage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SignLanguage", "Landroidx/compose/material/icons/Icons$Sharp;", "getSignLanguage", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SignLanguageKt {
    private static ImageVector _signLanguage;

    static {
    }

    public static final ImageVector getSignLanguage(Icons.Sharp r19) {
        ImageVector r0 = _signLanguage;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SignLanguage", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.49f, 13.0f);
        r12.lineToRelative(-1.39f, -2.7f);
        r12.lineTo(12.49f, 9.0f);
        r12.lineTo(19.0f, 15.2f);
        r12.verticalLineTo(24.0f);
        r12.horizontalLineTo(4.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(3.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(12.49f);
        r12.close();
        r12.moveTo(11.78f, 7.12f);
        r12.curveToRelative(-0.84f, 0.4f, -1.17f, 0.62f, -1.63f, 1.19f);
        r12.lineTo(6.76f, 4.74f);
        r12.lineToRelative(1.45f, -1.38f);
        r12.lineTo(11.78f, 7.12f);
        r12.close();
        r12.moveTo(9.64f, 9.21f);
        r12.curveTo(9.41f, 9.76f, 9.35f, 10.45f, 9.44f, 11.0f);
        r12.horizontalLineTo(8.58f);
        r12.lineTo(5.62f, 7.89f);
        r12.lineToRelative(1.45f, -1.38f);
        r12.lineTo(9.64f, 9.21f);
        r12.close();
        r12.moveTo(21.98f, 12.34f);
        r12.lineTo(22.0f, 3.35f);
        r12.lineToRelative(-1.9f, -0.1f);
        r12.lineToRelative(-1.0f, 2.86f);
        r12.lineTo(13.3f, 0.0f);
        r12.lineToRelative(-1.45f, 1.38f);
        r12.lineToRelative(4.09f, 4.3f);
        r12.lineToRelative(-0.73f, 0.69f);
        r12.lineTo(9.74f, 0.64f);
        r12.lineTo(8.3f, 2.0f);
        r12.lineToRelative(3.36f, 3.53f);
        r12.lineToRelative(1.06f, 1.11f);
        r12.lineToRelative(2.65f, 2.33f);
        r12.lineToRelative(5.08f, 4.83f);
        r12.lineTo(21.98f, 12.34f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _signLanguage = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
