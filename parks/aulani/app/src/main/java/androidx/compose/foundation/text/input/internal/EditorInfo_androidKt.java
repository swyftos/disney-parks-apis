package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditorInfo.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"update", "", "Landroid/view/inputmethod/EditorInfo;", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "contentMimeTypes", "", "", "update-pLxbY9I", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/ImeOptions;[Ljava/lang/String;)V", "hasFlag", "", "bits", "", "flag", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EditorInfo_androidKt {
    private static final boolean hasFlag(int r0, int r1) {
        if ((r0 & r1) != r1) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX INFO: renamed from: update-pLxbY9I$default, reason: not valid java name */
    public static /* synthetic */ void m1778updatepLxbY9I$default(EditorInfo r6, CharSequence r7, long r8, ImeOptions r10, String[] r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r11 = null;
    L5:
        m1777updatepLxbY9I(r6, r7, r8, r10, r11);
    }

    /* JADX INFO: renamed from: update-pLxbY9I, reason: not valid java name */
    public static final void m1777updatepLxbY9I(EditorInfo r7, CharSequence r8, long r9, ImeOptions r11, String[] r12) {
        int r0 = r11.getImeAction-eUduSuo();
        int r2 = 3;
        int r4 = 6;
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getDefault-eUduSuo()) == false) goto L9;
        if (r11.getSingleLine() == true) goto L28;
        r4 = 0;
    L28:
        r7.imeOptions = r4;
        PlatformImeOptions r1 = r11.getPlatformImeOptions();
        if (r1 == null) goto L33;
        String r3 = r1.getPrivateImeOptions();
        if (r3 == null) goto L33;
        r7.privateImeOptions = r3;
    L33:
        LocaleListHelper.INSTANCE.setHintLocales(r7, r11.getHintLocales());
        int r5 = r11.getKeyboardType-PjHm6EE();
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getText-PjHm6EE()) == false) goto L37;
    L35:
        r2 = 1;
    L60:
        r7.inputType = r2;
        if (r11.getSingleLine() == true) goto L68;
        if (hasFlag(r7.inputType, 1) == false) goto L68;
        r7.inputType |= 131072;
        if (ImeAction.equals-impl0(r11.getImeAction-eUduSuo(), ImeAction.Companion.getDefault-eUduSuo()) == false) goto L68;
        r7.imeOptions |= 1073741824;
    L68:
        if (hasFlag(r7.inputType, 1) == false) goto L81;
        int r6 = r11.getCapitalization-IUNYP9k();
        if (KeyboardCapitalization.equals-impl0(r6, KeyboardCapitalization.Companion.getCharacters-IUNYP9k()) == false) goto L73;
        r7.inputType |= 4096;
    L79:
        if (r11.getAutoCorrect() == false) goto L81;
        r7.inputType |= 32768;
        goto L81
    L73:
        if (KeyboardCapitalization.equals-impl0(r6, KeyboardCapitalization.Companion.getWords-IUNYP9k()) == false) goto L76;
        r7.inputType |= 8192;
        goto L79
    L76:
        if (KeyboardCapitalization.equals-impl0(r6, KeyboardCapitalization.Companion.getSentences-IUNYP9k()) == false) goto L79;
        r7.inputType |= 16384;
    L81:
        r7.initialSelStart = TextRange.getStart-impl(r9);
        r7.initialSelEnd = TextRange.getEnd-impl(r9);
        EditorInfoCompat.setInitialSurroundingText(r7, r8);
        if (r12 == null) goto L84;
        EditorInfoCompat.setContentMimeTypes(r7, r12);
    L84:
        r7.imeOptions |= 33554432;
        if (StylusHandwriting_androidKt.isStylusHandwritingSupported() == true) goto L87;
    L92:
        EditorInfoCompat.setStylusHandwritingEnabled(r7, false);
        return;
    L87:
        if (KeyboardType.equals-impl0(r11.getKeyboardType-PjHm6EE(), KeyboardType.Companion.getPassword-PjHm6EE()) == true) goto L92;
        if (KeyboardType.equals-impl0(r11.getKeyboardType-PjHm6EE(), KeyboardType.Companion.getNumberPassword-PjHm6EE()) == true) goto L92;
        EditorInfoCompat.setStylusHandwritingEnabled(r7, true);
        EditorInfoApi34.INSTANCE.setHandwritingGestures(r7);
        return;
    L37:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getAscii-PjHm6EE()) == false) goto L40;
        r7.imeOptions |= Integer.MIN_VALUE;
        goto L35
    L40:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getNumber-PjHm6EE()) == false) goto L43;
        r2 = 2;
        goto L60
    L43:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getPhone-PjHm6EE()) == true) goto L60;
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getUri-PjHm6EE()) == false) goto L49;
        r2 = 17;
        goto L60
    L49:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getEmail-PjHm6EE()) == false) goto L52;
        r2 = 33;
        goto L60
    L52:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getPassword-PjHm6EE()) == false) goto L55;
        r2 = 129;
        goto L60
    L55:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getNumberPassword-PjHm6EE()) == false) goto L58;
        r2 = 18;
        goto L60
    L58:
        if (KeyboardType.equals-impl0(r5, KeyboardType.Companion.getDecimal-PjHm6EE()) == false) goto L95;
        r2 = InputDeviceCompat.SOURCE_MOUSE;
        goto L60
    L95:
        throw new IllegalStateException("Invalid Keyboard Type".toString());
    L9:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getNone-eUduSuo()) == false) goto L12;
        r4 = 1;
        goto L28
    L12:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getGo-eUduSuo()) == false) goto L15;
        r4 = 2;
        goto L28
    L15:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getNext-eUduSuo()) == false) goto L18;
        r4 = 5;
        goto L28
    L18:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getPrevious-eUduSuo()) == false) goto L21;
        r4 = 7;
        goto L28
    L21:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getSearch-eUduSuo()) == false) goto L24;
        r4 = 3;
        goto L28
    L24:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getSend-eUduSuo()) == false) goto L27;
        r4 = 4;
        goto L28
    L27:
        if (ImeAction.equals-impl0(r0, ImeAction.Companion.getDone-eUduSuo()) == true) goto L28;
        throw new IllegalStateException("invalid ImeAction".toString());
    }
}
