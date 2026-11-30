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

/* JADX INFO: compiled from: StopScreenShare.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_stopScreenShare", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StopScreenShare", "Landroidx/compose/material/icons/Icons$Rounded;", "getStopScreenShare$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getStopScreenShare", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StopScreenShareKt {
    private static ImageVector _stopScreenShare;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.StopScreenShare", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.StopScreenShare", imports = {"androidx.compose.material.icons.automirrored.rounded.StopScreenShare"}))
    public static /* synthetic */ void getStopScreenShare$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getStopScreenShare(Icons.Rounded r19) {
        ImageVector r0 = _stopScreenShare;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.StopScreenShare", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 18.0f);
        r12.horizontalLineToRelative(-1.2f);
        r12.lineToRelative(1.79f, 1.79f);
        r12.curveToRelative(0.24f, -0.18f, 0.41f, -0.46f, 0.41f, -0.79f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.close();
        r12.moveTo(3.23f, 2.28f);
        r12.curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.84f, 0.86f);
        r12.reflectiveCurveToRelative(-0.66f, 0.57f, -0.66f, 1.47f);
        r12.curveTo(2.0f, 6.92f, 2.0f, 16.0f, 2.0f, 16.0f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.curveToRelative(0.0f, 1.09f, 0.88f, 1.98f, 1.97f, 1.99f);
        r12.lineTo(1.0f, 18.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(17.13f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.reflectiveCurveToRelative(0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(3.23f, 2.28f);
        r12.close();
        r12.moveTo(7.0f, 15.0f);
        r12.curveToRelative(0.31f, -1.48f, 0.94f, -2.93f, 2.08f, -4.05f);
        r12.lineToRelative(1.59f, 1.59f);
        r12.curveTo(9.13f, 12.92f, 7.96f, 13.71f, 7.0f, 15.0f);
        r12.close();
        r12.moveTo(13.0f, 9.13f);
        r12.verticalLineToRelative(-0.98f);
        r12.curveToRelative(0.0f, -0.44f, 0.52f, -0.66f, 0.84f, -0.37f);
        r12.lineTo(15.0f, 8.87f);
        r12.lineToRelative(1.61f, 1.5f);
        r12.curveToRelative(0.21f, 0.2f, 0.21f, 0.53f, 0.0f, 0.73f);
        r12.lineToRelative(-0.89f, 0.83f);
        r12.lineToRelative(5.58f, 5.58f);
        r12.curveToRelative(0.43f, -0.37f, 0.7f, -0.9f, 0.7f, -1.51f);
        r12.lineTo(22.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.09f, -0.89f, -1.98f, -1.98f, -1.98f);
        r12.lineTo(7.8f, 4.02f);
        r12.lineToRelative(5.14f, 5.13f);
        r12.curveToRelative(0.02f, -0.01f, 0.04f, -0.02f, 0.06f, -0.02f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stopScreenShare = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
