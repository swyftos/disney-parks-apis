package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Divider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Divider", "", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "thickness", "Landroidx/compose/ui/unit/Dp;", "startIndent", "Divider-oMI9zvI", "(Landroidx/compose/ui/Modifier;JFFLandroidx/compose/runtime/Composer;II)V", "DividerAlpha", "", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DividerKt {
    private static final float DividerAlpha = 0.12f;

    public static /* synthetic */ Unit $r8$lambda$qn2ooAJgQtJWAynbiuQ_EgZT3Lw(Modifier r0, long r1, float r3, float r4, int r5, int r6, Composer r7, int r8) {
        return Divider_oMI9zvI$lambda$0(r0, r1, r3, r4, r5, r6, r7, r8);
    }

    private static final Unit Divider_oMI9zvI$lambda$0(Modifier r8, long r9, float r11, float r12, int r13, int r14, Composer r15, int r16) {
        m2311DivideroMI9zvI(r8, r9, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Divider-oMI9zvI, reason: not valid java name */
    public static final void m2311DivideroMI9zvI(Modifier r24, long r25, float r27, float r28, Composer r29, final int r30, final int r31) {
        Composer r1 = r29.startRestartGroup(-1249392198);
        ComposerKt.sourceInformation(r1, "C(Divider)N(modifier,color:c#ui.graphics.Color,thickness:c#ui.unit.Dp,startIndent:c#ui.unit.Dp)63@2271L94:Divider.kt#jmzs0o");
        int r2 = r31 & 1;
        if (r2 == 0) goto L6;
        int r4 = r30 | 6;
        Modifier r3 = r24;
    L14:
        if ((r30 & 48) != 0) goto L22;
        long r7 = r25;
        if ((r31 & 2) == 0) goto L18;
    L20:
        int r5 = 16;
    L21:
        r4 = r4 | r5;
    L23:
        int r6 = r31 & 4;
        if (r6 == 0) goto L27;
        r4 = r4 | 384;
    L33:
        float r9 = r27;
    L34:
        int r10 = r31 & 8;
        if (r10 == 0) goto L38;
        r4 = r4 | 3072;
    L44:
        float r11 = r28;
    L46:
        if ((r4 & 1171) == 1170) goto L48;
        boolean r12 = true;
    L50:
        if (r1.shouldExecute(r12, r4 & 1) == false) goto L86;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "47@1841L6");
        if ((r30 & 1) != 0) goto L54;
    L61:
        if (r2 == 0) goto L63;
        Modifier r8 = (Modifier) Modifier.Companion;
    L65:
        if ((r31 & 2) == 0) goto L67;
        r7 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r1, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
        r4 = r4 & (-113);
    L67:
        if (r6 == 0) goto L69;
        r9 = Dp.constructor-impl(1);
    L69:
        if (r10 != 0) goto L70;
    L60:
        float r17 = r11;
    L71:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L75;
        ComposerKt.traceEventStart(-1249392198, r4, -1, "androidx.compose.material.Divider (Divider.kt:50)");
    L75:
        if (r17 != 0.0f) goto L77;
        Modifier r13 = (Modifier) Modifier.Companion;
    L79:
        if (Dp.equals-impl0(r9, Dp.Companion.getHairline-D9Ej5fM()) == false) goto L81;
        r1.startReplaceGroup(-455967894);
        ComposerKt.sourceInformation(r1, "59@2198L7");
        CompositionLocal r14 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r1.consume(r14);
        ComposerKt.sourceInformationMarkerEnd(r1);
        float r16 = Dp.constructor-impl(1.0f / ((Density) r15).getDensity());
        r1.endReplaceGroup();
    L82:
        BoxKt.Box(BackgroundKt.m349backgroundbw27NRU$default(SizeKt.m1069height3ABfNKs(SizeKt.fillMaxWidth$default(r8.then(r13), 0.0f, 1, null), r16), r7, null, 2, null), r1, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L85;
        ComposerKt.traceEventEnd();
    L85:
        final float r18 = r17;
    L87:
        final float r19 = r9;
        ScopeUpdateScope r20 = r1.endRestartGroup();
        if (r20 == null) goto L91;
        final Modifier r21 = r8;
        final long r22 = r7;
        r20.updateScope(new DividerKt$$ExternalSyntheticLambda0(r21, r22, r19, r18, r30, r31));
        return;
    L91:
        return;
    L81:
        r1.startReplaceGroup(-455901337);
        r1.endReplaceGroup();
        r16 = r9;
        goto L82
    L77:
        r13 = PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, r17, 0.0f, 0.0f, 0.0f, 14, null);
        goto L79
    L70:
        r17 = Dp.constructor-impl(0);
        goto L71
    L63:
        r8 = r3;
        goto L65
    L54:
        if (r1.getDefaultsInvalid() == true) goto L61;
        r1.skipToGroupEnd();
        if ((r31 & 2) == 0) goto L59;
        r4 = r4 & (-113);
    L59:
        r8 = r3;
        goto L60
    L86:
        r1.skipToGroupEnd();
        r8 = r3;
        r18 = r11;
        goto L87
    L48:
        r12 = false;
        goto L50
    L38:
        if ((r30 & 3072) != 0) goto L44;
        r11 = r28;
        if (r1.changed(r11) == false) goto L42;
        int r110 = 2048;
    L43:
        r4 = r4 | r110;
        goto L46
    L42:
        r110 = 1024;
        goto L43
    L27:
        if ((r30 & 384) != 0) goto L33;
        r9 = r27;
        if (r1.changed(r9) == false) goto L31;
        int r111 = 256;
    L32:
        r4 = r4 | r111;
        goto L34
    L31:
        r111 = 128;
        goto L32
    L18:
        if (r1.changed(r7) == false) goto L20;
        r5 = 32;
        goto L21
    L22:
        r7 = r25;
        goto L23
    L6:
        if ((r30 & 6) != 0) goto L12;
        r3 = r24;
        if (r1.changed(r3) == false) goto L10;
        int r23 = 4;
    L11:
        r4 = r23 | r30;
        goto L14
    L10:
        r23 = 2;
        goto L11
    L12:
        r3 = r24;
        r4 = r30;
        goto L14
    }
}
