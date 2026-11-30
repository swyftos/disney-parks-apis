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

/* JADX INFO: compiled from: SavedSearch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_savedSearch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SavedSearch", "Landroidx/compose/material/icons/Icons$Outlined;", "getSavedSearch", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SavedSearchKt {
    private static ImageVector _savedSearch;

    static {
    }

    public static final ImageVector getSavedSearch(Icons.Outlined r19) {
        ImageVector r0 = _savedSearch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SavedSearch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.73f, 13.31f);
        r12.curveTo(15.52f, 12.24f, 16.0f, 10.93f, 16.0f, 9.5f);
        r12.curveTo(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        r12.reflectiveCurveTo(3.0f, 5.91f, 3.0f, 9.5f);
        r12.curveTo(3.0f, 13.09f, 5.91f, 16.0f, 9.5f, 16.0f);
        r12.curveToRelative(1.43f, 0.0f, 2.74f, -0.48f, 3.81f, -1.27f);
        r12.lineTo(19.59f, 21.0f);
        r12.lineTo(21.0f, 19.59f);
        r12.lineTo(14.73f, 13.31f);
        r12.close();
        r12.moveTo(9.5f, 14.0f);
        r12.curveTo(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        r12.reflectiveCurveTo(7.01f, 5.0f, 9.5f, 5.0f);
        r12.reflectiveCurveTo(14.0f, 7.01f, 14.0f, 9.5f);
        r12.reflectiveCurveTo(11.99f, 14.0f, 9.5f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(10.29f, 8.44f);
        r2.lineToRelative(-0.79f, -2.44f);
        r2.lineToRelative(-0.79f, 2.44f);
        r2.lineToRelative(-2.46f, 0.0f);
        r2.lineToRelative(2.01f, 1.59f);
        r2.lineToRelative(-0.77f, 2.47f);
        r2.lineToRelative(2.01f, -1.53f);
        r2.lineToRelative(2.01f, 1.53f);
        r2.lineToRelative(-0.77f, -2.47f);
        r2.lineToRelative(2.01f, -1.59f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _savedSearch = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
