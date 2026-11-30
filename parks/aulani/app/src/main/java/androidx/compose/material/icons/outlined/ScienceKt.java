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

/* JADX INFO: compiled from: Science.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_science", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Science", "Landroidx/compose/material/icons/Icons$Outlined;", "getScience", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScienceKt {
    private static ImageVector _science;

    static {
    }

    public static final ImageVector getScience(Icons.Outlined r19) {
        ImageVector r0 = _science;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Science", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 11.33f);
        r12.lineTo(18.0f, 18.0f);
        r12.horizontalLineTo(6.0f);
        r12.lineToRelative(5.0f, -6.67f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.moveTo(15.96f, 4.0f);
        r12.horizontalLineTo(8.04f);
        r12.curveTo(7.62f, 4.0f, 7.39f, 4.48f, 7.65f, 4.81f);
        r12.lineTo(9.0f, 6.5f);
        r12.verticalLineToRelative(4.17f);
        r12.lineTo(3.2f, 18.4f);
        r12.curveTo(2.71f, 19.06f, 3.18f, 20.0f, 4.0f, 20.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(0.82f, 0.0f, 1.29f, -0.94f, 0.8f, -1.6f);
        r12.lineTo(15.0f, 10.67f);
        r12.verticalLineTo(6.5f);
        r12.lineToRelative(1.35f, -1.69f);
        r12.curveTo(16.61f, 4.48f, 16.38f, 4.0f, 15.96f, 4.0f);
        r12.lineTo(15.96f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _science = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
