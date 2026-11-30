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

/* JADX INFO: compiled from: FiberNew.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fiberNew", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FiberNew", "Landroidx/compose/material/icons/Icons$Outlined;", "getFiberNew", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FiberNewKt {
    private static ImageVector _fiberNew;

    static {
    }

    public static final ImageVector getFiberNew(Icons.Outlined r19) {
        ImageVector r0 = _fiberNew;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FiberNew", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.25f, 12.5f);
        r12.lineTo(4.75f, 9.0f);
        r12.lineTo(3.5f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.25f);
        r12.verticalLineToRelative(-3.5f);
        r12.lineTo(7.3f, 15.0f);
        r12.horizontalLineToRelative(1.2f);
        r12.lineTo(8.5f, 9.0f);
        r12.lineTo(7.25f, 9.0f);
        r12.close();
        r12.moveTo(9.5f, 15.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(-1.25f);
        r12.lineTo(11.0f, 13.75f);
        r12.verticalLineToRelative(-1.11f);
        r12.horizontalLineToRelative(2.5f);
        r12.verticalLineToRelative(-1.26f);
        r12.lineTo(11.0f, 11.38f);
        r12.verticalLineToRelative(-1.12f);
        r12.horizontalLineToRelative(2.5f);
        r12.lineTo(13.5f, 9.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.close();
        r12.moveTo(19.25f, 9.0f);
        r12.verticalLineToRelative(4.5f);
        r12.horizontalLineToRelative(-1.12f);
        r12.lineTo(18.13f, 9.99f);
        r12.horizontalLineToRelative(-1.25f);
        r12.verticalLineToRelative(3.52f);
        r12.horizontalLineToRelative(-1.13f);
        r12.lineTo(15.75f, 9.0f);
        r12.lineTo(14.5f, 9.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(20.5f, 9.0f);
        r12.horizontalLineToRelative(-1.25f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fiberNew = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
