package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.ScrollableContainerNode;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.semantics.Role;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aA\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u000b\u001aK\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000e\u001aS\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u0011\u001a{\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u0017\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u0018\u001aq\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u0019\u001a\u008d\u0001\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u001a\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0002\b\u001b\u001aA\u0010\u001c\u001a\u00020\u0001*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u001e\b\u0004\u0010\u001d\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00010\u001eH\u0080\b\u001a\f\u0010(\u001a\u00020\u0003*\u00020)H\u0000\u001a\u0010\u0010*\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\"\u0018\u0010 \u001a\u00020\u0003*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0018\u0010$\u001a\u00020\u0003*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#\"\u0018\u0010&\u001a\u00020\u0003*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010#¨\u0006+"}, d2 = {"clickable", "Landroidx/compose/ui/Modifier;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "clickable-XHw0xAI", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "clickable-oSLSa3U", "indication", "Landroidx/compose/foundation/Indication;", "clickable-O2vRcR0", "combinedClickable", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "combinedClickable-f5TDLPQ", "combinedClickable-hoGz1lA", "combinedClickable-cJG_KMw", "combinedClickable-auXiCPI", "combinedClickable-XVZzFYc", "clickableWithIndicationIfNeeded", "createClickable", "Lkotlin/Function2;", "Landroidx/compose/foundation/IndicationNodeFactory;", "isPress", "Landroidx/compose/ui/input/key/KeyEvent;", "isPress-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "isClick", "isClick-ZmokQxo", "isEnter", "isEnter-ZmokQxo", "hasScrollableContainer", "Landroidx/compose/ui/node/TraversableNode;", "unsupportedIndicationExceptionMessage", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ClickableKt {
    /* JADX INFO: renamed from: $r8$lambda$UgYoM_kYu-NDdzo35rWkNhdoNmw, reason: not valid java name */
    public static /* synthetic */ boolean m384$r8$lambda$UgYoM_kYuNDdzo35rWkNhdoNmw(Ref.BooleanRef r0, TraversableNode r1) {
        return hasScrollableContainer$lambda$8(r0, r1);
    }

    /* JADX INFO: renamed from: access$isClick-ZmokQxo, reason: not valid java name */
    public static final /* synthetic */ boolean m385access$isClickZmokQxo(KeyEvent r0) {
        return m403isClickZmokQxo(r0);
    }

    /* JADX INFO: renamed from: access$isPress-ZmokQxo, reason: not valid java name */
    public static final /* synthetic */ boolean m386access$isPressZmokQxo(KeyEvent r0) {
        return m405isPressZmokQxo(r0);
    }

    public static final /* synthetic */ String access$unsupportedIndicationExceptionMessage(Indication r0) {
        return unsupportedIndicationExceptionMessage(r0);
    }

    /* JADX INFO: renamed from: clickable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m390clickableXHw0xAI$default(Modifier r1, boolean r2, String r3, Role r4, Function0 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = null;
    L12:
        return m389clickableXHw0xAI(r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: clickable-oSLSa3U$default, reason: not valid java name */
    public static /* synthetic */ Modifier m392clickableoSLSa3U$default(Modifier r1, boolean r2, String r3, Role r4, MutableInteractionSource r5, Function0 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r4 = null;
    L12:
        if ((r7 & 8) == 0) goto L14;
        MutableInteractionSource r9 = null;
    L16:
        return m391clickableoSLSa3U(r1, r2, r3, r4, r9, r6);
    L14:
        r9 = r5;
        goto L16
    }

    /* JADX INFO: renamed from: clickable-oSLSa3U, reason: not valid java name */
    public static final Modifier m391clickableoSLSa3U(Modifier r10, final boolean r11, final String r12, final Role r13, final MutableInteractionSource r14, final Function0<Unit> r15) {
        if (ComposeFoundationFlags.isNonComposedClickableEnabled == false) goto L7;
        return r10.then(new ClickableElement(r14, null, true, r11, r12, r13, r15, null));
    L7:
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L9;
        Function1<InspectorInfo, Unit> r0 = new ClickableKt$clickableoSLSa3U$$inlined$debugInspectorInfo$1(r11, r12, r13, r14, r15);
    L11:
        return ComposedModifierKt.composed(r10, r0, new ClickableKt$clickable$4(r14, r11, r12, r13, r15));
    L9:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L11
    }

    /* JADX INFO: renamed from: clickable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m388clickableO2vRcR0$default(Modifier r7, MutableInteractionSource r8, Indication r9, boolean r10, String r11, Role r12, Function0 r13, int r14, Object r15) {
        if ((r14 & 4) == 0) goto L5;
        r10 = true;
    L5:
        boolean r3 = r10;
        if ((r14 & 8) == 0) goto L8;
        String r4 = null;
    L10:
        if ((r14 & 16) == 0) goto L12;
        Role r5 = null;
    L14:
        return m387clickableO2vRcR0(r7, r8, r9, r3, r4, r5, r13);
    L12:
        r5 = r12;
        goto L14
    L8:
        r4 = r11;
        goto L10
    }

    /* JADX INFO: renamed from: combinedClickable-f5TDLPQ$default, reason: not valid java name */
    public static /* synthetic */ Modifier m400combinedClickablef5TDLPQ$default(Modifier r2, boolean r3, String r4, Role r5, String r6, Function0 r7, Function0 r8, boolean r9, Function0 r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r3 = true;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r6 = null;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r7 = null;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r11 & 64) == 0) goto L24;
        r9 = true;
    L24:
        return m399combinedClickablef5TDLPQ(r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: combinedClickable-hoGz1lA$default, reason: not valid java name */
    public static /* synthetic */ Modifier m402combinedClickablehoGz1lA$default(Modifier r2, boolean r3, String r4, Role r5, String r6, Function0 r7, Function0 r8, boolean r9, MutableInteractionSource r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L6;
        r3 = true;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r6 = null;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r7 = null;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r9 = true;
    L24:
        if ((r12 & 128) == 0) goto L27;
        r10 = null;
    L27:
        return m401combinedClickablehoGz1lA(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: combinedClickable-hoGz1lA, reason: not valid java name */
    public static final Modifier m401combinedClickablehoGz1lA(Modifier r14, final boolean r15, final String r16, final Role r17, final String r18, final Function0<Unit> r19, final Function0<Unit> r20, final boolean r21, final MutableInteractionSource r22, final Function0<Unit> r23) {
        if (ComposeFoundationFlags.isNonComposedClickableEnabled == false) goto L7;
        return r14.then(new CombinedClickableElement(r22, null, true, r15, r16, r17, r23, r18, r19, r20, r21, null));
    L7:
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L9;
        Function1<InspectorInfo, Unit> r0 = new ClickableKt$combinedClickablehoGz1lA$$inlined$debugInspectorInfo$1(r15, r16, r17, r23, r20, r19, r18, r21);
    L11:
        return ComposedModifierKt.composed(r14, r0, new ClickableKt$combinedClickable$4(r22, r15, r16, r17, r18, r19, r20, r21, r23));
    L9:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L11
    }

    /* JADX INFO: renamed from: combinedClickable-cJG_KMw$default, reason: not valid java name */
    public static /* synthetic */ Modifier m398combinedClickablecJG_KMw$default(Modifier r1, boolean r2, String r3, Role r4, String r5, Function0 r6, Function0 r7, Function0 r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r4 = null;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r5 = null;
    L15:
        if ((r9 & 16) == 0) goto L18;
        r6 = null;
    L18:
        if ((r9 & 32) == 0) goto L20;
        Function0 r11 = null;
    L22:
        return m397combinedClickablecJG_KMw(r1, r2, r3, r4, r5, r6, r11, r8);
    L20:
        r11 = r7;
        goto L22
    }

    /* JADX INFO: renamed from: combinedClickable-auXiCPI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m396combinedClickableauXiCPI$default(Modifier r2, MutableInteractionSource r3, Indication r4, boolean r5, String r6, Role r7, String r8, Function0 r9, Function0 r10, boolean r11, Function0 r12, int r13, Object r14) {
        if ((r13 & 4) == 0) goto L6;
        r5 = true;
    L6:
        if ((r13 & 8) == 0) goto L9;
        r6 = null;
    L9:
        if ((r13 & 16) == 0) goto L12;
        r7 = null;
    L12:
        if ((r13 & 32) == 0) goto L15;
        r8 = null;
    L15:
        if ((r13 & 64) == 0) goto L18;
        r9 = null;
    L18:
        if ((r13 & 128) == 0) goto L21;
        r10 = null;
    L21:
        if ((r13 & 256) == 0) goto L24;
        r11 = true;
    L24:
        return m395combinedClickableauXiCPI(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    /* JADX INFO: renamed from: combinedClickable-XVZzFYc$default, reason: not valid java name */
    public static /* synthetic */ Modifier m394combinedClickableXVZzFYc$default(Modifier r10, MutableInteractionSource r11, Indication r12, boolean r13, String r14, Role r15, String r16, Function0 r17, Function0 r18, Function0 r19, int r20, Object r21) {
        if ((r20 & 4) == 0) goto L5;
        r13 = true;
    L5:
        boolean r3 = r13;
        if ((r20 & 8) == 0) goto L8;
        String r4 = null;
    L10:
        if ((r20 & 16) == 0) goto L12;
        Role r5 = null;
    L14:
        if ((r20 & 32) == 0) goto L16;
        String r6 = null;
    L18:
        if ((r20 & 64) == 0) goto L20;
        Function0 r7 = null;
    L22:
        if ((r20 & 128) == 0) goto L24;
        Function0 r8 = null;
    L26:
        return m393combinedClickableXVZzFYc(r10, r11, r12, r3, r4, r5, r6, r7, r8, r19);
    L24:
        r8 = r18;
        goto L26
    L20:
        r7 = r17;
        goto L22
    L16:
        r6 = r16;
        goto L18
    L12:
        r5 = r15;
        goto L14
    L8:
        r4 = r14;
        goto L10
    }

    public static final Modifier clickableWithIndicationIfNeeded(Modifier r3, MutableInteractionSource r4, final Indication r5, final Function2<? super MutableInteractionSource, ? super IndicationNodeFactory, ? extends Modifier> r6) {
        if ((r5 instanceof IndicationNodeFactory) == false) goto L6;
        Modifier r7 = (Modifier) r6.invoke(r4, r5);
    L12:
        return r3.then(r7);
    L6:
        if (r5 != null) goto L8;
        r7 = (Modifier) r6.invoke(r4, null);
        goto L12
    L8:
        if (r4 == null) goto L10;
        r7 = IndicationKt.indication(Modifier.Companion, r4, r5).then((Modifier) r6.invoke(r4, null));
        goto L12
    L10:
        r7 = ComposedModifierKt.composed$default(Modifier.Companion, null, new AnonymousClass1(r5, r6), 1, null);
        goto L12
    }

    /* JADX INFO: renamed from: isPress-ZmokQxo, reason: not valid java name */
    private static final boolean m405isPressZmokQxo(KeyEvent r2) {
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r2), KeyEventType.Companion.getKeyDown-CS__XNY()) == true) goto L5;
        return false;
    L5:
        if (m404isEnterZmokQxo(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX INFO: renamed from: isClick-ZmokQxo, reason: not valid java name */
    private static final boolean m403isClickZmokQxo(KeyEvent r2) {
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r2), KeyEventType.Companion.getKeyUp-CS__XNY()) == true) goto L5;
        return false;
    L5:
        if (m404isEnterZmokQxo(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX INFO: renamed from: isEnter-ZmokQxo, reason: not valid java name */
    private static final boolean m404isEnterZmokQxo(KeyEvent r4) {
        long r0 = KeyEvent_androidKt.getKey-ZmokQxo(r4);
        if (Key.equals-impl0(r0, Key.Companion.getDirectionCenter-EK5gGoQ()) == false) goto L5;
        return true;
    L5:
        if (Key.equals-impl0(r0, Key.Companion.getEnter-EK5gGoQ()) == false) goto L7;
        return true;
    L7:
        if (Key.equals-impl0(r0, Key.Companion.getNumPadEnter-EK5gGoQ()) == false) goto L9;
        return true;
    L9:
        if (Key.equals-impl0(r0, Key.Companion.getSpacebar-EK5gGoQ()) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public static final boolean hasScrollableContainer(TraversableNode r3) {
        final Ref.BooleanRef r0 = new Ref.BooleanRef();
        TraversableNodeKt.traverseAncestors((DelegatableNode) r3, ScrollableContainerNode.TraverseKey, new ClickableKt$$ExternalSyntheticLambda0(r0));
        return r0.element;
    }

    private static final boolean hasScrollableContainer$lambda$8(Ref.BooleanRef r2, TraversableNode r3) {
        if (r2.element == true) goto L8;
        Intrinsics.checkNotNull(r3, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
        if (((ScrollableContainerNode) r3).getEnabled() == true) goto L8;
        boolean r4 = false;
    L9:
        r2.element = r4;
        return !r2.element;
    L8:
        r4 = true;
        goto L9
    }

    private static final String unsupportedIndicationExceptionMessage(Indication r2) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + r2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    /* JADX INFO: renamed from: clickable-XHw0xAI, reason: not valid java name */
    public static final /* synthetic */ Modifier m389clickableXHw0xAI(Modifier r2, final boolean r3, final String r4, final Role r5, final Function0 r6) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new ClickableKt$clickableXHw0xAI$$inlined$debugInspectorInfo$1(r3, r4, r5, r6);
    L7:
        return ComposedModifierKt.composed(r2, r0, new ClickableKt$clickable$2(r3, r4, r5, r6));
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: clickable-O2vRcR0, reason: not valid java name */
    public static final Modifier m387clickableO2vRcR0(Modifier r11, MutableInteractionSource r12, final Indication r13, final boolean r14, final String r15, final Role r16, final Function0<Unit> r17) {
        if ((r13 instanceof IndicationNodeFactory) == false) goto L5;
        Modifier r1 = (Modifier) new ClickableElement(r12, (IndicationNodeFactory) r13, false, r14, r15, r16, r17, null);
    L11:
        return r11.then(r1);
    L5:
        if (r13 != null) goto L7;
        r1 = (Modifier) new ClickableElement(r12, null, false, r14, r15, r16, r17, null);
        goto L11
    L7:
        if (r12 == null) goto L9;
        r1 = IndicationKt.indication(Modifier.Companion, r12, r13).then(new ClickableElement(r12, null, false, r14, r15, r16, r17, null));
        goto L11
    L9:
        r1 = ComposedModifierKt.composed$default(Modifier.Companion, null, new ClickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1(r13, r14, r15, r16, r17), 1, null);
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    /* JADX INFO: renamed from: combinedClickable-f5TDLPQ, reason: not valid java name */
    public static final /* synthetic */ Modifier m399combinedClickablef5TDLPQ(Modifier r11, final boolean r12, final String r13, final Role r14, final String r15, final Function0 r16, final Function0 r17, final boolean r18, final Function0 r19) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new ClickableKt$combinedClickablef5TDLPQ$$inlined$debugInspectorInfo$1(r12, r13, r14, r19, r17, r16, r15, r18);
    L7:
        return ComposedModifierKt.composed(r11, r1, new ClickableKt$combinedClickable$2(r12, r13, r14, r15, r16, r17, r18, r19));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: combinedClickable-cJG_KMw, reason: not valid java name */
    public static final /* synthetic */ Modifier m397combinedClickablecJG_KMw(Modifier r10, final boolean r11, final String r12, final Role r13, final String r14, final Function0 r15, final Function0 r16, final Function0 r17) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new ClickableKt$combinedClickablecJG_KMw$$inlined$debugInspectorInfo$1(r11, r12, r13, r17, r16, r15, r14);
    L7:
        return ComposedModifierKt.composed(r10, r1, new ClickableKt$combinedClickable$6(r11, r12, r13, r14, r15, r16, r17));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: combinedClickable-auXiCPI, reason: not valid java name */
    public static final Modifier m395combinedClickableauXiCPI(Modifier r15, MutableInteractionSource r16, final Indication r17, final boolean r18, final String r19, final Role r20, final String r21, final Function0<Unit> r22, final Function0<Unit> r23, final boolean r24, final Function0<Unit> r25) {
        if ((r17 instanceof IndicationNodeFactory) == false) goto L5;
        Modifier r1 = (Modifier) new CombinedClickableElement(r16, (IndicationNodeFactory) r17, false, r18, r19, r20, r25, r21, r22, r23, r24, null);
    L11:
        return r15.then(r1);
    L5:
        if (r17 != null) goto L7;
        r1 = (Modifier) new CombinedClickableElement(r16, null, false, r18, r19, r20, r25, r21, r22, r23, r24, null);
        goto L11
    L7:
        if (r16 == null) goto L9;
        r1 = IndicationKt.indication(Modifier.Companion, r16, r17).then(new CombinedClickableElement(r16, null, false, r18, r19, r20, r25, r21, r22, r23, r24, null));
        goto L11
    L9:
        r1 = ComposedModifierKt.composed$default(Modifier.Companion, null, new ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1(r17, r18, r19, r20, r25, r21, r22, r23, r24), 1, null);
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: combinedClickable-XVZzFYc, reason: not valid java name */
    public static final /* synthetic */ Modifier m393combinedClickableXVZzFYc(Modifier r15, MutableInteractionSource r16, final Indication r17, final boolean r18, final String r19, final Role r20, final String r21, final Function0 r22, final Function0 r23, final Function0 r24) {
        if ((r17 instanceof IndicationNodeFactory) == false) goto L5;
        Modifier r1 = (Modifier) new CombinedClickableElement(r16, (IndicationNodeFactory) r17, false, r18, r19, r20, r24, r21, r22, r23, true, null);
    L11:
        return r15.then(r1);
    L5:
        if (r17 != null) goto L7;
        r1 = (Modifier) new CombinedClickableElement(r16, null, false, r18, r19, r20, r24, r21, r22, r23, true, null);
        goto L11
    L7:
        if (r16 == null) goto L9;
        r1 = IndicationKt.indication(Modifier.Companion, r16, r17).then(new CombinedClickableElement(r16, null, false, r18, r19, r20, r24, r21, r22, r23, true, null));
        goto L11
    L9:
        r1 = ComposedModifierKt.composed$default(Modifier.Companion, null, new ClickableKt$combinedClickableXVZzFYc$$inlined$clickableWithIndicationIfNeeded$1(r17, r18, r19, r20, r24, r21, r22, r23), 1, null);
        goto L11
    }
}
