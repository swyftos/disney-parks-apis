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

/* JADX INFO: compiled from: Token.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_token", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Token", "Landroidx/compose/material/icons/Icons$Outlined;", "getToken", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TokenKt {
    private static ImageVector _token;

    static {
    }

    public static final ImageVector getToken(Icons.Outlined r19) {
        ImageVector r0 = _token;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Token", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 7.0f);
        r12.lineToRelative(-9.0f, -5.0f);
        r12.lineTo(3.0f, 7.0f);
        r12.verticalLineToRelative(10.0f);
        r12.lineToRelative(9.0f, 5.0f);
        r12.lineToRelative(9.0f, -5.0f);
        r12.lineTo(21.0f, 7.0f);
        r12.close();
        r12.moveTo(12.0f, 4.29f);
        r12.lineToRelative(5.91f, 3.28f);
        r12.lineTo(14.9f, 9.24f);
        r12.curveTo(14.17f, 8.48f, 13.14f, 8.0f, 12.0f, 8.0f);
        r12.reflectiveCurveTo(9.83f, 8.48f, 9.1f, 9.24f);
        r12.lineTo(6.09f, 7.57f);
        r12.lineTo(12.0f, 4.29f);
        r12.close();
        r12.moveTo(11.0f, 19.16f);
        r12.lineToRelative(-6.0f, -3.33f);
        r12.verticalLineTo(9.26f);
        r12.lineToRelative(3.13f, 1.74f);
        r12.curveTo(8.04f, 11.31f, 8.0f, 11.65f, 8.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.86f, 1.27f, 3.43f, 3.0f, 3.87f);
        r12.verticalLineTo(19.16f);
        r12.close();
        r12.moveTo(10.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(10.0f, 13.1f, 10.0f, 12.0f);
        r12.close();
        r12.moveTo(13.0f, 19.16f);
        r12.verticalLineToRelative(-3.28f);
        r12.curveToRelative(1.73f, -0.44f, 3.0f, -2.01f, 3.0f, -3.87f);
        r12.curveToRelative(0.0f, -0.35f, -0.04f, -0.69f, -0.13f, -1.01f);
        r12.lineTo(19.0f, 9.26f);
        r12.lineToRelative(0.0f, 6.57f);
        r12.lineTo(13.0f, 19.16f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _token = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
