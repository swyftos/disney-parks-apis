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

/* JADX INFO: compiled from: SpeakerPhone.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_speakerPhone", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpeakerPhone", "Landroidx/compose/material/icons/Icons$Rounded;", "getSpeakerPhone", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpeakerPhoneKt {
    private static ImageVector _speakerPhone;

    static {
    }

    public static final ImageVector getSpeakerPhone(Icons.Rounded r19) {
        ImageVector r0 = _speakerPhone;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SpeakerPhone", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.76f, 7.83f);
        r12.lineToRelative(0.02f, 0.02f);
        r12.curveToRelative(0.35f, 0.35f, 0.89f, 0.38f, 1.3f, 0.09f);
        r12.curveTo(9.91f, 7.37f, 10.92f, 7.02f, 12.0f, 7.02f);
        r12.reflectiveCurveToRelative(2.09f, 0.35f, 2.92f, 0.93f);
        r12.curveToRelative(0.4f, 0.29f, 0.95f, 0.26f, 1.3f, -0.09f);
        r12.lineToRelative(0.02f, -0.02f);
        r12.curveToRelative(0.42f, -0.42f, 0.39f, -1.14f, -0.09f, -1.49f);
        r12.curveTo(14.98f, 5.5f, 13.55f, 5.0f, 12.0f, 5.0f);
        r12.reflectiveCurveTo(9.02f, 5.5f, 7.86f, 6.34f);
        r12.curveTo(7.37f, 6.69f, 7.34f, 7.41f, 7.76f, 7.83f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 1.0f);
        r15.curveTo(9.38f, 1.0f, 6.97f, 1.93f, 5.08f, 3.47f);
        r15.curveTo(4.62f, 3.84f, 4.57f, 4.53f, 5.0f, 4.96f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.36f, 0.36f, 0.93f, 0.39f, 1.32f, 0.07f);
        r15.curveTo(7.86f, 3.76f, 9.85f, 3.0f, 12.0f, 3.0f);
        r15.reflectiveCurveToRelative(4.14f, 0.76f, 5.69f, 2.03f);
        r15.curveToRelative(0.39f, 0.32f, 0.96f, 0.29f, 1.32f, -0.07f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.42f, -0.42f, 0.38f, -1.11f, -0.08f, -1.49f);
        r15.curveTo(17.03f, 1.93f, 14.62f, 1.0f, 12.0f, 1.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.0f, 10.0f);
        r18.lineToRelative(-6.0f, 0.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineToRelative(10.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(5.99f);
        r18.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r18.lineTo(16.0f, 11.0f);
        r18.curveTo(16.0f, 10.45f, 15.55f, 10.0f, 15.0f, 10.0f);
        r18.close();
        r18.moveTo(15.0f, 20.0f);
        r18.horizontalLineTo(9.0f);
        r18.verticalLineToRelative(-8.0f);
        r18.horizontalLineToRelative(6.0f);
        r18.verticalLineTo(20.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _speakerPhone = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
