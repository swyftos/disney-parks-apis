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

/* JADX INFO: compiled from: SentimentNeutral.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sentimentNeutral", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SentimentNeutral", "Landroidx/compose/material/icons/Icons$Filled;", "getSentimentNeutral", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SentimentNeutralKt {
    private static ImageVector _sentimentNeutral;

    static {
    }

    public static final ImageVector getSentimentNeutral(Icons.Filled r20) {
        ImageVector r0 = _sentimentNeutral;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.SentimentNeutral", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.0f, 15.5f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineTo(9.0f);
        r2.verticalLineToRelative(-1.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(15.5f, 9.5f);
        r14.moveToRelative(-1.5f, 0.0f);
        r14.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r14.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(8.5f, 9.5f);
        r17.moveToRelative(-1.5f, 0.0f);
        r17.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r17.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r19 = StrokeCap.Companion.getButt-KaPHkGw();
        int r110 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r111 = new PathBuilder();
        r111.moveTo(11.99f, 2.0f);
        r111.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r111.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
        r111.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r111.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
        r111.close();
        r111.moveTo(12.0f, 20.0f);
        r111.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        r111.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
        r111.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        r111.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
        r111.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r111.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r19, r110, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sentimentNeutral = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
