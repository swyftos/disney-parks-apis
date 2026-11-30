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

/* JADX INFO: compiled from: MovieFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_movieFilter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MovieFilter", "Landroidx/compose/material/icons/Icons$Rounded;", "getMovieFilter", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MovieFilterKt {
    private static ImageVector _movieFilter;

    static {
    }

    public static final ImageVector getMovieFilter(Icons.Rounded r19) {
        ImageVector r0 = _movieFilter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MovieFilter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.5f, 4.0f);
        r12.lineTo(18.0f, 4.0f);
        r12.lineToRelative(1.74f, 2.61f);
        r12.curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.33f, 0.0f, -0.65f, -0.17f, -0.83f, -0.45f);
        r12.lineTo(15.0f, 4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineToRelative(1.74f, 2.61f);
        r12.curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.33f, 0.0f, -0.65f, -0.17f, -0.83f, -0.45f);
        r12.lineTo(10.0f, 4.0f);
        r12.lineTo(8.0f, 4.0f);
        r12.lineToRelative(1.74f, 2.61f);
        r12.curveToRelative(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.33f, 0.0f, -0.64f, -0.17f, -0.83f, -0.45f);
        r12.lineTo(5.0f, 4.0f);
        r12.lineTo(4.0f, 4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r12.lineTo(2.0f, 18.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(22.0f, 4.5f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.close();
        r12.moveTo(11.25f, 15.25f);
        r12.lineTo(10.0f, 18.0f);
        r12.lineToRelative(-1.25f, -2.75f);
        r12.lineTo(6.0f, 14.0f);
        r12.lineToRelative(2.75f, -1.25f);
        r12.lineTo(10.0f, 10.0f);
        r12.lineToRelative(1.25f, 2.75f);
        r12.lineTo(14.0f, 14.0f);
        r12.lineToRelative(-2.75f, 1.25f);
        r12.close();
        r12.moveTo(16.94f, 11.94f);
        r12.lineTo(16.0f, 14.0f);
        r12.lineToRelative(-0.94f, -2.06f);
        r12.lineTo(13.0f, 11.0f);
        r12.lineToRelative(2.06f, -0.94f);
        r12.lineTo(16.0f, 8.0f);
        r12.lineToRelative(0.94f, 2.06f);
        r12.lineTo(19.0f, 11.0f);
        r12.lineToRelative(-2.06f, 0.94f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _movieFilter = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
