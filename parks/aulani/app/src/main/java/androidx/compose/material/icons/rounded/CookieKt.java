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

/* JADX INFO: compiled from: Cookie.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cookie", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Cookie", "Landroidx/compose/material/icons/Icons$Rounded;", "getCookie", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CookieKt {
    private static ImageVector _cookie;

    static {
    }

    public static final ImageVector getCookie(Icons.Rounded r19) {
        ImageVector r0 = _cookie;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Cookie", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.27f, 10.9f);
        r12.curveToRelative(-1.21f, -0.33f, -2.31f, -1.46f, -2.29f, -2.89f);
        r12.curveToRelative(0.01f, -0.56f, -0.4f, -1.02f, -0.96f, -1.01f);
        r12.curveTo(15.83f, 7.03f, 14.0f, 5.22f, 14.0f, 3.02f);
        r12.curveToRelative(0.0f, -0.49f, -0.35f, -0.9f, -0.84f, -0.96f);
        r12.curveTo(6.53f, 1.22f, 2.0f, 6.81f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r12.curveToRelative(5.61f, 0.0f, 10.11f, -4.62f, 10.0f, -10.18f);
        r12.curveTo(21.99f, 11.38f, 21.69f, 11.01f, 21.27f, 10.9f);
        r12.close();
        r12.moveTo(8.5f, 15.0f);
        r12.curveTo(7.67f, 15.0f, 7.0f, 14.33f, 7.0f, 13.5f);
        r12.reflectiveCurveTo(7.67f, 12.0f, 8.5f, 12.0f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(9.33f, 15.0f, 8.5f, 15.0f);
        r12.close();
        r12.moveTo(10.5f, 10.0f);
        r12.curveTo(9.67f, 10.0f, 9.0f, 9.33f, 9.0f, 8.5f);
        r12.reflectiveCurveTo(9.67f, 7.0f, 10.5f, 7.0f);
        r12.reflectiveCurveTo(12.0f, 7.67f, 12.0f, 8.5f);
        r12.reflectiveCurveTo(11.33f, 10.0f, 10.5f, 10.0f);
        r12.close();
        r12.moveTo(15.0f, 16.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(16.0f, 15.55f, 15.55f, 16.0f, 15.0f, 16.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cookie = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
