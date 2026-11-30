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

/* JADX INFO: compiled from: SyncAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_syncAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SyncAlt", "Landroidx/compose/material/icons/Icons$Rounded;", "getSyncAlt", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SyncAltKt {
    private static ImageVector _syncAlt;

    static {
    }

    public static final ImageVector getSyncAlt(Icons.Rounded r19) {
        ImageVector r0 = _syncAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SyncAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.65f, 7.65f);
        r12.lineToRelative(-2.79f, -2.79f);
        r12.curveTo(18.54f, 4.54f, 18.0f, 4.76f, 18.0f, 5.21f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(3.45f, 7.0f, 3.0f, 7.45f, 3.0f, 8.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineToRelative(1.79f);
        r12.curveToRelative(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        r12.lineToRelative(2.79f, -2.79f);
        r12.curveTo(21.84f, 8.16f, 21.84f, 7.84f, 21.65f, 7.65f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.0f, 15.0f);
        r15.horizontalLineTo(6.0f);
        r15.verticalLineToRelative(-1.79f);
        r15.curveToRelative(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        r15.lineToRelative(-2.79f, 2.79f);
        r15.curveToRelative(-0.2f, 0.19f, -0.2f, 0.51f, -0.01f, 0.7f);
        r15.lineToRelative(2.79f, 2.79f);
        r15.curveTo(5.46f, 19.46f, 6.0f, 19.24f, 6.0f, 18.79f);
        r15.verticalLineTo(17.0f);
        r15.horizontalLineToRelative(14.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.reflectiveCurveTo(20.55f, 15.0f, 20.0f, 15.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _syncAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
