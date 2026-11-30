package o3;

import j3.e3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo3/t0;", "", "maxChars", "Lj3/e;", "c", "(Lo3/t0;I)Lj3/e;", "b", "a", "(Lo3/t0;)Lj3/e;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u0 {
    @NotNull
    public static final j3.e a(@NotNull TextFieldValue textFieldValue) {
        return textFieldValue.getText().u(textFieldValue.getSelection());
    }

    @NotNull
    public static final j3.e b(@NotNull TextFieldValue textFieldValue, int i6) {
        return textFieldValue.getText().subSequence(e3.k(textFieldValue.getSelection()), Math.min(e3.k(textFieldValue.getSelection()) + i6, textFieldValue.m().length()));
    }

    @NotNull
    public static final j3.e c(@NotNull TextFieldValue textFieldValue, int i6) {
        return textFieldValue.getText().subSequence(Math.max(0, e3.l(textFieldValue.getSelection()) - i6), e3.l(textFieldValue.getSelection()));
    }
}
