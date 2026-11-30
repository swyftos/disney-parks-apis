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

/* JADX INFO: compiled from: SyncDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_syncDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SyncDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getSyncDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SyncDisabledKt {
    private static ImageVector _syncDisabled;

    static {
    }

    public static final ImageVector getSyncDisabled(Icons.Outlined r19) {
        ImageVector r0 = _syncDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SyncDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 6.35f);
        r12.verticalLineTo(4.26f);
        r12.curveToRelative(-0.66f, 0.17f, -1.29f, 0.43f, -1.88f, 0.75f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveToRelative(0.13f, -0.05f, 0.25f, -0.11f, 0.38f, -0.16f);
        r12.close();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f);
        r12.lineTo(20.0f, 4.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineToRelative(2.24f, -2.24f);
        r12.curveTo(17.32f, 8.85f, 18.0f, 10.34f, 18.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.85f, -0.19f, 1.65f, -0.51f, 2.38f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveTo(19.63f, 14.74f, 20.0f, 13.41f, 20.0f, 12.0f);
        r12.close();
        r12.moveTo(4.27f, 4.0f);
        r12.lineTo(2.86f, 5.41f);
        r12.lineToRelative(2.36f, 2.36f);
        r12.curveTo(4.45f, 8.99f, 4.0f, 10.44f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.21f, 0.91f, 4.2f, 2.36f, 5.64f);
        r12.lineTo(4.0f, 20.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.lineToRelative(-2.24f, 2.24f);
        r12.curveTo(6.68f, 15.15f, 6.0f, 13.66f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.0f, 0.25f, -1.94f, 0.68f, -2.77f);
        r12.lineToRelative(8.08f, 8.08f);
        r12.curveToRelative(-0.25f, 0.13f, -0.5f, 0.24f, -0.76f, 0.34f);
        r12.verticalLineToRelative(2.09f);
        r12.curveToRelative(0.8f, -0.21f, 1.55f, -0.54f, 2.23f, -0.96f);
        r12.lineToRelative(2.58f, 2.58f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(4.27f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _syncDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
