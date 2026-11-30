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

/* JADX INFO: compiled from: Rsvp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rsvp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Rsvp", "Landroidx/compose/material/icons/Icons$Rounded;", "getRsvp", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RsvpKt {
    private static ImageVector _rsvp;

    static {
    }

    public static final ImageVector getRsvp(Icons.Rounded r19) {
        ImageVector r0 = _rsvp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Rsvp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.54f, 9.0f);
        r12.lineTo(16.54f, 9.0f);
        r12.curveToRelative(0.48f, 0.0f, 0.83f, 0.46f, 0.69f, 0.92f);
        r12.lineToRelative(-1.27f, 4.36f);
        r12.curveTo(15.84f, 14.71f, 15.44f, 15.0f, 15.0f, 15.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.44f, 0.0f, -0.84f, -0.29f, -0.96f, -0.72f);
        r12.lineToRelative(-1.27f, -4.36f);
        r12.curveTo(12.63f, 9.46f, 12.98f, 9.0f, 13.46f, 9.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.32f, 0.0f, 0.6f, 0.21f, 0.69f, 0.52f);
        r12.lineTo(15.0f, 12.43f);
        r12.lineToRelative(0.85f, -2.91f);
        r12.curveTo(15.94f, 9.21f, 16.22f, 9.0f, 16.54f, 9.0f);
        r12.close();
        r12.moveTo(5.1f, 12.9f);
        r12.lineToRelative(0.49f, 1.14f);
        r12.curveTo(5.78f, 14.49f, 5.45f, 15.0f, 4.96f, 15.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.53f, -0.17f, -0.63f, -0.42f);
        r12.lineTo(3.65f, 13.0f);
        r12.horizontalLineTo(2.5f);
        r12.verticalLineToRelative(1.31f);
        r12.curveTo(2.5f, 14.69f, 2.19f, 15.0f, 1.81f, 15.0f);
        r12.horizontalLineTo(1.69f);
        r12.curveTo(1.31f, 15.0f, 1.0f, 14.69f, 1.0f, 14.31f);
        r12.verticalLineTo(10.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveTo(5.33f, 9.0f, 6.0f, 9.67f, 6.0f, 10.5f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(6.0f, 12.1f, 5.6f, 12.65f, 5.1f, 12.9f);
        r12.close();
        r12.moveTo(4.5f, 10.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(10.5f);
        r12.close();
        r12.moveTo(21.5f, 13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.25f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(18.34f, 15.0f, 18.0f, 14.66f, 18.0f, 14.25f);
        r12.verticalLineTo(10.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(23.0f, 12.33f, 22.33f, 13.0f, 21.5f, 13.0f);
        r12.close();
        r12.moveTo(21.5f, 10.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(10.5f);
        r12.close();
        r12.moveTo(11.5f, 9.75f);
        r12.lineTo(11.5f, 9.75f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.horizontalLineTo(8.5f);
        r12.verticalLineToRelative(0.75f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(14.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(7.75f);
        r12.curveTo(7.34f, 15.0f, 7.0f, 14.66f, 7.0f, 14.25f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(-0.75f);
        r12.horizontalLineTo(7.75f);
        r12.curveTo(7.34f, 12.75f, 7.0f, 12.41f, 7.0f, 12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.75f);
        r12.curveTo(11.16f, 9.0f, 11.5f, 9.34f, 11.5f, 9.75f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rsvp = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
