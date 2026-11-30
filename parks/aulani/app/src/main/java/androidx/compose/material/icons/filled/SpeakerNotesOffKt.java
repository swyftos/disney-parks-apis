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

/* JADX INFO: compiled from: SpeakerNotesOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_speakerNotesOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpeakerNotesOff", "Landroidx/compose/material/icons/Icons$Filled;", "getSpeakerNotesOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpeakerNotesOffKt {
    private static ImageVector _speakerNotesOff;

    static {
    }

    public static final ImageVector getSpeakerNotesOff(Icons.Filled r19) {
        ImageVector r0 = _speakerNotesOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.SpeakerNotesOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.54f, 11.0f);
        r12.lineToRelative(-0.54f, -0.54f);
        r12.lineTo(7.54f, 8.0f);
        r12.lineTo(6.0f, 6.46f);
        r12.lineTo(2.38f, 2.84f);
        r12.lineTo(1.27f, 1.73f);
        r12.lineTo(0.0f, 3.0f);
        r12.lineToRelative(2.01f, 2.01f);
        r12.lineTo(2.0f, 22.0f);
        r12.lineToRelative(4.0f, -4.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.lineToRelative(5.73f, 5.73f);
        r12.lineTo(22.0f, 22.46f);
        r12.lineTo(17.54f, 18.0f);
        r12.lineToRelative(-7.0f, -7.0f);
        r12.close();
        r12.moveTo(8.0f, 14.0f);
        r12.lineTo(6.0f, 14.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(6.0f, 11.0f);
        r12.lineTo(6.0f, 9.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(6.0f, 11.0f);
        r12.close();
        r12.moveTo(20.0f, 2.0f);
        r12.lineTo(4.08f, 2.0f);
        r12.lineTo(10.0f, 7.92f);
        r12.lineTo(10.0f, 6.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-7.92f);
        r12.lineToRelative(1.0f, 1.0f);
        r12.lineTo(18.0f, 9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-4.92f);
        r12.lineToRelative(6.99f, 6.99f);
        r12.curveTo(21.14f, 17.95f, 22.0f, 17.08f, 22.0f, 16.0f);
        r12.lineTo(22.0f, 4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _speakerNotesOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
