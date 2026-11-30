package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: CoPresent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_coPresent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CoPresent", "Landroidx/compose/material/icons/Icons$Sharp;", "getCoPresent", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CoPresentKt {
    private static ImageVector _coPresent;

    static {
    }

    public static final ImageVector getCoPresent(Icons.Sharp r20) {
        ImageVector r0 = _coPresent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.CoPresent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(23.0f, 3.0f);
        r2.lineToRelative(-22.0f, 0.0f);
        r2.lineToRelative(0.0f, 10.0f);
        r2.lineToRelative(2.0f, 0.0f);
        r2.lineToRelative(0.0f, -8.0f);
        r2.lineToRelative(18.0f, 0.0f);
        r2.lineToRelative(0.0f, 16.0f);
        r2.lineToRelative(2.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(9.0f, 10.0f);
        r14.moveToRelative(-4.0f, 0.0f);
        r14.arcToRelative(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f);
        r14.arcToRelative(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(15.39f, 16.56f);
        r17.curveTo(13.71f, 15.7f, 11.53f, 15.0f, 9.0f, 15.0f);
        r17.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r17.curveTo(1.61f, 17.07f, 1.0f, 18.1f, 1.0f, 19.22f);
        r17.verticalLineTo(22.0f);
        r17.horizontalLineToRelative(16.0f);
        r17.verticalLineToRelative(-2.78f);
        r17.curveTo(17.0f, 18.1f, 16.39f, 17.07f, 15.39f, 16.56f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _coPresent = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
