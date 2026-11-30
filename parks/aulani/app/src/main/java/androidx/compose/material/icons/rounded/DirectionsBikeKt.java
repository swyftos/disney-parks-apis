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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DirectionsBike.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_directionsBike", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DirectionsBike", "Landroidx/compose/material/icons/Icons$Rounded;", "getDirectionsBike$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getDirectionsBike", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DirectionsBikeKt {
    private static ImageVector _directionsBike;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.DirectionsBike", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.DirectionsBike", imports = {"androidx.compose.material.icons.automirrored.rounded.DirectionsBike"}))
    public static /* synthetic */ void getDirectionsBike$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getDirectionsBike(Icons.Rounded r19) {
        ImageVector r0 = _directionsBike;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DirectionsBike", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.5f, 5.5f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.close();
        r12.moveTo(5.0f, 12.0f);
        r12.curveToRelative(-2.8f, 0.0f, -5.0f, 2.2f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.2f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.2f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(-2.2f, -5.0f, -5.0f, -5.0f);
        r12.close();
        r12.moveTo(5.0f, 20.5f);
        r12.curveToRelative(-1.9f, 0.0f, -3.5f, -1.6f, -3.5f, -3.5f);
        r12.reflectiveCurveToRelative(1.6f, -3.5f, 3.5f, -3.5f);
        r12.reflectiveCurveToRelative(3.5f, 1.6f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(-1.6f, 3.5f, -3.5f, 3.5f);
        r12.close();
        r12.moveTo(10.8f, 10.5f);
        r12.lineToRelative(2.4f, -2.4f);
        r12.lineToRelative(0.8f, 0.8f);
        r12.curveToRelative(1.06f, 1.06f, 2.38f, 1.78f, 3.96f, 2.02f);
        r12.curveToRelative(0.6f, 0.09f, 1.14f, -0.39f, 1.14f, -1.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.37f, -0.91f, -0.85f, -0.99f);
        r12.curveToRelative(-1.11f, -0.18f, -2.02f, -0.71f, -2.75f, -1.43f);
        r12.lineToRelative(-1.9f, -1.9f);
        r12.curveToRelative(-0.5f, -0.4f, -1.0f, -0.6f, -1.6f, -0.6f);
        r12.reflectiveCurveToRelative(-1.1f, 0.2f, -1.4f, 0.6f);
        r12.lineTo(7.8f, 8.4f);
        r12.curveToRelative(-0.4f, 0.4f, -0.6f, 0.9f, -0.6f, 1.4f);
        r12.curveToRelative(0.0f, 0.6f, 0.2f, 1.1f, 0.6f, 1.4f);
        r12.lineTo(11.0f, 14.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-4.4f);
        r12.curveToRelative(0.0f, -0.52f, -0.2f, -1.01f, -0.55f, -1.38f);
        r12.lineTo(10.8f, 10.5f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.curveToRelative(-2.8f, 0.0f, -5.0f, 2.2f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.2f, 5.0f, 5.0f, 5.0f);
        r12.reflectiveCurveToRelative(5.0f, -2.2f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(-2.2f, -5.0f, -5.0f, -5.0f);
        r12.close();
        r12.moveTo(19.0f, 20.5f);
        r12.curveToRelative(-1.9f, 0.0f, -3.5f, -1.6f, -3.5f, -3.5f);
        r12.reflectiveCurveToRelative(1.6f, -3.5f, 3.5f, -3.5f);
        r12.reflectiveCurveToRelative(3.5f, 1.6f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(-1.6f, 3.5f, -3.5f, 3.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _directionsBike = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
