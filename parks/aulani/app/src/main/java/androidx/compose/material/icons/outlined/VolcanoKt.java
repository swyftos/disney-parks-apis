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

/* JADX INFO: compiled from: Volcano.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_volcano", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Volcano", "Landroidx/compose/material/icons/Icons$Outlined;", "getVolcano", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolcanoKt {
    private static ImageVector _volcano;

    static {
    }

    public static final ImageVector getVolcano(Icons.Outlined r18) {
        ImageVector r0 = _volcano;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Volcano", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(18.0f, 8.0f);
        r2.horizontalLineToRelative(-7.0f);
        r2.lineToRelative(-2.0f, 5.0f);
        r2.horizontalLineTo(6.0f);
        r2.lineToRelative(-4.0f, 9.0f);
        r2.horizontalLineToRelative(20.0f);
        r2.lineTo(18.0f, 8.0f);
        r2.close();
        r2.moveTo(7.3f, 15.0f);
        r2.horizontalLineTo(9.0f);
        r2.horizontalLineToRelative(1.35f);
        r2.lineToRelative(0.5f, -1.26f);
        r2.lineToRelative(1.5f, -3.74f);
        r2.horizontalLineToRelative(4.14f);
        r2.lineToRelative(2.86f, 10.0f);
        r2.horizontalLineTo(5.08f);
        r2.lineTo(7.3f, 15.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(13.0f, 1.0f);
        r7.horizontalLineToRelative(2.0f);
        r7.verticalLineToRelative(4.0f);
        r7.horizontalLineToRelative(-2.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(16.121f, 5.468f);
        r16.lineToRelative(2.828f, -2.828f);
        r16.lineToRelative(1.414f, 1.414f);
        r16.lineToRelative(-2.828f, 2.828f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(7.64f, 4.05f);
        r20.lineToRelative(1.414f, -1.414f);
        r20.lineToRelative(2.828f, 2.828f);
        r20.lineToRelative(-1.414f, 1.414f);
        r20.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volcano = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
