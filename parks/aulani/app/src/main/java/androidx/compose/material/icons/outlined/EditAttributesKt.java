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

/* JADX INFO: compiled from: EditAttributes.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_editAttributes", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EditAttributes", "Landroidx/compose/material/icons/Icons$Outlined;", "getEditAttributes", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditAttributesKt {
    private static ImageVector _editAttributes;

    static {
    }

    public static final ImageVector getEditAttributes(Icons.Outlined r19) {
        ImageVector r0 = _editAttributes;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EditAttributes", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.63f, 7.0f);
        r12.lineTo(6.37f, 7.0f);
        r12.curveTo(3.96f, 7.0f, 2.0f, 9.24f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.96f, 5.0f, 4.37f, 5.0f);
        r12.horizontalLineToRelative(11.26f);
        r12.curveToRelative(2.41f, 0.0f, 4.37f, -2.24f, 4.37f, -5.0f);
        r12.reflectiveCurveToRelative(-1.96f, -5.0f, -4.37f, -5.0f);
        r12.close();
        r12.moveTo(17.63f, 15.0f);
        r12.lineTo(6.37f, 15.0f);
        r12.curveTo(5.09f, 15.0f, 4.0f, 13.63f, 4.0f, 12.0f);
        r12.reflectiveCurveToRelative(1.09f, -3.0f, 2.37f, -3.0f);
        r12.horizontalLineToRelative(11.26f);
        r12.curveTo(18.91f, 9.0f, 20.0f, 10.37f, 20.0f, 12.0f);
        r12.reflectiveCurveToRelative(-1.09f, 3.0f, -2.37f, 3.0f);
        r12.close();
        r12.moveTo(7.24f, 13.06f);
        r12.lineToRelative(-1.87f, -1.87f);
        r12.lineToRelative(-0.7f, 0.7f);
        r12.lineToRelative(2.57f, 2.57f);
        r12.lineToRelative(4.22f, -4.22f);
        r12.lineToRelative(-0.7f, -0.7f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _editAttributes = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
