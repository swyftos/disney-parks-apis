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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowTheSigns.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_followTheSigns", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FollowTheSigns", "Landroidx/compose/material/icons/Icons$Outlined;", "getFollowTheSigns$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getFollowTheSigns", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FollowTheSignsKt {
    private static ImageVector _followTheSigns;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.FollowTheSigns", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.FollowTheSigns", imports = {"androidx.compose.material.icons.automirrored.outlined.FollowTheSigns"}))
    public static /* synthetic */ void getFollowTheSigns$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getFollowTheSigns(Icons.Outlined r19) {
        ImageVector r0 = _followTheSigns;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FollowTheSigns", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r12.lineTo(3.0f, 23.0f);
        r12.horizontalLineToRelative(2.1f);
        r12.lineToRelative(1.75f, -8.0f);
        r12.lineTo(9.0f, 17.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-7.55f);
        r12.lineTo(8.95f, 13.4f);
        r12.lineToRelative(0.6f, -3.0f);
        r12.curveTo(10.85f, 12.0f, 12.8f, 13.0f, 15.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-1.85f, 0.0f, -3.45f, -1.0f, -4.35f, -2.45f);
        r12.lineTo(9.7f, 6.95f);
        r12.curveTo(9.35f, 6.35f, 8.7f, 6.0f, 8.0f, 6.0f);
        r12.curveTo(7.75f, 6.0f, 7.5f, 6.05f, 7.25f, 6.15f);
        r12.lineTo(2.0f, 8.3f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.65f);
        r12.lineTo(5.75f, 8.9f);
        r12.moveTo(13.0f, 2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineToRelative(3.75f);
        r12.verticalLineToRelative(14.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        r12.moveTo(18.01f, 8.0f);
        r12.verticalLineTo(6.25f);
        r12.horizontalLineTo(14.5f);
        r12.verticalLineToRelative(-1.5f);
        r12.horizontalLineToRelative(3.51f);
        r12.verticalLineTo(3.0f);
        r12.lineToRelative(2.49f, 2.5f);
        r12.lineTo(18.01f, 8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _followTheSigns = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
