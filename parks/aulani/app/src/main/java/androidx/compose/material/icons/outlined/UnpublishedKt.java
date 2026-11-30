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

/* JADX INFO: compiled from: Unpublished.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_unpublished", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Unpublished", "Landroidx/compose/material/icons/Icons$Outlined;", "getUnpublished", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UnpublishedKt {
    private static ImageVector _unpublished;

    static {
    }

    public static final ImageVector getUnpublished(Icons.Outlined r19) {
        ImageVector r0 = _unpublished;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Unpublished", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.94f, 5.12f);
        r12.lineTo(6.49f, 3.66f);
        r12.curveTo(8.07f, 2.61f, 9.96f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.curveToRelative(0.0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f);
        r12.lineToRelative(-1.46f, -1.46f);
        r12.curveTo(19.59f, 14.86f, 20.0f, 13.48f, 20.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.41f, -3.59f, -8.0f, -8.0f, -8.0f);
        r12.curveTo(10.52f, 4.0f, 9.14f, 4.41f, 7.94f, 5.12f);
        r12.close();
        r12.moveTo(17.66f, 9.53f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(-2.65f, 2.65f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineTo(17.66f, 9.53f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineToRelative(-2.27f, -2.27f);
        r12.curveTo(15.93f, 21.39f, 14.04f, 22.0f, 12.0f, 22.0f);
        r12.curveTo(6.48f, 22.0f, 2.0f, 17.52f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.04f, 0.61f, -3.93f, 1.66f, -5.51f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        r12.moveTo(16.06f, 18.88f);
        r12.lineToRelative(-3.88f, -3.88f);
        r12.lineToRelative(-1.59f, 1.59f);
        r12.lineToRelative(-4.24f, -4.24f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(2.83f, 2.83f);
        r12.lineToRelative(0.18f, -0.18f);
        r12.lineTo(5.12f, 7.94f);
        r12.curveTo(4.41f, 9.14f, 4.0f, 10.52f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, 4.41f, 3.59f, 8.0f, 8.0f, 8.0f);
        r12.curveTo(13.48f, 20.0f, 14.86f, 19.59f, 16.06f, 18.88f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _unpublished = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
