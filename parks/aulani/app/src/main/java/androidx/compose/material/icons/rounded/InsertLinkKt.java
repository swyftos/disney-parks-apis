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

/* JADX INFO: compiled from: InsertLink.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_insertLink", "Landroidx/compose/ui/graphics/vector/ImageVector;", "InsertLink", "Landroidx/compose/material/icons/Icons$Rounded;", "getInsertLink", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InsertLinkKt {
    private static ImageVector _insertLink;

    static {
    }

    public static final ImageVector getInsertLink(Icons.Rounded r19) {
        ImageVector r0 = _insertLink;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.InsertLink", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.96f, 11.38f);
        r12.curveTo(4.24f, 9.91f, 5.62f, 8.9f, 7.12f, 8.9f);
        r12.horizontalLineToRelative(2.93f);
        r12.curveToRelative(0.52f, 0.0f, 0.95f, -0.43f, 0.95f, -0.95f);
        r12.reflectiveCurveTo(10.57f, 7.0f, 10.05f, 7.0f);
        r12.lineTo(7.22f, 7.0f);
        r12.curveToRelative(-2.61f, 0.0f, -4.94f, 1.91f, -5.19f, 4.51f);
        r12.curveTo(1.74f, 14.49f, 4.08f, 17.0f, 7.0f, 17.0f);
        r12.horizontalLineToRelative(3.05f);
        r12.curveToRelative(0.52f, 0.0f, 0.95f, -0.43f, 0.95f, -0.95f);
        r12.reflectiveCurveToRelative(-0.43f, -0.95f, -0.95f, -0.95f);
        r12.lineTo(7.0f, 15.1f);
        r12.curveToRelative(-1.91f, 0.0f, -3.42f, -1.74f, -3.04f, -3.72f);
        r12.close();
        r12.moveTo(9.0f, 13.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-0.45f, -1.0f, -1.0f, -1.0f);
        r12.lineTo(9.0f, 11.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.close();
        r12.moveTo(16.78f, 7.0f);
        r12.horizontalLineToRelative(-2.83f);
        r12.curveToRelative(-0.52f, 0.0f, -0.95f, 0.43f, -0.95f, 0.95f);
        r12.reflectiveCurveToRelative(0.43f, 0.95f, 0.95f, 0.95f);
        r12.horizontalLineToRelative(2.93f);
        r12.curveToRelative(1.5f, 0.0f, 2.88f, 1.01f, 3.16f, 2.48f);
        r12.curveToRelative(0.38f, 1.98f, -1.13f, 3.72f, -3.04f, 3.72f);
        r12.horizontalLineToRelative(-3.05f);
        r12.curveToRelative(-0.52f, 0.0f, -0.95f, 0.43f, -0.95f, 0.95f);
        r12.reflectiveCurveToRelative(0.43f, 0.95f, 0.95f, 0.95f);
        r12.lineTo(17.0f, 17.0f);
        r12.curveToRelative(2.92f, 0.0f, 5.26f, -2.51f, 4.98f, -5.49f);
        r12.curveToRelative(-0.25f, -2.6f, -2.59f, -4.51f, -5.2f, -4.51f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _insertLink = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
