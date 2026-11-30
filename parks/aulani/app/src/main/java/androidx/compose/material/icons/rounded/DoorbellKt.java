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

/* JADX INFO: compiled from: Doorbell.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_doorbell", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Doorbell", "Landroidx/compose/material/icons/Icons$Rounded;", "getDoorbell", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DoorbellKt {
    private static ImageVector _doorbell;

    static {
    }

    public static final ImageVector getDoorbell(Icons.Rounded r19) {
        ImageVector r0 = _doorbell;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Doorbell", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.8f, 3.9f);
        r12.lineToRelative(-6.0f, 4.5f);
        r12.curveTo(4.3f, 8.78f, 4.0f, 9.37f, 4.0f, 10.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.curveToRelative(0.0f, -0.63f, -0.3f, -1.22f, -0.8f, -1.6f);
        r12.lineToRelative(-6.0f, -4.5f);
        r12.curveTo(12.49f, 3.37f, 11.51f, 3.37f, 10.8f, 3.9f);
        r12.close();
        r12.moveTo(12.0f, 17.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(13.0f, 17.05f, 12.55f, 17.5f, 12.0f, 17.5f);
        r12.close();
        r12.moveTo(15.5f, 16.0f);
        r12.horizontalLineToRelative(-7.0f);
        r12.curveTo(8.22f, 16.0f, 8.0f, 15.78f, 8.0f, 15.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(8.0f, 15.22f, 8.22f, 15.0f, 8.5f, 15.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(-2.34f);
        r12.curveToRelative(0.0f, -1.54f, 0.82f, -2.82f, 2.25f, -3.16f);
        r12.verticalLineTo(9.25f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineTo(9.5f);
        r12.curveTo(14.19f, 9.84f, 15.0f, 11.12f, 15.0f, 12.66f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(0.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(16.0f, 15.78f, 15.78f, 16.0f, 15.5f, 16.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _doorbell = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
