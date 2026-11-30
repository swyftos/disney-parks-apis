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

/* JADX INFO: compiled from: AssistantDirection.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_assistantDirection", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AssistantDirection", "Landroidx/compose/material/icons/Icons$Outlined;", "getAssistantDirection$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getAssistantDirection", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AssistantDirectionKt {
    private static ImageVector _assistantDirection;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.AssistantDirection", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.AssistantDirection", imports = {"androidx.compose.material.icons.automirrored.outlined.AssistantDirection"}))
    public static /* synthetic */ void getAssistantDirection$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getAssistantDirection(Icons.Outlined r19) {
        ImageVector r0 = _assistantDirection;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AssistantDirection", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 1.0f);
        r12.curveTo(5.9f, 1.0f, 1.0f, 5.9f, 1.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.9f, 11.0f, 11.0f, 11.0f);
        r12.reflectiveCurveToRelative(11.0f, -4.9f, 11.0f, -11.0f);
        r12.reflectiveCurveTo(18.1f, 1.0f, 12.0f, 1.0f);
        r12.close();
        r12.moveTo(12.0f, 21.0f);
        r12.curveToRelative(-4.99f, 0.0f, -9.0f, -4.01f, -9.0f, -9.0f);
        r12.reflectiveCurveToRelative(4.01f, -9.0f, 9.0f, -9.0f);
        r12.reflectiveCurveToRelative(9.0f, 4.01f, 9.0f, 9.0f);
        r12.reflectiveCurveTo(16.99f, 21.0f, 12.0f, 21.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.73f, 11.42f);
        r15.lineTo(12.54f, 4.2f);
        r15.curveToRelative(-0.36f, -0.27f, -0.8f, -0.27f, -1.15f, 0.0f);
        r15.lineTo(4.2f, 11.42f);
        r15.curveToRelative(-0.27f, 0.36f, -0.27f, 0.8f, 0.0f, 1.16f);
        r15.lineToRelative(7.19f, 7.22f);
        r15.curveToRelative(0.36f, 0.27f, 0.8f, 0.27f, 1.15f, 0.0f);
        r15.lineToRelative(7.19f, -7.22f);
        r15.curveTo(20.09f, 12.22f, 20.09f, 11.69f, 19.73f, 11.42f);
        r15.close();
        r15.moveTo(13.5f, 14.5f);
        r15.lineToRelative(-1.41f, -1.41f);
        r15.lineTo(13.17f, 12.0f);
        r15.horizontalLineTo(10.0f);
        r15.verticalLineToRelative(3.0f);
        r15.horizontalLineTo(8.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.curveToRelative(0.0f, -0.6f, 0.4f, -1.0f, 1.0f, -1.0f);
        r15.horizontalLineToRelative(4.17f);
        r15.lineToRelative(-1.09f, -1.09f);
        r15.lineTo(13.5f, 7.5f);
        r15.lineTo(17.0f, 11.0f);
        r15.lineTo(13.5f, 14.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _assistantDirection = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
