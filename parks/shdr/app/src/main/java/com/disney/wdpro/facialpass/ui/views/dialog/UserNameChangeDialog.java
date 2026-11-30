package com.disney.wdpro.facialpass.ui.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facialpass.databinding.DialogChangeUserNameBinding;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/UserNameChangeDialog;", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialBaseDialog;", "<init>", "()V", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/DialogChangeUserNameBinding;", "onSubmitClickListener", "Lcom/disney/wdpro/facialpass/ui/views/dialog/UserNameChangeDialog$OnSubmitClickListener;", "setOnSubmitClickListener", "", "createViewBinding", "Landroidx/viewbinding/ViewBinding;", "initView", "dialog", "Landroid/app/Dialog;", "initListener", "changeSubmitButtonStatus", "resetAllViews", "nameInputFilter", "Landroid/text/InputFilter;", "isNameCharAllowed", "", "c", "", "createContentLayout", "Landroid/widget/RelativeLayout;", "chineseMiddlePoint", "OnSubmitClickListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserNameChangeDialog extends FacialBaseDialog {
    private final InputFilter nameInputFilter = new InputFilter() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$$ExternalSyntheticLambda3
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            return UserNameChangeDialog.nameInputFilter$lambda$7(this.f$0, charSequence, i, i2, spanned, i3, i4);
        }
    };
    private OnSubmitClickListener onSubmitClickListener;
    private DialogChangeUserNameBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/UserNameChangeDialog$OnSubmitClickListener;", "", "onSubmitClick", "", "firstName", "", "lastName", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSubmitClickListener {
        void onSubmitClick(String firstName, String lastName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeSubmitButtonStatus() {
        DialogChangeUserNameBinding dialogChangeUserNameBinding = this.viewBinding;
        DialogChangeUserNameBinding dialogChangeUserNameBinding2 = null;
        if (dialogChangeUserNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding = null;
        }
        Editable text = dialogChangeUserNameBinding.facialLabelFirstName.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String string = StringsKt.trim(text).toString();
        DialogChangeUserNameBinding dialogChangeUserNameBinding3 = this.viewBinding;
        if (dialogChangeUserNameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding3 = null;
        }
        Editable text2 = dialogChangeUserNameBinding3.facialLabelLastName.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String string2 = StringsKt.trim(text2).toString();
        DialogChangeUserNameBinding dialogChangeUserNameBinding4 = this.viewBinding;
        if (dialogChangeUserNameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            dialogChangeUserNameBinding2 = dialogChangeUserNameBinding4;
        }
        dialogChangeUserNameBinding2.submitTextView.setEnabled((string.length() == 0 || string2.length() == 0) ? false : true);
    }

    private final boolean chineseMiddlePoint(char c) {
        return c == 183 || c == 8226 || c == 65106 || c == 8729;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$0(UserNameChangeDialog userNameChangeDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        userNameChangeDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$3(DialogChangeUserNameBinding dialogChangeUserNameBinding, UserNameChangeDialog userNameChangeDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Editable text = dialogChangeUserNameBinding.facialLabelFirstName.getEditText().getText();
        String strValueOf = String.valueOf(text != null ? StringsKt.trim(text) : null);
        Editable text2 = dialogChangeUserNameBinding.facialLabelLastName.getEditText().getText();
        String strValueOf2 = String.valueOf(text2 != null ? StringsKt.trim(text2) : null);
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = dialogChangeUserNameBinding.submitTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair pair = languageChangeManager.isSimpleChinese(context) ? TuplesKt.to(strValueOf, strValueOf2) : TuplesKt.to(strValueOf2, strValueOf);
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        OnSubmitClickListener onSubmitClickListener = userNameChangeDialog.onSubmitClickListener;
        if (onSubmitClickListener != null) {
            onSubmitClickListener.onSubmitClick(str, str2);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$4(UserNameChangeDialog userNameChangeDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        userNameChangeDialog.resetAllViews();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final boolean isNameCharAllowed(char c) {
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        DialogChangeUserNameBinding dialogChangeUserNameBinding = this.viewBinding;
        if (dialogChangeUserNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding = null;
        }
        Context context = dialogChangeUserNameBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zIsSimpleChinese = languageChangeManager.isSimpleChinese(context);
        if (Character.isLetter(c)) {
            return true;
        }
        if (chineseMiddlePoint(c)) {
            return zIsSimpleChinese;
        }
        if (c == '.') {
            return !zIsSimpleChinese;
        }
        if (c == '-' || c == '\'' || CharsKt.isWhitespace(c)) {
            return true;
        }
        return 13312 <= c && c < 40960;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence nameInputFilter$lambda$7(UserNameChangeDialog userNameChangeDialog, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) throws IOException {
        String string = charSequence.subSequence(i, i2).toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = string.charAt(i5);
            if (userNameChangeDialog.isNameCharAllowed(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        int length2 = spanned.length() - (i4 - i3);
        if (string2.length() + length2 > 80) {
            string2 = StringsKt.take(string2, 80 - length2);
        }
        if (Intrinsics.areEqual(string2, string)) {
            return null;
        }
        return string2;
    }

    private final void resetAllViews() {
        DialogChangeUserNameBinding dialogChangeUserNameBinding = this.viewBinding;
        DialogChangeUserNameBinding dialogChangeUserNameBinding2 = null;
        if (dialogChangeUserNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding = null;
        }
        dialogChangeUserNameBinding.facialLabelFirstName.clearFocus();
        DialogChangeUserNameBinding dialogChangeUserNameBinding3 = this.viewBinding;
        if (dialogChangeUserNameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding3 = null;
        }
        dialogChangeUserNameBinding3.facialLabelLastName.clearFocus();
        DialogChangeUserNameBinding dialogChangeUserNameBinding4 = this.viewBinding;
        if (dialogChangeUserNameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding4 = null;
        }
        dialogChangeUserNameBinding4.facialLabelFirstName.setViewStatusInfo(false, false, "");
        DialogChangeUserNameBinding dialogChangeUserNameBinding5 = this.viewBinding;
        if (dialogChangeUserNameBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding5 = null;
        }
        dialogChangeUserNameBinding5.facialLabelLastName.setViewStatusInfo(false, false, "");
        DialogChangeUserNameBinding dialogChangeUserNameBinding6 = this.viewBinding;
        if (dialogChangeUserNameBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            dialogChangeUserNameBinding2 = dialogChangeUserNameBinding6;
        }
        KeyboardUtil.hideKeyboard(dialogChangeUserNameBinding2.facialLabelFirstName);
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public RelativeLayout createContentLayout() {
        DialogChangeUserNameBinding dialogChangeUserNameBinding = this.viewBinding;
        if (dialogChangeUserNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding = null;
        }
        RelativeLayout contentLayout = dialogChangeUserNameBinding.contentLayout;
        Intrinsics.checkNotNullExpressionValue(contentLayout, "contentLayout");
        return contentLayout;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public ViewBinding createViewBinding() {
        DialogChangeUserNameBinding dialogChangeUserNameBindingInflate = DialogChangeUserNameBinding.inflate(getLayoutInflater());
        this.viewBinding = dialogChangeUserNameBindingInflate;
        if (dialogChangeUserNameBindingInflate != null) {
            return dialogChangeUserNameBindingInflate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        return null;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public void initListener() {
        final DialogChangeUserNameBinding dialogChangeUserNameBinding = this.viewBinding;
        if (dialogChangeUserNameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            dialogChangeUserNameBinding = null;
        }
        dialogChangeUserNameBinding.closeImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserNameChangeDialog.initListener$lambda$5$lambda$0(this.f$0, view);
            }
        });
        EditText editText = dialogChangeUserNameBinding.facialLabelFirstName.getEditText();
        editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$initListener$1$2$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.changeSubmitButtonStatus();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        editText.setFilters(new InputFilter[]{this.nameInputFilter});
        editText.setInputType(1);
        EditText editText2 = dialogChangeUserNameBinding.facialLabelLastName.getEditText();
        editText2.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$initListener$1$3$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.changeSubmitButtonStatus();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        editText2.setFilters(new InputFilter[]{this.nameInputFilter});
        editText2.setInputType(1);
        dialogChangeUserNameBinding.submitTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserNameChangeDialog.initListener$lambda$5$lambda$3(dialogChangeUserNameBinding, this, view);
            }
        });
        dialogChangeUserNameBinding.backgroundView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.UserNameChangeDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserNameChangeDialog.initListener$lambda$5$lambda$4(this.f$0, view);
            }
        });
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.initView(dialog);
        setCancelable(false);
    }

    public final void setOnSubmitClickListener(OnSubmitClickListener onSubmitClickListener) {
        Intrinsics.checkNotNullParameter(onSubmitClickListener, "onSubmitClickListener");
        this.onSubmitClickListener = onSubmitClickListener;
    }
}
