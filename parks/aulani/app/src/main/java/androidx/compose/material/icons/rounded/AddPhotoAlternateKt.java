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

/* JADX INFO: compiled from: AddPhotoAlternate.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addPhotoAlternate", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddPhotoAlternate", "Landroidx/compose/material/icons/Icons$Rounded;", "getAddPhotoAlternate", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddPhotoAlternateKt {
    private static ImageVector _addPhotoAlternate;

    static {
    }

    public static final ImageVector getAddPhotoAlternate(Icons.Rounded r19) {
        ImageVector r0 = _addPhotoAlternate;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AddPhotoAlternate", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.02f, 5.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineTo(2.98f);
        r12.curveToRelative(0.0f, -0.54f, -0.44f, -0.98f, -0.98f, -0.98f);
        r12.horizontalLineToRelative(-0.03f);
        r12.curveToRelative(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.98f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(-2.01f);
        r12.curveToRelative(-0.54f, 0.0f, -0.98f, 0.44f, -0.99f, 0.98f);
        r12.verticalLineToRelative(0.03f);
        r12.curveToRelative(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineToRelative(2.01f);
        r12.curveToRelative(0.0f, 0.54f, 0.44f, 0.99f, 0.99f, 0.98f);
        r12.horizontalLineToRelative(0.03f);
        r12.curveToRelative(0.54f, 0.0f, 0.98f, -0.44f, 0.98f, -0.98f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(0.54f, 0.0f, 0.98f, -0.44f, 0.98f, -0.98f);
        r12.verticalLineToRelative(-0.04f);
        r12.curveToRelative(0.0f, -0.54f, -0.44f, -0.98f, -0.98f, -0.98f);
        r12.close();
        r12.moveTo(16.0f, 9.01f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(-1.01f);
        r12.curveToRelative(-0.53f, 0.0f, -1.03f, -0.21f, -1.41f, -0.58f);
        r12.curveToRelative(-0.37f, -0.38f, -0.58f, -0.88f, -0.58f, -1.44f);
        r12.curveToRelative(0.0f, -0.36f, 0.1f, -0.69f, 0.27f, -0.98f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-8.28f);
        r12.curveToRelative(-0.3f, 0.17f, -0.64f, 0.28f, -1.02f, 0.28f);
        r12.curveToRelative(-1.09f, -0.01f, -1.98f, -0.9f, -1.98f, -1.99f);
        r12.close();
        r12.moveTo(15.96f, 19.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-0.41f, 0.0f, -0.65f, -0.47f, -0.4f, -0.8f);
        r12.lineToRelative(1.98f, -2.63f);
        r12.curveToRelative(0.21f, -0.28f, 0.62f, -0.26f, 0.82f, 0.02f);
        r12.lineTo(10.0f, 18.0f);
        r12.lineToRelative(2.61f, -3.48f);
        r12.curveToRelative(0.2f, -0.26f, 0.59f, -0.27f, 0.79f, -0.01f);
        r12.lineToRelative(2.95f, 3.68f);
        r12.curveToRelative(0.26f, 0.33f, 0.03f, 0.81f, -0.39f, 0.81f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addPhotoAlternate = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
