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

/* JADX INFO: compiled from: AssistantDirection.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_assistantDirection", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AssistantDirection", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getAssistantDirection", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AssistantDirectionKt {
    private static ImageVector _assistantDirection;

    static {
    }

    public static final ImageVector getAssistantDirection(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _assistantDirection;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.AssistantDirection", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 3.0f);
        r12.curveToRelative(-4.99f, 0.0f, -9.0f, 4.01f, -9.0f, 9.0f);
        r12.reflectiveCurveToRelative(4.01f, 9.0f, 9.0f, 9.0f);
        r12.reflectiveCurveToRelative(9.0f, -4.01f, 9.0f, -9.0f);
        r12.reflectiveCurveTo(16.99f, 3.0f, 12.0f, 3.0f);
        r12.close();
        r12.moveTo(12.54f, 19.8f);
        r12.curveToRelative(-0.35f, 0.27f, -0.79f, 0.27f, -1.15f, 0.0f);
        r12.lineTo(4.2f, 12.58f);
        r12.curveToRelative(-0.27f, -0.36f, -0.27f, -0.8f, 0.0f, -1.16f);
        r12.lineToRelative(7.19f, -7.22f);
        r12.curveToRelative(0.35f, -0.27f, 0.79f, -0.27f, 1.15f, 0.0f);
        r12.lineToRelative(7.19f, 7.22f);
        r12.curveToRelative(0.36f, 0.27f, 0.36f, 0.8f, 0.0f, 1.16f);
        r12.lineTo(12.54f, 19.8f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 1.0f);
        r15.curveTo(5.9f, 1.0f, 1.0f, 5.9f, 1.0f, 12.0f);
        r15.reflectiveCurveToRelative(4.9f, 11.0f, 11.0f, 11.0f);
        r15.reflectiveCurveToRelative(11.0f, -4.9f, 11.0f, -11.0f);
        r15.reflectiveCurveTo(18.1f, 1.0f, 12.0f, 1.0f);
        r15.close();
        r15.moveTo(12.0f, 21.0f);
        r15.curveToRelative(-4.99f, 0.0f, -9.0f, -4.01f, -9.0f, -9.0f);
        r15.reflectiveCurveToRelative(4.01f, -9.0f, 9.0f, -9.0f);
        r15.reflectiveCurveToRelative(9.0f, 4.01f, 9.0f, 9.0f);
        r15.reflectiveCurveTo(16.99f, 21.0f, 12.0f, 21.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.73f, 11.42f);
        r18.lineTo(12.54f, 4.2f);
        r18.curveToRelative(-0.36f, -0.27f, -0.8f, -0.27f, -1.15f, 0.0f);
        r18.lineTo(4.2f, 11.42f);
        r18.curveToRelative(-0.27f, 0.36f, -0.27f, 0.8f, 0.0f, 1.16f);
        r18.lineToRelative(7.19f, 7.22f);
        r18.curveToRelative(0.36f, 0.27f, 0.8f, 0.27f, 1.15f, 0.0f);
        r18.lineToRelative(7.19f, -7.22f);
        r18.curveTo(20.09f, 12.22f, 20.09f, 11.69f, 19.73f, 11.42f);
        r18.close();
        r18.moveTo(13.5f, 14.5f);
        r18.verticalLineTo(12.0f);
        r18.horizontalLineTo(10.0f);
        r18.verticalLineToRelative(3.0f);
        r18.horizontalLineTo(8.0f);
        r18.verticalLineToRelative(-4.0f);
        r18.curveToRelative(0.0f, -0.6f, 0.4f, -1.0f, 1.0f, -1.0f);
        r18.horizontalLineToRelative(4.5f);
        r18.verticalLineTo(7.5f);
        r18.lineTo(17.0f, 11.0f);
        r18.lineTo(13.5f, 14.5f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _assistantDirection = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
