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

/* JADX INFO: compiled from: SevereCold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_severeCold", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SevereCold", "Landroidx/compose/material/icons/Icons$Outlined;", "getSevereCold", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SevereColdKt {
    private static ImageVector _severeCold;

    static {
    }

    public static final ImageVector getSevereCold(Icons.Outlined r21) {
        ImageVector r0 = _severeCold;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SevereCold", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.0f, 10.41f);
        r2.lineToRelative(4.0f, -4.0f);
        r2.lineToRelative(-1.41f, -1.41f);
        r2.lineToRelative(-2.59f, 2.59f);
        r2.lineToRelative(0.0f, -3.59f);
        r2.lineToRelative(-2.0f, 0.0f);
        r2.lineToRelative(0.0f, 3.59f);
        r2.lineToRelative(-2.59f, -2.59f);
        r2.lineToRelative(-1.41f, 1.41f);
        r2.lineToRelative(4.0f, 4.0f);
        r2.lineToRelative(0.0f, 1.59f);
        r2.lineToRelative(-1.59f, 0.0f);
        r2.lineToRelative(-4.0f, -4.0f);
        r2.lineToRelative(-1.41f, 1.41f);
        r2.lineToRelative(2.59f, 2.59f);
        r2.lineToRelative(-3.59f, 0.0f);
        r2.lineToRelative(0.0f, 2.0f);
        r2.lineToRelative(3.59f, 0.0f);
        r2.lineToRelative(-2.59f, 2.59f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(4.0f, -4.0f);
        r2.lineToRelative(1.59f, 0.0f);
        r2.lineToRelative(0.0f, 1.59f);
        r2.lineToRelative(-4.0f, 4.0f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(2.59f, -2.59f);
        r2.lineToRelative(0.0f, 3.59f);
        r2.lineToRelative(2.0f, 0.0f);
        r2.lineToRelative(0.0f, -3.59f);
        r2.lineToRelative(2.59f, 2.59f);
        r2.lineToRelative(1.41f, -1.41f);
        r2.lineToRelative(-4.0f, -4.0f);
        r2.lineToRelative(0.0f, -1.59f);
        r2.lineToRelative(1.59f, 0.0f);
        r2.lineToRelative(4.0f, 4.0f);
        r2.lineToRelative(1.41f, -1.41f);
        r2.lineToRelative(-2.59f, -2.59f);
        r2.lineToRelative(3.59f, 0.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(-8.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(19.0f, 2.0f);
        r7.horizontalLineToRelative(2.0f);
        r7.verticalLineToRelative(5.0f);
        r7.horizontalLineToRelative(-2.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(19.0f, 8.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(-2.0f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _severeCold = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
