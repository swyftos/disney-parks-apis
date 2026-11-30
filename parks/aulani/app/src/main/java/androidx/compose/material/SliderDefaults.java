package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/material/SliderDefaults;", "", "<init>", "()V", "colors", "Landroidx/compose/material/SliderColors;", "thumbColor", "Landroidx/compose/ui/graphics/Color;", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "colors-q0g_0yA", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SliderColors;", "InactiveTrackAlpha", "", "DisabledInactiveTrackAlpha", "DisabledActiveTrackAlpha", "TickAlpha", "DisabledTickAlpha", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SliderDefaults {
    public static final int $stable = 0;
    public static final float DisabledActiveTrackAlpha = 0.32f;
    public static final float DisabledInactiveTrackAlpha = 0.12f;
    public static final float DisabledTickAlpha = 0.12f;
    public static final SliderDefaults INSTANCE = null;
    public static final float InactiveTrackAlpha = 0.24f;
    public static final float TickAlpha = 0.54f;

    static {
        INSTANCE = new SliderDefaults();
    }

    private SliderDefaults() {
    }

    /* JADX INFO: renamed from: colors-q0g_0yA, reason: not valid java name */
    public final SliderColors m2476colorsq0g_0yA(long r31, long r33, long r35, long r37, long r39, long r41, long r43, long r45, long r47, long r49, Composer r51, int r52, int r53, int r54) {
        ComposerKt.sourceInformationMarkerStart(r51, 436017687, "C(colors)N(thumbColor:c#ui.graphics.Color,disabledThumbColor:c#ui.graphics.Color,activeTrackColor:c#ui.graphics.Color,inactiveTrackColor:c#ui.graphics.Color,disabledActiveTrackColor:c#ui.graphics.Color,disabledInactiveTrackColor:c#ui.graphics.Color,activeTickColor:c#ui.graphics.Color,inactiveTickColor:c#ui.graphics.Color,disabledActiveTickColor:c#ui.graphics.Color,disabledInactiveTickColor:c#ui.graphics.Color)588@25750L6,590@25828L6,591@25888L8,592@25943L6,593@26008L6,596@26179L6,599@26392L33:Slider.kt#jmzs0o");
        if ((r54 & 1) == 0) goto L5;
        long r9 = MaterialTheme.INSTANCE.getColors(r51, 6).m2277getPrimary0d7_KjU();
    L7:
        if ((r54 & 2) == 0) goto L9;
        long r11 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r51, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r51, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r51, 6).m2281getSurface0d7_KjU());
    L11:
        if ((r54 & 4) == 0) goto L13;
        long r13 = MaterialTheme.INSTANCE.getColors(r51, 6).m2277getPrimary0d7_KjU();
    L15:
        if ((r54 & 8) == 0) goto L17;
        long r15 = Color.copy-wmQWz5c$default(r13, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
    L19:
        if ((r54 & 16) == 0) goto L21;
        long r17 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r51, 6).m2276getOnSurface0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
    L23:
        if ((r54 & 32) == 0) goto L25;
        long r19 = Color.copy-wmQWz5c$default(r17, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r54 & 64) == 0) goto L29;
        long r21 = Color.copy-wmQWz5c$default(ColorsKt.m2295contentColorForek8zF_U(r13, r51, (r52 >> 6) & 14), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L31:
        if ((r54 & 128) == 0) goto L33;
        long r23 = Color.copy-wmQWz5c$default(r13, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L35:
        if ((r54 & 256) == 0) goto L37;
        long r25 = Color.copy-wmQWz5c$default(r21, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
    L39:
        if ((r54 & 512) == 0) goto L41;
        long r27 = Color.copy-wmQWz5c$default(r19, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
    L43:
        if (ComposerKt.isTraceInProgress() == false) goto L45;
        ComposerKt.traceEventStart(436017687, r52, r53, "androidx.compose.material.SliderDefaults.colors (Slider.kt:605)");
    L45:
        DefaultSliderColors r8 = new DefaultSliderColors(r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, null);
        if (ComposerKt.isTraceInProgress() == false) goto L48;
        ComposerKt.traceEventEnd();
    L48:
        ComposerKt.sourceInformationMarkerEnd(r51);
        return r8;
    L41:
        r27 = r49;
        goto L43
    L37:
        r25 = r47;
        goto L39
    L33:
        r23 = r45;
        goto L35
    L29:
        r21 = r43;
        goto L31
    L25:
        r19 = r41;
        goto L27
    L21:
        r17 = r39;
        goto L23
    L17:
        r15 = r37;
        goto L19
    L13:
        r13 = r35;
        goto L15
    L9:
        r11 = r33;
        goto L11
    L5:
        r9 = r31;
        goto L7
    }
}
