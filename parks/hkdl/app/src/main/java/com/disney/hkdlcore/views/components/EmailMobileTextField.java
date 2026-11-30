package com.disney.hkdlcore.views.components;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.EmailMobileTextFieldBinding;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.HKDLCoreConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.responses.AreaCode;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0011J\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020&H\u0002J\u0010\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u0013H\u0002J\u0010\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\u0013H\u0002J\u0018\u00101\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u001a\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020)2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0013J\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/disney/hkdlcore/views/components/EmailMobileTextField;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdlcore/databinding/EmailMobileTextFieldBinding;", "getBinding", "()Lcom/disney/hkdlcore/databinding/EmailMobileTextFieldBinding;", "setBinding", "(Lcom/disney/hkdlcore/databinding/EmailMobileTextFieldBinding;)V", "editEndListener", "Lcom/disney/hkdlcore/views/components/EmailMobileTextField$OnEditEndListener;", "value", C4Constants.LogDomain.DEFAULT, "areaCode", "getAreaCode", "()Ljava/lang/String;", "setAreaCode", "(Ljava/lang/String;)V", "userInput", "getUserInput", "setUserInput", "areaCodeList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/models/responses/AreaCode;", "config", "Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "getConfig", "()Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "setConfig", "(Lcom/disney/hkdlcore/di/HKDLCoreConfig;)V", "setOnEditEndListener", C4Constants.LogDomain.DEFAULT, "listener", "dispatchKeyEventPreIme", C4Constants.LogDomain.DEFAULT, "event", "Landroid/view/KeyEvent;", "renderLayout", "displayAsEmailOrMobile", "s", "isPossibleEmail", "input", "validateUserInputAndEndEditing", "setErrorState", "isError", "errorMessage", "setImeOptions", "imeOptions", "OnEditEndListener", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nEmailMobileTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailMobileTextField.kt\ncom/disney/hkdlcore/views/components/EmailMobileTextField\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,255:1\n1563#2:256\n1634#2,3:257\n37#3,2:260\n*S KotlinDebug\n*F\n+ 1 EmailMobileTextField.kt\ncom/disney/hkdlcore/views/components/EmailMobileTextField\n*L\n121#1:256\n121#1:257,3\n121#1:260,2\n*E\n"})
public final class EmailMobileTextField extends LinearLayout {
    public static final int $stable = 8;
    private String areaCode;
    private List<AreaCode> areaCodeList;
    public EmailMobileTextFieldBinding binding;

    @Inject
    public HKDLCoreConfig config;
    private OnEditEndListener editEndListener;
    private String userInput;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/views/components/EmailMobileTextField$OnEditEndListener;", C4Constants.LogDomain.DEFAULT, "onEditEnd", C4Constants.LogDomain.DEFAULT, "areaCode", C4Constants.LogDomain.DEFAULT, "userInput", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnEditEndListener {
        void onEditEnd(String areaCode, String userInput);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmailMobileTextField(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayAsEmailOrMobile(String s) {
        boolean zMatches = new Regex("[0-9]+").matches(s);
        boolean z = zMatches && s.length() == 5;
        boolean z2 = zMatches && s.length() >= 5 && (getBinding().areaCodeLayout.getVisibility() == 0);
        if (isPossibleEmail(s)) {
            TextInputLayout textInputLayout = getBinding().textInputLayoutEmailMobile;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textInputLayout.setHint(ViewKt.localize(context, "login_form_textfield_email_address_placeholder"));
            getBinding().areaCodeLayout.setVisibility(8);
            return;
        }
        if (!z2 && !z) {
            TextInputLayout textInputLayout2 = getBinding().textInputLayoutEmailMobile;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textInputLayout2.setHint(ViewKt.localize(context2, "login_form_textfield_placeholder"));
            getBinding().areaCodeLayout.setVisibility(8);
            return;
        }
        TextInputLayout textInputLayout3 = getBinding().textInputLayoutEmailMobile;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textInputLayout3.setHint(ViewKt.localize(context3, "login_form_textfield_mobile_number_placeholder"));
        getBinding().areaCodeLayout.setVisibility(0);
        if (this.areaCode.length() != 0 || this.areaCodeList.isEmpty()) {
            return;
        }
        setAreaCode(this.areaCodeList.get(0).getAreaCode());
    }

    private final boolean isPossibleEmail(String input) {
        return StringsKt.contains$default(input, '@', false, 2, (Object) null);
    }

    private final void renderLayout() {
        Object applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        this.areaCodeList = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager().getCommonResource().getAreaCodeList();
        getBinding().tvAreaCode.setText(this.areaCode);
        setErrorState$default(this, false, null, 2, null);
        TextInputLayout textInputLayout = getBinding().textInputLayoutEmailMobile;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textInputLayout.setHint(ViewKt.localize(context, "login_form_textfield_placeholder"));
        TextView textView = getBinding().tvAreaCodeTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(ViewKt.localize(context2, "login_form_textfield_area_code_placeholder"));
        getBinding().tvAreaCode.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.components.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailMobileTextField.renderLayout$lambda$0(this.a, view);
            }
        });
        getBinding().imgRemove.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.components.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailMobileTextField.renderLayout$lambda$1(this.a, view);
            }
        });
        getBinding().etEmailMobile.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.hkdlcore.views.components.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                EmailMobileTextField.renderLayout$lambda$2(this.a, view, z);
            }
        });
        getBinding().etEmailMobile.addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlcore.views.components.EmailMobileTextField.renderLayout.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s != null) {
                    EmailMobileTextField.this.setUserInput(s.toString());
                    EmailMobileTextField emailMobileTextField = EmailMobileTextField.this;
                    emailMobileTextField.displayAsEmailOrMobile(emailMobileTextField.getUserInput());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        getBinding().etEmailMobile.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.hkdlcore.views.components.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return EmailMobileTextField.renderLayout$lambda$3(this.a, textView2, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$0(final EmailMobileTextField emailMobileTextField, View view) {
        List<AreaCode> list = emailMobileTextField.areaCodeList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AreaCode areaCode : list) {
            arrayList.add(areaCode.getDisplayName() + " +" + areaCode.getAreaCode());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(emailMobileTextField.getContext(), R.style.TWDCAlertDialogTheme);
        Context context = emailMobileTextField.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        aVar.setTitle(ViewKt.localize(context, "login_form_textfield_area_code_placeholder"));
        aVar.g(strArr, new DialogInterface.OnClickListener() { // from class: com.disney.hkdlcore.views.components.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                EmailMobileTextField.renderLayout$lambda$0$1(this.a, dialogInterface, i);
            }
        });
        androidx.appcompat.app.c cVarCreate = aVar.create();
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "create(...)");
        cVarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$0$1(EmailMobileTextField emailMobileTextField, DialogInterface dialogInterface, int i) {
        emailMobileTextField.setAreaCode(emailMobileTextField.areaCodeList.get(i).getAreaCode());
        emailMobileTextField.validateUserInputAndEndEditing(emailMobileTextField.areaCode, emailMobileTextField.userInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$1(EmailMobileTextField emailMobileTextField, View view) {
        emailMobileTextField.getBinding().areaCodeLayout.setVisibility(8);
        emailMobileTextField.displayAsEmailOrMobile(emailMobileTextField.userInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLayout$lambda$2(EmailMobileTextField emailMobileTextField, View view, boolean z) {
        emailMobileTextField.getBinding().stateIndicator.setVisibility(z ? 0 : 8);
        if (z) {
            return;
        }
        emailMobileTextField.validateUserInputAndEndEditing(emailMobileTextField.getBinding().areaCodeLayout.getVisibility() == 0 ? emailMobileTextField.areaCode : C4Constants.LogDomain.DEFAULT, emailMobileTextField.userInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean renderLayout$lambda$3(EmailMobileTextField emailMobileTextField, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        emailMobileTextField.validateUserInputAndEndEditing(emailMobileTextField.getBinding().areaCodeLayout.getVisibility() == 0 ? emailMobileTextField.areaCode : C4Constants.LogDomain.DEFAULT, emailMobileTextField.userInput);
        return false;
    }

    public static /* synthetic */ void setErrorState$default(EmailMobileTextField emailMobileTextField, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        emailMobileTextField.setErrorState(z, str);
    }

    private final void validateUserInputAndEndEditing(String areaCode, String userInput) {
        if (isPossibleEmail(userInput) && !new Regex("^((([a-z]|\\d|[!#\\${'$'}%&'\\*\\+\\-\\/=\\?\\^_`{\\|}~]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])+(\\.([a-z]|\\d|[!#\\${'$'}%&'\\*\\+\\-\\/=\\?\\^_`{\\|}~]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])+)*)|((\\x22)((((\\x20|\\x09)*(\\x0d\\x0a))?(\\x20|\\x09)+)?(([\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x7f]|\\x21|[\\x23-\\x5b]|[\\x5d-\\x7e]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(\\\\([\\x01-\\x09\\x0b\\x0c\\x0d-\\x7f]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF]))))*(((\\x20|\\x09)*(\\x0d\\x0a))?(\\x20|\\x09)+)?(\\x22)))@((([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])([a-z]|\\d|-|\\.|_|~|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])*([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])))\\.)+(([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])([a-z]|\\d|-|\\.|_|~|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])*([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])))$").containsMatchIn(userInput)) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setErrorState(true, ViewKt.localize(context, "sign_in_as_guest_form_invalid_email_format"));
        }
        OnEditEndListener onEditEndListener = this.editEndListener;
        if (onEditEndListener != null) {
            onEditEndListener.onEditEnd(areaCode, userInput);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent event) {
        OnEditEndListener onEditEndListener;
        Object systemService = getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null && inputMethodManager.isActive() && event != null && event.getKeyCode() == 4 && (onEditEndListener = this.editEndListener) != null) {
            onEditEndListener.onEditEnd(this.areaCode, this.userInput);
        }
        return super.dispatchKeyEventPreIme(event);
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final EmailMobileTextFieldBinding getBinding() {
        EmailMobileTextFieldBinding emailMobileTextFieldBinding = this.binding;
        if (emailMobileTextFieldBinding != null) {
            return emailMobileTextFieldBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final HKDLCoreConfig getConfig() {
        HKDLCoreConfig hKDLCoreConfig = this.config;
        if (hKDLCoreConfig != null) {
            return hKDLCoreConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final String getUserInput() {
        return this.userInput;
    }

    public final void setAreaCode(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.areaCode = str;
        if (Intrinsics.areEqual(getBinding().tvAreaCode.getText(), this.areaCode)) {
            return;
        }
        getBinding().tvAreaCode.setText("+" + this.areaCode);
        getBinding().areaCodeLayout.setVisibility(this.areaCode.length() == 0 ? 8 : 0);
    }

    public final void setBinding(EmailMobileTextFieldBinding emailMobileTextFieldBinding) {
        Intrinsics.checkNotNullParameter(emailMobileTextFieldBinding, "<set-?>");
        this.binding = emailMobileTextFieldBinding;
    }

    public final void setConfig(HKDLCoreConfig hKDLCoreConfig) {
        Intrinsics.checkNotNullParameter(hKDLCoreConfig, "<set-?>");
        this.config = hKDLCoreConfig;
    }

    public final void setErrorState(boolean isError, String errorMessage) {
        if (!isError) {
            getBinding().layoutAlert.setVisibility(8);
            getBinding().stateIndicator.setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_blue_actionable));
            getBinding().textInputLayoutEmailMobile.setDefaultHintTextColor(ColorStateList.valueOf(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700)));
        } else {
            getBinding().layoutAlert.setVisibility(0);
            getBinding().tvError.setText(errorMessage);
            getBinding().stateIndicator.setBackgroundColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_orange_700));
            getBinding().textInputLayoutEmailMobile.setDefaultHintTextColor(ColorStateList.valueOf(androidx.core.content.a.getColor(getContext(), R.color.hyperion_orange_700)));
        }
    }

    public final void setImeOptions(int imeOptions) {
        getBinding().etEmailMobile.setImeOptions(imeOptions);
    }

    public final void setOnEditEndListener(OnEditEndListener listener) {
        this.editEndListener = listener;
    }

    public final void setUserInput(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.userInput = str;
        if (Intrinsics.areEqual(String.valueOf(getBinding().etEmailMobile.getText()), this.userInput)) {
            return;
        }
        getBinding().etEmailMobile.setText(this.userInput);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmailMobileTextField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmailMobileTextField(Context context, AttributeSet attributeSet, int i) {
        HKDLCoreComponent hKDLCoreComponent;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C4Constants.LogDomain.DEFAULT;
        this.areaCode = C4Constants.LogDomain.DEFAULT;
        this.userInput = C4Constants.LogDomain.DEFAULT;
        this.areaCodeList = CollectionsKt.emptyList();
        if (isInEditMode()) {
            View.inflate(context, R.layout.email_mobile_text_field, this);
            return;
        }
        EmailMobileTextFieldBinding emailMobileTextFieldBindingInflate = EmailMobileTextFieldBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(emailMobileTextFieldBindingInflate, "inflate(...)");
        setBinding(emailMobileTextFieldBindingInflate);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.EmailMobileTextField, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.EmailMobileTextField_areaCode);
            setAreaCode(string == null ? C4Constants.LogDomain.DEFAULT : string);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.EmailMobileTextField_userInput);
            if (string2 != null) {
                str = string2;
            }
            setUserInput(str);
            getBinding().etEmailMobile.setImeOptions(typedArrayObtainStyledAttributes.getInt(R.styleable.EmailMobileTextField_android_imeOptions, 0));
            typedArrayObtainStyledAttributes.recycle();
            Object applicationContext = context.getApplicationContext();
            HKDLCoreComponentProvider hKDLCoreComponentProvider = applicationContext instanceof HKDLCoreComponentProvider ? (HKDLCoreComponentProvider) applicationContext : null;
            if (hKDLCoreComponentProvider != null && (hKDLCoreComponent = hKDLCoreComponentProvider.getHKDLCoreComponent()) != null) {
                hKDLCoreComponent.inject(this);
            }
            renderLayout();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ EmailMobileTextField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
