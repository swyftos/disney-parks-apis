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

/* JADX INFO: compiled from: PublishedWithChanges.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_publishedWithChanges", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PublishedWithChanges", "Landroidx/compose/material/icons/Icons$Outlined;", "getPublishedWithChanges", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PublishedWithChangesKt {
    private static ImageVector _publishedWithChanges;

    static {
    }

    public static final ImageVector getPublishedWithChanges(Icons.Outlined r19) {
        ImageVector r0 = _publishedWithChanges;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PublishedWithChanges", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.6f, 19.5f);
        r12.horizontalLineTo(21.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.73f);
        r12.curveToRelative(1.83f, -1.47f, 3.0f, -3.71f, 3.0f, -6.23f);
        r12.curveToRelative(0.0f, -4.07f, -3.06f, -7.44f, -7.0f, -7.93f);
        r12.verticalLineTo(2.05f);
        r12.curveToRelative(5.05f, 0.5f, 9.0f, 4.76f, 9.0f, 9.95f);
        r12.curveTo(22.0f, 14.99f, 20.68f, 17.67f, 18.6f, 19.5f);
        r12.close();
        r12.moveTo(4.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.52f, 1.17f, -4.77f, 3.0f, -6.23f);
        r12.verticalLineTo(8.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.4f);
        r12.curveTo(3.32f, 6.33f, 2.0f, 9.01f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.19f, 3.95f, 9.45f, 9.0f, 9.95f);
        r12.verticalLineToRelative(-2.02f);
        r12.curveTo(7.06f, 19.44f, 4.0f, 16.07f, 4.0f, 12.0f);
        r12.close();
        r12.moveTo(16.24f, 8.11f);
        r12.lineToRelative(-5.66f, 5.66f);
        r12.lineToRelative(-2.83f, -2.83f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineToRelative(4.24f, 4.24f);
        r12.lineToRelative(7.07f, -7.07f);
        r12.lineTo(16.24f, 8.11f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _publishedWithChanges = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
