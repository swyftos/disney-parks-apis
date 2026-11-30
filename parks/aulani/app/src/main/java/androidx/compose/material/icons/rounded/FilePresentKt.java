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

/* JADX INFO: compiled from: FilePresent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_filePresent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FilePresent", "Landroidx/compose/material/icons/Icons$Rounded;", "getFilePresent", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FilePresentKt {
    private static ImageVector _filePresent;

    static {
    }

    public static final ImageVector getFilePresent(Icons.Rounded r19) {
        ImageVector r0 = _filePresent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FilePresent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.17f, 2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(8.83f);
        r12.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        r12.lineToRelative(-4.83f, -4.83f);
        r12.curveTo(14.21f, 2.21f, 13.7f, 2.0f, 13.17f, 2.0f);
        r12.close();
        r12.moveTo(16.0f, 15.0f);
        r12.curveToRelative(0.0f, 2.34f, -2.01f, 4.21f, -4.39f, 3.98f);
        r12.curveTo(9.53f, 18.78f, 8.0f, 16.92f, 8.0f, 14.83f);
        r12.lineToRelative(0.0f, -5.19f);
        r12.curveToRelative(0.0f, -1.31f, 0.94f, -2.5f, 2.24f, -2.63f);
        r12.curveTo(11.74f, 6.86f, 13.0f, 8.03f, 13.0f, 9.5f);
        r12.verticalLineTo(14.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(9.5f);
        r12.curveTo(11.0f, 9.22f, 10.78f, 9.0f, 10.5f, 9.0f);
        r12.reflectiveCurveTo(10.0f, 9.22f, 10.0f, 9.5f);
        r12.verticalLineToRelative(5.39f);
        r12.curveToRelative(0.0f, 1.0f, 0.68f, 1.92f, 1.66f, 2.08f);
        r12.curveTo(12.92f, 17.18f, 14.0f, 16.21f, 14.0f, 15.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(15.0f);
        r12.close();
        r12.moveTo(14.0f, 7.0f);
        r12.verticalLineTo(4.0f);
        r12.lineToRelative(4.0f, 4.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveTo(14.45f, 8.0f, 14.0f, 7.55f, 14.0f, 7.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _filePresent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
