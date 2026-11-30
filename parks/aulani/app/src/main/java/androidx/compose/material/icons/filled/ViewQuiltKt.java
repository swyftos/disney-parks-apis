package androidx.compose.material.icons.filled;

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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewQuilt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_viewQuilt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ViewQuilt", "Landroidx/compose/material/icons/Icons$Filled;", "getViewQuilt$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getViewQuilt", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewQuiltKt {
    private static ImageVector _viewQuilt;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.ViewQuilt", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.ViewQuilt", imports = {"androidx.compose.material.icons.automirrored.filled.ViewQuilt"}))
    public static /* synthetic */ void getViewQuilt$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getViewQuilt(Icons.Filled r18) {
        ImageVector r0 = _viewQuilt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.ViewQuilt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(21.0f, 5.0f);
        r2.verticalLineToRelative(6.5f);
        r2.horizontalLineTo(9.33f);
        r2.verticalLineTo(5.0f);
        r2.horizontalLineTo(21.0f);
        r2.close();
        r2.moveTo(14.67f, 19.0f);
        r2.verticalLineToRelative(-6.5f);
        r2.horizontalLineTo(9.33f);
        r2.verticalLineTo(19.0f);
        r2.horizontalLineTo(14.67f);
        r2.close();
        r2.moveTo(15.67f, 12.5f);
        r2.verticalLineTo(19.0f);
        r2.horizontalLineTo(21.0f);
        r2.verticalLineToRelative(-6.5f);
        r2.horizontalLineTo(15.67f);
        r2.close();
        r2.moveTo(8.33f, 19.0f);
        r2.verticalLineTo(5.0f);
        r2.horizontalLineTo(3.0f);
        r2.verticalLineToRelative(14.0f);
        r2.horizontalLineTo(8.33f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _viewQuilt = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
