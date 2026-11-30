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

/* JADX INFO: compiled from: ReportOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_reportOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ReportOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getReportOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReportOffKt {
    private static ImageVector _reportOff;

    static {
    }

    public static final ImageVector getReportOff(Icons.Outlined r20) {
        ImageVector r0 = _reportOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ReportOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.1f, 5.0f);
        r2.horizontalLineToRelative(5.8f);
        r2.lineTo(19.0f, 9.1f);
        r2.verticalLineToRelative(5.8f);
        r2.lineToRelative(-0.22f, 0.22f);
        r2.lineToRelative(1.42f, 1.41f);
        r2.lineToRelative(0.8f, -0.8f);
        r2.verticalLineTo(8.27f);
        r2.lineTo(15.73f, 3.0f);
        r2.horizontalLineTo(8.27f);
        r2.lineToRelative(-0.8f, 0.8f);
        r2.lineToRelative(1.41f, 1.42f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(12.0f, 16.0f);
        r14.moveToRelative(-1.0f, 0.0f);
        r14.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r14.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(13.0f, 9.33f);
        r9.verticalLineTo(7.0f);
        r9.horizontalLineToRelative(-2.0f);
        r9.verticalLineToRelative(0.33f);
        r9.close();
        r9.moveTo(2.41f, 1.58f);
        r9.lineTo(1.0f, 2.99f);
        r9.lineToRelative(3.64f, 3.64f);
        r9.lineTo(3.0f, 8.27f);
        r9.verticalLineToRelative(7.46f);
        r9.lineTo(8.27f, 21.0f);
        r9.horizontalLineToRelative(7.46f);
        r9.lineToRelative(1.64f, -1.64f);
        r9.lineTo(21.01f, 23.0f);
        r9.lineToRelative(1.41f, -1.41f);
        r9.lineTo(2.41f, 1.58f);
        r9.close();
        r9.moveTo(14.9f, 19.0f);
        r9.horizontalLineTo(9.1f);
        r9.lineTo(5.0f, 14.9f);
        r9.verticalLineTo(9.1f);
        r9.lineToRelative(1.05f, -1.05f);
        r9.lineToRelative(9.9f, 9.9f);
        r9.lineTo(14.9f, 19.0f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _reportOff = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
