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

/* JADX INFO: compiled from: TextRotationAngleup.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_textRotationAngleup", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TextRotationAngleup", "Landroidx/compose/material/icons/Icons$Filled;", "getTextRotationAngleup", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextRotationAngleupKt {
    private static ImageVector _textRotationAngleup;

    static {
    }

    public static final ImageVector getTextRotationAngleup(Icons.Filled r18) {
        ImageVector r0 = _textRotationAngleup;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.TextRotationAngleup", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(4.49f, 4.21f);
        r2.lineTo(3.43f, 5.27f);
        r2.lineTo(7.85f, 16.4f);
        r2.lineToRelative(1.48f, -1.48f);
        r2.lineToRelative(-0.92f, -2.19f);
        r2.lineToRelative(3.54f, -3.54f);
        r2.lineToRelative(2.19f, 0.92f);
        r2.lineToRelative(1.48f, -1.48f);
        r2.lineTo(4.49f, 4.21f);
        r2.close();
        r2.moveTo(7.58f, 11.01f);
        r2.lineTo(5.36f, 6.14f);
        r2.lineToRelative(4.87f, 2.23f);
        r2.lineToRelative(-2.65f, 2.64f);
        r2.close();
        r2.moveTo(20.57f, 9.33f);
        r2.horizontalLineToRelative(-4.24f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(-8.84f, 8.84f);
        r2.lineTo(10.32f, 21.0f);
        r2.lineToRelative(8.84f, -8.84f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineTo(20.57f, 9.33f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _textRotationAngleup = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
