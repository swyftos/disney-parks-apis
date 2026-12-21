package com.disney.wdpro.profile_ui.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.braze.Constants;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractPostalCodeTextWatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&J(\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "editText", "Landroid/widget/EditText;", "maxLength", "", "(Landroid/widget/EditText;I)V", "isFormatting", "", "originalLength", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "charSequence", "", "start", "count", "after", "formatPostalCode", "", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "onTextChanged", Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY, "before", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class AbstractPostalCodeTextWatcher implements TextWatcher {
    private EditText editText;
    private boolean isFormatting;
    private int maxLength;
    private int originalLength;

    public abstract String formatPostalCode(String postalCode);

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
    }

    public AbstractPostalCodeTextWatcher(EditText editText, int i) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.editText = editText;
        this.maxLength = i;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.originalLength = charSequence.length();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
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
}
