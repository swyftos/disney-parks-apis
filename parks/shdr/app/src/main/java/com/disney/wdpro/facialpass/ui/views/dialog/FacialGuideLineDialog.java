package com.disney.wdpro.facialpass.ui.views.dialog;

import android.app.Dialog;
import android.view.View;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facialpass.databinding.PopWindowFacialGuideLineBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog;", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialBaseDialog;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/PopWindowFacialGuideLineBinding;", "listener", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog$OnStartCameraListener;", "buttonText", "titleText", "setOnStartCameraListener", "", "initView", "dialog", "Landroid/app/Dialog;", "createViewBinding", "Landroidx/viewbinding/ViewBinding;", "createContentLayout", "Landroid/view/View;", "initListener", "changeRadio", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "setButtonText", "text", "setTitleText", "OnStartCameraListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialGuideLineDialog extends FacialBaseDialog {
    private String buttonText;
    private OnStartCameraListener listener;
    private String titleText;
    private final String url;
    private PopWindowFacialGuideLineBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog$OnStartCameraListener;", "", "onStartCamera", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnStartCameraListener {
        void onStartCamera();
    }

    public FacialGuideLineDialog(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$4(FacialGuideLineDialog facialGuideLineDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnStartCameraListener onStartCameraListener = facialGuideLineDialog.listener;
        if (onStartCameraListener != null) {
            onStartCameraListener.onStartCamera();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$6$lambda$5(FacialGuideLineDialog facialGuideLineDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facialGuideLineDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void changeRadio(float ratio) {
        setRatio(ratio);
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
            popWindowFacialGuideLineBinding.startTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialGuideLineDialog.initListener$lambda$6$lambda$4(this.f$0, view);
                }
            });
            popWindowFacialGuideLineBinding.closeImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacialGuideLineDialog.initListener$lambda$6$lambda$5(this.f$0, view);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialBaseDialog
    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.initView(dialog);
        PopWindowFacialGuideLineBinding popWindowFacialGuideLineBinding = this.viewBinding;
        if (popWindowFacialGuideLineBinding != null) {
            popWindowFacialGuideLineBinding.stopTextView.setVisibility(8);
            popWindowFacialGuideLineBinding.closeImageview.setVisibility(0);
            popWindowFacialGuideLineBinding.facialWebview.load(this.url);
            String str = this.buttonText;
            if (str != null) {
                popWindowFacialGuideLineBinding.startTextView.setText(str);
            }
            String str2 = this.titleText;
            if (str2 != null) {
                popWindowFacialGuideLineBinding.guidelineTitleTextView.setText(str2);
            }
        }
    }

    public final void setButtonText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.buttonText = text;
    }

    public void setOnStartCameraListener(OnStartCameraListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.titleText = text;
    }
}
