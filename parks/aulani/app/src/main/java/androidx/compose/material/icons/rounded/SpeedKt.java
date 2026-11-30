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

/* JADX INFO: compiled from: Speed.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_speed", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Speed", "Landroidx/compose/material/icons/Icons$Rounded;", "getSpeed", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpeedKt {
    private static ImageVector _speed;

    static {
    }

    public static final ImageVector getSpeed(Icons.Rounded r20) {
        ImageVector r0 = _speed;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Speed", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.46f, 10.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, -0.07f, 1.0f);
        r12.arcToRelative(7.55f, 7.55f, 0.0f, false, true, 0.52f, 1.81f);
        r12.arcToRelative(8.0f, 8.0f, 0.0f, false, true, -0.69f, 4.73f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, true, -0.89f, 0.53f);
        r12.horizontalLineTo(5.68f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, true, -0.89f, -0.54f);
        r12.arcTo(8.0f, 8.0f, 0.0f, false, true, 13.0f, 6.06f);
        r12.arcToRelative(7.69f, 7.69f, 0.0f, false, true, 2.11f, 0.56f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, -0.07f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, -0.17f, -1.76f);
        r12.arcTo(10.0f, 10.0f, 0.0f, false, false, 3.35f, 19.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, false, false, 1.72f, 1.0f);
        r12.horizontalLineToRelative(13.85f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, false, false, 1.74f, -1.0f);
        r12.arcToRelative(10.0f, 10.0f, 0.0f, false, false, 0.55f, -8.89f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, -1.75f, -0.11f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.59f, 12.59f);
        r15.arcToRelative(2.0f, 2.0f, 0.0f, false, false, 2.83f, 2.83f);
        r15.lineToRelative(5.66f, -8.49f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _speed = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
