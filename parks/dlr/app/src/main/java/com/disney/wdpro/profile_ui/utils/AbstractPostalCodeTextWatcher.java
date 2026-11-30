package com.disney.wdpro.profile_ui.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "editText", "Landroid/widget/EditText;", "maxLength", "", "<init>", "(Landroid/widget/EditText;I)V", "isFormatting", "", "originalLength", "beforeTextChanged", "", "charSequence", "", "start", "count", "after", "onTextChanged", "s", "before", "afterTextChanged", "editable", "Landroid/text/Editable;", "formatPostalCode", "", "postalCode", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractPostalCodeTextWatcher implements TextWatcher {

    @NotNull
    private EditText editText;
    private boolean isFormatting;
    private int maxLength;
    private int originalLength;

    public AbstractPostalCodeTextWatcher(@NotNull EditText editText, int i) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.editText = editText;
        this.maxLength = i;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@NotNull Editable editable) {
        Intrinsics.checkNotNullParameter(editable, "editable");
        boolean z = this.originalLength > editable.length();
        if (this.isFormatting || z) {
            return;
        }
        int selectionEnd = this.editText.getSelectionEnd();
        String postalCode = formatPostalCode(editable.toString());
        if (postalCode.length() > editable.length() && selectionEnd == editable.length() && selectionEnd < this.maxLength) {
            selectionEnd++;
        } else if (editable.length() > postalCode.length()) {
            selectionEnd--;
        }
        this.isFormatting = true;
        editable.replace(0, editable.length(), postalCode);
        if (selectionEnd >= 0 && selectionEnd <= this.editText.length()) {
            this.editText.setSelection(selectionEnd);
        }
        this.isFormatting = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@NotNull CharSequence charSequence, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.originalLength = charSequence.length();
    }

    @NotNull
    public abstract String formatPostalCode(@NotNull String postalCode);

    @Override // android.text.TextWatcher
    public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s, "s");
    }
}
