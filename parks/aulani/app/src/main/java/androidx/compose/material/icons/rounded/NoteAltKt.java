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

/* JADX INFO: compiled from: NoteAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noteAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoteAlt", "Landroidx/compose/material/icons/Icons$Rounded;", "getNoteAlt", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoteAltKt {
    private static ImageVector _noteAlt;

    static {
    }

    public static final ImageVector getNoteAlt(Icons.Rounded r19) {
        ImageVector r0 = _noteAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.NoteAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineToRelative(-4.18f);
        r12.curveTo(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
        r12.reflectiveCurveTo(9.6f, 1.84f, 9.18f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(12.0f, 2.75f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(12.41f, 4.25f, 12.0f, 4.25f);
        r12.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(11.59f, 2.75f, 12.0f, 2.75f);
        r12.close();
        r12.moveTo(8.9f, 17.0f);
        r12.horizontalLineTo(7.5f);
        r12.curveTo(7.22f, 17.0f, 7.0f, 16.78f, 7.0f, 16.5f);
        r12.verticalLineToRelative(-1.43f);
        r12.curveToRelative(0.0f, -0.13f, 0.05f, -0.26f, 0.15f, -0.35f);
        r12.lineToRelative(5.81f, -5.81f);
        r12.lineToRelative(2.12f, 2.12f);
        r12.lineToRelative(-5.83f, 5.83f);
        r12.curveTo(9.16f, 16.95f, 9.03f, 17.0f, 8.9f, 17.0f);
        r12.close();
        r12.moveTo(16.85f, 9.27f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineToRelative(-2.12f, -2.12f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0.0f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.curveTo(17.05f, 8.76f, 17.05f, 9.07f, 16.85f, 9.27f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noteAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
