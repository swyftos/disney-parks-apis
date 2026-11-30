package l3;

import g3.x2;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ll3/t0;", "", "maxChars", "Lg3/e;", "c", "(Ll3/t0;I)Lg3/e;", "b", "a", "(Ll3/t0;)Lg3/e;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u0 {
    public static final g3.e a(TextFieldValue textFieldValue) {
        return textFieldValue.getText().u(textFieldValue.getSelection());
    }

    public static final g3.e b(TextFieldValue textFieldValue, int i6) {
        return textFieldValue.getText().subSequence(x2.k(textFieldValue.getSelection()), Math.min(x2.k(textFieldValue.getSelection()) + i6, textFieldValue.m().length()));
    }

    public static final g3.e c(TextFieldValue textFieldValue, int i6) {
        return textFieldValue.getText().subSequence(Math.max(0, x2.l(textFieldValue.getSelection()) - i6), x2.l(textFieldValue.getSelection()));
    }
}
