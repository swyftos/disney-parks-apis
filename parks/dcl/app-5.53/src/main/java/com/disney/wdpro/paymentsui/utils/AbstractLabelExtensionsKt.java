package com.disney.wdpro.paymentsui.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.disney.wdpro.R;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractLabelExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"addImageForError", "", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyAbstractFloatLabelTextField;", "id", "", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AbstractLabelExtensionsKt {
    public static final void addImageForError(final ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField, final int i) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(shopDisneyAbstractFloatLabelTextField, "<this>");
        Field declaredField = ShopDisneyAbstractFloatLabelTextField.class.getDeclaredField("textView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(shopDisneyAbstractFloatLabelTextField);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.TextView");
        final TextView textView = (TextView) obj;
        textView.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.paymentsui.utils.AbstractLabelExtensionsKt$addImageForError$1$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable textEditable) {
                Intrinsics.checkNotNullParameter(textEditable, "textEditable");
                if (!Intrinsics.areEqual(textView.getText().toString(), shopDisneyAbstractFloatLabelTextField.getLabel())) {
                    textView.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
                    textView.setCompoundDrawablePadding(shopDisneyAbstractFloatLabelTextField.getResources().getDimensionPixelOffset(R.dimen.margin_2));
                } else {
                    textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        });
    }
}
