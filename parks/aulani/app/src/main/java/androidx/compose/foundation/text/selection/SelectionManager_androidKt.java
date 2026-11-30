package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.view.KeyEvent;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifier_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SelectionManager.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0014\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a%\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\tH\u0000¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"isCopyKeyEvent", "", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "isCopyKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "selectionMagnifier", "Landroidx/compose/ui/Modifier;", "manager", "Landroidx/compose/foundation/text/selection/SelectionManager;", "contextMenuBuilder", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "addSelectionContainerTextContextMenuComponents", "selectionManager", "foundation_release", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionManager_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectionManager.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ SelectionManager $manager;

        public static /* synthetic */ Modifier $r8$lambda$OqRF7vdol58lvOCfxngUNSWQ4MA(Density r0, MutableState r1, Function0 r2) {
            return invoke$lambda$9$lambda$8(r0, r1, r2);
        }

        public static /* synthetic */ Offset $r8$lambda$R9CojRcxD8kgGTD9HuQuoeDclwk(Function0 r0, Density r1) {
            return invoke$lambda$9$lambda$8$lambda$5(r0, r1);
        }

        public static /* synthetic */ Unit $r8$lambda$aLPl6kqZHI7_uW7p6tTtcGEzgrk(Density r0, MutableState r1, DpSize r2) {
            return invoke$lambda$9$lambda$8$lambda$7(r0, r1, r2);
        }

        /* JADX INFO: renamed from: $r8$lambda$sdKZkg2M7qrD_LHKmVNQvBi9-RE, reason: not valid java name */
        public static /* synthetic */ Offset m2111$r8$lambda$sdKZkg2M7qrD_LHKmVNQvBi9RE(SelectionManager r0, MutableState r1) {
            return invoke$lambda$4$lambda$3(r0, r1);
        }

        AnonymousClass1(SelectionManager r1) {
            this.$manager = r1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            return invoke((Modifier) r1, (Composer) r2, ((Number) r3).intValue());
        }

        public final Modifier invoke(Modifier r5, Composer r6, int r7) {
            r6.startReplaceGroup(-1914520728);
            ComposerKt.sourceInformation(r6, "C54@2533L7,55@2570L41,57@2678L68,58@2780L540:SelectionManager.android.kt#eksfi3");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(-1914520728, r7, -1, "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:54)");
        L5:
            CompositionLocal r8 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(r6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r9 = r6.consume(r8);
            ComposerKt.sourceInformationMarkerEnd(r6);
            final Density r10 = (Density) r9;
            ComposerKt.sourceInformationMarkerStart(r6, -1608414511, "CC(remember):SelectionManager.android.kt#9igjgp");
            Object r0 = r6.rememberedValue();
            if (r0 != Composer.Companion.getEmpty()) goto L8;
            r0 = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), null, 2, null);
            r6.updateRememberedValue(r0);
        L8:
            final MutableState r1 = (MutableState) r0;
            ComposerKt.sourceInformationMarkerEnd(r6);
            ComposerKt.sourceInformationMarkerStart(r6, -1608411028, "CC(remember):SelectionManager.android.kt#9igjgp");
            boolean r2 = r6.changedInstance(this.$manager);
            final SelectionManager r4 = this.$manager;
            Object r3 = r6.rememberedValue();
            if (r2 == false) goto L11;
        L12:
            r3 = new SelectionManager_androidKt$selectionMagnifier$1$$ExternalSyntheticLambda2(r4, r1);
            r6.updateRememberedValue(r3);
        L13:
            Function0 r11 = (Function0) r3;
            ComposerKt.sourceInformationMarkerEnd(r6);
            ComposerKt.sourceInformationMarkerStart(r6, -1608407292, "CC(remember):SelectionManager.android.kt#9igjgp");
            boolean r12 = r6.changed(r10);
            Object r13 = r6.rememberedValue();
            if (r12 == false) goto L16;
        L17:
            r13 = new SelectionManager_androidKt$selectionMagnifier$1$$ExternalSyntheticLambda3(r10, r1);
            r6.updateRememberedValue(r13);
        L18:
            ComposerKt.sourceInformationMarkerEnd(r6);
            Modifier r14 = SelectionMagnifierKt.animatedSelectionMagnifier(r5, r11, (Function1) r13);
            if (ComposerKt.isTraceInProgress() == false) goto L21;
            ComposerKt.traceEventEnd();
        L21:
            r6.endReplaceGroup();
            return r14;
        L16:
            if (r13 != Composer.Companion.getEmpty()) goto L18;
        L11:
            if (r3 != Composer.Companion.getEmpty()) goto L13;
            goto L12
        }

        private static final long invoke$lambda$1(MutableState<IntSize> r2) {
            return ((IntSize) ((State) r2).getValue()).unbox-impl();
        }

        private static final void invoke$lambda$2(MutableState<IntSize> r0, long r1) {
            r0.setValue(IntSize.box-impl(r1));
        }

        private static final Offset invoke$lambda$4$lambda$3(SelectionManager r2, MutableState r3) {
            return Offset.box-impl(SelectionManagerKt.m2105calculateSelectionMagnifierCenterAndroidO0kMr_c(r2, invoke$lambda$1(r3)));
        }

        private static final Modifier invoke$lambda$9$lambda$8(final Density r15, final MutableState r16, final Function0 r17) {
            return Magnifier_androidKt.m443magnifierjPUL71Q$default(Modifier.Companion, new SelectionManager_androidKt$selectionMagnifier$1$$ExternalSyntheticLambda0(r17), null, new SelectionManager_androidKt$selectionMagnifier$1$$ExternalSyntheticLambda1(r15, r16), 0.0f, true, 0, 0.0f, 0.0f, false, PlatformMagnifierFactory.Companion.getForCurrentPlatform(), 490, null);
        }

        private static final Offset invoke$lambda$9$lambda$8$lambda$5(Function0 r0, Density r1) {
            return (Offset) r0.invoke();
        }

        private static final Unit invoke$lambda$9$lambda$8$lambda$7(Density r6, MutableState r7, DpSize r8) {
            int r0 = r6.roundToPx-0680j_4(DpSize.getWidth-D9Ej5fM(r8.unbox-impl()));
            invoke$lambda$2(r7, IntSize.constructor-impl((((long) r0) << 32) | (((long) r6.roundToPx-0680j_4(DpSize.getHeight-D9Ej5fM(r8.unbox-impl()))) & 4294967295L)));
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$1TaBDFTCNEs3zL5f8dzOInLU1bY(Function0 r0, Function0 r1, TextContextMenuSession r2) {
        return addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem$lambda$3(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$2oG1hnkviwk68PycSTAigzTHFco(SelectionManager r0, TextContextMenuBuilderScope r1, Context r2) {
        return addSelectionContainerTextContextMenuComponents$lambda$9(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$GX3ECfI8MB-X0OgP8h5RXh4suJM, reason: not valid java name */
    public static /* synthetic */ boolean m2108$r8$lambda$GX3ECfI8MBX0OgP8h5RXh4suJM(SelectionManager r0) {
        return addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$5(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$H6OYgrT39as9lf3j3Culxe79WXM(SelectionManager r0, ContextMenuState r1, ContextMenuScope r2) {
        return contextMenuBuilder$lambda$2(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$IKyg7vpzIVrOFzAVZVs6bD5ZtPY(SelectionManager r0) {
        return contextMenuBuilder$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Y4SAl7SgWNr68IPDptkZcDPEn_4(SelectionManager r0) {
        return addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$6(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$f0F-WtX8bAwdiIn4SiVwCho90Ds, reason: not valid java name */
    public static /* synthetic */ Unit m2109$r8$lambda$f0FWtX8bAwdiIn4SiVwCho90Ds(SelectionManager r0) {
        return contextMenuBuilder$lambda$2$lambda$0(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$sKZGyrDNKAwX0dD9FG3sx6H4d5U(SelectionManager r0) {
        return addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$4(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$u16hzMZHs10zFwzNnUVPRe1655M(SelectionManager r0, Context r1, TextContextMenuBuilderScope r2) {
        return addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8(r0, r1, r2);
    }

    /* JADX INFO: renamed from: isCopyKeyEvent-ZmokQxo, reason: not valid java name */
    public static final boolean m2110isCopyKeyEventZmokQxo(KeyEvent r1) {
        if (KeyMapping_androidKt.getPlatformDefaultKeyMapping().mo1523mapZmokQxo(r1) != KeyCommand.COPY) goto L6;
        return true;
    L6:
        return false;
    }

    public static final Modifier selectionMagnifier(Modifier r3, SelectionManager r4) {
        if (Magnifier_androidKt.isPlatformMagnifierSupported$default(0, 1, null) == true) goto L6;
        return r3;
    L6:
        return ComposedModifierKt.composed$default(r3, null, new AnonymousClass1(r4), 1, null);
    }

    public static final Function1<ContextMenuScope, Unit> contextMenuBuilder(final SelectionManager r1, final ContextMenuState r2) {
        return new SelectionManager_androidKt$$ExternalSyntheticLambda0(r1, r2);
    }

    private static final Unit contextMenuBuilder$lambda$2(final SelectionManager r5, ContextMenuState r6, ContextMenuScope r7) {
        contextMenuBuilder$lambda$2$selectionItem(r7, r6, TextContextMenuItems.Copy, r5.isNonEmptySelection$foundation_release(), new SelectionManager_androidKt$$ExternalSyntheticLambda1(r5));
        contextMenuBuilder$lambda$2$selectionItem(r7, r6, TextContextMenuItems.SelectAll, !r5.isEntireContainerSelected$foundation_release(), new SelectionManager_androidKt$$ExternalSyntheticLambda2(r5));
        CollectionsKt.listOf(new Unit[]{Unit.INSTANCE, Unit.INSTANCE});
        return Unit.INSTANCE;
    }

    private static final Unit contextMenuBuilder$lambda$2$lambda$0(SelectionManager r0) {
        r0.copy$foundation_release();
        return Unit.INSTANCE;
    }

    private static final Unit contextMenuBuilder$lambda$2$lambda$1(SelectionManager r0) {
        r0.selectAll$foundation_release();
        return Unit.INSTANCE;
    }

    public static final Modifier addSelectionContainerTextContextMenuComponents(Modifier r1, final SelectionManager r2) {
        return TextContextMenuModifier_androidKt.addTextContextMenuComponentsWithContext(r1, new SelectionManager_androidKt$$ExternalSyntheticLambda4(r2));
    }

    static /* synthetic */ void addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem$default(TextContextMenuBuilderScope r6, Context r7, TextContextMenuItems r8, boolean r9, Function0 r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = null;
    L5:
        addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem(r6, r7, r8, r9, r10, r11);
    }

    private static final void addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem(TextContextMenuBuilderScope r1, Context r2, TextContextMenuItems r3, boolean r4, final Function0<Boolean> r5, final Function0<Unit> r6) {
        ContextMenu_androidKt.textItem(r1, r2.getResources(), r3, r4, new SelectionManager_androidKt$$ExternalSyntheticLambda5(r6, r5));
    }

    private static final Unit addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem$lambda$3(Function0 r0, Function0 r1, TextContextMenuSession r2) {
        r0.invoke();
        if (r1 == null) goto L5;
        boolean r3 = ((Boolean) r1.invoke()).booleanValue();
    L6:
        if (r3 == false) goto L9;
        r2.close();
    L9:
        return Unit.INSTANCE;
    L5:
        r3 = true;
        goto L6
    }

    private static final Unit addSelectionContainerTextContextMenuComponents$lambda$9(final SelectionManager r10, TextContextMenuBuilderScope r11, final Context r12) {
        Pair<AnnotatedString, TextRange> r0 = r10.getContextTextAndSelection$foundation_release();
        TextRange r1 = null;
        if (r0 == null) goto L5;
        AnnotatedString r2 = (AnnotatedString) r0.getFirst();
    L6:
        CharSequence r6 = (CharSequence) r2;
        if (r0 == null) goto L9;
        r1 = (TextRange) r0.getSecond();
    L9:
        PlatformSelectionBehaviors_androidKt.m2055addPlatformTextContextMenuItems71BSaZU(r11, r12, false, r6, r1, r10.getPlatformSelectionBehaviors$foundation_release(), new SelectionManager_androidKt$$ExternalSyntheticLambda3(r10, r12));
        return Unit.INSTANCE;
    L5:
        r2 = null;
        goto L6
    }

    private static final Unit addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8(final SelectionManager r14, Context r15, TextContextMenuBuilderScope r16) {
        r16.separator();
        addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem$default(r16, r15, TextContextMenuItems.Copy, r14.isNonEmptySelection$foundation_release(), null, new SelectionManager_androidKt$$ExternalSyntheticLambda6(r14), 8, null);
        addSelectionContainerTextContextMenuComponents$lambda$9$selectionContainerItem(r16, r15, TextContextMenuItems.SelectAll, !r14.isEntireContainerSelected$foundation_release(), new SelectionManager_androidKt$$ExternalSyntheticLambda7(r14), new SelectionManager_androidKt$$ExternalSyntheticLambda8(r14));
        r16.separator();
        return Unit.INSTANCE;
    }

    private static final Unit addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$4(SelectionManager r0) {
        r0.copy$foundation_release();
        return Unit.INSTANCE;
    }

    private static final boolean addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$5(SelectionManager r1) {
        if (r1.getShowToolbar$foundation_release() == true) goto L5;
        return true;
    L5:
        if (r1.isInTouchMode() == false) goto L11;
        return false;
    L11:
        return true;
    }

    private static final Unit addSelectionContainerTextContextMenuComponents$lambda$9$lambda$8$lambda$7$lambda$6(SelectionManager r0) {
        r0.selectAll$foundation_release();
        return Unit.INSTANCE;
    }

    private static final void contextMenuBuilder$lambda$2$selectionItem(ContextMenuScope r8, ContextMenuState r9, TextContextMenuItems r10, boolean r11, Function0<Unit> r12) {
        if (r11 == false) goto L5;
        ContextMenuScope.item$default(r8, new ContextMenu_androidKt.AnonymousClass1(r10), null, false, null, new ContextMenu_androidKt.AnonymousClass2(r12, r9), 14, null);
        return;
    }
}
