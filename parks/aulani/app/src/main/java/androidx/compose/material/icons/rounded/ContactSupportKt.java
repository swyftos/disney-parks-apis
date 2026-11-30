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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_contactSupport", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ContactSupport", "Landroidx/compose/material/icons/Icons$Rounded;", "getContactSupport$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getContactSupport", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContactSupportKt {
    private static ImageVector _contactSupport;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.ContactSupport", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.ContactSupport", imports = {"androidx.compose.material.icons.automirrored.rounded.ContactSupport"}))
    public static /* synthetic */ void getContactSupport$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getContactSupport(Icons.Rounded r19) {
        ImageVector r0 = _contactSupport;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ContactSupport", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.5f, 2.0f);
        r12.curveTo(6.81f, 2.0f, 3.0f, 5.81f, 3.0f, 10.5f);
        r12.reflectiveCurveTo(6.81f, 19.0f, 11.5f, 19.0f);
        r12.horizontalLineToRelative(0.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(4.86f, -2.34f, 8.0f, -7.0f, 8.0f, -11.5f);
        r12.curveTo(20.0f, 5.81f, 16.19f, 2.0f, 11.5f, 2.0f);
        r12.close();
        r12.moveTo(12.5f, 16.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(12.9f, 11.72f);
        r12.curveToRelative(-0.01f, 0.01f, -0.02f, 0.03f, -0.03f, 0.05f);
        r12.curveToRelative(-0.05f, 0.08f, -0.1f, 0.16f, -0.14f, 0.24f);
        r12.curveToRelative(-0.02f, 0.03f, -0.03f, 0.07f, -0.04f, 0.11f);
        r12.curveToRelative(-0.03f, 0.07f, -0.06f, 0.14f, -0.08f, 0.21f);
        r12.curveToRelative(-0.07f, 0.21f, -0.1f, 0.43f, -0.1f, 0.68f);
        r12.lineTo(10.5f, 13.01f);
        r12.curveToRelative(0.0f, -0.51f, 0.08f, -0.94f, 0.2f, -1.3f);
        r12.curveToRelative(0.0f, -0.01f, 0.0f, -0.02f, 0.01f, -0.03f);
        r12.curveToRelative(0.01f, -0.04f, 0.04f, -0.06f, 0.05f, -0.1f);
        r12.curveToRelative(0.06f, -0.16f, 0.13f, -0.3f, 0.22f, -0.44f);
        r12.curveToRelative(0.03f, -0.05f, 0.07f, -0.1f, 0.1f, -0.15f);
        r12.curveToRelative(0.03f, -0.04f, 0.05f, -0.09f, 0.08f, -0.12f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.curveToRelative(0.84f, -1.1f, 2.21f, -1.44f, 2.32f, -2.68f);
        r12.curveToRelative(0.09f, -0.98f, -0.61f, -1.93f, -1.57f, -2.13f);
        r12.curveToRelative(-1.04f, -0.22f, -1.98f, 0.39f, -2.3f, 1.28f);
        r12.curveToRelative(-0.14f, 0.36f, -0.47f, 0.65f, -0.88f, 0.65f);
        r12.horizontalLineToRelative(-0.2f);
        r12.curveToRelative(-0.6f, 0.0f, -1.04f, -0.59f, -0.87f, -1.17f);
        r12.curveToRelative(0.55f, -1.82f, 2.37f, -3.09f, 4.43f, -2.79f);
        r12.curveToRelative(1.69f, 0.25f, 3.04f, 1.64f, 3.33f, 3.33f);
        r12.curveToRelative(0.44f, 2.44f, -1.63f, 3.03f, -2.53f, 4.35f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _contactSupport = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
