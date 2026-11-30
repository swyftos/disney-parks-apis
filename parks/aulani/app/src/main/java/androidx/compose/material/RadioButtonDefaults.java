package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material/RadioButtonDefaults;", "", "<init>", "()V", "colors", "Landroidx/compose/material/RadioButtonColors;", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledColor", "colors-RGew2ao", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/RadioButtonColors;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RadioButtonDefaults {
    public static final int $stable = 0;
    public static final RadioButtonDefaults INSTANCE = null;

    static {
        INSTANCE = new RadioButtonDefaults();
    }

    private RadioButtonDefaults() {
    }

    /* JADX INFO: renamed from: colors-RGew2ao, reason: not valid java name */
    public final RadioButtonColors m2457colorsRGew2ao(long r21, long r23, long r25, Composer r27, int r28, int r29) {
        ComposerKt.sourceInformationMarkerStart(r27, 1370708026, "C(colors)N(selectedColor:c#ui.graphics.Color,unselectedColor:c#ui.graphics.Color,disabledColor:c#ui.graphics.Color)158@6429L6,159@6494L6,160@6576L6,160@6619L8,162@6672L151:RadioButton.kt#jmzs0o");
        if ((r29 & 1) == 0) goto L5;
        long r8 = MaterialTheme.INSTANCE.getColors(r27, 6).m2279getSecondary0d7_KjU();
    L7:
        if ((r29 & 2) == 0) goto L9;
        long r10 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r27, 6).m2276getOnSurface0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r29 & 4) == 0) goto L13;
        long r12 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r27, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r27, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventStart(1370708026, r28, -1, "androidx.compose.material.RadioButtonDefaults.colors (RadioButton.kt:161)");
    L17:
        ComposerKt.sourceInformationMarkerStart(r27, -1304536623, "CC(remember):RadioButton.kt#9igjgp");
        boolean r4 = false;
        if (((r28 & 14) ^ 6) <= 4) goto L22;
        if (r27.changed(r8) == false) goto L22;
    L23:
        boolean r2 = true;
    L26:
        if (((r28 & 112) ^ 48) <= 32) goto L30;
        if (r27.changed(r10) == false) goto L30;
    L31:
        boolean r3 = true;
    L33:
        boolean r5 = r2 | r3;
        if (((r28 & 896) ^ 384) <= 256) goto L38;
        if (r27.changed(r12) == false) goto L38;
    L39:
        r4 = true;
    L40:
        boolean r1 = r5 | r4;
        Object r6 = r27.rememberedValue();
        if (r1 == false) goto L43;
    L44:
        DefaultRadioButtonColors r7 = new DefaultRadioButtonColors(r8, r10, r12, null);
        r27.updateRememberedValue(r7);
        r6 = r7;
    L45:
        DefaultRadioButtonColors r9 = (DefaultRadioButtonColors) r6;
        ComposerKt.sourceInformationMarkerEnd(r27);
        if (ComposerKt.isTraceInProgress() == false) goto L48;
        ComposerKt.traceEventEnd();
    L48:
        ComposerKt.sourceInformationMarkerEnd(r27);
        return r9;
    L43:
        if (r6 != Composer.Companion.getEmpty()) goto L45;
    L38:
        if ((r28 & 384) != 256) goto L40;
    L30:
        if ((r28 & 48) == 32) goto L31;
        r3 = false;
    L22:
        if ((r28 & 6) == 4) goto L23;
        r2 = false;
        goto L26
    L13:
        r12 = r25;
        goto L15
    L9:
        r10 = r23;
        goto L11
    L5:
        r8 = r21;
        goto L7
    }
}
