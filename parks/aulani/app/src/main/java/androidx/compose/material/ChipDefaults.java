package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0013Ji\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJi\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010\u001eR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010!\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010)\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b*\u0010\u0007R\u0013\u0010+\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b.\u0010\u0007¨\u0006/"}, d2 = {"Landroidx/compose/material/ChipDefaults;", "", "<init>", "()V", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "getMinHeight-D9Ej5fM", "()F", "F", "chipColors", "Landroidx/compose/material/ChipColors;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "chipColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ChipColors;", "outlinedChipColors", "outlinedChipColors-5tl4gsc", "filterChipColors", "Landroidx/compose/material/SelectableChipColors;", "leadingIconColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "filterChipColors-J08w3-E", "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/SelectableChipColors;", "outlinedFilterChipColors", "outlinedFilterChipColors-J08w3-E", "outlinedBorder", "Landroidx/compose/foundation/BorderStroke;", "getOutlinedBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "LeadingIconOpacity", "", "ContentOpacity", "OutlinedBorderOpacity", "OutlinedBorderSize", "getOutlinedBorderSize-D9Ej5fM", "LeadingIconSize", "getLeadingIconSize-D9Ej5fM", "SelectedIconSize", "getSelectedIconSize-D9Ej5fM", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChipDefaults {
    public static final int $stable = 0;
    public static final float ContentOpacity = 0.87f;
    public static final ChipDefaults INSTANCE = null;
    public static final float LeadingIconOpacity = 0.54f;
    private static final float LeadingIconSize = 0.0f;
    private static final float MinHeight = 0.0f;
    public static final float OutlinedBorderOpacity = 0.12f;
    private static final float OutlinedBorderSize = 0.0f;
    private static final float SelectedIconSize = 0.0f;

    private ChipDefaults() {
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2262getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: chipColors-5tl4gsc, reason: not valid java name */
    public final ChipColors m2259chipColors5tl4gsc(long r21, long r23, long r25, long r27, long r29, long r31, Composer r33, int r34, int r35) {
        ComposerKt.sourceInformationMarkerStart(r33, 1838505436, "C(chipColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,leadingIconContentColor:c#ui.graphics.Color,disabledBackgroundColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color,disabledLeadingIconContentColor:c#ui.graphics.Color)375@16985L6,377@17100L6,378@17161L6,381@17363L6,382@17423L8,383@17502L6,385@17608L8,387@17747L8:Chip.kt#jmzs0o");
        if ((r35 & 1) == 0) goto L5;
        long r7 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r33, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r33, 6).m2281getSurface0d7_KjU());
    L7:
        if ((r35 & 2) == 0) goto L9;
        long r9 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r33, 6).m2276getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r35 & 4) == 0) goto L13;
        long r11 = Color.copy-wmQWz5c$default(r9, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r35 & 8) == 0) goto L17;
        long r13 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r33, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r33, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r33, 6).m2281getSurface0d7_KjU());
    L19:
        if ((r35 & 16) == 0) goto L21;
        long r20 = r9;
        long r15 = Color.copy-wmQWz5c$default(r20, ContentAlpha.INSTANCE.getDisabled(r33, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L23:
        if ((r35 & 32) == 0) goto L25;
        long r22 = r11;
        long r17 = Color.copy-wmQWz5c$default(r22, ContentAlpha.INSTANCE.getDisabled(r33, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if (ComposerKt.isTraceInProgress() == false) goto L29;
        ComposerKt.traceEventStart(1838505436, r34, -1, "androidx.compose.material.ChipDefaults.chipColors (Chip.kt:389)");
    L29:
        DefaultChipColors r6 = new DefaultChipColors(r7, r9, r11, r13, r15, r17, null);
        if (ComposerKt.isTraceInProgress() == false) goto L32;
        ComposerKt.traceEventEnd();
    L32:
        ComposerKt.sourceInformationMarkerEnd(r33);
        return r6;
    L25:
        r17 = r31;
        goto L27
    L21:
        r15 = r29;
        goto L23
    L17:
        r13 = r27;
        goto L19
    L13:
        r11 = r25;
        goto L15
    L9:
        r9 = r23;
        goto L11
    L5:
        r7 = r21;
        goto L7
    }

    /* JADX INFO: renamed from: outlinedChipColors-5tl4gsc, reason: not valid java name */
    public final ChipColors m2265outlinedChipColors5tl4gsc(long r26, long r28, long r30, long r32, long r34, long r36, Composer r38, int r39, int r40) {
        ComposerKt.sourceInformationMarkerStart(r38, -1763922662, "C(outlinedChipColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,leadingIconContentColor:c#ui.graphics.Color,disabledBackgroundColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color,disabledLeadingIconContentColor:c#ui.graphics.Color)413@19076L6,414@19136L6,418@19418L8,420@19557L8,422@19617L371:Chip.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L5;
        long r4 = MaterialTheme.INSTANCE.getColors(r38, 6).m2281getSurface0d7_KjU();
    L7:
        if ((r40 & 2) == 0) goto L9;
        long r15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r38, 6).m2276getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r40 & 4) == 0) goto L13;
        long r6 = Color.copy-wmQWz5c$default(r15, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r40 & 8) == 0) goto L17;
        long r8 = r4;
    L19:
        if ((r40 & 16) == 0) goto L21;
        long r27 = r15;
        long r10 = Color.copy-wmQWz5c$default(r27, ContentAlpha.INSTANCE.getDisabled(r38, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L23:
        if ((r40 & 32) == 0) goto L25;
        long r29 = r6;
        long r7 = Color.copy-wmQWz5c$default(r29, ContentAlpha.INSTANCE.getDisabled(r38, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
        long r12 = r29;
    L27:
        if (ComposerKt.isTraceInProgress() == false) goto L29;
        ComposerKt.traceEventStart(-1763922662, r39, -1, "androidx.compose.material.ChipDefaults.outlinedChipColors (Chip.kt:422)");
    L29:
        long r2 = r4;
        long r5 = r15;
        long r23 = r12;
        long r13 = r7;
        ChipColors r0 = m2259chipColors5tl4gsc(r2, r5, r23, r8, r10, r13, r38, r39 & 4194302, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L32;
        ComposerKt.traceEventEnd();
    L32:
        ComposerKt.sourceInformationMarkerEnd(r38);
        return r0;
    L25:
        r12 = r6;
        r7 = r36;
        goto L27
    L21:
        r10 = r34;
        goto L23
    L17:
        r8 = r32;
        goto L19
    L13:
        r6 = r30;
        goto L15
    L9:
        r15 = r28;
        goto L11
    L5:
        r4 = r26;
        goto L7
    }

    /* JADX INFO: renamed from: filterChipColors-J08w3-E, reason: not valid java name */
    public final SelectableChipColors m2260filterChipColorsJ08w3E(long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, Composer r46, int r47, int r48) {
        ComposerKt.sourceInformationMarkerStart(r46, 830140629, "C(filterChipColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledBackgroundColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,selectedBackgroundColor:c#ui.graphics.Color,selectedContentColor:c#ui.graphics.Color,selectedLeadingIconColor:c#ui.graphics.Color)448@20997L6,450@21112L6,451@21173L6,454@21360L6,455@21420L8,456@21499L6,458@21605L8,460@21730L8,462@21829L6,466@22012L6,470@22197L6:Chip.kt#jmzs0o");
        if ((r48 & 1) == 0) goto L5;
        long r8 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r46, 6).m2281getSurface0d7_KjU());
    L7:
        if ((r48 & 2) == 0) goto L9;
        long r10 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r48 & 4) == 0) goto L13;
        long r12 = Color.copy-wmQWz5c$default(r10, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r48 & 8) == 0) goto L17;
        long r14 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r46, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r46, 6).m2281getSurface0d7_KjU());
    L19:
        if ((r48 & 16) == 0) goto L21;
        long r27 = r10;
        long r16 = Color.copy-wmQWz5c$default(r27, ContentAlpha.INSTANCE.getDisabled(r46, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L23:
        if ((r48 & 32) == 0) goto L25;
        long r29 = r12;
        long r18 = Color.copy-wmQWz5c$default(r29, ContentAlpha.INSTANCE.getDisabled(r46, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r48 & 64) == 0) goto L29;
        long r20 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), r8);
    L31:
        if ((r48 & 128) == 0) goto L33;
        long r22 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), r10);
    L35:
        if ((r48 & 256) == 0) goto L37;
        long r24 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), r12);
    L39:
        if (ComposerKt.isTraceInProgress() == false) goto L41;
        ComposerKt.traceEventStart(830140629, r47, -1, "androidx.compose.material.ChipDefaults.filterChipColors (Chip.kt:474)");
    L41:
        DefaultSelectableChipColors r7 = new DefaultSelectableChipColors(r8, r10, r12, r14, r16, r18, r20, r22, r24, null);
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventEnd();
    L44:
        ComposerKt.sourceInformationMarkerEnd(r46);
        return r7;
    L37:
        r24 = r44;
        goto L39
    L33:
        r22 = r42;
        goto L35
    L29:
        r20 = r40;
        goto L31
    L25:
        r18 = r38;
        goto L27
    L21:
        r16 = r36;
        goto L23
    L17:
        r14 = r34;
        goto L19
    L13:
        r12 = r32;
        goto L15
    L9:
        r10 = r30;
        goto L11
    L5:
        r8 = r28;
        goto L7
    }

    /* JADX INFO: renamed from: outlinedFilterChipColors-J08w3-E, reason: not valid java name */
    public final SelectableChipColors m2266outlinedFilterChipColorsJ08w3E(long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, Composer r46, int r47, int r48) {
        ComposerKt.sourceInformationMarkerStart(r46, 346878099, "C(outlinedFilterChipColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledBackgroundColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,selectedBackgroundColor:c#ui.graphics.Color,selectedContentColor:c#ui.graphics.Color,selectedLeadingIconColor:c#ui.graphics.Color)502@23909L6,503@23969L6,507@24228L8,509@24353L8,511@24452L6,515@24636L6,519@24821L6:Chip.kt#jmzs0o");
        if ((r48 & 1) == 0) goto L5;
        long r8 = MaterialTheme.INSTANCE.getColors(r46, 6).m2281getSurface0d7_KjU();
    L7:
        if ((r48 & 2) == 0) goto L9;
        long r10 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r48 & 4) == 0) goto L13;
        long r12 = Color.copy-wmQWz5c$default(r10, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r48 & 8) == 0) goto L17;
        long r14 = r8;
    L19:
        if ((r48 & 16) == 0) goto L21;
        long r27 = r10;
        long r16 = Color.copy-wmQWz5c$default(r27, ContentAlpha.INSTANCE.getDisabled(r46, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
    L23:
        if ((r48 & 32) == 0) goto L25;
        long r29 = r12;
        long r18 = Color.copy-wmQWz5c$default(r29, ContentAlpha.INSTANCE.getDisabled(r46, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r48 & 64) == 0) goto L29;
        long r20 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), r8);
    L31:
        if ((r48 & 128) == 0) goto L33;
        long r22 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), r10);
    L35:
        if ((r48 & 256) == 0) goto L37;
        long r24 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r46, 6).m2276getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), r12);
    L39:
        if (ComposerKt.isTraceInProgress() == false) goto L41;
        ComposerKt.traceEventStart(346878099, r47, -1, "androidx.compose.material.ChipDefaults.outlinedFilterChipColors (Chip.kt:523)");
    L41:
        DefaultSelectableChipColors r7 = new DefaultSelectableChipColors(r8, r10, r12, r14, r16, r18, r20, r22, r24, null);
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventEnd();
    L44:
        ComposerKt.sourceInformationMarkerEnd(r46);
        return r7;
    L37:
        r24 = r44;
        goto L39
    L33:
        r22 = r42;
        goto L35
    L29:
        r20 = r40;
        goto L31
    L25:
        r18 = r38;
        goto L27
    L21:
        r16 = r36;
        goto L23
    L17:
        r14 = r34;
        goto L19
    L13:
        r12 = r32;
        goto L15
    L9:
        r10 = r30;
        goto L11
    L5:
        r8 = r28;
        goto L7
    }

    public final BorderStroke getOutlinedBorder(Composer r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r9, -1650225597, "C(<get-outlinedBorder>)541@25750L6:Chip.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1650225597, r10, -1, "androidx.compose.material.ChipDefaults.<get-outlinedBorder> (Chip.kt:539)");
    L5:
        BorderStroke r8 = BorderStrokeKt.m380BorderStrokecXLIe8U(OutlinedBorderSize, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r9, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r8;
    }

    /* JADX INFO: renamed from: getOutlinedBorderSize-D9Ej5fM, reason: not valid java name */
    public final float m2263getOutlinedBorderSizeD9Ej5fM() {
        return OutlinedBorderSize;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2261getLeadingIconSizeD9Ej5fM() {
        return LeadingIconSize;
    }

    /* JADX INFO: renamed from: getSelectedIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2264getSelectedIconSizeD9Ej5fM() {
        return SelectedIconSize;
    }

    static {
        INSTANCE = new ChipDefaults();
        MinHeight = Dp.constructor-impl(32);
        OutlinedBorderSize = Dp.constructor-impl(1);
        LeadingIconSize = Dp.constructor-impl(20);
        SelectedIconSize = Dp.constructor-impl(18);
    }
}
