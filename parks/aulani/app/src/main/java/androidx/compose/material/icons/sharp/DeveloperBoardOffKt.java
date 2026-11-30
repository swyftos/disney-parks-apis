package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: DeveloperBoardOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_developerBoardOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DeveloperBoardOff", "Landroidx/compose/material/icons/Icons$Sharp;", "getDeveloperBoardOff", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DeveloperBoardOffKt {
    private static ImageVector _developerBoardOff;

    static {
    }

    public static final ImageVector getDeveloperBoardOff(Icons.Sharp r18) {
        ImageVector r0 = _developerBoardOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.DeveloperBoardOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.83f, 5.0f);
        r2.horizontalLineTo(18.0f);
        r2.verticalLineToRelative(10.17f);
        r2.lineTo(19.83f, 17.0f);
        r2.horizontalLineTo(22.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineTo(9.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineTo(7.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineTo(3.0f);
        r2.horizontalLineTo(5.83f);
        r2.lineTo(7.83f, 5.0f);
        r2.close();
        r2.moveTo(12.0f, 9.17f);
        r2.verticalLineTo(7.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.verticalLineToRelative(3.0f);
        r2.horizontalLineToRelative(-3.17f);
        r2.lineTo(12.0f, 9.17f);
        r2.close();
        r2.moveTo(9.83f, 7.0f);
        r2.horizontalLineTo(11.0f);
        r2.verticalLineToRelative(1.17f);
        r2.lineTo(9.83f, 7.0f);
        r2.close();
        r2.moveTo(13.83f, 11.0f);
        r2.horizontalLineTo(16.0f);
        r2.verticalLineToRelative(2.17f);
        r2.lineTo(13.83f, 11.0f);
        r2.close();
        r2.moveTo(18.17f, 21.0f);
        r2.lineToRelative(2.31f, 2.31f);
        r2.lineToRelative(1.41f, -1.41f);
        r2.lineTo(2.1f, 2.1f);
        r2.lineTo(0.69f, 3.51f);
        r2.lineTo(2.0f, 4.83f);
        r2.verticalLineTo(21.0f);
        r2.horizontalLineTo(18.17f);
        r2.close();
        r2.moveTo(4.0f, 19.0f);
        r2.verticalLineTo(6.83f);
        r2.lineToRelative(2.0f, 2.0f);
        r2.verticalLineTo(12.0f);
        r2.horizontalLineToRelative(3.17f);
        r2.lineToRelative(1.0f, 1.0f);
        r2.horizontalLineTo(6.0f);
        r2.verticalLineToRelative(4.0f);
        r2.horizontalLineToRelative(5.0f);
        r2.verticalLineToRelative(-3.17f);
        r2.lineToRelative(1.0f, 1.0f);
        r2.verticalLineTo(17.0f);
        r2.horizontalLineToRelative(2.17f);
        r2.lineToRelative(2.0f, 2.0f);
        r2.horizontalLineTo(4.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _developerBoardOff = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
