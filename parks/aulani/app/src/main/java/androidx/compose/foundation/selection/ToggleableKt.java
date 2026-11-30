package androidx.compose.foundation.selection;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0002\b\n\u001aM\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\r\u001aU\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u0010\u001a=\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0007¢\u0006\u0002\b\u0016\u001aG\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0017\u001aO\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0018¨\u0006\u0019"}, d2 = {"toggleable", "Landroidx/compose/ui/Modifier;", "value", "", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onValueChange", "Lkotlin/Function1;", "", "toggleable-XHw0xAI", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "toggleable-oSLSa3U", "indication", "Landroidx/compose/foundation/Indication;", "toggleable-O2vRcR0", "triStateToggleable", "state", "Landroidx/compose/ui/state/ToggleableState;", "onClick", "Lkotlin/Function0;", "triStateToggleable-XHw0xAI", "triStateToggleable-oSLSa3U", "triStateToggleable-O2vRcR0", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ToggleableKt {
    /* JADX INFO: renamed from: toggleable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1418toggleableXHw0xAI$default(Modifier r0, boolean r1, boolean r2, Role r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = null;
    L9:
        return m1417toggleableXHw0xAI(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: toggleable-oSLSa3U$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1420toggleableoSLSa3U$default(Modifier r6, boolean r7, boolean r8, Role r9, MutableInteractionSource r10, Function1 r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = true;
    L5:
        boolean r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        Role r3 = null;
    L10:
        if ((r12 & 8) == 0) goto L12;
        MutableInteractionSource r4 = null;
    L14:
        return m1419toggleableoSLSa3U(r6, r7, r2, r3, r4, r11);
    L12:
        r4 = r10;
        goto L14
    L8:
        r3 = r9;
        goto L10
    }

    /* JADX INFO: renamed from: toggleable-oSLSa3U, reason: not valid java name */
    public static final Modifier m1419toggleableoSLSa3U(Modifier r10, final boolean r11, final boolean r12, final Role r13, final MutableInteractionSource r14, final Function1<? super Boolean, Unit> r15) {
        if (ComposeFoundationFlags.isNonComposedClickableEnabled == false) goto L7;
        return r10.then(new ToggleableElement(r11, r14, null, true, r12, r13, r15, null));
    L7:
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L9;
        Function1<InspectorInfo, Unit> r16 = new ToggleableKt$toggleableoSLSa3U$$inlined$debugInspectorInfo$1(r11, r12, r13, r15);
    L11:
        return ComposedModifierKt.composed(r10, r16, new ToggleableKt$toggleable$4(r14, r11, r12, r13, r15));
    L9:
        r16 = InspectableValueKt.getNoInspectorInfo();
        goto L11
    }

    /* JADX INFO: renamed from: toggleable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1416toggleableO2vRcR0$default(Modifier r7, boolean r8, MutableInteractionSource r9, Indication r10, boolean r11, Role r12, Function1 r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = true;
    L5:
        boolean r4 = r11;
        if ((r14 & 16) == 0) goto L9;
        r12 = null;
    L9:
        return m1415toggleableO2vRcR0(r7, r8, r9, r10, r4, r12, r13);
    }

    /* JADX INFO: renamed from: triStateToggleable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1424triStateToggleableXHw0xAI$default(Modifier r0, ToggleableState r1, boolean r2, Role r3, Function0 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = null;
    L9:
        return m1423triStateToggleableXHw0xAI(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: triStateToggleable-oSLSa3U$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1426triStateToggleableoSLSa3U$default(Modifier r6, ToggleableState r7, boolean r8, Role r9, MutableInteractionSource r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = true;
    L5:
        boolean r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        Role r3 = null;
    L10:
        if ((r12 & 8) == 0) goto L12;
        MutableInteractionSource r4 = null;
    L14:
        return m1425triStateToggleableoSLSa3U(r6, r7, r2, r3, r4, r11);
    L12:
        r4 = r10;
        goto L14
    L8:
        r3 = r9;
        goto L10
    }

    /* JADX INFO: renamed from: triStateToggleable-oSLSa3U, reason: not valid java name */
    public static final Modifier m1425triStateToggleableoSLSa3U(Modifier r10, final ToggleableState r11, final boolean r12, final Role r13, final MutableInteractionSource r14, final Function0<Unit> r15) {
        if (ComposeFoundationFlags.isNonComposedClickableEnabled == false) goto L7;
        return r10.then(new TriStateToggleableElement(r11, r14, null, true, r12, r13, r15, null));
    L7:
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L9;
        Function1<InspectorInfo, Unit> r16 = new ToggleableKt$triStateToggleableoSLSa3U$$inlined$debugInspectorInfo$1(r11, r12, r13, r15);
    L11:
        return ComposedModifierKt.composed(r10, r16, new ToggleableKt$triStateToggleable$4(r14, r11, r12, r13, r15));
    L9:
        r16 = InspectableValueKt.getNoInspectorInfo();
        goto L11
    }

    /* JADX INFO: renamed from: triStateToggleable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1422triStateToggleableO2vRcR0$default(Modifier r7, ToggleableState r8, MutableInteractionSource r9, Indication r10, boolean r11, Role r12, Function0 r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = true;
    L5:
        boolean r4 = r11;
        if ((r14 & 16) == 0) goto L9;
        r12 = null;
    L9:
        return m1421triStateToggleableO2vRcR0(r7, r8, r9, r10, r4, r12, r13);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    /* JADX INFO: renamed from: toggleable-XHw0xAI, reason: not valid java name */
    public static final /* synthetic */ Modifier m1417toggleableXHw0xAI(Modifier r2, final boolean r3, final boolean r4, final Role r5, final Function1 r6) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new ToggleableKt$toggleableXHw0xAI$$inlined$debugInspectorInfo$1(r3, r4, r5, r6);
    L7:
        return ComposedModifierKt.composed(r2, r0, new ToggleableKt$toggleable$2(r3, r4, r5, r6));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: toggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m1415toggleableO2vRcR0(Modifier r11, final boolean r12, MutableInteractionSource r13, final Indication r14, final boolean r15, final Role r16, final Function1<? super Boolean, Unit> r17) {
        if ((r14 instanceof IndicationNodeFactory) == false) goto L5;
        Modifier r1 = (Modifier) new ToggleableElement(r12, r13, (IndicationNodeFactory) r14, false, r15, r16, r17, null);
    L11:
        return r11.then(r1);
    L5:
        if (r14 != null) goto L7;
        r1 = (Modifier) new ToggleableElement(r12, r13, null, false, r15, r16, r17, null);
        goto L11
    L7:
        if (r13 == null) goto L9;
        r1 = IndicationKt.indication(Modifier.Companion, r13, r14).then(new ToggleableElement(r12, r13, null, false, r15, r16, r17, null));
        goto L11
    L9:
        r1 = ComposedModifierKt.composed$default(Modifier.Companion, null, new ToggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1(r14, r12, r15, r16, r17), 1, null);
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    /* JADX INFO: renamed from: triStateToggleable-XHw0xAI, reason: not valid java name */
    public static final /* synthetic */ Modifier m1423triStateToggleableXHw0xAI(Modifier r2, final ToggleableState r3, final boolean r4, final Role r5, final Function0 r6) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new ToggleableKt$triStateToggleableXHw0xAI$$inlined$debugInspectorInfo$1(r3, r4, r5, r6);
    L7:
        return ComposedModifierKt.composed(r2, r0, new ToggleableKt$triStateToggleable$2(r3, r4, r5, r6));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: triStateToggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m1421triStateToggleableO2vRcR0(Modifier r11, final ToggleableState r12, MutableInteractionSource r13, final Indication r14, final boolean r15, final Role r16, final Function0<Unit> r17) {
        if ((r14 instanceof IndicationNodeFactory) == false) goto L5;
        Modifier r1 = (Modifier) new TriStateToggleableElement(r12, r13, (IndicationNodeFactory) r14, false, r15, r16, r17, null);
    L11:
        return r11.then(r1);
    L5:
        if (r14 != null) goto L7;
        r1 = (Modifier) new TriStateToggleableElement(r12, r13, null, false, r15, r16, r17, null);
        goto L11
    L7:
        if (r13 == null) goto L9;
        r1 = IndicationKt.indication(Modifier.Companion, r13, r14).then(new TriStateToggleableElement(r12, r13, null, false, r15, r16, r17, null));
        goto L11
    L9:
        r1 = ComposedModifierKt.composed$default(Modifier.Companion, null, new ToggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1(r14, r12, r15, r16, r17), 1, null);
        goto L11
    }
}
