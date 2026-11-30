package androidx.compose.foundation.text.input.internal.selection;

import android.content.Context;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.MenuItemsAvailability;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifier_androidKt;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aR\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0002\b\u0004H\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¨\u0006\u0012"}, d2 = {"contextMenuBuilder", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "itemsAvailability", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/text/MenuItemsAvailability;", "onMenuItemClicked", "Lkotlin/Function2;", "Landroidx/compose/foundation/text/TextContextMenuItems;", "addBasicTextFieldTextContextMenuComponents", "Landroidx/compose/ui/Modifier;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldSelectionState_androidKt {
    public static /* synthetic */ Unit $r8$lambda$0uNVMfb87Wu3MRZqDdeWgMRh860(TextFieldSelectionState r0) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$6(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Faq_tHVQvHg26Hc3TESMyEzPsQE(TextFieldSelectionState r0, CoroutineScope r1, Context r2, TextContextMenuBuilderScope r3) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$GWtK9ftvzKBWc890dEg7vS0rAVA(CoroutineScope r0, Function1 r1) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem$lambda$4(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$XScaxznPOaxgnFAq7u2XpGC-P-8, reason: not valid java name */
    public static /* synthetic */ boolean m1958$r8$lambda$XScaxznPOaxgnFAq7u2XpGCP8(TextFieldSelectionState r0) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$5(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$_z7uaP80UK7vgP27-10UwRBEn7o, reason: not valid java name */
    public static /* synthetic */ Unit m1959$r8$lambda$_z7uaP80UK7vgP2710UwRBEn7o(TextFieldSelectionState r0, CoroutineScope r1, TextContextMenuBuilderScope r2, Context r3) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$ajXK0O9BvYJZFDA-F9Spgd8wxnw, reason: not valid java name */
    public static /* synthetic */ Unit m1960$r8$lambda$ajXK0O9BvYJZFDAF9Spgd8wxnw(Function0 r0, Function0 r1, TextFieldSelectionState r2, TextToolbarState r3, TextContextMenuSession r4) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3$lambda$2(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$k0rOpOkOG04hXk-DpTfs3ZL4QAY, reason: not valid java name */
    public static /* synthetic */ Unit m1961$r8$lambda$k0rOpOkOG04hXkDpTfs3ZL4QAY(TextFieldSelectionState r0) {
        return addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$7(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$loNy9JUi5w3DXqijgP9OZvOXc3M(State r0, ContextMenuState r1, Function2 r2, TextFieldSelectionState r3, ContextMenuScope r4) {
        return contextMenuBuilder$lambda$1(r0, r1, r2, r3, r4);
    }

    public static final Function1<ContextMenuScope, Unit> contextMenuBuilder(final TextFieldSelectionState r1, final ContextMenuState r2, final State<MenuItemsAvailability> r3, final Function2<? super TextFieldSelectionState, ? super TextContextMenuItems, Unit> r4) {
        return new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda0(r3, r2, r4, r1);
    }

    private static final Unit contextMenuBuilder$lambda$1(State r12, ContextMenuState r13, Function2 r14, TextFieldSelectionState r15, ContextMenuScope r16) {
        int r17 = ((MenuItemsAvailability) r12.getValue()).m1591unboximpl();
        contextMenuBuilder$lambda$1$textFieldItem(r16, r13, r14, r15, TextContextMenuItems.Cut, MenuItemsAvailability.m1586getCanCutimpl(r17));
        contextMenuBuilder$lambda$1$textFieldItem(r16, r13, r14, r15, TextContextMenuItems.Copy, MenuItemsAvailability.m1585getCanCopyimpl(r17));
        contextMenuBuilder$lambda$1$textFieldItem(r16, r13, r14, r15, TextContextMenuItems.Paste, MenuItemsAvailability.m1587getCanPasteimpl(r17));
        contextMenuBuilder$lambda$1$textFieldItem(r16, r13, r14, r15, TextContextMenuItems.SelectAll, MenuItemsAvailability.m1588getCanSelectAllimpl(r17));
        contextMenuBuilder$lambda$1$textFieldItem(r16, r13, r14, r15, TextContextMenuItems.Autofill, MenuItemsAvailability.m1584getCanAutofillimpl(r17));
        return Unit.INSTANCE;
    }

    public static final Modifier addBasicTextFieldTextContextMenuComponents(Modifier r1, final TextFieldSelectionState r2, final CoroutineScope r3) {
        return TextContextMenuModifier_androidKt.addTextContextMenuComponentsWithContext(r1, new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda1(r2, r3));
    }

    static /* synthetic */ void addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3$default(TextContextMenuBuilderScope r8, Context r9, TextFieldSelectionState r10, TextContextMenuItems r11, boolean r12, TextToolbarState r13, Function0 r14, Function0 r15, int r16, Object r17) {
        if ((r16 & 16) == 0) goto L5;
        r13 = TextToolbarState.None;
    L5:
        TextToolbarState r5 = r13;
        if ((r16 & 32) == 0) goto L8;
        r14 = null;
    L8:
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3(r8, r9, r10, r11, r12, r5, r14, r15);
    }

    private static final void addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3(TextContextMenuBuilderScope r1, Context r2, final TextFieldSelectionState r3, TextContextMenuItems r4, boolean r5, final TextToolbarState r6, final Function0<Boolean> r7, final Function0<Unit> r8) {
        ContextMenu_androidKt.textItem(r1, r2.getResources(), r4, r5, new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2(r8, r7, r3, r6));
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3$lambda$2(Function0 r0, Function0 r1, TextFieldSelectionState r2, TextToolbarState r3, TextContextMenuSession r4) {
        r0.invoke();
        if (r1 == null) goto L5;
        boolean r5 = ((Boolean) r1.invoke()).booleanValue();
    L6:
        if (r5 == false) goto L8;
        r4.close();
    L8:
        r2.updateTextToolbarState(r3);
        return Unit.INSTANCE;
    L5:
        r5 = true;
        goto L6
    }

    private static final void addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem(TextContextMenuBuilderScope r10, final CoroutineScope r11, Context r12, TextFieldSelectionState r13, TextContextMenuItems r14, boolean r15, final Function1<? super Continuation<? super Unit>, ? extends Object> r16) {
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3$default(r10, r12, r13, r14, r15, null, null, new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda4(r11, r16), 48, null);
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem$lambda$4(CoroutineScope r6, Function1 r7) {
        BuildersKt.launch$default(r6, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(r7, null), 1, null);
        return Unit.INSTANCE;
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10(final TextFieldSelectionState r7, final CoroutineScope r8, TextContextMenuBuilderScope r9, final Context r10) {
        PlatformSelectionBehaviors_androidKt.m2055addPlatformTextContextMenuItems71BSaZU(r9, r10, r7.getEditable$foundation_release(), r7.getTextFieldState$foundation_release().getVisualText().getText(), TextRange.box-impl(r7.getTextFieldState$foundation_release().getVisualText().m1720getSelectiond9O1mEE()), r7.getPlatformSelectionBehaviors$foundation_release(), new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda3(r7, r8, r10));
        return Unit.INSTANCE;
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9(final TextFieldSelectionState r10, CoroutineScope r11, Context r12, TextContextMenuBuilderScope r13) {
        r13.separator();
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem(r13, r11, r12, r10, TextContextMenuItems.Cut, r10.canCut(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$1(r10, null));
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem(r13, r11, r12, r10, TextContextMenuItems.Copy, r10.canCopy(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$2(r10, null));
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldSuspendItem(r13, r11, r12, r10, TextContextMenuItems.Paste, r10.canPaste(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$3(r10, null));
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3(r13, r12, r10, TextContextMenuItems.SelectAll, r10.canSelectAll(), TextToolbarState.Selection, new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda5(r10), new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6(r10));
        addBasicTextFieldTextContextMenuComponents$lambda$10$textFieldItem$3$default(r13, r12, r10, TextContextMenuItems.Autofill, r10.canAutofill(), null, null, new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda7(r10), 48, null);
        r13.separator();
        return Unit.INSTANCE;
    }

    private static final boolean addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$5(TextFieldSelectionState r0) {
        return !r0.getTextToolbarShown();
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$6(TextFieldSelectionState r0) {
        r0.selectAll();
        return Unit.INSTANCE;
    }

    private static final Unit addBasicTextFieldTextContextMenuComponents$lambda$10$lambda$9$lambda$8$lambda$7(TextFieldSelectionState r0) {
        r0.autofill();
        return Unit.INSTANCE;
    }

    private static final void contextMenuBuilder$lambda$1$textFieldItem(ContextMenuScope r8, final ContextMenuState r9, final Function2<? super TextFieldSelectionState, ? super TextContextMenuItems, Unit> r10, final TextFieldSelectionState r11, final TextContextMenuItems r12, boolean r13) {
        if (r13 == false) goto L5;
        ContextMenuScope.item$default(r8, new ContextMenu_androidKt.AnonymousClass1(r12), null, false, null, new TextFieldSelectionState_androidKt$contextMenuBuilder$lambda$1$textFieldItem$$inlined$TextItem$1(r9, r10, r11, r12), 14, null);
        return;
    }
}
