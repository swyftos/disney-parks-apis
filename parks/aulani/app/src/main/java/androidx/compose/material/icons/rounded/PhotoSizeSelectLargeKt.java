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

/* JADX INFO: compiled from: PhotoSizeSelectLarge.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_photoSizeSelectLarge", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhotoSizeSelectLarge", "Landroidx/compose/material/icons/Icons$Rounded;", "getPhotoSizeSelectLarge", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhotoSizeSelectLargeKt {
    private static ImageVector _photoSizeSelectLarge;

    static {
    }

    public static final ImageVector getPhotoSizeSelectLarge(Icons.Rounded r19) {
        ImageVector r0 = _photoSizeSelectLarge;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PhotoSizeSelectLarge", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 15.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(21.0f, 11.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(23.0f, 19.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(1.0f, 0.0f, 2.0f, -1.0f, 2.0f, -2.0f);
        r12.close();
        r12.moveTo(13.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(13.0f, 3.0f);
        r12.close();
        r12.moveTo(21.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(21.0f, 7.0f);
        r12.close();
        r12.moveTo(21.0f, 3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -1.0f, -1.0f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(1.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(1.0f, 9.0f);
        r12.lineTo(1.0f, 7.0f);
        r12.close();
        r12.moveTo(17.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(17.0f, 3.0f);
        r12.close();
        r12.moveTo(17.0f, 19.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(3.0f, 3.0f);
        r12.curveTo(2.0f, 3.0f, 1.0f, 4.0f, 1.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(3.0f, 3.0f);
        r12.close();
        r12.moveTo(9.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(9.0f, 5.0f);
        r12.lineTo(9.0f, 3.0f);
        r12.close();
        r12.moveTo(5.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(5.0f, 5.0f);
        r12.lineTo(5.0f, 3.0f);
        r12.close();
        r12.moveTo(1.0f, 11.0f);
        r12.verticalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.lineTo(1.0f, 11.0f);
        r12.close();
        r12.moveTo(3.63f, 18.19f);
        r12.lineToRelative(1.49f, -1.91f);
        r12.curveToRelative(0.2f, -0.25f, 0.57f, -0.26f, 0.78f, -0.01f);
        r12.lineToRelative(1.39f, 1.67f);
        r12.lineToRelative(2.1f, -2.7f);
        r12.curveToRelative(0.2f, -0.26f, 0.6f, -0.26f, 0.79f, 0.01f);
        r12.lineToRelative(2.22f, 2.96f);
        r12.curveToRelative(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
        r12.lineTo(4.02f, 19.01f);
        r12.curveToRelative(-0.41f, -0.01f, -0.65f, -0.49f, -0.39f, -0.82f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _photoSizeSelectLarge = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
