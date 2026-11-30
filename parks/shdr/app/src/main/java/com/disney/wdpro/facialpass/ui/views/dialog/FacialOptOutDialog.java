package com.disney.wdpro.facialpass.ui.views.dialog;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.databinding.DialogFacialOptOutBinding;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;
import com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u001e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialOptOutDialog;", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialBaseDialog;", "<init>", "()V", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/DialogFacialOptOutBinding;", "onSubmitClickListener", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialOptOutDialog$OnSubmitClickListener;", "isFacialLabelViewSelected", "", "setOnSubmitClickListener", "", "createViewBinding", "Landroidx/viewbinding/ViewBinding;", "initView", "dialog", "Landroid/app/Dialog;", "initListener", "resetAllViews", "onFacialLabelViewSelect", "createContentLayout", "Landroid/widget/RelativeLayout;", "getSelectCardNumber", "", "getFacialErrorSelectItemView", "Lcom/disney/wdpro/facialpass/ui/views/FacialErrorSelectItemView;", "onFacialLabelViewError", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "error", "errorMsg", "changeSubmitButtonStatus", "enable", "OnSubmitClickListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialOptOutDialog extends FacialBaseDialog {
    private boolean isFacialLabelViewSelected;
    private OnSubmitClickListener onSubmitClickListener;
    private DialogFacialOptOutBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialOptOutDialog$OnSubmitClickListener;", "", "onGidCheck", "", FacialPassConstants.KEY_REQUEST_PROFILE_GID, "", FacialPassConstants.KEY_REQUEST_PROFILE_GID_TYPE, "onSubmitClick", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSubmitClickListener {
        void onGidCheck(String gid, String gidType);

        void onSubmitClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$0(FacialOptOutDialog facialOptOutDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialOptOutDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$3$lambda$1(FacialOptOutDialog facialOptOutDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialOptOutDialog.onFacialLabelViewSelect();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$3$lambda$2(FacialOptOutDialog facialOptOutDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialOptOutDialog.onFacialLabelViewSelect();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$4(FacialOptOutDialog facialOptOutDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnSubmitClickListener onSubmitClickListener = facialOptOutDialog.onSubmitClickListener;
        if (onSubmitClickListener != null) {
            onSubmitClickListener.onSubmitClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$5(FacialOptOutDialog facialOptOutDialog, View view) {
        FacialErrorSelectItemView facialErrorSelectItemView;
        FacialErrorLabelEditView facialErrorLabelEditView;
        EditText editText;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (facialOptOutDialog.isFacialLabelViewSelected) {
            OnSubmitClickListener onSubmitClickListener = facialOptOutDialog.onSubmitClickListener;
            if (onSubmitClickListener != null) {
                DialogFacialOptOutBinding dialogFacialOptOutBinding = facialOptOutDialog.viewBinding;
                String selectGidType = null;
                String string = StringsKt.trim(String.valueOf((dialogFacialOptOutBinding == null || (facialErrorLabelEditView = dialogFacialOptOutBinding.facialLabelView) == null || (editText = facialErrorLabelEditView.getEditText()) == null) ? null : editText.getText())).toString();
                DialogFacialOptOutBinding dialogFacialOptOutBinding2 = facialOptOutDialog.viewBinding;
                if (dialogFacialOptOutBinding2 != null && (facialErrorSelectItemView = dialogFacialOptOutBinding2.facialSelectView) != null) {
                    selectGidType = facialErrorSelectItemView.getSelectGidType();
                }
                Intrinsics.checkNotNull(selectGidType);
                onSubmitClickListener.onGidCheck(string, selectGidType);
            }
            facialOptOutDialog.resetAllViews();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFacialLabelViewSelect() {
        FacialErrorLabelEditView facialErrorLabelEditView;
        FacialErrorSelectItemView facialErrorSelectItemView;
        FacialErrorLabelEditView facialErrorLabelEditView2;
        this.isFacialLabelViewSelected = true;
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding != null && (facialErrorLabelEditView2 = dialogFacialOptOutBinding.facialLabelView) != null) {
            facialErrorLabelEditView2.setViewStatusInfo(false, true, "");
        }
        DialogFacialOptOutBinding dialogFacialOptOutBinding2 = this.viewBinding;
        if (dialogFacialOptOutBinding2 != null && (facialErrorSelectItemView = dialogFacialOptOutBinding2.facialSelectView) != null) {
            facialErrorSelectItemView.changeSelectStatus(false);
        }
        DialogFacialOptOutBinding dialogFacialOptOutBinding3 = this.viewBinding;
        if (dialogFacialOptOutBinding3 == null || (facialErrorLabelEditView = dialogFacialOptOutBinding3.facialLabelView) == null) {
            return;
        }
        facialErrorLabelEditView.resetErrorText();
    }

    private final void resetAllViews() {
        FacialErrorSelectItemView facialErrorSelectItemView;
        FacialErrorLabelEditView facialErrorLabelEditView;
        FacialErrorLabelEditView facialErrorLabelEditView2;
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding != null && (facialErrorLabelEditView2 = dialogFacialOptOutBinding.facialLabelView) != null) {
            facialErrorLabelEditView2.clearFocus();
        }
        DialogFacialOptOutBinding dialogFacialOptOutBinding2 = this.viewBinding;
        if (dialogFacialOptOutBinding2 != null && (facialErrorLabelEditView = dialogFacialOptOutBinding2.facialLabelView) != null) {
            facialErrorLabelEditView.setViewStatusInfo(false, false, "");
        }
        DialogFacialOptOutBinding dialogFacialOptOutBinding3 = this.viewBinding;
        if (dialogFacialOptOutBinding3 != null && (facialErrorSelectItemView = dialogFacialOptOutBinding3.facialSelectView) != null) {
            facialErrorSelectItemView.changeSelectStatus(false);
        }
        DialogFacialOptOutBinding dialogFacialOptOutBinding4 = this.viewBinding;
        FacialErrorLabelEditView facialErrorLabelEditView3 = dialogFacialOptOutBinding4 != null ? dialogFacialOptOutBinding4.facialLabelView : null;
        Intrinsics.checkNotNull(facialErrorLabelEditView3);
        KeyboardUtil.hideKeyboard(facialErrorLabelEditView3);
    }

    public final void changeSubmitButtonStatus(boolean enable) {
        TextView textView;
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding == null || (textView = dialogFacialOptOutBinding.submitTextView) == null) {
            return;
        }
        textView.setEnabled(enable);
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public RelativeLayout createContentLayout() {
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding != null) {
            return dialogFacialOptOutBinding.contentLayout;
        }
        return null;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public ViewBinding createViewBinding() {
        DialogFacialOptOutBinding dialogFacialOptOutBindingInflate = DialogFacialOptOutBinding.inflate(getLayoutInflater());
        this.viewBinding = dialogFacialOptOutBindingInflate;
        Intrinsics.checkNotNull(dialogFacialOptOutBindingInflate);
        return dialogFacialOptOutBindingInflate;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacialErrorSelectItemView getFacialErrorSelectItemView() {
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding != null) {
            return dialogFacialOptOutBinding.facialSelectView;
        }
        return null;
    }

    public final String getSelectCardNumber() {
        FacialErrorLabelEditView facialErrorLabelEditView;
        EditText editText;
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        return StringsKt.trim(String.valueOf((dialogFacialOptOutBinding == null || (facialErrorLabelEditView = dialogFacialOptOutBinding.facialLabelView) == null || (editText = facialErrorLabelEditView.getEditText()) == null) ? null : editText.getText())).toString();
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public void initListener() {
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding != null) {
            dialogFacialOptOutBinding.closeImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialOptOutDialog.initListener$lambda$6$lambda$0(this.f$0, view);
                }
            });
            int i = getResources().getDisplayMetrics().heightPixels;
            FacialErrorLabelEditView facialErrorLabelEditView = dialogFacialOptOutBinding.facialLabelView;
            ViewGroup.LayoutParams layoutParams = facialErrorLabelEditView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, (int) (i * 0.165f), 0, 0);
            facialErrorLabelEditView.setLayoutParams(marginLayoutParams);
            facialErrorLabelEditView.setOnSelectChangeListener(new FacialErrorLabelEditView.OnLabelViewSelectListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$initListener$1$2$1
                @Override // com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView.OnLabelViewSelectListener
                public void onLabelViewSelect(View v, boolean select) {
                    if (select) {
                        this.this$0.onFacialLabelViewSelect();
                    }
                }
            });
            facialErrorLabelEditView.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialOptOutDialog.initListener$lambda$6$lambda$3$lambda$1(this.f$0, view);
                }
            });
            facialErrorLabelEditView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialOptOutDialog.initListener$lambda$6$lambda$3$lambda$2(this.f$0, view);
                }
            });
            dialogFacialOptOutBinding.facialSelectView.setOnSelectChangeListener(new FacialErrorSelectItemView.OnSelectChangeListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$initListener$1$3
                @Override // com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView.OnSelectChangeListener
                public void onCardTypeSelect() {
                    FacialErrorLabelEditView facialErrorLabelEditView2;
                    EditText editText;
                    this.this$0.isFacialLabelViewSelected = false;
                    DialogFacialOptOutBinding dialogFacialOptOutBinding2 = this.this$0.viewBinding;
                    if (dialogFacialOptOutBinding2 == null || (facialErrorLabelEditView2 = dialogFacialOptOutBinding2.facialLabelView) == null || (editText = facialErrorLabelEditView2.getEditText()) == null) {
                        return;
                    }
                    editText.setText("");
                }

                @Override // com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView.OnSelectChangeListener
                public void onSelectListViewShowing(View v, boolean select) {
                    FacialErrorLabelEditView facialErrorLabelEditView2;
                    DialogFacialOptOutBinding dialogFacialOptOutBinding2 = this.this$0.viewBinding;
                    if (dialogFacialOptOutBinding2 == null || (facialErrorLabelEditView2 = dialogFacialOptOutBinding2.facialLabelView) == null) {
                        return;
                    }
                    facialErrorLabelEditView2.setViewStatusInfo(false, false, "");
                }
            });
            dialogFacialOptOutBinding.submitTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialOptOutDialog.initListener$lambda$6$lambda$4(this.f$0, view);
                }
            });
            dialogFacialOptOutBinding.backgroundView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialOptOutDialog.initListener$lambda$6$lambda$5(this.f$0, view);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.initView(dialog);
        setCancelable(false);
    }

    public final void onFacialLabelViewError(AnalyticsHelper analyticsHelper, boolean error, String errorMsg) {
        FacialErrorLabelEditView facialErrorLabelEditView;
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithErrorMsg(analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withErrorContent(realNameFacialAnalyticsUtils.createOptOutPhotoInFormMap(), errorMsg), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT_POPUP_ERROR_MSG));
        DialogFacialOptOutBinding dialogFacialOptOutBinding = this.viewBinding;
        if (dialogFacialOptOutBinding == null || (facialErrorLabelEditView = dialogFacialOptOutBinding.facialLabelView) == null) {
            return;
        }
        facialErrorLabelEditView.setViewStatusInfo(error, false, errorMsg);
    }

    public final void setOnSubmitClickListener(OnSubmitClickListener onSubmitClickListener) {
        Intrinsics.checkNotNullParameter(onSubmitClickListener, "onSubmitClickListener");
        this.onSubmitClickListener = onSubmitClickListener;
    }
}
