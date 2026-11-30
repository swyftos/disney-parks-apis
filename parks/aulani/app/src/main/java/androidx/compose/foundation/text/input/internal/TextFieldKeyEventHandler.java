package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.collection.MutableLongSet;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.text.DeadKeyCombiner;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyEventHelpers_androidKt;
import androidx.compose.foundation.text.KeyMapping;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.StringHelpers_jvmKt;
import androidx.compose.foundation.text.TextFieldKeyInput_androidKt;
import androidx.compose.foundation.text.input.internal.selection.SelectionMovementDeletionContext;
import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J]\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0016¢\u0006\u0004\b#\u0010$JU\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0002¢\u0006\u0004\b&\u0010'J\f\u0010(\u001a\u00020)*\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "", "<init>", "()V", "preparedSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "deadKeyCombiner", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "keyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "currentlyConsumedDownKeys", "Landroidx/collection/MutableLongSet;", "onPreKeyEvent", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "onPreKeyEvent-MyFupTE", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "onKeyEvent", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "clipboardKeyCommandsHandler", "Landroidx/compose/foundation/text/input/internal/ClipboardKeyCommandsHandler;", "editable", "singleLine", "onSubmit", "Lkotlin/Function0;", "onKeyEvent-8zsqlwg", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/SoftwareKeyboardController;ZZLkotlin/jvm/functions/Function0;)Z", "processKeyDownEvent", "processKeyDownEvent-q0GpTC0", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/SoftwareKeyboardController;ZZLkotlin/jvm/functions/Function0;)Z", "getVisibleTextLayoutHeight", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TextFieldKeyEventHandler {
    public static final int $stable = 8;
    private MutableLongSet currentlyConsumedDownKeys;
    private final DeadKeyCombiner deadKeyCombiner;
    private final KeyMapping keyMapping;
    private final TextFieldPreparedSelectionState preparedSelectionState;

    /* JADX INFO: compiled from: TextFieldKeyEventHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[KeyCommand.values().length];
            r0[KeyCommand.COPY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L54
        L133:
            r0[KeyCommand.PASTE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L55
        L151:
            r0[KeyCommand.CUT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L56
        L165:
            r0[KeyCommand.LEFT_CHAR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L57
        L169:
            r0[KeyCommand.RIGHT_CHAR.ordinal()] = 5;     // Catch: NoSuchFieldError -> L58
        L179:
            r0[KeyCommand.LEFT_WORD.ordinal()] = 6;     // Catch: NoSuchFieldError -> L59
        L193:
            r0[KeyCommand.RIGHT_WORD.ordinal()] = 7;     // Catch: NoSuchFieldError -> L60
        L121:
            r0[KeyCommand.PREV_PARAGRAPH.ordinal()] = 8;     // Catch: NoSuchFieldError -> L61
        L137:
            r0[KeyCommand.NEXT_PARAGRAPH.ordinal()] = 9;     // Catch: NoSuchFieldError -> L62
        L141:
            r0[KeyCommand.UP.ordinal()] = 10;     // Catch: NoSuchFieldError -> L63
        L157:
            r0[KeyCommand.DOWN.ordinal()] = 11;     // Catch: NoSuchFieldError -> L64
        L185:
            r0[KeyCommand.PAGE_UP.ordinal()] = 12;     // Catch: NoSuchFieldError -> L65
        L199:
            r0[KeyCommand.PAGE_DOWN.ordinal()] = 13;     // Catch: NoSuchFieldError -> L66
        L105:
            r0[KeyCommand.LINE_START.ordinal()] = 14;     // Catch: NoSuchFieldError -> L67
        L117:
            r0[KeyCommand.LINE_END.ordinal()] = 15;     // Catch: NoSuchFieldError -> L68
        L147:
            r0[KeyCommand.LINE_LEFT.ordinal()] = 16;     // Catch: NoSuchFieldError -> L69
        L163:
            r0[KeyCommand.LINE_RIGHT.ordinal()] = 17;     // Catch: NoSuchFieldError -> L70
        L167:
            r0[KeyCommand.HOME.ordinal()] = 18;     // Catch: NoSuchFieldError -> L71
        L181:
            r0[KeyCommand.END.ordinal()] = 19;     // Catch: NoSuchFieldError -> L72
        L109:
            r0[KeyCommand.DELETE_PREV_CHAR.ordinal()] = 20;     // Catch: NoSuchFieldError -> L73
        L125:
            r0[KeyCommand.DELETE_NEXT_CHAR.ordinal()] = 21;     // Catch: NoSuchFieldError -> L74
        L127:
            r0[KeyCommand.DELETE_PREV_WORD.ordinal()] = 22;     // Catch: NoSuchFieldError -> L75
        L143:
            r0[KeyCommand.DELETE_NEXT_WORD.ordinal()] = 23;     // Catch: NoSuchFieldError -> L76
        L173:
            r0[KeyCommand.DELETE_FROM_LINE_START.ordinal()] = 24;     // Catch: NoSuchFieldError -> L77
        L187:
            r0[KeyCommand.DELETE_TO_LINE_END.ordinal()] = 25;     // Catch: NoSuchFieldError -> L78
        L189:
            r0[KeyCommand.NEW_LINE.ordinal()] = 26;     // Catch: NoSuchFieldError -> L79
        L107:
            r0[KeyCommand.TAB.ordinal()] = 27;     // Catch: NoSuchFieldError -> L80
        L131:
            r0[KeyCommand.SELECT_ALL.ordinal()] = 28;     // Catch: NoSuchFieldError -> L81
        L149:
            r0[KeyCommand.SELECT_LEFT_CHAR.ordinal()] = 29;     // Catch: NoSuchFieldError -> L82
        L153:
            r0[KeyCommand.SELECT_RIGHT_CHAR.ordinal()] = 30;     // Catch: NoSuchFieldError -> L83
        L171:
            r0[KeyCommand.SELECT_LEFT_WORD.ordinal()] = 31;     // Catch: NoSuchFieldError -> L84
        L195:
            r0[KeyCommand.SELECT_RIGHT_WORD.ordinal()] = 32;     // Catch: NoSuchFieldError -> L85
        L111:
            r0[KeyCommand.SELECT_PREV_PARAGRAPH.ordinal()] = 33;     // Catch: NoSuchFieldError -> L86
        L113:
            r0[KeyCommand.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;     // Catch: NoSuchFieldError -> L87
        L129:
            r0[KeyCommand.SELECT_LINE_START.ordinal()] = 35;     // Catch: NoSuchFieldError -> L88
        L159:
            r0[KeyCommand.SELECT_LINE_END.ordinal()] = 36;     // Catch: NoSuchFieldError -> L89
        L175:
            r0[KeyCommand.SELECT_LINE_LEFT.ordinal()] = 37;     // Catch: NoSuchFieldError -> L90
        L177:
            r0[KeyCommand.SELECT_LINE_RIGHT.ordinal()] = 38;     // Catch: NoSuchFieldError -> L91
        L191:
            r0[KeyCommand.SELECT_UP.ordinal()] = 39;     // Catch: NoSuchFieldError -> L92
        L119:
            r0[KeyCommand.SELECT_DOWN.ordinal()] = 40;     // Catch: NoSuchFieldError -> L93
        L135:
            r0[KeyCommand.SELECT_PAGE_UP.ordinal()] = 41;     // Catch: NoSuchFieldError -> L94
        L139:
            r0[KeyCommand.SELECT_PAGE_DOWN.ordinal()] = 42;     // Catch: NoSuchFieldError -> L95
        L155:
            r0[KeyCommand.SELECT_HOME.ordinal()] = 43;     // Catch: NoSuchFieldError -> L96
        L183:
            r0[KeyCommand.SELECT_END.ordinal()] = 44;     // Catch: NoSuchFieldError -> L97
        L197:
            r0[KeyCommand.DESELECT.ordinal()] = 45;     // Catch: NoSuchFieldError -> L98
        L103:
            r0[KeyCommand.UNDO.ordinal()] = 46;     // Catch: NoSuchFieldError -> L99
        L115:
            r0[KeyCommand.REDO.ordinal()] = 47;     // Catch: NoSuchFieldError -> L100
        L145:
            r0[KeyCommand.CHARACTER_PALETTE.ordinal()] = 48;     // Catch: NoSuchFieldError -> L101
        L161:
            r0[KeyCommand.CENTER.ordinal()] = 49;     // Catch: NoSuchFieldError -> L102
        L52:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$_6esD74c_bkeyO9uFtCZoahnzB0(SelectionMovementDeletionContext r0) {
        return processKeyDownEvent_q0GpTC0$lambda$4$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$jVRGvZKJjeJvBQdafcWk3hXRlSk(SelectionMovementDeletionContext r0) {
        return processKeyDownEvent_q0GpTC0$lambda$4$lambda$1(r0);
    }

    static {
    }

    public TextFieldKeyEventHandler() {
        this.preparedSelectionState = new TextFieldPreparedSelectionState();
        this.deadKeyCombiner = new DeadKeyCombiner();
        this.keyMapping = KeyMapping_androidKt.getPlatformDefaultKeyMapping();
    }

    /* JADX INFO: renamed from: onPreKeyEvent-MyFupTE */
    public boolean mo1753onPreKeyEventMyFupTE(KeyEvent r1, TransformedTextFieldState r2, TextFieldSelectionState r3, FocusManager r4, SoftwareKeyboardController r5) {
        if (TextRange.getCollapsed-impl(r2.getVisualText().m1720getSelectiond9O1mEE()) == false) goto L5;
        return false;
    L5:
        if (KeyEventHelpers_androidKt.m1522cancelsTextSelectionZmokQxo(r1) == false) goto L10;
        r3.deselect();
        return true;
    L10:
        return false;
    }

    /* JADX INFO: renamed from: onKeyEvent-8zsqlwg */
    public boolean mo1752onKeyEvent8zsqlwg(KeyEvent r12, TransformedTextFieldState r13, TextLayoutState r14, TextFieldSelectionState r15, Function1<? super KeyCommand, ? extends Unit> r16, SoftwareKeyboardController r17, boolean r18, boolean r19, Function0<Boolean> r20) {
        long r9 = KeyEvent_androidKt.getKey-ZmokQxo(r12);
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r12), KeyEventType.Companion.getKeyUp-CS__XNY()) == false) goto L14;
        MutableLongSet r1 = this.currentlyConsumedDownKeys;
        if (r1 != null) goto L7;
    L12:
        return false;
    L7:
        if (r1.contains(r9) != true) goto L12;
        MutableLongSet r0 = this.currentlyConsumedDownKeys;
        if (r0 == null) goto L11;
        r0.remove(r9);
    L11:
        return true;
    L14:
        if (KeyEventType.equals-impl0(KeyEvent_androidKt.getType-ZmokQxo(r12), KeyEventType.Companion.getUnknown-CS__XNY()) == true) goto L16;
    L18:
        boolean r2 = m1857processKeyDownEventq0GpTC0(r12, r13, r14, r16, r17, r18, r19, r20);
        if (r2 == false) goto L24;
        MutableLongSet r3 = this.currentlyConsumedDownKeys;
        if (r3 != null) goto L23;
        r3 = new MutableLongSet(3);
        this.currentlyConsumedDownKeys = r3;
    L23:
        r3.plusAssign(r9);
    L24:
        return r2;
    L16:
        if (TextFieldKeyInput_androidKt.m1632isTypedEventZmokQxo(r12) == true) goto L18;
        return false;
    }

    /* JADX INFO: renamed from: processKeyDownEvent-q0GpTC0, reason: not valid java name */
    private final boolean m1857processKeyDownEventq0GpTC0(KeyEvent r11, TransformedTextFieldState r12, TextLayoutState r13, Function1<? super KeyCommand, ? extends Unit> r14, SoftwareKeyboardController r15, boolean r16, boolean r17, Function0<Boolean> r18) {
        boolean r1 = false;
        if (TextFieldKeyInput_androidKt.m1632isTypedEventZmokQxo(r11) == false) goto L11;
        Integer r0 = this.deadKeyCombiner.m1518consumeZmokQxo(r11);
        if (r0 == null) goto L11;
        String r19 = StringHelpers_jvmKt.appendCodePointX(new StringBuilder(2), r0.intValue()).toString();
        if (r16 == false) goto L10;
        TransformedTextFieldState.replaceSelectedText$default(r12, r19, true, null, !TextFieldKeyEventHandler_androidKt.m1859isFromSoftKeyboardZmokQxo(r11), 4, null);
        this.preparedSelectionState.resetCachedX();
        return true;
    L10:
        return false;
    L11:
        KeyCommand r2 = this.keyMapping.mo1523mapZmokQxo(r11);
        if (r2 != null) goto L14;
    L100:
        return r1;
    L14:
        if (r2.getEditsText() == false) goto L17;
        if (r16 == false) goto L100;
    L17:
        SelectionMovementDeletionContext r3 = new SelectionMovementDeletionContext(r12, r13.getLayoutResult(), TextFieldKeyEventHandler_androidKt.m1859isFromSoftKeyboardZmokQxo(r11), getVisibleTextLayoutHeight(r13), this.preparedSelectionState);
        switch(WhenMappings.$EnumSwitchMapping$0[r2.ordinal()]) {
            case 1: goto L75;
            case 2: goto L75;
            case 3: goto L75;
            case 4: goto L74;
            case 5: goto L73;
            case 6: goto L72;
            case 7: goto L71;
            case 8: goto L70;
            case 9: goto L69;
            case 10: goto L68;
            case 11: goto L67;
            case 12: goto L66;
            case 13: goto L65;
            case 14: goto L64;
            case 15: goto L63;
            case 16: goto L62;
            case 17: goto L61;
            case 18: goto L60;
            case 19: goto L59;
            case 20: goto L58;
            case 21: goto L57;
            case 22: goto L56;
            case 23: goto L55;
            case 24: goto L54;
            case 25: goto L53;
            case 26: goto L49;
            case 27: goto L46;
            case 28: goto L45;
            case 29: goto L44;
            case 30: goto L43;
            case 31: goto L42;
            case 32: goto L41;
            case 33: goto L40;
            case 34: goto L39;
            case 35: goto L38;
            case 36: goto L37;
            case 37: goto L36;
            case 38: goto L35;
            case 39: goto L34;
            case 40: goto L33;
            case 41: goto L32;
            case 42: goto L31;
            case 43: goto L30;
            case 44: goto L29;
            case 45: goto L28;
            case 46: goto L27;
            case 47: goto L26;
            case 48: goto L25;
            case 49: goto L22;
            default: goto L20;
        };
    L25:
        KeyEventHelpers_androidKt.showCharacterPalette();
        Unit r110 = Unit.INSTANCE;
    L76:
        r1 = true;
    L78:
        if (ComposeFoundationFlags.isTextFieldDpadNavigationEnabled == false) goto L89;
        if (r2 != KeyCommand.UP) goto L82;
    L87:
        r1 = !TextRange.equals-impl0(r3.getInitialValue().m1720getSelectiond9O1mEE(), r3.m1913getSelectiond9O1mEE());
        goto L89
    L82:
        if (r2 == KeyCommand.DOWN) goto L87;
        if (r2 == KeyCommand.LEFT_CHAR) goto L87;
        if (r2 == KeyCommand.RIGHT_CHAR) goto L87;
    L89:
        if (TextRange.equals-impl0(r3.m1913getSelectiond9O1mEE(), r3.getInitialValue().m1720getSelectiond9O1mEE()) == true) goto L92;
        r12.m1893selectCharsIn5zctL8(r3.m1913getSelectiond9O1mEE());
    L92:
        if (r3.getWedgeAffinity() == null) goto L100;
        WedgeAffinity r111 = r3.getWedgeAffinity();
        if (r111 == null) goto L100;
        if (TextRange.getCollapsed-impl(r12.getUntransformedText().m1720getSelectiond9O1mEE()) == false) goto L99;
        r12.setSelectionWedgeAffinity(new SelectionWedgeAffinity(r111));
        return r1;
    L99:
        r12.setSelectionWedgeAffinity(SelectionWedgeAffinity.copy$default(r3.getInitialWedgeAffinity(), null, r111, 1, null));
        goto L100
    L26:
        r12.redo();
        Unit r112 = Unit.INSTANCE;
        goto L76
    L27:
        r12.undo();
        Unit r113 = Unit.INSTANCE;
        goto L76
    L28:
        r3.deselect();
        goto L76
    L29:
        r3.moveCursorToEnd().selectMovement();
        goto L76
    L30:
        r3.moveCursorToHome().selectMovement();
        goto L76
    L31:
        r3.moveCursorDownByPage().selectMovement();
        goto L76
    L32:
        r3.moveCursorUpByPage().selectMovement();
        goto L76
    L33:
        r3.moveCursorDownByLine().selectMovement();
        goto L76
    L34:
        r3.moveCursorUpByLine().selectMovement();
        goto L76
    L35:
        r3.moveCursorToLineRightSide().selectMovement();
        goto L76
    L36:
        r3.moveCursorToLineLeftSide().selectMovement();
        goto L76
    L37:
        r3.moveCursorToLineEnd().selectMovement();
        goto L76
    L38:
        r3.moveCursorToLineStart().selectMovement();
        goto L76
    L39:
        r3.moveCursorNextByParagraph().selectMovement();
        goto L76
    L40:
        r3.moveCursorPrevByParagraph().selectMovement();
        goto L76
    L41:
        r3.moveCursorRightByWord().selectMovement();
        goto L76
    L42:
        r3.moveCursorLeftByWord().selectMovement();
        goto L76
    L43:
        r3.moveCursorRightByChar().selectMovement();
        goto L76
    L44:
        r3.moveCursorLeftByChar().selectMovement();
        goto L76
    L45:
        r3.selectAll();
        goto L76
    L46:
        if (r17 == true) goto L48;
        TransformedTextFieldState.replaceSelectedText$default(r12, "\t", true, null, !TextFieldKeyEventHandler_androidKt.m1859isFromSoftKeyboardZmokQxo(r11), 4, null);
        r1 = true;
    L48:
        Unit r114 = Unit.INSTANCE;
        goto L78
    L49:
        if (r17 == true) goto L51;
        TransformedTextFieldState.replaceSelectedText$default(r12, "\n", true, null, !TextFieldKeyEventHandler_androidKt.m1859isFromSoftKeyboardZmokQxo(r11), 4, null);
        r1 = true;
    L52:
        Unit r115 = Unit.INSTANCE;
        goto L78
    L51:
        r1 = ((Boolean) r18.invoke()).booleanValue();
        goto L52
    L53:
        r3.moveCursorToLineEnd().deleteMovement();
        goto L76
    L54:
        r3.moveCursorToLineStart().deleteMovement();
        goto L76
    L55:
        r3.moveCursorNextByWord().deleteMovement();
        goto L76
    L56:
        r3.moveCursorPrevByWord().deleteMovement();
        goto L76
    L57:
        r3.moveCursorNextByChar().deleteMovement();
        goto L76
    L58:
        r3.moveCursorPrevByCodePointOrEmoji().deleteMovement();
        goto L76
    L59:
        r3.moveCursorToEnd();
        goto L76
    L60:
        r3.moveCursorToHome();
        goto L76
    L61:
        r3.moveCursorToLineRightSide();
        goto L76
    L62:
        r3.moveCursorToLineLeftSide();
        goto L76
    L63:
        r3.moveCursorToLineEnd();
        goto L76
    L64:
        r3.moveCursorToLineStart();
        goto L76
    L65:
        r3.moveCursorDownByPage();
        goto L76
    L66:
        r3.moveCursorUpByPage();
        goto L76
    L67:
        r3.moveCursorDownByLine();
        goto L76
    L68:
        r3.moveCursorUpByLine();
        goto L76
    L69:
        r3.moveCursorNextByParagraph();
        goto L76
    L70:
        r3.moveCursorPrevByParagraph();
        goto L76
    L71:
        r3.moveCursorRightByWord();
        goto L76
    L72:
        r3.moveCursorLeftByWord();
        goto L76
    L73:
        r3.collapseRightOr(new TextFieldKeyEventHandler$$ExternalSyntheticLambda1());
        goto L76
    L74:
        r3.collapseLeftOr(new TextFieldKeyEventHandler$$ExternalSyntheticLambda0());
        goto L76
    L75:
        r14.invoke(r2);
        Unit r116 = Unit.INSTANCE;
        goto L76
    L20:
        throw new NoWhenBranchMatchedException();
    L22:
        if (ComposeFoundationFlags.isTextFieldDpadNavigationEnabled == false) goto L24;
        r15.show();
        r1 = true;
    L24:
        Unit r117 = Unit.INSTANCE;
        goto L78
    }

    private static final Unit processKeyDownEvent_q0GpTC0$lambda$4$lambda$1(SelectionMovementDeletionContext r0) {
        r0.moveCursorLeftByChar();
        return Unit.INSTANCE;
    }

    private static final Unit processKeyDownEvent_q0GpTC0$lambda$4$lambda$2(SelectionMovementDeletionContext r0) {
        r0.moveCursorRightByChar();
        return Unit.INSTANCE;
    }

    private final float getVisibleTextLayoutHeight(TextLayoutState r4) {
        LayoutCoordinates r3 = r4.getTextLayoutNodeCoordinates();
        if (r3 == null) goto L20;
        Rect r1 = null;
        if (r3.isAttached() == true) goto L8;
        r3 = null;
    L8:
        if (r3 == null) goto L22;
        LayoutCoordinates r5 = r4.getDecoratorNodeCoordinates();
        if (r5 != null) goto L12;
    L17:
        if (r1 != null) goto L19;
        return Float.NaN;
    L19:
        return Float.intBitsToFloat((int) (r1.getSize-NH-jbRc() & 4294967295L));
    L12:
        if (r5.isAttached() == true) goto L15;
        r5 = null;
    L15:
        if (r5 == null) goto L17;
        r1 = LayoutCoordinates.localBoundingBoxOf$default(r5, r3, false, 2, null);
        goto L17
    L22:
        return Float.NaN;
    L20:
        return Float.NaN;
    }
}
