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

/* JADX INFO: compiled from: CrueltyFree.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_crueltyFree", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CrueltyFree", "Landroidx/compose/material/icons/Icons$Rounded;", "getCrueltyFree", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CrueltyFreeKt {
    private static ImageVector _crueltyFree;

    static {
    }

    public static final ImageVector getCrueltyFree(Icons.Rounded r19) {
        ImageVector r0 = _crueltyFree;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CrueltyFree", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.84f, 14.52f);
        r12.curveToRelative(-0.26f, -0.19f, -0.62f, -0.63f, -0.79f, -0.84f);
        r12.curveTo(17.24f, 12.01f, 19.0f, 8.87f, 19.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.95f, -0.74f, -3.0f, -2.0f, -3.0f);
        r12.curveToRelative(-1.54f, 0.0f, -3.96f, 2.06f, -5.0f, 5.97f);
        r12.curveTo(10.96f, 4.06f, 8.54f, 2.0f, 7.0f, 2.0f);
        r12.curveTo(5.74f, 2.0f, 5.0f, 3.05f, 5.0f, 5.0f);
        r12.curveToRelative(0.0f, 3.87f, 1.76f, 7.01f, 2.95f, 8.68f);
        r12.curveToRelative(-0.17f, 0.21f, -0.53f, 0.65f, -0.79f, 0.84f);
        r12.curveToRelative(-0.5f, 0.41f, -1.66f, 1.37f, -1.66f, 2.98f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(1.55f, 0.0f, 2.5f, -0.56f, 2.5f, -0.56f);
        r12.reflectiveCurveToRelative(0.95f, 0.56f, 2.5f, 0.56f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveTo(18.5f, 15.89f, 17.34f, 14.93f, 16.84f, 14.52f);
        r12.close();
        r12.moveTo(9.35f, 12.2f);
        r12.curveTo(8.34f, 10.7f, 7.0f, 8.12f, 7.0f, 5.0f);
        r12.curveToRelative(0.0f, -0.49f, 0.06f, -0.8f, 0.12f, -0.97f);
        r12.curveToRelative(0.94f, 0.31f, 3.24f, 2.71f, 3.38f, 7.64f);
        r12.curveTo(10.03f, 11.79f, 9.66f, 11.97f, 9.35f, 12.2f);
        r12.close();
        r12.moveTo(10.5f, 16.75f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.34f, -0.5f, -0.75f);
        r12.curveToRelative(0.0f, -0.41f, 0.22f, -0.75f, 0.5f, -0.75f);
        r12.reflectiveCurveTo(11.0f, 15.59f, 11.0f, 16.0f);
        r12.curveTo(11.0f, 16.41f, 10.78f, 16.75f, 10.5f, 16.75f);
        r12.close();
        r12.moveTo(12.0f, 19.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.72f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.45f, -0.5f, 1.0f, -0.5f);
        r12.reflectiveCurveToRelative(1.0f, 0.22f, 1.0f, 0.5f);
        r12.curveTo(13.0f, 18.78f, 12.55f, 19.5f, 12.0f, 19.5f);
        r12.close();
        r12.moveTo(13.5f, 16.75f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.34f, -0.5f, -0.75f);
        r12.curveToRelative(0.0f, -0.41f, 0.22f, -0.75f, 0.5f, -0.75f);
        r12.reflectiveCurveTo(14.0f, 15.59f, 14.0f, 16.0f);
        r12.curveTo(14.0f, 16.41f, 13.78f, 16.75f, 13.5f, 16.75f);
        r12.close();
        r12.moveTo(13.5f, 11.67f);
        r12.curveToRelative(0.14f, -4.93f, 2.44f, -7.33f, 3.38f, -7.64f);
        r12.curveTo(16.94f, 4.2f, 17.0f, 4.51f, 17.0f, 5.0f);
        r12.curveToRelative(0.0f, 3.12f, -1.34f, 5.7f, -2.35f, 7.2f);
        r12.curveTo(14.34f, 11.97f, 13.97f, 11.79f, 13.5f, 11.67f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _crueltyFree = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
