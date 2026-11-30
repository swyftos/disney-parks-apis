package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001fJ+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0017¢\u0006\u0002\u0010\"J#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001fJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0017¢\u0006\u0002\u0010\"J+\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0017¢\u0006\u0002\u0010\"J\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010$J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010$J+\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0017¢\u0006\u0002\u0010\"J\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010$J\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010$J\u0013\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0016\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0017\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001a¨\u0006,²\u0006\n\u0010-\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/DefaultTextFieldColors;", "Landroidx/compose/material/TextFieldColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "backgroundColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "Landroidx/compose/runtime/State;", "enabled", "", "isError", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "indicatorColor", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "labelColor", "error", "equals", "other", "", "hashCode", "", "material", "focused"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultTextFieldColors implements TextFieldColors {
    private final long backgroundColor;
    private final long cursorColor;
    private final long disabledIndicatorColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconColor;
    private final long disabledPlaceholderColor;
    private final long disabledTextColor;
    private final long disabledTrailingIconColor;
    private final long errorCursorColor;
    private final long errorIndicatorColor;
    private final long errorLabelColor;
    private final long errorLeadingIconColor;
    private final long errorTrailingIconColor;
    private final long focusedIndicatorColor;
    private final long focusedLabelColor;
    private final long leadingIconColor;
    private final long placeholderColor;
    private final long textColor;
    private final long trailingIconColor;
    private final long unfocusedIndicatorColor;
    private final long unfocusedLabelColor;

    public /* synthetic */ DefaultTextFieldColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, DefaultConstructorMarker r43) {
        this(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41);
    }

    private DefaultTextFieldColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41) {
        this.textColor = r1;
        this.disabledTextColor = r3;
        this.cursorColor = r5;
        this.errorCursorColor = r7;
        this.focusedIndicatorColor = r9;
        this.unfocusedIndicatorColor = r11;
        this.errorIndicatorColor = r13;
        this.disabledIndicatorColor = r15;
        this.leadingIconColor = r17;
        this.disabledLeadingIconColor = r19;
        this.errorLeadingIconColor = r21;
        this.trailingIconColor = r23;
        this.disabledTrailingIconColor = r25;
        this.errorTrailingIconColor = r27;
        this.backgroundColor = r29;
        this.focusedLabelColor = r31;
        this.unfocusedLabelColor = r33;
        this.disabledLabelColor = r35;
        this.errorLabelColor = r37;
        this.placeholderColor = r39;
        this.disabledPlaceholderColor = r41;
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> leadingIconColor(boolean r4, boolean r5, Composer r6, int r7) {
        r6.startReplaceGroup(1016171324);
        ComposerKt.sourceInformation(r6, "C(leadingIconColor)N(enabled,isError)773@35871L207:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1016171324, r7, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:772)");
    L5:
        if (r4 == true) goto L7;
        long r3 = this.disabledLeadingIconColor;
    L10:
        State<Color> r8 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        r6.endReplaceGroup();
        return r8;
    L7:
        if (r5 == false) goto L9;
        r3 = this.errorLeadingIconColor;
        goto L10
    L9:
        r3 = this.leadingIconColor;
        goto L10
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> leadingIconColor(boolean r3, boolean r4, InteractionSource r5, Composer r6, int r7) {
        r6.startReplaceGroup(-1519634405);
        ComposerKt.sourceInformation(r6, "C(leadingIconColor)N(enabled,isError,interactionSource)788@36272L207:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1519634405, r7, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:787)");
    L5:
        if (r3 == true) goto L7;
        long r2 = this.disabledLeadingIconColor;
    L10:
        State<Color> r8 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r2), r6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        r6.endReplaceGroup();
        return r8;
    L7:
        if (r4 == false) goto L9;
        r2 = this.errorLeadingIconColor;
        goto L10
    L9:
        r2 = this.leadingIconColor;
        goto L10
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> trailingIconColor(boolean r4, boolean r5, Composer r6, int r7) {
        r6.startReplaceGroup(225259054);
        ComposerKt.sourceInformation(r6, "C(trailingIconColor)N(enabled,isError)800@36658L210:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(225259054, r7, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:799)");
    L5:
        if (r4 == true) goto L7;
        long r3 = this.disabledTrailingIconColor;
    L10:
        State<Color> r8 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        r6.endReplaceGroup();
        return r8;
    L7:
        if (r5 == false) goto L9;
        r3 = this.errorTrailingIconColor;
        goto L10
    L9:
        r3 = this.trailingIconColor;
        goto L10
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> trailingIconColor(boolean r3, boolean r4, InteractionSource r5, Composer r6, int r7) {
        r6.startReplaceGroup(1383318157);
        ComposerKt.sourceInformation(r6, "C(trailingIconColor)N(enabled,isError,interactionSource)815@37063L210:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1383318157, r7, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:814)");
    L5:
        if (r3 == true) goto L7;
        long r2 = this.disabledTrailingIconColor;
    L10:
        State<Color> r8 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r2), r6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        r6.endReplaceGroup();
        return r8;
    L7:
        if (r4 == false) goto L9;
        r2 = this.errorTrailingIconColor;
        goto L10
    L9:
        r2 = this.trailingIconColor;
        goto L10
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> indicatorColor(boolean r10, boolean r11, InteractionSource r12, Composer r13, int r14) {
        r13.startReplaceGroup(998675979);
        ComposerKt.sourceInformation(r13, "C(indicatorColor)N(enabled,isError,interactionSource)830@37491L25:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(998675979, r14, -1, "androidx.compose.material.DefaultTextFieldColors.indicatorColor (TextFieldDefaults.kt:829)");
    L5:
        State<Boolean> r15 = FocusInteractionKt.collectIsFocusedAsState(r12, r13, (r14 >> 6) & 14);
        if (r10 == true) goto L9;
        long r16 = this.disabledIndicatorColor;
    L8:
        long r1 = r16;
        if (r10 == false) goto L18;
        r13.startReplaceGroup(318144948);
        ComposerKt.sourceInformation(r13, "840@37814L75");
        Composer r6 = r13;
        State<Color> r9 = SingleValueAnimationKt.m204animateColorAsStateeuL9pac(r1, AnimationSpecKt.tween$default(TextFieldImplKt.AnimationDuration, 0, null, 6, null), null, null, r6, 48, 12);
        r6.endReplaceGroup();
    L20:
        if (ComposerKt.isTraceInProgress() == false) goto L22;
        ComposerKt.traceEventEnd();
    L22:
        r6.endReplaceGroup();
        return r9;
    L18:
        r6 = r13;
        r6.startReplaceGroup(318247806);
        ComposerKt.sourceInformation(r6, "842@37919L33");
        r9 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r1), r6, 0);
        r6.endReplaceGroup();
        goto L20
    L9:
        if (r11 == false) goto L12;
        r16 = this.errorIndicatorColor;
        goto L8
    L12:
        if (indicatorColor$lambda$0(r15) == false) goto L14;
        r16 = this.focusedIndicatorColor;
        goto L8
    L14:
        r16 = this.unfocusedIndicatorColor;
        goto L8
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> backgroundColor(boolean r3, Composer r4, int r5) {
        r4.startReplaceGroup(-1423938813);
        ComposerKt.sourceInformation(r4, "C(backgroundColor)N(enabled)848@38068L37:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1423938813, r5, -1, "androidx.compose.material.DefaultTextFieldColors.backgroundColor (TextFieldDefaults.kt:847)");
    L5:
        State<Color> r2 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(this.backgroundColor), r4, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        r4.endReplaceGroup();
        return r2;
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> placeholderColor(boolean r4, Composer r5, int r6) {
        r5.startReplaceGroup(264799724);
        ComposerKt.sourceInformation(r5, "C(placeholderColor)N(enabled)853@38212L81:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(264799724, r6, -1, "androidx.compose.material.DefaultTextFieldColors.placeholderColor (TextFieldDefaults.kt:852)");
    L5:
        if (r4 == false) goto L7;
        long r3 = this.placeholderColor;
    L8:
        State<Color> r7 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r5, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventEnd();
    L11:
        r5.endReplaceGroup();
        return r7;
    L7:
        r3 = this.disabledPlaceholderColor;
        goto L8
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> labelColor(boolean r4, boolean r5, InteractionSource r6, Composer r7, int r8) {
        r7.startReplaceGroup(727091888);
        ComposerKt.sourceInformation(r7, "C(labelColor)N(enabled,error,interactionSource)862@38505L25,871@38783L33:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(727091888, r8, -1, "androidx.compose.material.DefaultTextFieldColors.labelColor (TextFieldDefaults.kt:861)");
    L5:
        State<Boolean> r9 = FocusInteractionKt.collectIsFocusedAsState(r6, r7, (r8 >> 6) & 14);
        if (r4 == true) goto L8;
        long r3 = this.disabledLabelColor;
    L14:
        State<Color> r10 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r7, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        r7.endReplaceGroup();
        return r10;
    L8:
        if (r5 == false) goto L11;
        r3 = this.errorLabelColor;
        goto L14
    L11:
        if (labelColor$lambda$1(r9) == false) goto L13;
        r3 = this.focusedLabelColor;
        goto L14
    L13:
        r3 = this.unfocusedLabelColor;
        goto L14
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> textColor(boolean r4, Composer r5, int r6) {
        r5.startReplaceGroup(9804418);
        ComposerKt.sourceInformation(r5, "C(textColor)N(enabled)876@38916L67:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(9804418, r6, -1, "androidx.compose.material.DefaultTextFieldColors.textColor (TextFieldDefaults.kt:875)");
    L5:
        if (r4 == false) goto L7;
        long r3 = this.textColor;
    L8:
        State<Color> r7 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r5, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventEnd();
    L11:
        r5.endReplaceGroup();
        return r7;
    L7:
        r3 = this.disabledTextColor;
        goto L8
    }

    @Override // androidx.compose.material.TextFieldColors
    public State<Color> cursorColor(boolean r4, Composer r5, int r6) {
        r5.startReplaceGroup(-1446422485);
        ComposerKt.sourceInformation(r5, "C(cursorColor)N(isError)881@39085L68:TextFieldDefaults.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1446422485, r6, -1, "androidx.compose.material.DefaultTextFieldColors.cursorColor (TextFieldDefaults.kt:880)");
    L5:
        if (r4 == false) goto L7;
        long r3 = this.errorCursorColor;
    L8:
        State<Color> r7 = SnapshotStateKt.rememberUpdatedState(Color.box-impl(r3), r5, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventEnd();
    L11:
        r5.endReplaceGroup();
        return r7;
    L7:
        r3 = this.cursorColor;
        goto L8
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L74:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L74;
        DefaultTextFieldColors r8 = (DefaultTextFieldColors) r7;
        if (Color.equals-impl0(this.textColor, r8.textColor) == true) goto L14;
        return false;
    L14:
        if (Color.equals-impl0(this.disabledTextColor, r8.disabledTextColor) == true) goto L17;
        return false;
    L17:
        if (Color.equals-impl0(this.cursorColor, r8.cursorColor) == true) goto L20;
        return false;
    L20:
        if (Color.equals-impl0(this.errorCursorColor, r8.errorCursorColor) == true) goto L23;
        return false;
    L23:
        if (Color.equals-impl0(this.focusedIndicatorColor, r8.focusedIndicatorColor) == true) goto L26;
        return false;
    L26:
        if (Color.equals-impl0(this.unfocusedIndicatorColor, r8.unfocusedIndicatorColor) == true) goto L29;
        return false;
    L29:
        if (Color.equals-impl0(this.errorIndicatorColor, r8.errorIndicatorColor) == true) goto L32;
        return false;
    L32:
        if (Color.equals-impl0(this.disabledIndicatorColor, r8.disabledIndicatorColor) == true) goto L35;
        return false;
    L35:
        if (Color.equals-impl0(this.leadingIconColor, r8.leadingIconColor) == true) goto L38;
        return false;
    L38:
        if (Color.equals-impl0(this.disabledLeadingIconColor, r8.disabledLeadingIconColor) == true) goto L41;
        return false;
    L41:
        if (Color.equals-impl0(this.errorLeadingIconColor, r8.errorLeadingIconColor) == true) goto L44;
        return false;
    L44:
        if (Color.equals-impl0(this.trailingIconColor, r8.trailingIconColor) == true) goto L47;
        return false;
    L47:
        if (Color.equals-impl0(this.disabledTrailingIconColor, r8.disabledTrailingIconColor) == true) goto L50;
        return false;
    L50:
        if (Color.equals-impl0(this.errorTrailingIconColor, r8.errorTrailingIconColor) == true) goto L53;
        return false;
    L53:
        if (Color.equals-impl0(this.backgroundColor, r8.backgroundColor) == true) goto L56;
        return false;
    L56:
        if (Color.equals-impl0(this.focusedLabelColor, r8.focusedLabelColor) == true) goto L59;
        return false;
    L59:
        if (Color.equals-impl0(this.unfocusedLabelColor, r8.unfocusedLabelColor) == true) goto L62;
        return false;
    L62:
        if (Color.equals-impl0(this.disabledLabelColor, r8.disabledLabelColor) == true) goto L65;
        return false;
    L65:
        if (Color.equals-impl0(this.errorLabelColor, r8.errorLabelColor) == true) goto L68;
        return false;
    L68:
        if (Color.equals-impl0(this.placeholderColor, r8.placeholderColor) == true) goto L71;
        return false;
    L71:
        if (Color.equals-impl0(this.disabledPlaceholderColor, r8.disabledPlaceholderColor) == true) goto L73;
        return false;
    L73:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Color.hashCode-impl(this.textColor) * 31) + Color.hashCode-impl(this.disabledTextColor)) * 31) + Color.hashCode-impl(this.cursorColor)) * 31) + Color.hashCode-impl(this.errorCursorColor)) * 31) + Color.hashCode-impl(this.focusedIndicatorColor)) * 31) + Color.hashCode-impl(this.unfocusedIndicatorColor)) * 31) + Color.hashCode-impl(this.errorIndicatorColor)) * 31) + Color.hashCode-impl(this.disabledIndicatorColor)) * 31) + Color.hashCode-impl(this.leadingIconColor)) * 31) + Color.hashCode-impl(this.disabledLeadingIconColor)) * 31) + Color.hashCode-impl(this.errorLeadingIconColor)) * 31) + Color.hashCode-impl(this.trailingIconColor)) * 31) + Color.hashCode-impl(this.disabledTrailingIconColor)) * 31) + Color.hashCode-impl(this.errorTrailingIconColor)) * 31) + Color.hashCode-impl(this.backgroundColor)) * 31) + Color.hashCode-impl(this.focusedLabelColor)) * 31) + Color.hashCode-impl(this.unfocusedLabelColor)) * 31) + Color.hashCode-impl(this.disabledLabelColor)) * 31) + Color.hashCode-impl(this.errorLabelColor)) * 31) + Color.hashCode-impl(this.placeholderColor)) * 31) + Color.hashCode-impl(this.disabledPlaceholderColor);
    }

    private static final boolean indicatorColor$lambda$0(State<Boolean> r0) {
        return ((Boolean) r0.getValue()).booleanValue();
    }

    private static final boolean labelColor$lambda$1(State<Boolean> r0) {
        return ((Boolean) r0.getValue()).booleanValue();
    }
}
