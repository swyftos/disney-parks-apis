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

/* JADX INFO: compiled from: PhotoAlbum.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_photoAlbum", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhotoAlbum", "Landroidx/compose/material/icons/Icons$Rounded;", "getPhotoAlbum", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhotoAlbumKt {
    private static ImageVector _photoAlbum;

    static {
    }

    public static final ImageVector getPhotoAlbum(Icons.Rounded r19) {
        ImageVector r0 = _photoAlbum;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PhotoAlbum", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveTo(20.0f, 2.9f, 19.1f, 2.0f, 18.0f, 2.0f);
        r12.close();
        r12.moveTo(15.24f, 10.55f);
        r12.lineTo(13.5f, 9.5f);
        r12.lineToRelative(-1.74f, 1.05f);
        r12.curveToRelative(-0.33f, 0.2f, -0.76f, -0.04f, -0.76f, -0.43f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineToRelative(6.12f);
        r12.curveTo(16.0f, 10.51f, 15.58f, 10.75f, 15.24f, 10.55f);
        r12.close();
        r12.moveTo(7.6f, 17.2f);
        r12.lineToRelative(1.38f, -1.83f);
        r12.curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0.0f);
        r12.lineTo(11.0f, 17.0f);
        r12.lineToRelative(2.23f, -2.97f);
        r12.curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0.0f);
        r12.lineToRelative(2.38f, 3.17f);
        r12.curveToRelative(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
        r12.horizontalLineTo(8.0f);
        r12.curveTo(7.59f, 18.0f, 7.35f, 17.53f, 7.6f, 17.2f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _photoAlbum = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
