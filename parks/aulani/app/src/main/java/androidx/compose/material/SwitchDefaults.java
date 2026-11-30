package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/material/SwitchDefaults;", "", "<init>", "()V", "colors", "Landroidx/compose/material/SwitchColors;", "checkedThumbColor", "Landroidx/compose/ui/graphics/Color;", "checkedTrackColor", "checkedTrackAlpha", "", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "colors-SQMK_m0", "(JJFJJFJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SwitchColors;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SwitchDefaults {
    public static final int $stable = 0;
    public static final SwitchDefaults INSTANCE = null;

    static {
        INSTANCE = new SwitchDefaults();
    }

    private SwitchDefaults() {
    }

    /* JADX INFO: renamed from: colors-SQMK_m0, reason: not valid java name */
    public final SwitchColors m2538colorsSQMK_m0(long r23, long r25, float r27, long r28, long r30, float r32, long r33, long r35, long r37, long r39, Composer r41, int r42, int r43, int r44) {
        ComposerKt.sourceInformationMarkerStart(r41, -1032127534, "C(colors)N(checkedThumbColor:c#ui.graphics.Color,checkedTrackColor:c#ui.graphics.Color,checkedTrackAlpha,uncheckedThumbColor:c#ui.graphics.Color,uncheckedTrackColor:c#ui.graphics.Color,uncheckedTrackAlpha,disabledCheckedThumbColor:c#ui.graphics.Color,disabledCheckedTrackColor:c#ui.graphics.Color,disabledUncheckedThumbColor:c#ui.graphics.Color,disabledUncheckedTrackColor:c#ui.graphics.Color)318@13166L6,321@13338L6,322@13405L6,326@13583L8,327@13638L6,330@13771L8,331@13826L6,334@13963L8,335@14018L6,338@14155L8,339@14210L6:Switch.kt#jmzs0o");
        if ((r44 & 1) == 0) goto L5;
        long r5 = MaterialTheme.INSTANCE.getColors(r41, 6).m2280getSecondaryVariant0d7_KjU();
    L7:
        if ((r44 & 2) == 0) goto L9;
        long r7 = r5;
    L11:
        if ((r44 & 4) == 0) goto L13;
        float r2 = 0.54f;
    L15:
        if ((r44 & 8) == 0) goto L17;
        long r9 = MaterialTheme.INSTANCE.getColors(r41, 6).m2281getSurface0d7_KjU();
    L19:
        if ((r44 & 16) == 0) goto L21;
        long r11 = MaterialTheme.INSTANCE.getColors(r41, 6).m2276getOnSurface0d7_KjU();
    L23:
        if ((r44 & 32) == 0) goto L25;
        float r13 = 0.38f;
    L27:
        if ((r44 & 64) == 0) goto L29;
        long r22 = r5;
        long r6 = Color.copy-wmQWz5c$default(r22, ContentAlpha.INSTANCE.getDisabled(r41, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r14 = r22;
        long r3 = ColorKt.compositeOver--OWjLjI(r6, MaterialTheme.INSTANCE.getColors(r41, 6).m2281getSurface0d7_KjU());
    L31:
        if ((r44 & 128) == 0) goto L33;
        long r24 = r7;
        long r4 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(r24, ContentAlpha.INSTANCE.getDisabled(r41, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r41, 6).m2281getSurface0d7_KjU());
    L35:
        if ((r44 & 256) == 0) goto L37;
        long r26 = r9;
        long r8 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(r26, ContentAlpha.INSTANCE.getDisabled(r41, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r41, 6).m2281getSurface0d7_KjU());
    L39:
        if ((r44 & 512) == 0) goto L41;
        long r29 = r11;
        long r0 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(r29, ContentAlpha.INSTANCE.getDisabled(r41, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r41, 6).m2281getSurface0d7_KjU());
    L43:
        if (ComposerKt.isTraceInProgress() == false) goto L46;
        ComposerKt.traceEventStart(-1032127534, r42, r43, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:341)");
    L46:
        long r36 = r8;
        long r210 = r9;
        long r211 = r14;
        DefaultSwitchColors r1 = new DefaultSwitchColors(r211, Color.copy-wmQWz5c$default(r7, r2, 0.0f, 0.0f, 0.0f, 14, null), r210, Color.copy-wmQWz5c$default(r11, r13, 0.0f, 0.0f, 0.0f, 14, null), r3, Color.copy-wmQWz5c$default(r4, r2, 0.0f, 0.0f, 0.0f, 14, null), r36, Color.copy-wmQWz5c$default(r0, r13, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventEnd();
    L49:
        ComposerKt.sourceInformationMarkerEnd(r41);
        return r1;
    L41:
        r0 = r39;
        goto L43
    L37:
        r8 = r37;
        goto L39
    L33:
        r4 = r35;
        goto L35
    L29:
        r14 = r5;
        r3 = r33;
        goto L31
    L25:
        r13 = r32;
        goto L27
    L21:
        r11 = r30;
        goto L23
    L17:
        r9 = r28;
        goto L19
    L13:
        r2 = r27;
        goto L15
    L9:
        r7 = r25;
        goto L11
    L5:
        r5 = r23;
        goto L7
    }
}
