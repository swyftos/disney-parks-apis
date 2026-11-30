package androidx.compose.foundation.text;

import android.content.res.Resources;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.contextmenu.ContextMenuState_androidKt;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope_androidKt;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.internal.PlatformDefaultTextContextMenuProviders_androidKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGesturesModifierKt;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager_androidKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ContextMenu.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\f\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\r2\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0004\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0080\b\u001a=\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0000\u001a\u0012\u0010\u001f\u001a\u00020 *\u00020\tH\u0080@¢\u0006\u0002\u0010!\u001a\u0012\u0010\u001f\u001a\u00020 *\u00020\u0003H\u0080@¢\u0006\u0002\u0010\"¨\u0006#"}, d2 = {"ContextMenuArea", "", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "enabled", "", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/text/selection/SelectionManager;", "(Landroidx/compose/foundation/text/selection/SelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TextItem", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "label", "Landroidx/compose/foundation/text/TextContextMenuItems;", "operation", "textItem", "Landroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope;", "resources", "Landroid/content/res/Resources;", "item", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuSession;", "Lkotlin/ExtensionFunctionType;", "getContextMenuItemsAvailability", "Landroidx/compose/foundation/text/MenuItemsAvailability;", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextMenu_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContextMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass1 implements Function2<Composer, Integer, String> {
        final /* synthetic */ TextContextMenuItems $label;

        public AnonymousClass1(TextContextMenuItems r1) {
            this.$label = r1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((Composer) r1, ((Number) r2).intValue());
        }

        public final String invoke(Composer r4, int r5) {
            r4.startReplaceGroup(-1744780674);
            ComposerKt.sourceInformation(r4, "C202@8220L16:ContextMenu.android.kt#423gt5");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(-1744780674, r5, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:202)");
        L5:
            String r3 = this.$label.resolvedString(r4, 0);
            if (ComposerKt.isTraceInProgress() == false) goto L8;
            ComposerKt.traceEventEnd();
        L8:
            r4.endReplaceGroup();
            return r3;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: ContextMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass2 implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $operation;
        final /* synthetic */ ContextMenuState $state;

        public AnonymousClass2(Function0<Unit> r1, ContextMenuState r2) {
            this.$operation = r1;
            this.$state = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m1507invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1507invoke() {
            this.$operation.invoke();
            ContextMenuState_androidKt.close(this.$state);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ContextMenu_androidKt$getContextMenuItemsAvailability$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContextMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt", f = "ContextMenu.android.kt", i = {0}, l = {228}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"})
    static final class C01861 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01861(Continuation<? super C01861> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return ContextMenu_androidKt.getContextMenuItemsAvailability(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ContextMenu_androidKt$getContextMenuItemsAvailability$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContextMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.ContextMenu_androidKt", f = "ContextMenu.android.kt", i = {0}, l = {240}, m = "getContextMenuItemsAvailability", n = {"$this$getContextMenuItemsAvailability"}, s = {"L$0"})
    static final class C01872 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01872(Continuation<? super C01872> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return ContextMenu_androidKt.getContextMenuItemsAvailability(null, (Continuation) this);
        }
    }

    public static /* synthetic */ Unit $r8$lambda$18L2_6jgXM9gexvljoRZbmHFm6Q(ContextMenuState r0) {
        return ContextMenuArea$lambda$19$lambda$18(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$BFUj6WxysjdEdA3sY5PvNGI9ZU0(CoroutineScope r0, MutableState r1, TextFieldSelectionManager r2) {
        return ContextMenuArea$lambda$5$lambda$4(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$BSsA0ENiEt0PrR7fLIXGV9PSHgc(TextFieldSelectionState r0, boolean r1, Function2 r2, int r3, Composer r4, int r5) {
        return ContextMenuArea$lambda$16(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$F1GbTTAf5hH4dtrJWqUIFypUZNM(ContextMenuState r0) {
        return ContextMenuArea$lambda$13$lambda$12(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$RSxHt32WorB7GhAvnPVnTF5XgZs(CoroutineScope r0, MutableState r1, TextFieldSelectionState r2) {
        return ContextMenuArea$lambda$15$lambda$14(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$WHvVBo9B_ke5KfOBKUsJkcBiU4U(SelectionManager r0, Function2 r1, int r2, Composer r3, int r4) {
        return ContextMenuArea$lambda$20(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$d6LmjlmvQ8FtEgFG-h-A6XtJ6tw, reason: not valid java name */
    public static /* synthetic */ Unit m1504$r8$lambda$d6LmjlmvQ8FtEgFGhA6XtJ6tw(ContextMenuState r0) {
        return ContextMenuArea$lambda$3$lambda$2(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$eX-ogcBK--caN_XHzavvZ66n5PQ, reason: not valid java name */
    public static /* synthetic */ Unit m1505$r8$lambda$eXogcBKcaN_XHzavvZ66n5PQ(CoroutineScope r0, TextFieldSelectionState r1, TextContextMenuItems r2) {
        return ContextMenuArea$lambda$11$lambda$10(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$tLZRnUtVLZDeVI1M7rkQ-0sz6W8, reason: not valid java name */
    public static /* synthetic */ Unit m1506$r8$lambda$tLZRnUtVLZDeVI1M7rkQ0sz6W8(TextFieldSelectionManager r0, Function2 r1, int r2, Composer r3, int r4) {
        return ContextMenuArea$lambda$6(r0, r1, r2, r3, r4);
    }

    private static final Unit ContextMenuArea$lambda$16(TextFieldSelectionState r0, boolean r1, Function2 r2, int r3, Composer r4, int r5) {
        ContextMenuArea(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$20(SelectionManager r0, Function2 r1, int r2, Composer r3, int r4) {
        ContextMenuArea(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$6(TextFieldSelectionManager r0, Function2 r1, int r2, Composer r3, int r4) {
        ContextMenuArea(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    public static final void ContextMenuArea(final TextFieldSelectionManager r11, Function2<? super Composer, ? super Integer, Unit> r12, Composer r13, final int r14) {
        Composer r8 = r13.startRestartGroup(2080741862);
        ComposerKt.sourceInformation(r8, "C(ContextMenuArea)N(manager,content):ContextMenu.android.kt#423gt5");
        if ((r14 & 6) == 0) goto L5;
        int r15 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r8.changedInstance(r12) == false) goto L15;
        int r2 = 32;
    L16:
        r15 = r15 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r15 & 19) == 18) goto L20;
        boolean r3 = true;
    L22:
        if (r8.shouldExecute(r3, r15 & 1) == true) goto L24;
        final Function2<? super Composer, ? super Integer, Unit> r7 = r12;
        r8.skipToGroupEnd();
    L51:
        ScopeUpdateScope r16 = r8.endRestartGroup();
        if (r16 == null) goto L55;
        r16.updateScope(new ContextMenu_androidKt$$ExternalSyntheticLambda8(r11, r7, r14));
        return;
    L55:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L27;
        ComposerKt.traceEventStart(2080741862, r15, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:52)");
    L27:
        if (ComposeFoundationFlags.isNewContextMenuEnabled == false) goto L29;
        r8.startReplaceGroup(-1881943916);
        ComposerKt.sourceInformation(r8, "54@2576L88");
        PlatformDefaultTextContextMenuProviders_androidKt.ProvideDefaultPlatformTextContextMenuProviders(r11.getContextMenuAreaModifier(), r12, r8, r15 & 112, 0);
        r8.endReplaceGroup();
        r7 = r12;
    L48:
        if (ComposerKt.isTraceInProgress() == false) goto L51;
        ComposerKt.traceEventEnd();
        goto L51
    L29:
        r8.startReplaceGroup(-1881814801);
        ComposerKt.sourceInformation(r8, "56@2698L31,57@2759L24,58@2820L55,62@2993L17,65@3175L202,60@2925L494");
        ComposerKt.sourceInformationMarkerStart(r8, -1861819035, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r0 = r8.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L32;
        r0 = new ContextMenuState(null, 1, null);
        r8.updateRememberedValue(r0);
    L32:
        final ContextMenuState r1 = (ContextMenuState) r0;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r8, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r4 = r8.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L35;
        r4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r8);
        r8.updateRememberedValue(r4);
    L35:
        final CoroutineScope r5 = (CoroutineScope) r4;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, -1861815107, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r6 = r8.rememberedValue();
        if (r6 != Composer.Companion.getEmpty()) goto L38;
        r6 = SnapshotStateKt.mutableStateOf$default(MenuItemsAvailability.m1579boximpl(MenuItemsAvailability.Companion.m1592getNoneJKCFgKw()), null, 2, null);
        r8.updateRememberedValue(r6);
    L38:
        final State r9 = (MutableState) r6;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, -1861809609, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r10 = r8.rememberedValue();
        if (r10 != Composer.Companion.getEmpty()) goto L41;
        r10 = new ContextMenu_androidKt$$ExternalSyntheticLambda6(r1);
        r8.updateRememberedValue(r10);
    L41:
        Function0 r17 = (Function0) r10;
        ComposerKt.sourceInformationMarkerEnd(r8);
        Function1<ContextMenuScope, Unit> r18 = TextFieldSelectionManager_androidKt.contextMenuBuilder(r11, r1, r9);
        boolean r19 = r11.getEnabled();
        ComposerKt.sourceInformationMarkerStart(r8, -1861803600, "CC(remember):ContextMenu.android.kt#9igjgp");
        boolean r20 = r8.changedInstance(r5) | r8.changedInstance(r11);
        Object r21 = r8.rememberedValue();
        if (r20 == false) goto L44;
    L45:
        r21 = new ContextMenu_androidKt$$ExternalSyntheticLambda7(r5, r9, r11);
        r8.updateRememberedValue(r21);
    L46:
        ComposerKt.sourceInformationMarkerEnd(r8);
        r7 = r12;
        ContextMenuArea_androidKt.ContextMenuArea(r1, r17, r18, null, r19, (Function0) r21, r7, r8, ((r15 << 15) & 3670016) | 54, 8);
        r8.endReplaceGroup();
        goto L48
    L44:
        if (r21 != Composer.Companion.getEmpty()) goto L46;
    L20:
        r3 = false;
        goto L22
    L5:
        if (r8.changedInstance(r11) == false) goto L7;
        int r110 = 4;
    L8:
        r15 = r110 | r14;
        goto L11
    L7:
        r110 = 2;
        goto L8
    }

    private static final Unit ContextMenuArea$lambda$3$lambda$2(ContextMenuState r0) {
        ContextMenuState_androidKt.close(r0);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$5$lambda$4(CoroutineScope r6, MutableState r7, TextFieldSelectionManager r8) {
        BuildersKt.launch$default(r6, null, CoroutineStart.UNDISPATCHED, new ContextMenu_androidKt$ContextMenuArea$2$1$1(r7, r8, null), 1, null);
        return Unit.INSTANCE;
    }

    public static final void ContextMenuArea(final TextFieldSelectionState r11, boolean r12, Function2<? super Composer, ? super Integer, Unit> r13, Composer r14, final int r15) {
        Composer r8 = r14.startRestartGroup(-579239002);
        ComposerKt.sourceInformation(r8, "C(ContextMenuArea)N(selectionState,enabled,content):ContextMenu.android.kt#423gt5");
        if ((r15 & 6) == 0) goto L5;
        int r16 = r15;
    L11:
        if ((r15 & 48) != 0) goto L18;
        if (r8.changed(r12) == false) goto L15;
        int r2 = 32;
    L16:
        r16 = r16 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r15 & 384) != 0) goto L25;
        if (r8.changedInstance(r13) == false) goto L22;
        int r3 = 256;
    L23:
        r16 = r16 | r3;
        goto L25
    L22:
        r3 = 128;
    L25:
        if ((r16 & 147) == 146) goto L27;
        boolean r4 = true;
    L29:
        if (r8.shouldExecute(r4, r16 & 1) == true) goto L31;
        final boolean r5 = r12;
        final Function2<? super Composer, ? super Integer, Unit> r7 = r13;
        r8.skipToGroupEnd();
    L72:
        ScopeUpdateScope r17 = r8.endRestartGroup();
        if (r17 == null) goto L76;
        r17.updateScope(new ContextMenu_androidKt$$ExternalSyntheticLambda3(r11, r5, r7, r15));
        return;
    L76:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(-579239002, r16, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:81)");
    L34:
        if (ComposeFoundationFlags.isNewContextMenuEnabled == false) goto L45;
        r8.startReplaceGroup(1069759610);
        ComposerKt.sourceInformation(r8, "97@4286L65");
        if (r12 == false) goto L43;
        r8.startReplaceGroup(1069803754);
        ComposerKt.sourceInformation(r8, "86@3828L371");
        Modifier r0 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r8, 1697080697, "CC(remember):ContextMenu.android.kt#9igjgp");
        boolean r1 = r8.changedInstance(r11);
        ContextMenu_androidKt$ContextMenuArea$modifier$1$1 r6 = r8.rememberedValue();
        if (r1 == false) goto L40;
    L41:
        r6 = new ContextMenu_androidKt$ContextMenuArea$modifier$1$1(r11, null);
        r8.updateRememberedValue(r6);
    L42:
        ComposerKt.sourceInformationMarkerEnd(r8);
        Modifier r9 = TextContextMenuGesturesModifierKt.textContextMenuGestures(r0, (Function1) r6);
        r8.endReplaceGroup();
    L44:
        PlatformDefaultTextContextMenuProviders_androidKt.ProvideDefaultPlatformTextContextMenuProviders(r9, r13, r8, (r16 >> 3) & 112, 0);
        r8.endReplaceGroup();
        r5 = r12;
        r7 = r13;
    L69:
        if (ComposerKt.isTraceInProgress() == false) goto L72;
        ComposerKt.traceEventEnd();
        goto L72
    L40:
        if (r6 != Composer.Companion.getEmpty()) goto L42;
    L43:
        r8.startReplaceGroup(1070289524);
        r8.endReplaceGroup();
        r9 = Modifier.Companion;
        goto L44
    L45:
        r8.startReplaceGroup(1070458381);
        ComposerKt.sourceInformation(r8, "99@4385L31,100@4446L24,101@4507L55,106@4762L537,121@5432L17,124@5561L209,119@5364L448");
        ComposerKt.sourceInformationMarkerStart(r8, 1697098181, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r10 = r8.rememberedValue();
        if (r10 != Composer.Companion.getEmpty()) goto L48;
        r10 = new ContextMenuState(null, 1, null);
        r8.updateRememberedValue(r10);
    L48:
        final ContextMenuState r18 = (ContextMenuState) r10;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r8, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r19 = r8.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L51;
        r19 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r8);
        r8.updateRememberedValue(r19);
    L51:
        final CoroutineScope r20 = (CoroutineScope) r19;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 1697102109, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r21 = r8.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L54;
        r21 = SnapshotStateKt.mutableStateOf$default(MenuItemsAvailability.m1579boximpl(MenuItemsAvailability.Companion.m1592getNoneJKCFgKw()), null, 2, null);
        r8.updateRememberedValue(r21);
    L54:
        final State r22 = (MutableState) r21;
        ComposerKt.sourceInformationMarkerEnd(r8);
        State r23 = r22;
        ComposerKt.sourceInformationMarkerStart(r8, 1697110751, "CC(remember):ContextMenu.android.kt#9igjgp");
        boolean r24 = r8.changedInstance(r20);
        Object r25 = r8.rememberedValue();
        if (r24 == false) goto L57;
    L58:
        r25 = new ContextMenu_androidKt$$ExternalSyntheticLambda0(r20);
        r8.updateRememberedValue(r25);
    L59:
        ComposerKt.sourceInformationMarkerEnd(r8);
        Function1<ContextMenuScope, Unit> r26 = TextFieldSelectionState_androidKt.contextMenuBuilder(r11, r18, r23, (Function2) r25);
        ComposerKt.sourceInformationMarkerStart(r8, 1697131671, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r27 = r8.rememberedValue();
        if (r27 != Composer.Companion.getEmpty()) goto L62;
        r27 = new ContextMenu_androidKt$$ExternalSyntheticLambda1(r18);
        r8.updateRememberedValue(r27);
    L62:
        Function0 r28 = (Function0) r27;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 1697135991, "CC(remember):ContextMenu.android.kt#9igjgp");
        boolean r29 = r8.changedInstance(r20) | r8.changedInstance(r11);
        Object r30 = r8.rememberedValue();
        if (r29 == false) goto L65;
    L66:
        r30 = new ContextMenu_androidKt$$ExternalSyntheticLambda2(r20, r22, r11);
        r8.updateRememberedValue(r30);
    L67:
        ComposerKt.sourceInformationMarkerEnd(r8);
        r5 = r12;
        r7 = r13;
        ContextMenuArea_androidKt.ContextMenuArea(r18, r28, r26, null, r5, (Function0) r30, r7, r8, (((r16 << 9) & 57344) | 54) | ((r16 << 12) & 3670016), 8);
        r8.endReplaceGroup();
        goto L69
    L65:
        if (r30 != Composer.Companion.getEmpty()) goto L67;
    L57:
        if (r25 != Composer.Companion.getEmpty()) goto L59;
    L27:
        r4 = false;
        goto L29
    L5:
        if (r8.changedInstance(r11) == false) goto L7;
        int r110 = 4;
    L8:
        r16 = r110 | r15;
        goto L11
    L7:
        r110 = 2;
        goto L8
    }

    private static final Unit ContextMenuArea$lambda$11$lambda$10(CoroutineScope r6, TextFieldSelectionState r7, TextContextMenuItems r8) {
        BuildersKt.launch$default(r6, null, CoroutineStart.UNDISPATCHED, new ContextMenu_androidKt$ContextMenuArea$menuBuilder$1$1$1(r8, r7, null), 1, null);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$13$lambda$12(ContextMenuState r0) {
        ContextMenuState_androidKt.close(r0);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$15$lambda$14(CoroutineScope r6, MutableState r7, TextFieldSelectionState r8) {
        BuildersKt.launch$default(r6, null, CoroutineStart.UNDISPATCHED, new ContextMenu_androidKt$ContextMenuArea$5$1$1(r7, r8, null), 1, null);
        return Unit.INSTANCE;
    }

    public static final void ContextMenuArea(final SelectionManager r11, Function2<? super Composer, ? super Integer, Unit> r12, Composer r13, final int r14) {
        Composer r8 = r13.startRestartGroup(-954926513);
        ComposerKt.sourceInformation(r8, "C(ContextMenuArea)N(manager,content):ContextMenu.android.kt#423gt5");
        if ((r14 & 6) == 0) goto L5;
        int r15 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r8.changedInstance(r12) == false) goto L15;
        int r1 = 32;
    L16:
        r15 = r15 | r1;
        goto L18
    L15:
        r1 = 16;
    L18:
        if ((r15 & 19) == 18) goto L20;
        boolean r2 = true;
    L22:
        if (r8.shouldExecute(r2, r15 & 1) == true) goto L24;
        final Function2<? super Composer, ? super Integer, Unit> r7 = r12;
        r8.skipToGroupEnd();
    L40:
        ScopeUpdateScope r16 = r8.endRestartGroup();
        if (r16 == null) goto L44;
        r16.updateScope(new ContextMenu_androidKt$$ExternalSyntheticLambda5(r11, r7, r14));
        return;
    L44:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L27;
        ComposerKt.traceEventStart(-954926513, r15, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:136)");
    L27:
        if (ComposeFoundationFlags.isNewContextMenuEnabled == false) goto L29;
        r8.startReplaceGroup(1647828491);
        ComposerKt.sourceInformation(r8, "138@6039L88");
        PlatformDefaultTextContextMenuProviders_androidKt.ProvideDefaultPlatformTextContextMenuProviders(r11.getContextMenuAreaModifier(), r12, r8, r15 & 112, 0);
        r8.endReplaceGroup();
        r7 = r12;
    L37:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventEnd();
        goto L40
    L29:
        r8.startReplaceGroup(1647943935);
        ComposerKt.sourceInformation(r8, "140@6161L31,143@6309L17,141@6241L200");
        ComposerKt.sourceInformationMarkerStart(r8, 1438633230, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r0 = r8.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L32;
        r0 = new ContextMenuState(null, 1, null);
        r8.updateRememberedValue(r0);
    L32:
        final ContextMenuState r3 = (ContextMenuState) r0;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 1438637952, "CC(remember):ContextMenu.android.kt#9igjgp");
        Object r4 = r8.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L35;
        r4 = new ContextMenu_androidKt$$ExternalSyntheticLambda4(r3);
        r8.updateRememberedValue(r4);
    L35:
        ComposerKt.sourceInformationMarkerEnd(r8);
        r7 = r12;
        ContextMenuArea_androidKt.ContextMenuArea(r3, (Function0) r4, SelectionManager_androidKt.contextMenuBuilder(r11, r3), null, false, null, r7, r8, ((r15 << 15) & 3670016) | 54, 56);
        r8.endReplaceGroup();
        goto L37
    L20:
        r2 = false;
        goto L22
    L5:
        if (r8.changedInstance(r11) == false) goto L7;
        int r17 = 4;
    L8:
        r15 = r17 | r14;
        goto L11
    L7:
        r17 = 2;
        goto L8
    }

    private static final Unit ContextMenuArea$lambda$19$lambda$18(ContextMenuState r0) {
        ContextMenuState_androidKt.close(r0);
        return Unit.INSTANCE;
    }

    public static final void TextItem(ContextMenuScope r8, ContextMenuState r9, TextContextMenuItems r10, boolean r11, Function0<Unit> r12) {
        if (r11 == false) goto L5;
        ContextMenuScope.item$default(r8, new AnonymousClass1(r10), null, false, null, new AnonymousClass2(r12, r9), 14, null);
        return;
    }

    public static final void textItem(TextContextMenuBuilderScope r0, Resources r1, TextContextMenuItems r2, boolean r3, Function1<? super TextContextMenuSession, Unit> r4) {
        if (r3 == false) goto L5;
        TextContextMenuBuilderScope_androidKt.item(r0, r2.getKey(), r2.resolveString(r1), r2.getDrawableId(), r4);
        return;
    }

    public static final Object getContextMenuItemsAvailability(TextFieldSelectionState r4, Continuation<? super MenuItemsAvailability> r5) {
        if ((r5 instanceof C01861) == false) goto L7;
        C01861 r0 = (C01861) r5;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r4 = (TextFieldSelectionState) r0.L$0;
        ResultKt.throwOnFailure(r6);
    L18:
        return MenuItemsAvailability.m1579boximpl(MenuItemsAvailability.m1581constructorimpl(r4.canCopy(), r4.canPaste(), r4.canCut(), r4.canSelectAll(), r4.canAutofill()));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r6);
        r0.L$0 = r4;
        r0.label = 1;
        if (r4.updateClipboardEntry(r0) != r1) goto L18;
        return r1;
    L7:
        r0 = new C01861(r5);
        goto L8
    }

    public static final Object getContextMenuItemsAvailability(TextFieldSelectionManager r4, Continuation<? super MenuItemsAvailability> r5) {
        if ((r5 instanceof C01872) == false) goto L7;
        C01872 r0 = (C01872) r5;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r4 = (TextFieldSelectionManager) r0.L$0;
        ResultKt.throwOnFailure(r6);
    L18:
        return MenuItemsAvailability.m1579boximpl(MenuItemsAvailability.m1581constructorimpl(r4.canCopy$foundation_release(), r4.canPaste$foundation_release(), r4.canCut$foundation_release(), r4.canSelectAll$foundation_release(), r4.canAutofill$foundation_release()));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r6);
        r0.L$0 = r4;
        r0.label = 1;
        if (r4.updateClipboardEntry$foundation_release(r0) != r1) goto L18;
        return r1;
    L7:
        r0 = new C01872(r5);
        goto L8
    }
}
