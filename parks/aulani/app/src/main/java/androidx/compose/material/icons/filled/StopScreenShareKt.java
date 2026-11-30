package androidx.compose.material.icons.filled;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_stopScreenShare", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StopScreenShare", "Landroidx/compose/material/icons/Icons$Filled;", "getStopScreenShare$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getStopScreenShare", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StopScreenShareKt {
    private static ImageVector _stopScreenShare;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.StopScreenShare", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.StopScreenShare", imports = {"androidx.compose.material.icons.automirrored.filled.StopScreenShare"}))
    public static /* synthetic */ void getStopScreenShare$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getStopScreenShare(Icons.Filled r19) {
        ImageVector r0 = _stopScreenShare;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.StopScreenShare", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.22f, 18.02f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(24.0f, 20.02f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.78f);
        r12.close();
        r12.moveTo(21.99f, 16.02f);
        r12.lineToRelative(0.01f, -10.0f);
        r12.curveToRelative(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.lineTo(7.22f, 4.02f);
        r12.lineToRelative(5.23f, 5.23f);
        r12.curveToRelative(0.18f, -0.04f, 0.36f, -0.07f, 0.55f, -0.1f);
        r12.lineTo(13.0f, 7.02f);
        r12.lineToRelative(4.0f, 3.73f);
        r12.lineToRelative(-1.58f, 1.47f);
        r12.lineToRelative(5.54f, 5.54f);
        r12.curveToRelative(0.61f, -0.33f, 1.03f, -0.99f, 1.03f, -1.74f);
        r12.close();
        r12.moveTo(2.39f, 1.73f);
        r12.lineTo(1.11f, 3.0f);
        r12.lineToRelative(1.54f, 1.54f);
        r12.curveToRelative(-0.4f, 0.36f, -0.65f, 0.89f, -0.65f, 1.48f);
        r12.verticalLineToRelative(10.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        r12.lineTo(0.0f, 18.02f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(18.13f);
        r12.lineToRelative(2.71f, 2.71f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.lineTo(2.39f, 1.73f);
        r12.close();
        r12.moveTo(7.0f, 15.02f);
        r12.curveToRelative(0.31f, -1.48f, 0.92f, -2.95f, 2.07f, -4.06f);
        r12.lineToRelative(1.59f, 1.59f);
        r12.curveToRelative(-1.54f, 0.38f, -2.7f, 1.18f, -3.66f, 2.47f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stopScreenShare = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
