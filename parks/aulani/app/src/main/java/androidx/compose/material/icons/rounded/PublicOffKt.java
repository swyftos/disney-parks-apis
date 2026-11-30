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

/* JADX INFO: compiled from: PublicOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_publicOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PublicOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getPublicOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PublicOffKt {
    private static ImageVector _publicOff;

    static {
    }

    public static final ImageVector getPublicOff(Icons.Rounded r19) {
        ImageVector r0 = _publicOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PublicOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 8.17f);
        r12.lineTo(6.49f, 3.66f);
        r12.curveTo(8.07f, 2.61f, 9.96f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.curveToRelative(0.0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f);
        r12.lineToRelative(-1.46f, -1.46f);
        r12.curveTo(19.59f, 14.87f, 20.0f, 13.48f, 20.0f, 12.0f);
        r12.curveToRelative(0.0f, -3.35f, -2.07f, -6.22f, -5.0f, -7.41f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(8.17f);
        r12.close();
        r12.moveTo(20.49f, 21.9f);
        r12.lineTo(20.49f, 21.9f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-1.56f, -1.56f);
        r12.curveToRelative(-2.07f, 1.37f, -4.68f, 2.0f, -7.45f, 1.48f);
        r12.curveToRelative(-3.95f, -0.75f, -7.13f, -3.92f, -7.88f, -7.88f);
        r12.curveToRelative(-0.52f, -2.77f, 0.1f, -5.38f, 1.48f, -7.45f);
        r12.lineTo(2.1f, 4.93f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(16.97f, 16.97f);
        r12.curveTo(20.88f, 20.88f, 20.88f, 21.51f, 20.49f, 21.9f);
        r12.close();
        r12.moveTo(11.0f, 18.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.lineToRelative(-4.79f, -4.79f);
        r12.curveTo(4.08f, 10.79f, 4.0f, 11.38f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, 4.08f, 3.05f, 7.44f, 7.0f, 7.93f);
        r12.verticalLineTo(18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _publicOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
