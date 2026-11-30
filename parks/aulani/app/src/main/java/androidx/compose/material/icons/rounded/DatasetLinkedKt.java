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

/* JADX INFO: compiled from: DatasetLinked.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_datasetLinked", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DatasetLinked", "Landroidx/compose/material/icons/Icons$Rounded;", "getDatasetLinked", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DatasetLinkedKt {
    private static ImageVector _datasetLinked;

    static {
    }

    public static final ImageVector getDatasetLinked(Icons.Rounded r19) {
        ImageVector r0 = _datasetLinked;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DatasetLinked", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.09f, 17.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(3.69f);
        r12.curveToRelative(0.95f, -0.63f, 2.09f, -1.0f, 3.31f, -1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.34f, 0.0f, 0.67f, 0.04f, 1.0f, 0.09f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(3.81f);
        r12.curveTo(8.3f, 20.12f, 8.0f, 19.09f, 8.0f, 18.0f);
        r12.curveTo(8.0f, 17.66f, 8.04f, 17.33f, 8.09f, 17.0f);
        r12.close();
        r12.moveTo(13.0f, 7.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(7.0f, 7.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.03f, 17.66f);
        r15.curveToRelative(0.16f, -0.98f, 1.09f, -1.66f, 2.08f, -1.66f);
        r15.lineTo(15.0f, 16.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.lineToRelative(-0.83f, 0.0f);
        r15.curveToRelative(-2.09f, 0.0f, -3.95f, 1.53f, -4.15f, 3.61f);
        r15.curveTo(9.79f, 19.99f, 11.66f, 22.0f, 14.0f, 22.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.curveTo(12.79f, 20.0f, 11.82f, 18.91f, 12.03f, 17.66f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.83f, 14.0f);
        r18.lineTo(19.0f, 14.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineToRelative(0.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.lineToRelative(0.89f, 0.0f);
        r18.curveToRelative(1.0f, 0.0f, 1.92f, 0.68f, 2.08f, 1.66f);
        r18.curveTo(22.18f, 18.91f, 21.21f, 20.0f, 20.0f, 20.0f);
        r18.horizontalLineToRelative(-1.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineToRelative(0.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.curveToRelative(2.34f, 0.0f, 4.21f, -2.01f, 3.98f, -4.39f);
        r18.curveTo(23.78f, 15.53f, 21.92f, 14.0f, 19.83f, 14.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(15.0f, 19.0f);
        r112.horizontalLineToRelative(4.0f);
        r112.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineToRelative(0.0f);
        r112.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r112.horizontalLineToRelative(-4.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineToRelative(0.0f);
        r112.curveTo(14.0f, 18.55f, 14.45f, 19.0f, 15.0f, 19.0f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _datasetLinked = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
