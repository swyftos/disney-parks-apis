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

/* JADX INFO: compiled from: RawOn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rawOn", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RawOn", "Landroidx/compose/material/icons/Icons$Rounded;", "getRawOn", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RawOnKt {
    private static ImageVector _rawOn;

    static {
    }

    public static final ImageVector getRawOn(Icons.Rounded r19) {
        ImageVector r0 = _rawOn;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RawOn", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.5f, 9.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.31f);
        r12.curveTo(3.0f, 14.69f, 3.31f, 15.0f, 3.69f, 15.0f);
        r12.horizontalLineToRelative(0.11f);
        r12.curveToRelative(0.38f, 0.0f, 0.69f, -0.31f, 0.69f, -0.69f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.72f, 1.59f);
        r12.curveTo(6.43f, 14.84f, 6.68f, 15.0f, 6.95f, 15.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.5f, 0.0f, 0.83f, -0.51f, 0.64f, -0.97f);
        r12.lineTo(7.1f, 12.9f);
        r12.curveTo(7.6f, 12.6f, 8.0f, 12.1f, 8.0f, 11.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveTo(8.0f, 9.68f, 7.32f, 9.0f, 6.5f, 9.0f);
        r12.close();
        r12.moveTo(6.5f, 11.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(11.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.5f, 9.0f);
        r15.curveToRelative(-0.73f, 0.0f, -1.37f, 0.5f, -1.55f, 1.21f);
        r15.lineTo(8.98f, 14.1f);
        r15.curveTo(8.86f, 14.56f, 9.21f, 15.0f, 9.68f, 15.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.33f, 0.0f, 0.62f, -0.23f, 0.7f, -0.55f);
        r15.lineToRelative(0.24f, -0.95f);
        r15.horizontalLineToRelative(1.75f);
        r15.lineToRelative(0.23f, 0.95f);
        r15.curveToRelative(0.08f, 0.32f, 0.37f, 0.55f, 0.71f, 0.55f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.47f, 0.0f, 0.82f, -0.44f, 0.71f, -0.9f);
        r15.lineToRelative(-0.97f, -3.88f);
        r15.curveTo(12.87f, 9.5f, 12.23f, 9.0f, 11.5f, 9.0f);
        r15.lineTo(11.5f, 9.0f);
        r15.close();
        r15.moveTo(11.0f, 12.0f);
        r15.lineToRelative(0.25f, -1.0f);
        r15.horizontalLineToRelative(0.5f);
        r15.lineTo(12.0f, 12.0f);
        r15.horizontalLineTo(11.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.84f, 9.55f);
        r18.lineTo(19.24f, 12.0f);
        r18.lineToRelative(-0.56f, -2.26f);
        r18.curveTo(18.58f, 9.3f, 18.19f, 9.0f, 17.74f, 9.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(-0.45f, 0.0f, -0.84f, 0.3f, -0.94f, 0.74f);
        r18.lineTo(16.24f, 12.0f);
        r18.lineToRelative(-0.6f, -2.45f);
        r18.curveTo(15.56f, 9.23f, 15.27f, 9.0f, 14.93f, 9.0f);
        r18.horizontalLineToRelative(0.0f);
        r18.curveToRelative(-0.47f, 0.0f, -0.82f, 0.44f, -0.71f, 0.9f);
        r18.lineToRelative(1.09f, 4.38f);
        r18.curveTo(15.43f, 14.7f, 15.81f, 15.0f, 16.24f, 15.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.43f, 0.0f, 0.81f, -0.3f, 0.92f, -0.72f);
        r18.lineToRelative(0.58f, -2.32f);
        r18.lineToRelative(0.58f, 2.32f);
        r18.curveTo(18.43f, 14.7f, 18.81f, 15.0f, 19.24f, 15.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.43f, 0.0f, 0.81f, -0.3f, 0.92f, -0.72f);
        r18.lineToRelative(1.09f, -4.38f);
        r18.curveTo(21.37f, 9.44f, 21.02f, 9.0f, 20.55f, 9.0f);
        r18.horizontalLineToRelative(0.0f);
        r18.curveTo(20.21f, 9.0f, 19.92f, 9.23f, 19.84f, 9.55f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rawOn = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
