package com.disney.wdpro.facialpass.ui.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.databinding.PopWindowFacialGuideLineBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/PassRegisRegistrationGuideLineDialog;", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialBaseDialog;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/PopWindowFacialGuideLineBinding;", "onFacialPassStatusListener", "Lcom/disney/wdpro/facialpass/ui/views/dialog/PassRegisRegistrationGuideLineDialog$OnFacialPassStatusListener;", "setOnFacialPassStatusListener", "", "initView", "dialog", "Landroid/app/Dialog;", "createViewBinding", "Landroidx/viewbinding/ViewBinding;", "createContentLayout", "Landroid/view/View;", "initListener", "OnFacialPassStatusListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PassRegisRegistrationGuideLineDialog extends FacialBaseDialog {
    private OnFacialPassStatusListener onFacialPassStatusListener;
    private final String url;
    private PopWindowFacialGuideLineBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/PassRegisRegistrationGuideLineDialog$OnFacialPassStatusListener;", "", "onFacialPassEnabled", "", "onFacialPassDisabled", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnFacialPassStatusListener {
        void onFacialPassDisabled();

        void onFacialPassEnabled();
    }

    public PassRegisRegistrationGuideLineDialog(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$2(PassRegisRegistrationGuideLineDialog passRegisRegistrationGuideLineDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnFacialPassStatusListener onFacialPassStatusListener = passRegisRegistrationGuideLineDialog.onFacialPassStatusListener;
        if (onFacialPassStatusListener != null) {
            onFacialPassStatusListener.onFacialPassEnabled();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$4(PassRegisRegistrationGuideLineDialog passRegisRegistrationGuideLineDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnFacialPassStatusListener onFacialPassStatusListener = passRegisRegistrationGuideLineDialog.onFacialPassStatusListener;
        if (onFacialPassStatusListener != null) {
            onFacialPassStatusListener.onFacialPassDisabled();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public View createContentLayout() {
        PopWindowFacialGuideLineBinding popWindowFacialGuideLineBinding = this.viewBinding;
        if (popWindowFacialGuideLineBinding != null) {
            return popWindowFacialGuideLineBinding.contentLayout;
        }
        return null;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public ViewBinding createViewBinding() {
        PopWindowFacialGuideLineBinding popWindowFacialGuideLineBindingInflate = PopWindowFacialGuideLineBinding.inflate(getLayoutInflater());
        this.viewBinding = popWindowFacialGuideLineBindingInflate;
        Intrinsics.checkNotNull(popWindowFacialGuideLineBindingInflate);
        return popWindowFacialGuideLineBindingInflate;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    public void initListener() {
        PopWindowFacialGuideLineBinding popWindowFacialGuideLineBinding = this.viewBinding;
        if (popWindowFacialGuideLineBinding != null) {
            popWindowFacialGuideLineBinding.startTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.PassRegisRegistrationGuideLineDialog$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassRegisRegistrationGuideLineDialog.initListener$lambda$5$lambda$2(this.f$0, view);
                }
            });
            popWindowFacialGuideLineBinding.stopTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.PassRegisRegistrationGuideLineDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassRegisRegistrationGuideLineDialog.initListener$lambda$5$lambda$4(this.f$0, view);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        setRatio(0.5f);
        super.initView(dialog);
        setCancelable(false);
        PopWindowFacialGuideLineBinding popWindowFacialGuideLineBinding = this.viewBinding;
        if (popWindowFacialGuideLineBinding != null) {
            popWindowFacialGuideLineBinding.stopTextView.setVisibility(0);
            popWindowFacialGuideLineBinding.closeImageview.setVisibility(8);
            TextView textView = popWindowFacialGuideLineBinding.startTextView;
            Context context = getContext();
            textView.setText(context != null ? context.getString(R.string.facial_pass_enabled) : null);
            TextView textView2 = popWindowFacialGuideLineBinding.guidelineTitleTextView;
            Context context2 = getContext();
            textView2.setText(context2 != null ? context2.getString(R.string.enable_facial_recognition) : null);
            popWindowFacialGuideLineBinding.facialWebview.load(this.url);
        }
    }

    public final void setOnFacialPassStatusListener(OnFacialPassStatusListener onFacialPassStatusListener) {
        Intrinsics.checkNotNullParameter(onFacialPassStatusListener, "onFacialPassStatusListener");
        this.onFacialPassStatusListener = onFacialPassStatusListener;
    }
}
