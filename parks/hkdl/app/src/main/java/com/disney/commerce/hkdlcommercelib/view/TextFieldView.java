package com.disney.commerce.hkdlcommercelib.view;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceTextFieldV2Binding;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\u001c\u0010\u0013\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u000f0\u0015J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0019\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0002\u0010\u001eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/TextFieldView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceTextFieldV2Binding;", "displayModel", "Lcom/disney/commerce/hkdlcommercelib/view/TextFieldDisplayModel;", "bind", C4Constants.LogDomain.DEFAULT, "setShowButtonOnClickListener", "onClickShow", "Lkotlin/Function0;", "setAfterTextChangeListener", "afterTextChangeListener", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "setEditTextValue", "charSequence", C4Constants.LogDomain.DEFAULT, "setEditTextFilter", "filterList", C4Constants.LogDomain.DEFAULT, "Landroid/text/InputFilter;", "([Landroid/text/InputFilter;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTextFieldView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldView.kt\ncom/disney/commerce/hkdlcommercelib/view/TextFieldView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,94:1\n257#2,2:95\n257#2,2:97\n257#2,2:99\n257#2,2:101\n257#2,2:125\n48#3,19:103\n84#3,3:122\n*S KotlinDebug\n*F\n+ 1 TextFieldView.kt\ncom/disney/commerce/hkdlcommercelib/view/TextFieldView\n*L\n37#1:95,2\n49#1:97,2\n51#1:99,2\n58#1:101,2\n26#1:125,2\n77#1:103,19\n77#1:122,3\n*E\n"})
public final class TextFieldView extends LinearLayout {
    public static final int $stable = 8;
    private CommerceTextFieldV2Binding binding;
    private TextFieldDisplayModel displayModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFieldView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    public static final void _init_$lambda$0(TextFieldView textFieldView, View view, boolean z) {
        boolean z2;
        View view2 = textFieldView.binding.indicator;
        Intrinsics.checkNotNullExpressionValue(view2, "indicator");
        if (z) {
            z2 = true;
        } else {
            TextFieldDisplayModel textFieldDisplayModel = textFieldView.displayModel;
            if ((textFieldDisplayModel != null ? textFieldDisplayModel.getError() : null) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        view2.setVisibility(z2 ? 0 : 8);
    }

    public final void bind(TextFieldDisplayModel displayModel) {
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        this.displayModel = displayModel;
        CommerceTextFieldV2Binding commerceTextFieldV2Binding = this.binding;
        TextView textView = commerceTextFieldV2Binding.label;
        Intrinsics.checkNotNull(textView);
        Editable text = commerceTextFieldV2Binding.editText.getText();
        textView.setVisibility(!(text == null || StringsKt.isBlank(text)) ? 0 : 8);
        textView.setText(displayModel.getLabel());
        textView.setContentDescription(displayModel.getLabelContentDescription());
        textView.setImportantForAccessibility(1);
        TextInputEditText textInputEditText = commerceTextFieldV2Binding.editText;
        textInputEditText.setHint(displayModel.getPlaceHolder());
        textInputEditText.setInputType(displayModel.getInputType());
        textInputEditText.setContentDescription(displayModel.getEditTextContentDescription());
        textInputEditText.setImportantForAccessibility(1);
        TextView textView2 = commerceTextFieldV2Binding.show;
        Intrinsics.checkNotNullExpressionValue(textView2, "show");
        textView2.setVisibility(displayModel.getShowButtonLabel() != null ? 0 : 8);
        commerceTextFieldV2Binding.show.setText(displayModel.getShowButtonLabel());
        LinearLayout linearLayout = commerceTextFieldV2Binding.errorContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "errorContainer");
        linearLayout.setVisibility(displayModel.getError() != null ? 0 : 8);
        TextView textView3 = commerceTextFieldV2Binding.error;
        textView3.setText(displayModel.getError());
        textView3.setContentDescription(displayModel.getErrorContentDescription());
        textView3.setImportantForAccessibility(1);
        View view = commerceTextFieldV2Binding.indicator;
        Intrinsics.checkNotNullExpressionValue(view, "indicator");
        view.setVisibility(displayModel.getError() != null ? 0 : 8);
        view.setBackgroundResource(displayModel.getError() != null ? j70.c.hyperion_orange_700 : R.color.hyperion_blue_actionable);
    }

    public final void setAfterTextChangeListener(final Function1<? super String, Unit> afterTextChangeListener) {
        Intrinsics.checkNotNullParameter(afterTextChangeListener, "afterTextChangeListener");
        TextInputEditText textInputEditText = this.binding.editText;
        Intrinsics.checkNotNullExpressionValue(textInputEditText, "editText");
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.commerce.hkdlcommercelib.view.TextFieldView$setAfterTextChangeListener$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string = s != null ? s.toString() : null;
                TextView textView = this.this$0.binding.label;
                Intrinsics.checkNotNullExpressionValue(textView, "label");
                textView.setVisibility(string == null || StringsKt.isBlank(string) ? 8 : 0);
                afterTextChangeListener.invoke(string);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
    }

    public final void setEditTextFilter(InputFilter[] filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        this.binding.editText.setFilters(filterList);
    }

    public final void setEditTextValue(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.binding.editText.setText(Editable.Factory.getInstance().newEditable(charSequence));
    }

    public final void setShowButtonOnClickListener(final Function0<Unit> onClickShow) {
        Intrinsics.checkNotNullParameter(onClickShow, "onClickShow");
        this.binding.show.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClickShow.invoke();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFieldView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextFieldView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        CommerceTextFieldV2Binding commerceTextFieldV2BindingInflate = CommerceTextFieldV2Binding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(commerceTextFieldV2BindingInflate, "inflate(...)");
        this.binding = commerceTextFieldV2BindingInflate;
        commerceTextFieldV2BindingInflate.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.commerce.hkdlcommercelib.view.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                TextFieldView._init_$lambda$0(this.a, view, z);
            }
        });
    }

    public /* synthetic */ TextFieldView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
