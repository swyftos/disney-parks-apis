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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalPolice.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_localPolice", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocalPolice", "Landroidx/compose/material/icons/Icons$Outlined;", "getLocalPolice", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocalPoliceKt {
    private static ImageVector _localPolice;

    static {
    }

    public static final ImageVector getLocalPolice(Icons.Outlined r19) {
        ImageVector r0 = _localPolice;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LocalPolice", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.5f, 12.59f);
        r12.lineToRelative(0.9f, 3.88f);
        r12.lineTo(12.0f, 14.42f);
        r12.lineToRelative(-3.4f, 2.05f);
        r12.lineToRelative(0.9f, -3.87f);
        r12.lineToRelative(-3.0f, -2.59f);
        r12.lineToRelative(3.96f, -0.34f);
        r12.lineTo(12.0f, 6.02f);
        r12.lineToRelative(1.54f, 3.64f);
        r12.lineTo(17.5f, 10.0f);
        r12.lineTo(14.5f, 12.59f);
        r12.close();
        r12.moveTo(12.0f, 3.19f);
        r12.lineToRelative(7.0f, 3.11f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, 4.52f, -2.98f, 8.69f, -7.0f, 9.93f);
        r12.curveTo(7.98f, 19.69f, 5.0f, 15.52f, 5.0f, 11.0f);
        r12.verticalLineTo(6.3f);
        r12.lineTo(12.0f, 3.19f);
        r12.moveTo(12.0f, 1.0f);
        r12.lineTo(3.0f, 5.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        r12.curveToRelative(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        r12.verticalLineTo(5.0f);
        r12.lineTo(12.0f, 1.0f);
        r12.lineTo(12.0f, 1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _localPolice = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
