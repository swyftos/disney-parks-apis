package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: SpeakerNotes.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_speakerNotes", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpeakerNotes", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getSpeakerNotes", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpeakerNotesKt {
    private static ImageVector _speakerNotes;

    static {
    }

    public static final ImageVector getSpeakerNotes(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _speakerNotes;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.SpeakerNotes", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(4.0f, 17.17f);
        r2.lineToRelative(0.59f, -0.59f);
        r2.lineToRelative(0.58f, -0.58f);
        r2.lineTo(20.0f, 16.0f);
        r2.lineTo(20.0f, 4.0f);
        r2.lineTo(4.0f, 4.0f);
        r2.verticalLineToRelative(13.17f);
        r2.close();
        r2.moveTo(10.0f, 6.0f);
        r2.horizontalLineToRelative(8.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.lineTo(10.0f, 6.0f);
        r2.close();
        r2.moveTo(10.0f, 9.0f);
        r2.horizontalLineToRelative(8.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.lineTo(10.0f, 9.0f);
        r2.close();
        r2.moveTo(10.0f, 12.0f);
        r2.horizontalLineToRelative(5.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-5.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.close();
        r2.moveTo(6.0f, 6.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.lineTo(6.0f, 8.0f);
        r2.lineTo(6.0f, 6.0f);
        r2.close();
        r2.moveTo(6.0f, 9.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.lineTo(6.0f, 11.0f);
        r2.lineTo(6.0f, 9.0f);
        r2.close();
        r2.moveTo(6.0f, 12.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(2.0f);
        r2.lineTo(6.0f, 14.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(20.0f, 2.0f);
        r14.lineTo(4.0f, 2.0f);
        r14.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r14.lineTo(2.0f, 22.0f);
        r14.lineToRelative(4.0f, -4.0f);
        r14.horizontalLineToRelative(14.0f);
        r14.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r14.lineTo(22.0f, 4.0f);
        r14.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r14.close();
        r14.moveTo(20.0f, 16.0f);
        r14.lineTo(5.17f, 16.0f);
        r14.lineToRelative(-0.59f, 0.59f);
        r14.lineToRelative(-0.58f, 0.58f);
        r14.lineTo(4.0f, 4.0f);
        r14.horizontalLineToRelative(16.0f);
        r14.verticalLineToRelative(12.0f);
        r14.close();
        r14.moveTo(6.0f, 12.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(6.0f, 14.0f);
        r14.close();
        r14.moveTo(6.0f, 9.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(6.0f, 11.0f);
        r14.close();
        r14.moveTo(6.0f, 6.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(6.0f, 8.0f);
        r14.close();
        r14.moveTo(10.0f, 12.0f);
        r14.horizontalLineToRelative(5.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(-5.0f);
        r14.close();
        r14.moveTo(10.0f, 9.0f);
        r14.horizontalLineToRelative(8.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(-8.0f);
        r14.close();
        r14.moveTo(10.0f, 6.0f);
        r14.horizontalLineToRelative(8.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(-8.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _speakerNotes = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
