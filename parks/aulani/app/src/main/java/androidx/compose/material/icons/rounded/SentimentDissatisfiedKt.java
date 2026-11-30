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

/* JADX INFO: compiled from: SentimentDissatisfied.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sentimentDissatisfied", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SentimentDissatisfied", "Landroidx/compose/material/icons/Icons$Rounded;", "getSentimentDissatisfied", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SentimentDissatisfiedKt {
    private static ImageVector _sentimentDissatisfied;

    static {
    }

    public static final ImageVector getSentimentDissatisfied(Icons.Rounded r20) {
        ImageVector r0 = _sentimentDissatisfied;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SentimentDissatisfied", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.5f, 9.5f);
        r12.moveToRelative(-1.5f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(8.5f, 9.5f);
        r15.moveToRelative(-1.5f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(11.99f, 2.0f);
        r18.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r18.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
        r18.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r18.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
        r18.close();
        r18.moveTo(12.0f, 20.0f);
        r18.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        r18.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
        r18.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        r18.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
        r18.close();
        r18.moveTo(12.0f, 14.0f);
        r18.curveToRelative(-1.9f, 0.0f, -3.63f, 0.97f, -4.65f, 2.58f);
        r18.curveToRelative(-0.22f, 0.35f, -0.11f, 0.81f, 0.24f, 1.03f);
        r18.curveToRelative(0.35f, 0.22f, 0.81f, 0.11f, 1.03f, -0.24f);
        r18.curveToRelative(0.74f, -1.18f, 2.0f, -1.88f, 3.38f, -1.88f);
        r18.reflectiveCurveToRelative(2.64f, 0.7f, 3.38f, 1.88f);
        r18.curveToRelative(0.14f, 0.23f, 0.39f, 0.35f, 0.64f, 0.35f);
        r18.curveToRelative(0.14f, 0.0f, 0.27f, -0.04f, 0.4f, -0.11f);
        r18.curveToRelative(0.35f, -0.22f, 0.46f, -0.68f, 0.24f, -1.03f);
        r18.curveTo(15.63f, 14.96f, 13.9f, 14.0f, 12.0f, 14.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sentimentDissatisfied = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
