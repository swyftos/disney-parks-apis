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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RotateLeft.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_rotateLeft", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RotateLeft", "Landroidx/compose/material/icons/Icons$Outlined;", "getRotateLeft$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getRotateLeft", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RotateLeftKt {
    private static ImageVector _rotateLeft;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.RotateLeft", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.RotateLeft", imports = {"androidx.compose.material.icons.automirrored.outlined.RotateLeft"}))
    public static /* synthetic */ void getRotateLeft$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getRotateLeft(Icons.Outlined r19) {
        ImageVector r0 = _rotateLeft;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.RotateLeft", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.11f, 8.53f);
        r12.lineTo(5.7f, 7.11f);
        r12.curveTo(4.8f, 8.27f, 4.24f, 9.61f, 4.07f, 11.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(0.14f, -0.87f, 0.49f, -1.72f, 1.02f, -2.47f);
        r12.close();
        r12.moveTo(6.09f, 13.0f);
        r12.lineTo(4.07f, 13.0f);
        r12.curveToRelative(0.17f, 1.39f, 0.72f, 2.73f, 1.62f, 3.89f);
        r12.lineToRelative(1.41f, -1.42f);
        r12.curveToRelative(-0.52f, -0.75f, -0.87f, -1.59f, -1.01f, -2.47f);
        r12.close();
        r12.moveTo(7.1f, 18.32f);
        r12.curveToRelative(1.16f, 0.9f, 2.51f, 1.44f, 3.9f, 1.61f);
        r12.lineTo(11.0f, 17.9f);
        r12.curveToRelative(-0.87f, -0.15f, -1.71f, -0.49f, -2.46f, -1.03f);
        r12.lineTo(7.1f, 18.32f);
        r12.close();
        r12.moveTo(13.0f, 4.07f);
        r12.lineTo(13.0f, 1.0f);
        r12.lineTo(8.45f, 5.55f);
        r12.lineTo(13.0f, 10.0f);
        r12.lineTo(13.0f, 6.09f);
        r12.curveToRelative(2.84f, 0.48f, 5.0f, 2.94f, 5.0f, 5.91f);
        r12.reflectiveCurveToRelative(-2.16f, 5.43f, -5.0f, 5.91f);
        r12.verticalLineToRelative(2.02f);
        r12.curveToRelative(3.95f, -0.49f, 7.0f, -3.85f, 7.0f, -7.93f);
        r12.reflectiveCurveToRelative(-3.05f, -7.44f, -7.0f, -7.93f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rotateLeft = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
