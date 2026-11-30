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

/* JADX INFO: compiled from: Rtt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_rtt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Rtt", "Landroidx/compose/material/icons/Icons$Rounded;", "getRtt$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getRtt", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RttKt {
    private static ImageVector _rtt;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.Rtt", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.Rtt", imports = {"androidx.compose.material.icons.automirrored.rounded.Rtt"}))
    public static /* synthetic */ void getRtt$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getRtt(Icons.Rounded r19) {
        ImageVector r0 = _rtt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Rtt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.76f, 4.69f);
        r12.lineTo(8.15f, 8.58f);
        r12.curveToRelative(-0.12f, 0.78f, 0.48f, 1.49f, 1.28f, 1.49f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.64f, 0.0f, 1.18f, -0.46f, 1.28f, -1.09f);
        r12.lineToRelative(0.53f, -3.41f);
        r12.horizontalLineToRelative(2.58f);
        r12.lineTo(11.8f, 18.43f);
        r12.horizontalLineToRelative(-1.24f);
        r12.curveToRelative(-0.63f, 0.0f, -1.16f, 0.46f, -1.26f, 1.08f);
        r12.lineToRelative(0.0f, 0.01f);
        r12.curveTo(9.17f, 20.3f, 9.77f, 21.0f, 10.56f, 21.0f);
        r12.horizontalLineToRelative(4.67f);
        r12.curveToRelative(0.63f, 0.0f, 1.17f, -0.46f, 1.26f, -1.08f);
        r12.lineToRelative(0.0f, -0.01f);
        r12.curveToRelative(0.12f, -0.78f, -0.48f, -1.48f, -1.26f, -1.48f);
        r12.horizontalLineToRelative(-0.86f);
        r12.lineToRelative(2.0f, -12.86f);
        r12.horizontalLineToRelative(2.58f);
        r12.lineToRelative(-0.47f, 3.01f);
        r12.curveToRelative(-0.12f, 0.78f, 0.48f, 1.49f, 1.28f, 1.49f);
        r12.horizontalLineToRelative(0.03f);
        r12.curveToRelative(0.64f, 0.0f, 1.18f, -0.46f, 1.28f, -1.09f);
        r12.lineToRelative(0.57f, -3.67f);
        r12.curveTo(21.83f, 4.09f, 20.89f, 3.0f, 19.66f, 3.0f);
        r12.horizontalLineToRelative(-8.92f);
        r12.curveTo(9.76f, 3.0f, 8.92f, 3.72f, 8.76f, 4.69f);
        r12.close();
        r12.moveTo(8.0f, 5.0f);
        r12.horizontalLineTo(4.86f);
        r12.curveTo(4.36f, 5.0f, 3.94f, 5.36f, 3.87f, 5.85f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(3.77f, 6.45f, 4.24f, 7.0f, 4.86f, 7.0f);
        r12.horizontalLineToRelative(2.83f);
        r12.lineTo(8.0f, 5.0f);
        r12.close();
        r12.moveTo(7.39f, 9.0f);
        r12.horizontalLineTo(4.25f);
        r12.curveTo(3.75f, 9.0f, 3.33f, 9.36f, 3.26f, 9.85f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(3.16f, 10.45f, 3.63f, 11.0f, 4.25f, 11.0f);
        r12.horizontalLineToRelative(2.83f);
        r12.lineTo(7.39f, 9.0f);
        r12.close();
        r12.moveTo(8.31f, 17.0f);
        r12.horizontalLineTo(3.17f);
        r12.curveToRelative(-0.49f, 0.0f, -0.91f, 0.36f, -0.99f, 0.85f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(2.08f, 18.45f, 2.55f, 19.0f, 3.17f, 19.0f);
        r12.horizontalLineTo(8.0f);
        r12.lineTo(8.31f, 17.0f);
        r12.close();
        r12.moveTo(8.93f, 13.0f);
        r12.horizontalLineTo(3.79f);
        r12.curveToRelative(-0.49f, 0.0f, -0.91f, 0.36f, -0.99f, 0.85f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(2.7f, 14.45f, 3.17f, 15.0f, 3.79f, 15.0f);
        r12.horizontalLineToRelative(4.84f);
        r12.lineTo(8.93f, 13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rtt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
