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

/* JADX INFO: compiled from: Train.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_train", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Train", "Landroidx/compose/material/icons/Icons$Outlined;", "getTrain", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TrainKt {
    private static ImageVector _train;

    static {
    }

    public static final ImageVector getTrain(Icons.Outlined r20) {
        ImageVector r0 = _train;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Train", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.5f, 14.5f);
        r12.moveToRelative(-1.5f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.5f, 14.5f);
        r15.moveToRelative(-1.5f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.0f, 2.0f);
        r18.curveToRelative(-4.0f, 0.0f, -8.0f, 0.5f, -8.0f, 4.0f);
        r18.verticalLineToRelative(9.5f);
        r18.curveTo(4.0f, 17.43f, 5.57f, 19.0f, 7.5f, 19.0f);
        r18.lineTo(6.0f, 20.5f);
        r18.verticalLineToRelative(0.5f);
        r18.horizontalLineToRelative(2.0f);
        r18.lineToRelative(2.0f, -2.0f);
        r18.horizontalLineToRelative(4.0f);
        r18.lineToRelative(2.0f, 2.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineToRelative(-0.5f);
        r18.lineTo(16.5f, 19.0f);
        r18.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r18.lineTo(20.0f, 6.0f);
        r18.curveToRelative(0.0f, -3.5f, -4.0f, -4.0f, -8.0f, -4.0f);
        r18.close();
        r18.moveTo(12.0f, 4.0f);
        r18.curveToRelative(3.51f, 0.0f, 4.96f, 0.48f, 5.57f, 1.0f);
        r18.lineTo(6.43f, 5.0f);
        r18.curveToRelative(0.61f, -0.52f, 2.06f, -1.0f, 5.57f, -1.0f);
        r18.close();
        r18.moveTo(6.0f, 7.0f);
        r18.horizontalLineToRelative(5.0f);
        r18.verticalLineToRelative(3.0f);
        r18.lineTo(6.0f, 10.0f);
        r18.lineTo(6.0f, 7.0f);
        r18.close();
        r18.moveTo(18.0f, 15.5f);
        r18.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r18.horizontalLineToRelative(-9.0f);
        r18.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r18.lineTo(6.0f, 12.0f);
        r18.horizontalLineToRelative(12.0f);
        r18.verticalLineToRelative(3.5f);
        r18.close();
        r18.moveTo(18.0f, 10.0f);
        r18.horizontalLineToRelative(-5.0f);
        r18.lineTo(13.0f, 7.0f);
        r18.horizontalLineToRelative(5.0f);
        r18.verticalLineToRelative(3.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _train = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
