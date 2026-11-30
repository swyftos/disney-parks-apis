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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentimentVeryDissatisfied.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sentimentVeryDissatisfied", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SentimentVeryDissatisfied", "Landroidx/compose/material/icons/Icons$Outlined;", "getSentimentVeryDissatisfied", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SentimentVeryDissatisfiedKt {
    private static ImageVector _sentimentVeryDissatisfied;

    static {
    }

    public static final ImageVector getSentimentVeryDissatisfied(Icons.Outlined r20) {
        ImageVector r0 = _sentimentVeryDissatisfied;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SentimentVeryDissatisfied", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 13.5f);
        r12.curveToRelative(-2.33f, 0.0f, -4.31f, 1.46f, -5.11f, 3.5f);
        r12.horizontalLineToRelative(10.22f);
        r12.curveToRelative(-0.8f, -2.04f, -2.78f, -3.5f, -5.11f, -3.5f);
        r12.close();
        r12.moveTo(7.82f, 12.0f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(9.94f, 12.0f);
        r12.lineTo(11.0f, 10.94f);
        r12.lineTo(9.94f, 9.88f);
        r12.lineTo(11.0f, 8.82f);
        r12.lineTo(9.94f, 7.76f);
        r12.lineTo(8.88f, 8.82f);
        r12.lineTo(7.82f, 7.76f);
        r12.lineTo(6.76f, 8.82f);
        r12.lineToRelative(1.06f, 1.06f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.close();
        r12.moveTo(11.99f, 2.0f);
        r12.curveTo(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
        r12.reflectiveCurveTo(22.0f, 17.53f, 22.0f, 12.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        r12.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
        r12.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
        r12.close();
        r12.moveTo(16.18f, 7.76f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineToRelative(-1.06f, -1.06f);
        r12.lineTo(13.0f, 8.82f);
        r12.lineToRelative(1.06f, 1.06f);
        r12.lineTo(13.0f, 10.94f);
        r12.lineTo(14.06f, 12.0f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(16.18f, 12.0f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineToRelative(-1.06f, -1.06f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sentimentVeryDissatisfied = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
