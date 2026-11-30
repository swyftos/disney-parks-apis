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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddToDrive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addToDrive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddToDrive", "Landroidx/compose/material/icons/Icons$Filled;", "getAddToDrive", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddToDriveKt {
    private static ImageVector _addToDrive;

    static {
    }

    public static final ImageVector getAddToDrive(Icons.Filled r19) {
        ImageVector r0 = _addToDrive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.AddToDrive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 21.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(15.03f, 21.5f);
        r12.horizontalLineTo(5.66f);
        r12.curveToRelative(-0.72f, 0.0f, -1.38f, -0.38f, -1.73f, -1.0f);
        r12.lineTo(1.57f, 16.4f);
        r12.curveToRelative(-0.36f, -0.62f, -0.35f, -1.38f, 0.01f, -2.0f);
        r12.lineTo(7.92f, 3.49f);
        r12.curveTo(8.28f, 2.88f, 8.94f, 2.5f, 9.65f, 2.5f);
        r12.horizontalLineToRelative(4.7f);
        r12.curveToRelative(0.71f, 0.0f, 1.37f, 0.38f, 1.73f, 0.99f);
        r12.lineToRelative(4.48f, 7.71f);
        r12.curveTo(20.06f, 11.07f, 19.54f, 11.0f, 19.0f, 11.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.56f, 0.02f, -0.84f, 0.06f);
        r12.lineTo(14.35f, 4.5f);
        r12.horizontalLineToRelative(-4.7f);
        r12.lineTo(3.31f, 15.41f);
        r12.lineToRelative(2.35f, 4.09f);
        r12.horizontalLineToRelative(7.89f);
        r12.curveTo(13.9f, 20.27f, 14.4f, 20.95f, 15.03f, 21.5f);
        r12.close();
        r12.moveTo(13.34f, 15.0f);
        r12.curveTo(13.12f, 15.63f, 13.0f, 16.3f, 13.0f, 17.0f);
        r12.horizontalLineTo(7.25f);
        r12.lineToRelative(-0.73f, -1.27f);
        r12.lineToRelative(4.58f, -7.98f);
        r12.horizontalLineToRelative(1.8f);
        r12.lineToRelative(2.53f, 4.42f);
        r12.curveToRelative(-0.56f, 0.42f, -1.05f, 0.93f, -1.44f, 1.51f);
        r12.lineToRelative(-2.0f, -3.49f);
        r12.lineTo(9.25f, 15.0f);
        r12.horizontalLineTo(13.34f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addToDrive = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
