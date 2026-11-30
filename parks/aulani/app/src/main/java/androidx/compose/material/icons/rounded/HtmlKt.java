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

/* JADX INFO: compiled from: Html.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_html", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Html", "Landroidx/compose/material/icons/Icons$Rounded;", "getHtml", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HtmlKt {
    private static ImageVector _html;

    static {
    }

    public static final ImageVector getHtml(Icons.Rounded r19) {
        ImageVector r0 = _html;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Html", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 15.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(20.0f, 9.34f, 20.34f, 9.0f, 20.75f, 9.0f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(3.75f);
        r12.horizontalLineToRelative(1.75f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(16.0f, 10.49f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(3.76f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(10.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.25f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(10.5f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(2.75f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(16.0f, 13.66f, 16.0f, 13.25f);
        r12.verticalLineTo(10.49f);
        r12.close();
        r12.moveTo(5.0f, 9.75f);
        r12.curveTo(5.0f, 9.34f, 4.66f, 9.0f, 4.25f, 9.0f);
        r12.reflectiveCurveTo(3.5f, 9.34f, 3.5f, 9.75f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(1.5f, 9.34f, 1.16f, 9.0f, 0.75f, 9.0f);
        r12.reflectiveCurveTo(0.0f, 9.34f, 0.0f, 9.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveTo(0.0f, 14.66f, 0.34f, 15.0f, 0.75f, 15.0f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(12.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.75f);
        r12.curveTo(3.5f, 14.66f, 3.84f, 15.0f, 4.25f, 15.0f);
        r12.reflectiveCurveTo(5.0f, 14.66f, 5.0f, 14.25f);
        r12.verticalLineTo(9.75f);
        r12.close();
        r12.moveTo(10.25f, 10.5f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r12.curveTo(11.0f, 9.34f, 10.66f, 9.0f, 10.25f, 9.0f);
        r12.horizontalLineToRelative(-3.5f);
        r12.curveTo(6.34f, 9.0f, 6.0f, 9.34f, 6.0f, 9.75f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(3.75f);
        r12.curveTo(7.75f, 14.66f, 8.09f, 15.0f, 8.5f, 15.0f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(10.5f);
        r12.horizontalLineTo(10.25f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _html = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
