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

/* JADX INFO: compiled from: Schema.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_schema", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Schema", "Landroidx/compose/material/icons/Icons$Rounded;", "getSchema", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SchemaKt {
    private static ImageVector _schema;

    static {
    }

    public static final ImageVector getSchema(Icons.Rounded r19) {
        ImageVector r0 = _schema;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Schema", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 10.5f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.curveTo(11.0f, 9.67f, 10.33f, 9.0f, 9.5f, 9.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveTo(10.33f, 7.0f, 11.0f, 6.33f, 11.0f, 5.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(11.0f, 1.67f, 10.33f, 1.0f, 9.5f, 1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(4.67f, 1.0f, 4.0f, 1.67f, 4.0f, 2.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(4.0f, 6.33f, 4.67f, 7.0f, 5.5f, 7.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(4.67f, 9.0f, 4.0f, 9.67f, 4.0f, 10.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(4.0f, 14.33f, 4.67f, 15.0f, 5.5f, 15.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveTo(4.67f, 17.0f, 4.0f, 17.67f, 4.0f, 18.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(4.0f, 22.33f, 4.67f, 23.0f, 5.5f, 23.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(0.5f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(21.0f, 9.67f, 20.33f, 9.0f, 19.5f, 9.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(14.67f, 9.0f, 14.0f, 9.67f, 14.0f, 10.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _schema = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
