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

/* JADX INFO: compiled from: Construction.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_construction", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Construction", "Landroidx/compose/material/icons/Icons$Outlined;", "getConstruction", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ConstructionKt {
    private static ImageVector _construction;

    static {
    }

    public static final ImageVector getConstruction(Icons.Outlined r19) {
        ImageVector r0 = _construction;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Construction", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(13.783f, 15.172f);
        r2.lineToRelative(2.121f, -2.121f);
        r2.lineToRelative(5.996f, 5.996f);
        r2.lineToRelative(-2.121f, 2.121f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(17.5f, 10.0f);
        r14.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r14.curveToRelative(0.0f, -0.58f, -0.16f, -1.12f, -0.41f, -1.6f);
        r14.lineToRelative(-2.7f, 2.7f);
        r14.lineTo(16.4f, 6.11f);
        r14.lineToRelative(2.7f, -2.7f);
        r14.curveTo(18.62f, 3.16f, 18.08f, 3.0f, 17.5f, 3.0f);
        r14.curveTo(15.57f, 3.0f, 14.0f, 4.57f, 14.0f, 6.5f);
        r14.curveToRelative(0.0f, 0.41f, 0.08f, 0.8f, 0.21f, 1.16f);
        r14.lineToRelative(-1.85f, 1.85f);
        r14.lineToRelative(-1.78f, -1.78f);
        r14.lineToRelative(0.71f, -0.71f);
        r14.lineTo(9.88f, 5.61f);
        r14.lineTo(12.0f, 3.49f);
        r14.curveToRelative(-1.17f, -1.17f, -3.07f, -1.17f, -4.24f, 0.0f);
        r14.lineTo(4.22f, 7.03f);
        r14.lineToRelative(1.41f, 1.41f);
        r14.horizontalLineTo(2.81f);
        r14.lineTo(2.1f, 9.15f);
        r14.lineToRelative(3.54f, 3.54f);
        r14.lineToRelative(0.71f, -0.71f);
        r14.verticalLineTo(9.15f);
        r14.lineToRelative(1.41f, 1.41f);
        r14.lineToRelative(0.71f, -0.71f);
        r14.lineToRelative(1.78f, 1.78f);
        r14.lineToRelative(-7.41f, 7.41f);
        r14.lineToRelative(2.12f, 2.12f);
        r14.lineTo(16.34f, 9.79f);
        r14.curveTo(16.7f, 9.92f, 17.09f, 10.0f, 17.5f, 10.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _construction = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
