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

/* JADX INFO: compiled from: ViewCompact.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_viewCompact", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ViewCompact", "Landroidx/compose/material/icons/Icons$Outlined;", "getViewCompact", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewCompactKt {
    private static ImageVector _viewCompact;

    static {
    }

    public static final ImageVector getViewCompact(Icons.Outlined r18) {
        ImageVector r0 = _viewCompact;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ViewCompact", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(2.0f, 4.0f);
        r2.verticalLineToRelative(16.0f);
        r2.horizontalLineToRelative(20.0f);
        r2.verticalLineTo(4.0f);
        r2.horizontalLineTo(2.0f);
        r2.close();
        r2.moveTo(6.5f, 18.0f);
        r2.horizontalLineTo(4.0f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(18.0f);
        r2.close();
        r2.moveTo(6.5f, 13.25f);
        r2.horizontalLineTo(4.0f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(13.25f);
        r2.close();
        r2.moveTo(6.5f, 8.5f);
        r2.horizontalLineTo(4.0f);
        r2.verticalLineTo(6.0f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(8.5f);
        r2.close();
        r2.moveTo(11.0f, 18.0f);
        r2.horizontalLineTo(8.5f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineTo(11.0f);
        r2.verticalLineTo(18.0f);
        r2.close();
        r2.moveTo(11.0f, 13.25f);
        r2.horizontalLineTo(8.5f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineTo(11.0f);
        r2.verticalLineTo(13.25f);
        r2.close();
        r2.moveTo(11.0f, 8.5f);
        r2.horizontalLineTo(8.5f);
        r2.verticalLineTo(6.0f);
        r2.horizontalLineTo(11.0f);
        r2.verticalLineTo(8.5f);
        r2.close();
        r2.moveTo(15.5f, 18.0f);
        r2.horizontalLineTo(13.0f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(18.0f);
        r2.close();
        r2.moveTo(15.5f, 13.25f);
        r2.horizontalLineTo(13.0f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(13.25f);
        r2.close();
        r2.moveTo(15.5f, 8.5f);
        r2.horizontalLineTo(13.0f);
        r2.verticalLineTo(6.0f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineTo(8.5f);
        r2.close();
        r2.moveTo(20.0f, 18.0f);
        r2.horizontalLineToRelative(-2.5f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineTo(20.0f);
        r2.verticalLineTo(18.0f);
        r2.close();
        r2.moveTo(20.0f, 13.25f);
        r2.horizontalLineToRelative(-2.5f);
        r2.verticalLineToRelative(-2.5f);
        r2.horizontalLineTo(20.0f);
        r2.verticalLineTo(13.25f);
        r2.close();
        r2.moveTo(20.0f, 8.5f);
        r2.horizontalLineToRelative(-2.5f);
        r2.verticalLineTo(6.0f);
        r2.horizontalLineTo(20.0f);
        r2.verticalLineTo(8.5f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _viewCompact = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
