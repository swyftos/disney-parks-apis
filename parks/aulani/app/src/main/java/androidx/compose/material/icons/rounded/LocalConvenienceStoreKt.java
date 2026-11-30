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

/* JADX INFO: compiled from: LocalConvenienceStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_localConvenienceStore", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocalConvenienceStore", "Landroidx/compose/material/icons/Icons$Rounded;", "getLocalConvenienceStore", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocalConvenienceStoreKt {
    private static ImageVector _localConvenienceStore;

    static {
    }

    public static final ImageVector getLocalConvenienceStore(Icons.Rounded r19) {
        ImageVector r0 = _localConvenienceStore;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.LocalConvenienceStore", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.9f, 7.89f);
        r12.lineToRelative(-1.05f, -3.37f);
        r12.curveToRelative(-0.22f, -0.9f, -1.0f, -1.52f, -1.91f, -1.52f);
        r12.horizontalLineTo(5.05f);
        r12.curveToRelative(-0.9f, 0.0f, -1.69f, 0.63f, -1.9f, 1.52f);
        r12.lineTo(2.1f, 7.89f);
        r12.curveTo(1.64f, 9.86f, 2.95f, 11.0f, 3.0f, 11.06f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-7.94f);
        r12.curveTo(22.12f, 9.94f, 22.09f, 8.65f, 21.9f, 7.89f);
        r12.close();
        r12.moveTo(13.0f, 5.0f);
        r12.horizontalLineToRelative(1.96f);
        r12.lineToRelative(0.54f, 3.52f);
        r12.curveTo(15.59f, 9.23f, 15.11f, 10.0f, 14.22f, 10.0f);
        r12.curveTo(13.55f, 10.0f, 13.0f, 9.41f, 13.0f, 8.69f);
        r12.verticalLineTo(5.0f);
        r12.close();
        r12.moveTo(6.44f, 8.86f);
        r12.curveTo(6.36f, 9.51f, 5.84f, 10.0f, 5.23f, 10.0f);
        r12.curveTo(4.3f, 10.0f, 3.88f, 9.03f, 4.04f, 8.36f);
        r12.lineTo(5.05f, 5.0f);
        r12.horizontalLineToRelative(1.97f);
        r12.lineTo(6.44f, 8.86f);
        r12.close();
        r12.moveTo(10.5f, 16.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveTo(8.22f, 18.0f, 8.0f, 17.78f, 8.0f, 17.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveTo(8.0f, 15.22f, 8.22f, 15.0f, 8.5f, 15.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(8.5f);
        r12.curveTo(8.22f, 14.0f, 8.0f, 13.78f, 8.0f, 13.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(8.0f, 13.22f, 8.22f, 13.0f, 8.5f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(2.0f);
        r12.curveTo(11.0f, 15.78f, 10.78f, 16.0f, 10.5f, 16.0f);
        r12.close();
        r12.moveTo(11.0f, 8.69f);
        r12.curveTo(11.0f, 9.41f, 10.45f, 10.0f, 9.71f, 10.0f);
        r12.curveToRelative(-0.75f, 0.0f, -1.3f, -0.7f, -1.22f, -1.48f);
        r12.lineTo(9.04f, 5.0f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineTo(8.69f);
        r12.close();
        r12.moveTo(15.5f, 18.0f);
        r12.lineTo(15.5f, 18.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveTo(16.0f, 17.78f, 15.78f, 18.0f, 15.5f, 18.0f);
        r12.close();
        r12.moveTo(18.77f, 10.0f);
        r12.curveToRelative(-0.61f, 0.0f, -1.14f, -0.49f, -1.21f, -1.14f);
        r12.lineTo(16.98f, 5.0f);
        r12.lineToRelative(1.93f, -0.01f);
        r12.lineToRelative(1.05f, 3.37f);
        r12.curveTo(20.12f, 9.03f, 19.71f, 10.0f, 18.77f, 10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _localConvenienceStore = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
