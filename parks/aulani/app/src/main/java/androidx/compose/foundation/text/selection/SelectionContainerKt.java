package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SelectionContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a \u0010\b\u001a\u00020\u00012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\t\u001aJ\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"SelectionContainer", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisableSelection", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "selection", "Landroidx/compose/foundation/text/selection/Selection;", "onSelectionChange", "Lkotlin/Function1;", "children", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/Selection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionContainerKt {
    /* JADX INFO: renamed from: $r8$lambda$9-DZ02BaeQPET13AGoTDJufbvkQ, reason: not valid java name */
    public static /* synthetic */ Unit m2060$r8$lambda$9DZ02BaeQPET13AGoTDJufbvkQ(CoroutineScope r0, Clipboard r1, AnnotatedString r2) {
        return SelectionContainer$lambda$11$lambda$10(r0, r1, r2);
    }

    public static /* synthetic */ SelectionRegistrarImpl $r8$lambda$GVV78x3BxVpehftbncxJLKrOyNU() {
        return SelectionContainer$lambda$8$lambda$7();
    }

    public static /* synthetic */ Unit $r8$lambda$ZGxhTRrRWU1H0xvF4FAivKrW_Yg(Function2 r0, int r1, Composer r2, int r3) {
        return DisableSelection$lambda$6(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$rlI_CMgIsLF0rjUJW-8v8ekBkUg, reason: not valid java name */
    public static /* synthetic */ Unit m2061$r8$lambda$rlI_CMgIsLF0rjUJW8v8ekBkUg(Modifier r0, Selection r1, Function1 r2, Function2 r3, int r4, int r5, Composer r6, int r7) {
        return SelectionContainer$lambda$15(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    /* JADX INFO: renamed from: $r8$lambda$tENH26UHzkvchNoPlGY-wAXDcdA, reason: not valid java name */
    public static /* synthetic */ Unit m2062$r8$lambda$tENH26UHzkvchNoPlGYwAXDcdA(MutableState r0, Selection r1) {
        return SelectionContainer$lambda$4$lambda$3(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$w6bBkZMWRnHJM63_jQ60K5pBQhc(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        return SelectionContainer$lambda$5(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$wLPqjrQILwZXBuGb9M4HbVO63Ko(SelectionManager r0, DisposableEffectScope r1) {
        return SelectionContainer$lambda$14$lambda$13(r0, r1);
    }

    private static final Unit DisableSelection$lambda$6(Function2 r0, int r1, Composer r2, int r3) {
        DisableSelection(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SelectionContainer$lambda$15(Modifier r7, Selection r8, Function1 r9, Function2 r10, int r11, int r12, Composer r13, int r14) {
        SelectionContainer(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit SelectionContainer$lambda$5(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        SelectionContainer(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r2 | 1), r3);
        return Unit.INSTANCE;
    }

    public static final void SelectionContainer(final Modifier r8, Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11, final int r12) {
        Composer r5 = r10.startRestartGroup(1949207773);
        ComposerKt.sourceInformation(r5, "C(SelectionContainer)N(modifier,content)55@2474L45,59@2632L18,56@2524L161:SelectionContainer.kt#eksfi3");
        int r13 = r12 & 1;
        if (r13 == 0) goto L6;
        int r2 = r11 | 6;
    L14:
        if ((r12 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r2 & 19) == 18) goto L26;
        boolean r3 = true;
    L28:
        if (r5.shouldExecute(r3, r2 & 1) == false) goto L44;
        if (r13 == 0) goto L32;
        r8 = (Modifier) Modifier.Companion;
    L32:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(1949207773, r2, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:54)");
    L34:
        ComposerKt.sourceInformationMarkerStart(r5, 582932746, "CC(remember):SelectionContainer.kt#9igjgp");
        Object r14 = r5.rememberedValue();
        if (r14 != Composer.Companion.getEmpty()) goto L37;
        r14 = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        r5.updateRememberedValue(r14);
    L37:
        final MutableState r15 = (MutableState) r14;
        ComposerKt.sourceInformationMarkerEnd(r5);
        int r1 = r2;
        Selection r4 = SelectionContainer$lambda$1(r15);
        ComposerKt.sourceInformationMarkerStart(r5, 582937775, "CC(remember):SelectionContainer.kt#9igjgp");
        Object r0 = r5.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L40;
        r0 = new SelectionContainerKt$$ExternalSyntheticLambda5(r15);
        r5.updateRememberedValue(r0);
    L40:
        ComposerKt.sourceInformationMarkerEnd(r5);
        int r6 = ((r1 & 14) | 384) | ((r1 << 6) & 7168);
        Modifier r7 = r8;
        final Function2<? super Composer, ? super Integer, Unit> r16 = r9;
        SelectionContainer(r7, r4, (Function1) r0, r16, r5, r6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L43;
        ComposerKt.traceEventEnd();
    L43:
        r8 = r7;
    L45:
        ScopeUpdateScope r17 = r5.endRestartGroup();
        if (r17 == null) goto L49;
        r17.updateScope(new SelectionContainerKt$$ExternalSyntheticLambda6(r8, r16, r11, r12));
        return;
    L49:
        return;
    L44:
        r16 = r9;
        r5.skipToGroupEnd();
        goto L45
    L26:
        r3 = false;
        goto L28
    L17:
        if ((r11 & 48) != 0) goto L24;
        if (r5.changedInstance(r9) == false) goto L21;
        int r18 = 32;
    L22:
        r2 = r2 | r18;
        goto L24
    L21:
        r18 = 16;
        goto L22
    L6:
        if ((r11 & 6) == 0) goto L8;
        r2 = r11;
        goto L14
    L8:
        if (r5.changed(r8) == false) goto L10;
        int r19 = 4;
    L11:
        r2 = r19 | r11;
        goto L14
    L10:
        r19 = 2;
        goto L11
    }

    private static final Selection SelectionContainer$lambda$1(MutableState<Selection> r0) {
        return (Selection) ((State) r0).getValue();
    }

    private static final Unit SelectionContainer$lambda$4$lambda$3(MutableState r0, Selection r1) {
        SelectionContainer$lambda$2(r0, r1);
        return Unit.INSTANCE;
    }

    public static final void DisableSelection(final Function2<? super Composer, ? super Integer, Unit> r4, Composer r5, final int r6) {
        Composer r7 = r5.startRestartGroup(-1162635549);
        ComposerKt.sourceInformation(r7, "C(DisableSelection)N(content)72@2976L82:SelectionContainer.kt#eksfi3");
        if ((r6 & 6) == 0) goto L5;
        int r1 = r6;
    L11:
        if ((r1 & 3) == 2) goto L13;
        boolean r2 = true;
    L15:
        if (r7.shouldExecute(r2, r1 & 1) == true) goto L17;
        r7.skipToGroupEnd();
    L23:
        ScopeUpdateScope r8 = r7.endRestartGroup();
        if (r8 == null) goto L27;
        r8.updateScope(new SelectionContainerKt$$ExternalSyntheticLambda0(r4, r6));
        return;
    L27:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-1162635549, r1, -1, "androidx.compose.foundation.text.selection.DisableSelection (SelectionContainer.kt:71)");
    L19:
        CompositionLocalKt.CompositionLocalProvider(SelectionRegistrarKt.getLocalSelectionRegistrar().provides(null), r4, r7, ((r1 << 3) & 112) | ProvidedValue.$stable);
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
        goto L23
    L13:
        r2 = false;
        goto L15
    L5:
        if (r7.changedInstance(r4) == false) goto L7;
        int r3 = 4;
    L8:
        r1 = r3 | r6;
        goto L11
    L7:
        r3 = 2;
        goto L8
    }

    public static final void SelectionContainer(Modifier r17, final Selection r18, final Function1<? super Selection, Unit> r19, final Function2<? super Composer, ? super Integer, Unit> r20, Composer r21, final int r22, final int r23) {
        Composer r1 = r21.startRestartGroup(-917932944);
        ComposerKt.sourceInformation(r1, "C(SelectionContainer)N(modifier,selection,onSelectionChange,children)93@3724L28,93@3669L83,95@3772L44,97@3853L7,98@3886L24,99@3960L7,101@4004L253,108@4301L7,125@5054L2468,125@4997L2525,181@7554L106,181@7528L132:SelectionContainer.kt#eksfi3");
        int r6 = r23 & 1;
        if (r6 == 0) goto L6;
        int r8 = r22 | 6;
        Modifier r7 = r17;
    L14:
        if ((r23 & 2) == 0) goto L17;
        r8 = r8 | 48;
    L24:
        if ((r23 & 4) == 0) goto L27;
        r8 = r8 | 384;
    L34:
        if ((r23 & 8) == 0) goto L37;
        r8 = r8 | 3072;
    L44:
        if ((r8 & 1171) == 1170) goto L46;
        boolean r9 = true;
    L48:
        if (r1.shouldExecute(r9, r8 & 1) == false) goto L81;
        if (r6 == 0) goto L51;
        Modifier r10 = (Modifier) Modifier.Companion;
    L53:
        if (ComposerKt.isTraceInProgress() == false) goto L55;
        ComposerKt.traceEventStart(-917932944, r8, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:91)");
    L55:
        Object[] r0 = new Object[0];
        Saver<SelectionRegistrarImpl, Long> r11 = SelectionRegistrarImpl.Companion.getSaver();
        ComposerKt.sourceInformationMarkerStart(r1, -1665247828, "CC(remember):SelectionContainer.kt#9igjgp");
        Object r12 = r1.rememberedValue();
        if (r12 != Composer.Companion.getEmpty()) goto L58;
        r12 = new SelectionContainerKt$$ExternalSyntheticLambda1();
        r1.updateRememberedValue(r12);
    L58:
        ComposerKt.sourceInformationMarkerEnd(r1);
        final SelectionRegistrarImpl r2 = (SelectionRegistrarImpl) RememberSaveableKt.rememberSaveable(r0, r11, (Function0) r12, r1, 384);
        ComposerKt.sourceInformationMarkerStart(r1, -1665246276, "CC(remember):SelectionContainer.kt#9igjgp");
        Object r13 = r1.rememberedValue();
        if (r13 != Composer.Companion.getEmpty()) goto L61;
        r13 = new SelectionManager(r2);
        r1.updateRememberedValue(r13);
    L61:
        final SelectionManager r14 = (SelectionManager) r13;
        ComposerKt.sourceInformationMarkerEnd(r1);
        CompositionLocal r15 = CompositionLocalsKt.getLocalClipboard();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r16 = r1.consume(r15);
        ComposerKt.sourceInformationMarkerEnd(r1);
        final Clipboard r24 = (Clipboard) r16;
        ComposerKt.sourceInformationMarkerStart(r1, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r1, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r110 = r1.rememberedValue();
        if (r110 != Composer.Companion.getEmpty()) goto L64;
        r110 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r1);
        r1.updateRememberedValue(r110);
    L64:
        final CoroutineScope r111 = (CoroutineScope) r110;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        CompositionLocal r112 = CompositionLocalsKt.getLocalHapticFeedback();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r113 = r1.consume(r112);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r14.setHapticFeedBack((HapticFeedback) r113);
        ComposerKt.sourceInformationMarkerStart(r1, -1665238643, "CC(remember):SelectionContainer.kt#9igjgp");
        boolean r114 = r1.changed(r111) | r1.changed(r24);
        Object r115 = r1.rememberedValue();
        if (r114 == false) goto L67;
    L68:
        r115 = new SelectionContainerKt$$ExternalSyntheticLambda2(r111, r24);
        r1.updateRememberedValue(r115);
    L69:
        ComposerKt.sourceInformationMarkerEnd(r1);
        r14.setOnCopyHandler((Function1) r115);
        CompositionLocal r25 = CompositionLocalsKt.getLocalTextToolbar();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r26 = r1.consume(r25);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r14.setTextToolbar((TextToolbar) r26);
        r14.setOnSelectionChange(r19);
        r14.setSelection(r18);
        if (ComposeFoundationFlags.isSmartSelectionEnabled == false) goto L72;
        r1.startReplaceGroup(-82306500);
        ComposerKt.sourceInformation(r1, "114@4553L69");
        r14.setPlatformSelectionBehaviors$foundation_release(PlatformSelectionBehaviors_androidKt.rememberPlatformSelectionBehaviors(SelectedTextType.StaticText, null, r1, 54));
        r14.setCoroutineScope$foundation_release(r111);
        r1.endReplaceGroup();
    L73:
        SimpleLayoutKt.SimpleLayout(r10.then(r14.getModifier()), ComposableLambdaKt.rememberComposableLambda(-1799563674, true, new AnonymousClass4(r14, r2, r20), r1, 54), r1, 48, 0);
        ComposerKt.sourceInformationMarkerStart(r1, -1665125190, "CC(remember):SelectionContainer.kt#9igjgp");
        boolean r3 = r1.changedInstance(r14);
        Object r27 = r1.rememberedValue();
        if (r3 == false) goto L76;
    L77:
        r27 = new SelectionContainerKt$$ExternalSyntheticLambda3(r14);
        r1.updateRememberedValue(r27);
    L78:
        ComposerKt.sourceInformationMarkerEnd(r1);
        EffectsKt.DisposableEffect(r14, (Function1) r27, r1, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L82;
        ComposerKt.traceEventEnd();
    L82:
        ScopeUpdateScope r28 = r1.endRestartGroup();
        if (r28 == null) goto L86;
        final Modifier r4 = r10;
        r28.updateScope(new SelectionContainerKt$$ExternalSyntheticLambda4(r4, r18, r19, r20, r22, r23));
        return;
    L86:
        return;
    L76:
        if (r27 != Composer.Companion.getEmpty()) goto L78;
    L72:
        r1.startReplaceGroup(-82131598);
        r1.endReplaceGroup();
        goto L73
    L67:
        if (r115 != Composer.Companion.getEmpty()) goto L69;
    L51:
        r10 = r7;
        goto L53
    L81:
        r1.skipToGroupEnd();
        r10 = r7;
        goto L82
    L46:
        r9 = false;
        goto L48
    L37:
        if ((r22 & 3072) != 0) goto L44;
        if (r1.changedInstance(r20) == false) goto L41;
        int r29 = 2048;
    L42:
        r8 = r8 | r29;
        goto L44
    L41:
        r29 = 1024;
        goto L42
    L27:
        if ((r22 & 384) != 0) goto L34;
        if (r1.changedInstance(r19) == false) goto L31;
        int r30 = 256;
    L32:
        r8 = r8 | r30;
        goto L34
    L31:
        r30 = 128;
        goto L32
    L17:
        if ((r22 & 48) != 0) goto L24;
        if (r1.changed(r18) == false) goto L21;
        int r31 = 32;
    L22:
        r8 = r8 | r31;
        goto L24
    L21:
        r31 = 16;
        goto L22
    L6:
        if ((r22 & 6) != 0) goto L12;
        r7 = r17;
        if (r1.changed(r7) == false) goto L10;
        int r32 = 4;
    L11:
        r8 = r32 | r22;
        goto L14
    L10:
        r32 = 2;
        goto L11
    L12:
        r7 = r17;
        r8 = r22;
        goto L14
    }

    private static final SelectionRegistrarImpl SelectionContainer$lambda$8$lambda$7() {
        return new SelectionRegistrarImpl();
    }

    private static final Unit SelectionContainer$lambda$11$lambda$10(CoroutineScope r6, Clipboard r7, AnnotatedString r8) {
        BuildersKt.launch$default(r6, null, CoroutineStart.UNDISPATCHED, new SelectionContainerKt$SelectionContainer$3$1$1(r7, r8, null), 1, null);
        return Unit.INSTANCE;
    }

    private static final void SelectionContainer$lambda$2(MutableState<Selection> r0, Selection r1) {
        r0.setValue(r1);
    }

    private static final DisposableEffectResult SelectionContainer$lambda$14$lambda$13(final SelectionManager r0, DisposableEffectScope r1) {
        return new SelectionContainerKt$SelectionContainer$lambda$14$lambda$13$$inlined$onDispose$1(r0);
    }
}
