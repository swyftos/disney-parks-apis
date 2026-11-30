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

/* JADX INFO: compiled from: NewReleases.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_newReleases", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NewReleases", "Landroidx/compose/material/icons/Icons$Rounded;", "getNewReleases", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NewReleasesKt {
    private static ImageVector _newReleases;

    static {
    }

    public static final ImageVector getNewReleases(Icons.Rounded r19) {
        ImageVector r0 = _newReleases;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.NewReleases", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.42f, 11.34f);
        r12.lineToRelative(-1.86f, -2.12f);
        r12.lineToRelative(0.26f, -2.81f);
        r12.curveToRelative(0.05f, -0.5f, -0.29f, -0.96f, -0.77f, -1.07f);
        r12.lineToRelative(-2.76f, -0.63f);
        r12.lineToRelative(-1.44f, -2.43f);
        r12.curveToRelative(-0.26f, -0.43f, -0.79f, -0.61f, -1.25f, -0.41f);
        r12.lineTo(12.0f, 3.0f);
        r12.lineTo(9.41f, 1.89f);
        r12.curveToRelative(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.41f);
        r12.lineTo(6.71f, 4.72f);
        r12.lineToRelative(-2.75f, 0.62f);
        r12.curveToRelative(-0.49f, 0.11f, -0.83f, 0.56f, -0.78f, 1.07f);
        r12.lineToRelative(0.26f, 2.8f);
        r12.lineToRelative(-1.86f, 2.13f);
        r12.curveToRelative(-0.33f, 0.38f, -0.33f, 0.94f, 0.0f, 1.32f);
        r12.lineToRelative(1.86f, 2.12f);
        r12.lineToRelative(-0.26f, 2.82f);
        r12.curveToRelative(-0.05f, 0.5f, 0.29f, 0.96f, 0.77f, 1.07f);
        r12.lineToRelative(2.76f, 0.63f);
        r12.lineToRelative(1.44f, 2.42f);
        r12.curveToRelative(0.26f, 0.43f, 0.79f, 0.61f, 1.26f, 0.41f);
        r12.lineTo(12.0f, 21.0f);
        r12.lineToRelative(2.59f, 1.11f);
        r12.curveToRelative(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.41f);
        r12.lineToRelative(1.44f, -2.43f);
        r12.lineToRelative(2.76f, -0.63f);
        r12.curveToRelative(0.49f, -0.11f, 0.82f, -0.57f, 0.77f, -1.07f);
        r12.lineToRelative(-0.26f, -2.81f);
        r12.lineToRelative(1.86f, -2.12f);
        r12.curveToRelative(0.34f, -0.36f, 0.34f, -0.92f, 0.01f, -1.3f);
        r12.close();
        r12.moveTo(13.0f, 17.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(12.0f, 13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.lineTo(11.0f, 8.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _newReleases = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
