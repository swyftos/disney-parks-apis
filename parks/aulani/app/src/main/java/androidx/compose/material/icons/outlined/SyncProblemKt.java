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

/* JADX INFO: compiled from: SyncProblem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_syncProblem", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SyncProblem", "Landroidx/compose/material/icons/Icons$Outlined;", "getSyncProblem", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SyncProblemKt {
    private static ImageVector _syncProblem;

    static {
    }

    public static final ImageVector getSyncProblem(Icons.Outlined r19) {
        ImageVector r0 = _syncProblem;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SyncProblem", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.21f, 0.91f, 4.2f, 2.36f, 5.64f);
        r12.lineTo(3.0f, 20.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.lineToRelative(-2.24f, 2.24f);
        r12.curveTo(5.68f, 15.15f, 5.0f, 13.66f, 5.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.61f, 1.67f, -4.83f, 4.0f, -5.65f);
        r12.lineTo(9.0f, 4.26f);
        r12.curveTo(5.55f, 5.15f, 3.0f, 8.27f, 3.0f, 12.0f);
        r12.close();
        r12.moveTo(11.0f, 17.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(21.0f, 4.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineToRelative(2.24f, -2.24f);
        r12.curveTo(18.32f, 8.85f, 19.0f, 10.34f, 19.0f, 12.0f);
        r12.curveToRelative(0.0f, 2.61f, -1.67f, 4.83f, -4.0f, 5.65f);
        r12.verticalLineToRelative(2.09f);
        r12.curveToRelative(3.45f, -0.89f, 6.0f, -4.01f, 6.0f, -7.74f);
        r12.curveToRelative(0.0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f);
        r12.lineTo(21.0f, 4.0f);
        r12.close();
        r12.moveTo(11.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(13.0f, 7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _syncProblem = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
