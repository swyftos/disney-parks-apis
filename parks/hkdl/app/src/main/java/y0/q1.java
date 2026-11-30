package y0;

import android.view.inputmethod.ExtractedText;
import g3.x2;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import l3.TextFieldValue;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ll3/t0;", "Landroid/view/inputmethod/ExtractedText;", "b", "(Ll3/t0;)Landroid/view/inputmethod/ExtractedText;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText b(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.m();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.m().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = x2.l(textFieldValue.getSelection());
        extractedText.selectionEnd = x2.k(textFieldValue.getSelection());
        extractedText.flags = !StringsKt.contains$default(textFieldValue.m(), '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }
}
