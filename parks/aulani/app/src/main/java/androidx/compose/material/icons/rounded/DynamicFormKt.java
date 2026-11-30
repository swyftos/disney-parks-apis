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

/* JADX INFO: compiled from: DynamicForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dynamicForm", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DynamicForm", "Landroidx/compose/material/icons/Icons$Rounded;", "getDynamicForm", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DynamicFormKt {
    private static ImageVector _dynamicForm;

    static {
    }

    public static final ImageVector getDynamicForm(Icons.Rounded r19) {
        ImageVector r0 = _dynamicForm;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DynamicForm", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.68f, 9.71f);
        r12.lineToRelative(-3.72f, 8.19f);
        r12.curveTo(17.73f, 18.39f, 17.0f, 18.23f, 17.0f, 17.69f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-6.0f);
        r12.curveTo(15.0f, 4.22f, 15.22f, 4.0f, 15.5f, 4.0f);
        r12.horizontalLineToRelative(5.76f);
        r12.curveToRelative(0.35f, 0.0f, 0.6f, 0.36f, 0.46f, 0.69f);
        r12.lineTo(20.0f, 9.0f);
        r12.horizontalLineToRelative(1.22f);
        r12.curveTo(21.59f, 9.0f, 21.83f, 9.38f, 21.68f, 9.71f);
        r12.close();
        r12.moveTo(15.0f, 13.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineTo(15.0f);
        r12.close();
        r12.moveTo(6.25f, 16.5f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(6.25f, 16.91f, 6.25f, 16.5f);
        r12.close();
        r12.moveTo(13.0f, 4.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        r12.moveTo(6.25f, 7.5f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(4.75f, 7.09f, 4.75f, 7.5f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(6.25f, 7.91f, 6.25f, 7.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dynamicForm = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
