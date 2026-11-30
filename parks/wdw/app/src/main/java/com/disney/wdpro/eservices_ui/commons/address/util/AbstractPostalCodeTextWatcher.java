package com.disney.wdpro.eservices_ui.commons.address.util;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "editText", "Landroid/widget/EditText;", "maxLength", "", "<init>", "(Landroid/widget/EditText;I)V", "isFormatting", "", "originalLength", "beforeTextChanged", "", "charSequence", "", "start", CheckInServiceConstantsKt.PROPERTY_COUNT, "after", "onTextChanged", "s", "before", "afterTextChanged", "editable", "Landroid/text/Editable;", "formatPostalCode", "", "postalCode", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractPostalCodeTextWatcher implements TextWatcher {
    private static final int INITIAL_POSITION = 0;
    private static final int NO_SELECTION = -1;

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
        if (this.editText.getSelectionStart() == -1) {
            return;
        }
        String string = editable.toString();
        boolean z = this.originalLength > editable.length();
        if (this.isFormatting || z) {
            return;
        }
        this.isFormatting = true;
        int selectionStart = this.editText.getSelectionStart();
        String postalCode = formatPostalCode(editable.toString());
        editable.replace(0, string.length(), postalCode);
        String strSubstring = string.substring(0, selectionStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        this.editText.setSelection(RangesKt.coerceIn(selectionStart + (formatPostalCode(strSubstring).length() - strSubstring.length()), 0, postalCode.length()));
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
