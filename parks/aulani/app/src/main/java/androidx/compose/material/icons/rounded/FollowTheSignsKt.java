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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowTheSigns.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_followTheSigns", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FollowTheSigns", "Landroidx/compose/material/icons/Icons$Rounded;", "getFollowTheSigns$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getFollowTheSigns", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FollowTheSignsKt {
    private static ImageVector _followTheSigns;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.FollowTheSigns", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.FollowTheSigns", imports = {"androidx.compose.material.icons.automirrored.rounded.FollowTheSigns"}))
    public static /* synthetic */ void getFollowTheSigns$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getFollowTheSigns(Icons.Rounded r19) {
        ImageVector r0 = _followTheSigns;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FollowTheSigns", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.5f, 5.5f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(8.4f, 5.5f, 9.5f, 5.5f);
        r12.close();
        r12.moveTo(5.75f, 8.9f);
        r12.lineTo(3.23f, 21.81f);
        r12.curveTo(3.11f, 22.43f, 3.58f, 23.0f, 4.21f, 23.0f);
        r12.horizontalLineTo(4.3f);
        r12.curveToRelative(0.47f, 0.0f, 0.88f, -0.33f, 0.98f, -0.79f);
        r12.lineTo(6.85f, 15.0f);
        r12.lineTo(9.0f, 17.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-6.14f);
        r12.curveToRelative(0.0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f);
        r12.lineTo(8.95f, 13.4f);
        r12.lineToRelative(0.6f, -3.0f);
        r12.curveToRelative(1.07f, 1.32f, 2.58f, 2.23f, 4.31f, 2.51f);
        r12.curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f);
        r12.curveToRelative(-1.49f, -0.25f, -2.75f, -1.15f, -3.51f, -2.38f);
        r12.lineTo(9.7f, 6.95f);
        r12.curveTo(9.35f, 6.35f, 8.7f, 6.0f, 8.0f, 6.0f);
        r12.curveTo(7.75f, 6.0f, 7.5f, 6.05f, 7.25f, 6.15f);
        r12.lineToRelative(-4.63f, 1.9f);
        r12.curveTo(2.25f, 8.2f, 2.0f, 8.57f, 2.0f, 8.97f);
        r12.verticalLineTo(12.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(9.65f);
        r12.lineTo(5.75f, 8.9f);
        r12.moveTo(21.0f, 2.0f);
        r12.horizontalLineToRelative(-7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.75f);
        r12.verticalLineToRelative(13.25f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(21.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(3.0f);
        r12.curveTo(22.0f, 2.45f, 21.55f, 2.0f, 21.0f, 2.0f);
        r12.close();
        r12.moveTo(20.15f, 5.85f);
        r12.lineToRelative(-1.28f, 1.29f);
        r12.curveToRelative(-0.31f, 0.32f, -0.85f, 0.09f, -0.85f, -0.35f);
        r12.verticalLineTo(6.25f);
        r12.horizontalLineToRelative(-2.76f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineToRelative(2.76f);
        r12.verticalLineTo(4.21f);
        r12.curveToRelative(0.0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f);
        r12.lineToRelative(1.28f, 1.29f);
        r12.curveTo(20.34f, 5.34f, 20.34f, 5.66f, 20.15f, 5.85f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _followTheSigns = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
