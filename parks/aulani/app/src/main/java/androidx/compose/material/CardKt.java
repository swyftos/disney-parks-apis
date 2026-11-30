package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a`\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Card", "", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "elevation", "Landroidx/compose/ui/unit/Dp;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Card-F-jzlyU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Card-LPr_se0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CardKt {
    /* JADX INFO: renamed from: Card-F-jzlyU, reason: not valid java name */
    public static final void m2253CardFjzlyU(Modifier r12, CornerBasedShape r13, long r14, long r16, BorderStroke r18, float r19, Function2<? super Composer, ? super Integer, Unit> r20, Composer r21, int r22, int r23) {
        ComposerKt.sourceInformationMarkerStart(r21, -574573525, "C(Card)N(modifier,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,content)57@2450L6,58@2508L6,59@2550L32,64@2689L219:Card.kt#jmzs0o");
        if ((r23 & 1) == 0) goto L6;
        r12 = (Modifier) Modifier.Companion;
    L6:
        if ((r23 & 2) == 0) goto L8;
        r13 = MaterialTheme.INSTANCE.getShapes(r21, 6).getMedium();
    L8:
        Shape r1 = r13;
        if ((r23 & 4) == 0) goto L11;
        long r3 = MaterialTheme.INSTANCE.getColors(r21, 6).m2281getSurface0d7_KjU();
    L13:
        if ((r23 & 8) == 0) goto L15;
        long r5 = ColorsKt.m2295contentColorForek8zF_U(r3, r21, (r22 >> 6) & 14);
    L17:
        if ((r23 & 16) == 0) goto L19;
        BorderStroke r15 = null;
    L21:
        if ((r23 & 32) == 0) goto L23;
        float r7 = Dp.constructor-impl(1);
    L25:
        if (ComposerKt.isTraceInProgress() == false) goto L27;
        ComposerKt.traceEventStart(-574573525, r22, -1, "androidx.compose.material.Card (Card.kt:63)");
    L27:
        SurfaceKt.m2514SurfaceFjzlyU(r12, r1, r3, r5, r15, r7, r20, r21, r22 & 4194302, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
    L30:
        ComposerKt.sourceInformationMarkerEnd(r21);
        return;
    L23:
        r7 = r19;
        goto L25
    L19:
        r15 = r18;
        goto L21
    L15:
        r5 = r16;
        goto L17
    L11:
        r3 = r14;
        goto L13
    }

    /* JADX INFO: renamed from: Card-LPr_se0, reason: not valid java name */
    public static final void m2254CardLPr_se0(Function0<Unit> r20, Modifier r21, boolean r22, Shape r23, long r24, long r26, BorderStroke r28, float r29, MutableInteractionSource r30, Function2<? super Composer, ? super Integer, Unit> r31, Composer r32, int r33, int r34) {
        ComposerKt.sourceInformationMarkerStart(r32, -103820906, "C(Card)N(onClick,modifier,enabled,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,interactionSource,content)108@4647L6,109@4705L6,110@4747L32,116@4943L320:Card.kt#jmzs0o");
        if ((r34 & 2) == 0) goto L5;
        Modifier r2 = (Modifier) Modifier.Companion;
    L7:
        if ((r34 & 4) == 0) goto L9;
        boolean r4 = true;
    L11:
        if ((r34 & 8) == 0) goto L13;
        CornerBasedShape r6 = MaterialTheme.INSTANCE.getShapes(r32, 6).getMedium();
    L15:
        if ((r34 & 16) == 0) goto L17;
        long r7 = MaterialTheme.INSTANCE.getColors(r32, 6).m2281getSurface0d7_KjU();
    L19:
        if ((r34 & 32) == 0) goto L21;
        long r9 = ColorsKt.m2295contentColorForek8zF_U(r7, r32, (r33 >> 12) & 14);
    L22:
        MutableInteractionSource r13 = null;
        if ((r34 & 64) == 0) goto L25;
        BorderStroke r11 = null;
    L27:
        if ((r34 & 128) == 0) goto L29;
        float r5 = Dp.constructor-impl(1);
    L31:
        if ((r34 & 256) != 0) goto L35;
        r13 = r30;
    L35:
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventStart(-103820906, r33, -1, "androidx.compose.material.Card (Card.kt:115)");
    L37:
        long r18 = r9;
        float r10 = r5;
        long r8 = r7;
        SurfaceKt.m2515SurfaceLPr_se0(r20, r2, r4, r6, r8, r18, r11, r10, r13, r31, r32, r33 & 2147483646, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
    L40:
        ComposerKt.sourceInformationMarkerEnd(r32);
        return;
    L29:
        r5 = r29;
        goto L31
    L25:
        r11 = r28;
        goto L27
    L21:
        r9 = r26;
        goto L22
    L17:
        r7 = r24;
        goto L19
    L13:
        r6 = r23;
        goto L15
    L9:
        r4 = r22;
        goto L11
    L5:
        r2 = r21;
        goto L7
    }
}
