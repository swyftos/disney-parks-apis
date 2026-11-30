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

/* JADX INFO: compiled from: Hive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Hive", "Landroidx/compose/material/icons/Icons$Outlined;", "getHive", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HiveKt {
    private static ImageVector _hive;

    static {
    }

    public static final ImageVector getHive(Icons.Outlined r18) {
        ImageVector r0 = _hive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Hive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(21.5f, 9.0f);
        r2.lineToRelative(-2.25f, -4.0f);
        r2.horizontalLineToRelative(-3.31f);
        r2.lineToRelative(-1.69f, -3.0f);
        r2.horizontalLineToRelative(-4.5f);
        r2.lineTo(8.06f, 5.0f);
        r2.horizontalLineTo(4.75f);
        r2.lineTo(2.5f, 9.0f);
        r2.lineToRelative(1.69f, 3.0f);
        r2.lineTo(2.5f, 15.0f);
        r2.lineToRelative(2.25f, 4.0f);
        r2.horizontalLineToRelative(3.31f);
        r2.lineToRelative(1.69f, 3.0f);
        r2.horizontalLineToRelative(4.5f);
        r2.lineToRelative(1.69f, -3.0f);
        r2.horizontalLineToRelative(3.31f);
        r2.lineToRelative(2.25f, -4.0f);
        r2.lineToRelative(-1.69f, -3.0f);
        r2.lineTo(21.5f, 9.0f);
        r2.close();
        r2.moveTo(19.21f, 9.0f);
        r2.lineToRelative(-1.12f, 2.0f);
        r2.horizontalLineToRelative(-2.14f);
        r2.lineToRelative(-1.12f, -2.0f);
        r2.lineToRelative(1.12f, -2.0f);
        r2.horizontalLineToRelative(2.14f);
        r2.lineTo(19.21f, 9.0f);
        r2.close();
        r2.moveTo(10.94f, 14.0f);
        r2.lineToRelative(-1.12f, -2.0f);
        r2.lineToRelative(1.12f, -2.0f);
        r2.horizontalLineToRelative(2.12f);
        r2.lineToRelative(1.12f, 2.0f);
        r2.lineToRelative(-1.12f, 2.0f);
        r2.horizontalLineTo(10.94f);
        r2.close();
        r2.moveTo(13.08f, 4.0f);
        r2.lineToRelative(1.12f, 1.98f);
        r2.lineTo(13.06f, 8.0f);
        r2.horizontalLineToRelative(-2.12f);
        r2.lineTo(9.8f, 5.98f);
        r2.lineTo(10.92f, 4.0f);
        r2.horizontalLineTo(13.08f);
        r2.close();
        r2.moveTo(5.92f, 7.0f);
        r2.horizontalLineToRelative(2.14f);
        r2.lineToRelative(1.12f, 2.0f);
        r2.lineToRelative(-1.12f, 2.0f);
        r2.horizontalLineTo(5.92f);
        r2.lineTo(4.79f, 9.0f);
        r2.lineTo(5.92f, 7.0f);
        r2.close();
        r2.moveTo(4.79f, 15.0f);
        r2.lineToRelative(1.12f, -2.0f);
        r2.horizontalLineToRelative(2.14f);
        r2.lineToRelative(1.12f, 2.0f);
        r2.lineToRelative(-1.12f, 2.0f);
        r2.horizontalLineTo(5.92f);
        r2.lineTo(4.79f, 15.0f);
        r2.close();
        r2.moveTo(10.92f, 20.0f);
        r2.lineTo(9.8f, 18.02f);
        r2.lineTo(10.94f, 16.0f);
        r2.horizontalLineToRelative(2.12f);
        r2.lineToRelative(1.13f, 2.02f);
        r2.lineTo(13.08f, 20.0f);
        r2.horizontalLineTo(10.92f);
        r2.close();
        r2.moveTo(18.08f, 17.0f);
        r2.horizontalLineToRelative(-2.14f);
        r2.lineToRelative(-1.12f, -2.0f);
        r2.lineToRelative(1.12f, -2.0f);
        r2.horizontalLineToRelative(2.14f);
        r2.lineToRelative(1.12f, 2.0f);
        r2.lineTo(18.08f, 17.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hive = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
