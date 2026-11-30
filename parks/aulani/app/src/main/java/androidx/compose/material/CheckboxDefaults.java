package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/CheckboxDefaults;", "", "<init>", "()V", "colors", "Landroidx/compose/material/CheckboxColors;", "checkedColor", "Landroidx/compose/ui/graphics/Color;", "uncheckedColor", "checkmarkColor", "disabledColor", "disabledIndeterminateColor", "colors-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/CheckboxColors;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CheckboxDefaults {
    public static final int $stable = 0;
    public static final CheckboxDefaults INSTANCE = null;

    static {
        INSTANCE = new CheckboxDefaults();
    }

    private CheckboxDefaults() {
    }

    /* JADX INFO: renamed from: colors-zjMxDiM, reason: not valid java name */
    public final CheckboxColors m2255colorszjMxDiM(long r32, long r34, long r36, long r38, long r40, Composer r42, int r43, int r44) {
        ComposerKt.sourceInformationMarkerStart(r42, 469524104, "C(colors)N(checkedColor:c#ui.graphics.Color,uncheckedColor:c#ui.graphics.Color,checkmarkColor:c#ui.graphics.Color,disabledColor:c#ui.graphics.Color,disabledIndeterminateColor:c#ui.graphics.Color)220@9357L6,221@9421L6,222@9504L6,223@9565L6,223@9608L8,224@9702L8,226@9752L922:Checkbox.kt#jmzs0o");
        if ((r44 & 1) == 0) goto L5;
        long r12 = MaterialTheme.INSTANCE.getColors(r42, 6).m2279getSecondary0d7_KjU();
    L7:
        if ((r44 & 2) == 0) goto L9;
        long r5 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r42, 6).m2276getOnSurface0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r44 & 4) == 0) goto L13;
        long r8 = MaterialTheme.INSTANCE.getColors(r42, 6).m2281getSurface0d7_KjU();
    L15:
        if ((r44 & 8) == 0) goto L17;
        long r10 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r42, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r42, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L19:
        if ((r44 & 16) == 0) goto L21;
        long r31 = r12;
        long r13 = Color.copy-wmQWz5c$default(r31, ContentAlpha.INSTANCE.getDisabled(r42, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r14 = r31;
    L23:
        if (ComposerKt.isTraceInProgress() == false) goto L25;
        ComposerKt.traceEventStart(469524104, r43, -1, "androidx.compose.material.CheckboxDefaults.colors (Checkbox.kt:225)");
    L25:
        ComposerKt.sourceInformationMarkerStart(r42, 241113730, "CC(remember):Checkbox.kt#9igjgp");
        if (((r43 & 14) ^ 6) <= 4) goto L30;
        if (r42.changed(r14) == false) goto L30;
    L31:
        boolean r2 = true;
    L34:
        if (((r43 & 112) ^ 48) <= 32) goto L38;
        if (r42.changed(r5) == false) goto L38;
    L39:
        boolean r3 = true;
    L41:
        boolean r4 = r2 | r3;
        if (((r43 & 896) ^ 384) <= 256) goto L46;
        if (r42.changed(r8) == false) goto L46;
    L47:
        boolean r6 = true;
    L49:
        boolean r7 = r4 | r6;
        if (((r43 & 7168) ^ 3072) <= 2048) goto L54;
        if (r42.changed(r10) == false) goto L54;
    L55:
        boolean r9 = true;
    L57:
        boolean r11 = r7 | r9;
        if (((57344 & r43) ^ 24576) <= 16384) goto L62;
        if (r42.changed(r13) == false) goto L62;
    L63:
        boolean r15 = true;
    L65:
        boolean r1 = r11 | r15;
        Object r16 = r42.rememberedValue();
        if (r1 == false) goto L68;
    L69:
        long r17 = Color.copy-wmQWz5c$default(r8, 0.0f, 0.0f, 0.0f, 0.0f, 14, null);
        long r33 = r14;
        long r18 = Color.copy-wmQWz5c$default(r33, 0.0f, 0.0f, 0.0f, 0.0f, 14, null);
        long r35 = r10;
        long r20 = r13;
        DefaultCheckboxColors r19 = new DefaultCheckboxColors(r8, r17, r33, r18, r35, Color.copy-wmQWz5c$default(r35, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), r20, r33, r5, r35, r13, null);
        r42.updateRememberedValue(r19);
        r16 = r19;
    L70:
        DefaultCheckboxColors r21 = (DefaultCheckboxColors) r16;
        ComposerKt.sourceInformationMarkerEnd(r42);
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
    L73:
        ComposerKt.sourceInformationMarkerEnd(r42);
        return r21;
    L68:
        if (r16 != Composer.Companion.getEmpty()) goto L70;
    L62:
        if ((r43 & 24576) == 16384) goto L63;
        r15 = false;
    L54:
        if ((r43 & 3072) == 2048) goto L55;
        r9 = false;
    L46:
        if ((r43 & 384) == 256) goto L47;
        r6 = false;
    L38:
        if ((r43 & 48) == 32) goto L39;
        r3 = false;
    L30:
        if ((r43 & 6) == 4) goto L31;
        r2 = false;
        goto L34
    L21:
        r14 = r12;
        r13 = r40;
        goto L23
    L17:
        r10 = r38;
        goto L19
    L13:
        r8 = r36;
        goto L15
    L9:
        r5 = r34;
        goto L11
    L5:
        r12 = r32;
        goto L7
    }
}
