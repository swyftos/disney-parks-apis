package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.databinding.FacialErrorLabelEditViewBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 12\u00020\u0001:\u000212B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000fH\u0002J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000bJ\u0010\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u000bJ \u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u000fH\u0002J\u0006\u0010-\u001a\u00020\u001fJ\u0006\u0010.\u001a\u00020\u000fJ\u0006\u0010/\u001a\u00020\u0019J\b\u00100\u001a\u00020\u0019H\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/FacialErrorLabelEditView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleText", "", "correctLength", "errorMessage", "acceptAllText", "", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/FacialErrorLabelEditViewBinding;", "onLabelViewSelectListener", "Lcom/disney/wdpro/facialpass/ui/views/FacialErrorLabelEditView$OnLabelViewSelectListener;", "job", "Lkotlinx/coroutines/CompletableJob;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "setOnSelectChangeListener", "", "initData", "initLayout", "initView", "addFocusChangeListener", "editText", "Landroid/widget/EditText;", "addKeyListener", "addTextChangedListener", "changeCloseImageShowStatus", "isShow", "initErrorMessage", "setEditTextData", "text", "setViewStatusInfo", "isError", "isSelected", "errorText", "changeEditeAble", "isEditable", "getEditText", "isWordLengthValid", "resetErrorText", "onDetachedFromWindow", "Companion", "OnLabelViewSelectListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialErrorLabelEditView extends LinearLayout {
    private static final long KEY_BOARD_DELAY_TIME = 100;
    private static final String digists = "0123456789abcdefghigklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private boolean acceptAllText;
    private int correctLength;
    private String errorMessage;
    private final CompletableJob job;
    private OnLabelViewSelectListener onLabelViewSelectListener;
    private final CoroutineScope scope;
    private final String titleText;
    private FacialErrorLabelEditViewBinding viewBinding;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/FacialErrorLabelEditView$OnLabelViewSelectListener;", "", "onLabelViewSelect", "", "v", "Landroid/view/View;", "select", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnLabelViewSelectListener {
        void onLabelViewSelect(View v, boolean select);
    }

    public FacialErrorLabelEditView(Context context) {
        this(context, null, 0, 6, null);
    }

    public FacialErrorLabelEditView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public FacialErrorLabelEditView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.errorMessage = "";
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default(null, 1, null);
        this.job = completableJobJob$default;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobJob$default));
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.FacialVerifyEditView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.titleText = typedArrayObtainStyledAttributes.getString(R.styleable.FacialVerifyEditView_FacialVerifyTitle);
        this.correctLength = typedArrayObtainStyledAttributes.getInt(R.styleable.FacialVerifyEditView_FacialVerifyCorrectLen, 0);
        this.acceptAllText = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FacialVerifyEditView_FacialAcceptAllText, false);
        typedArrayObtainStyledAttributes.recycle();
        initLayout();
        initView();
        initData();
    }

    public /* synthetic */ FacialErrorLabelEditView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void addFocusChangeListener(final EditText editText) {
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                FacialErrorLabelEditView.addFocusChangeListener$lambda$3(this.f$0, editText, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFocusChangeListener$lambda$3(FacialErrorLabelEditView facialErrorLabelEditView, EditText editText, View view, boolean z) {
        CharSequence charSequenceTrim;
        OnLabelViewSelectListener onLabelViewSelectListener = facialErrorLabelEditView.onLabelViewSelectListener;
        if (onLabelViewSelectListener != null) {
            onLabelViewSelectListener.onLabelViewSelect(view, z);
        }
        if (!z) {
            facialErrorLabelEditView.changeCloseImageShowStatus(false);
            if (facialErrorLabelEditView.errorMessage.length() > 0) {
                if (facialErrorLabelEditView.isWordLengthValid()) {
                    facialErrorLabelEditView.setViewStatusInfo(false, false, "");
                    return;
                } else {
                    facialErrorLabelEditView.setViewStatusInfo(true, false, facialErrorLabelEditView.errorMessage);
                    return;
                }
            }
            return;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        facialErrorLabelEditView.changeCloseImageShowStatus(StringsKt.trim(text).length() > 0);
        if (facialErrorLabelEditView.errorMessage.length() > 0) {
            FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = facialErrorLabelEditView.viewBinding;
            if (facialErrorLabelEditViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                facialErrorLabelEditViewBinding = null;
            }
            Editable text2 = facialErrorLabelEditViewBinding.verifyEditText.getText();
            if (text2 != null && (charSequenceTrim = StringsKt.trim(text2)) != null && charSequenceTrim.length() == 0) {
                facialErrorLabelEditView.setViewStatusInfo(false, true, "");
            } else {
                boolean zIsWordLengthValid = facialErrorLabelEditView.isWordLengthValid();
                facialErrorLabelEditView.setViewStatusInfo(!zIsWordLengthValid, zIsWordLengthValid, zIsWordLengthValid ? "" : facialErrorLabelEditView.errorMessage);
            }
        }
    }

    private final void addKeyListener(EditText editText) {
        editText.setKeyListener(new DigitsKeyListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView.addKeyListener.1
            @Override // android.text.method.DigitsKeyListener, android.text.method.NumberKeyListener
            protected char[] getAcceptedChars() {
                char[] charArray = FacialErrorLabelEditView.digists.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                return charArray;
            }

            @Override // android.text.method.DigitsKeyListener, android.text.method.KeyListener
            public int getInputType() {
                return 1;
            }
        });
    }

    private final void addTextChangedListener(final EditText editText) {
        editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView.addTextChangedListener.1
            /* JADX WARN: Code duplicated, block: B:7:0x0020  */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                boolean z;
                FacialErrorLabelEditView facialErrorLabelEditView = FacialErrorLabelEditView.this;
                if (facialErrorLabelEditView.hasFocus()) {
                    Editable text = editText.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (StringsKt.trim(text).length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                facialErrorLabelEditView.changeCloseImageShowStatus(z);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeCloseImageShowStatus(boolean isShow) {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        facialErrorLabelEditViewBinding.deleteImageView.setVisibility(isShow ? 0 : 8);
    }

    private final void changeEditeAble(boolean isEditable) {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding2 = null;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        facialErrorLabelEditViewBinding.hintTextview.setVisibility(isEditable ? 8 : 0);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding3 = this.viewBinding;
        if (facialErrorLabelEditViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding3 = null;
        }
        facialErrorLabelEditViewBinding3.hintTitleTextview.setVisibility(isEditable ? 0 : 8);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding4 = this.viewBinding;
        if (facialErrorLabelEditViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding4 = null;
        }
        facialErrorLabelEditViewBinding4.verifyEditText.setVisibility(isEditable ? 0 : 8);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding5 = this.viewBinding;
        if (facialErrorLabelEditViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorLabelEditViewBinding2 = facialErrorLabelEditViewBinding5;
        }
        facialErrorLabelEditViewBinding2.verifyEditText.requestFocus();
    }

    private final void initData() {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding2 = null;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        facialErrorLabelEditViewBinding.hintTitleTextview.setText(this.titleText);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding3 = this.viewBinding;
        if (facialErrorLabelEditViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorLabelEditViewBinding2 = facialErrorLabelEditViewBinding3;
        }
        facialErrorLabelEditViewBinding2.hintTextview.setText(this.titleText);
    }

    private final void initLayout() {
        this.viewBinding = FacialErrorLabelEditViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    private final void initView() {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = null;
        if (this.correctLength > 0) {
            FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding2 = this.viewBinding;
            if (facialErrorLabelEditViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                facialErrorLabelEditViewBinding2 = null;
            }
            facialErrorLabelEditViewBinding2.verifyEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.correctLength)});
        }
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding3 = this.viewBinding;
        if (facialErrorLabelEditViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding3 = null;
        }
        facialErrorLabelEditViewBinding3.hintTextview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacialErrorLabelEditView.initView$lambda$0(this.f$0, view);
            }
        });
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding4 = this.viewBinding;
        if (facialErrorLabelEditViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding4 = null;
        }
        facialErrorLabelEditViewBinding4.deleteImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacialErrorLabelEditView.initView$lambda$1(this.f$0, view);
            }
        });
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding5 = this.viewBinding;
        if (facialErrorLabelEditViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorLabelEditViewBinding = facialErrorLabelEditViewBinding5;
        }
        EditText editText = facialErrorLabelEditViewBinding.verifyEditText;
        editText.setHint(editText.getResources().getText(R.string.real_name_fill_content_hint));
        editText.setHintTextColor(editText.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_forty));
        Intrinsics.checkNotNull(editText);
        addTextChangedListener(editText);
        if (!this.acceptAllText) {
            addKeyListener(editText);
        }
        addFocusChangeListener(editText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(FacialErrorLabelEditView facialErrorLabelEditView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialErrorLabelEditView.changeEditeAble(true);
        BuildersKt__Builders_commonKt.launch$default(facialErrorLabelEditView.scope, null, null, new FacialErrorLabelEditView$initView$1$1(facialErrorLabelEditView, null), 3, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$1(FacialErrorLabelEditView facialErrorLabelEditView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = facialErrorLabelEditView.viewBinding;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        facialErrorLabelEditViewBinding.verifyEditText.setText("");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final EditText getEditText() {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        EditText verifyEditText = facialErrorLabelEditViewBinding.verifyEditText;
        Intrinsics.checkNotNullExpressionValue(verifyEditText, "verifyEditText");
        return verifyEditText;
    }

    public final void initErrorMessage(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
    }

    public final boolean isWordLengthValid() {
        CharSequence charSequenceTrim;
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        Integer numValueOf = null;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        Editable text = facialErrorLabelEditViewBinding.verifyEditText.getText();
        if (text != null && (charSequenceTrim = StringsKt.trim(text)) != null) {
            numValueOf = Integer.valueOf(charSequenceTrim.length());
        }
        int i = this.correctLength;
        if (numValueOf != null && numValueOf.intValue() == i) {
            return true;
        }
        setViewStatusInfo(true, false, (numValueOf != null && numValueOf.intValue() == 0) ? getContext().getString(R.string.facial_verify_empty_error) : this.errorMessage);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Job.DefaultImpls.cancel$default(this.job, null, 1, null);
    }

    public final void resetErrorText() {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding2 = null;
        if (facialErrorLabelEditViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding = null;
        }
        facialErrorLabelEditViewBinding.errorTextview.setVisibility(8);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding3 = this.viewBinding;
        if (facialErrorLabelEditViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorLabelEditViewBinding2 = facialErrorLabelEditViewBinding3;
        }
        facialErrorLabelEditViewBinding2.errorTextview.setText("");
    }

    public final void setEditTextData(String text) {
        if (text != null) {
            FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = this.viewBinding;
            if (facialErrorLabelEditViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                facialErrorLabelEditViewBinding = null;
            }
            facialErrorLabelEditViewBinding.verifyEditText.setText(text);
            changeEditeAble(true);
        }
    }

    public final void setOnSelectChangeListener(OnLabelViewSelectListener onLabelViewSelectListener) {
        Intrinsics.checkNotNullParameter(onLabelViewSelectListener, "onLabelViewSelectListener");
        this.onLabelViewSelectListener = onLabelViewSelectListener;
    }

    public final void setViewStatusInfo(boolean isError, boolean isSelected, String errorText) {
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding = null;
        if (isSelected) {
            FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding2 = this.viewBinding;
            if (facialErrorLabelEditViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                facialErrorLabelEditViewBinding = facialErrorLabelEditViewBinding2;
            }
            facialErrorLabelEditViewBinding.verifyLayout.setBackgroundResource(R.drawable.bg_pass_verify_edit_shape_select);
            return;
        }
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding3 = this.viewBinding;
        if (facialErrorLabelEditViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding3 = null;
        }
        facialErrorLabelEditViewBinding3.errorTextview.setVisibility(isError ? 0 : 8);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding4 = this.viewBinding;
        if (facialErrorLabelEditViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            facialErrorLabelEditViewBinding4 = null;
        }
        facialErrorLabelEditViewBinding4.verifyLayout.setBackgroundResource(isError ? R.drawable.bg_pass_verify_edit_shape_error : R.drawable.bg_pass_verify_edit_shape_normal);
        FacialErrorLabelEditViewBinding facialErrorLabelEditViewBinding5 = this.viewBinding;
        if (facialErrorLabelEditViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            facialErrorLabelEditViewBinding = facialErrorLabelEditViewBinding5;
        }
        TextView textView = facialErrorLabelEditViewBinding.errorTextview;
        if (!isError) {
            errorText = "";
        }
        textView.setText(errorText);
    }
}
