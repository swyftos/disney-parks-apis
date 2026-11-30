package com.disney.wdpro.mstemplate.view;

import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.databinding.ViewTrafficControllAlertBinding;
import com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010%\u001a\u00020\u0005H\u0002J\b\u0010&\u001a\u00020\u0005H\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\b\u0010(\u001a\u00020\u001cH\u0002J\b\u0010)\u001a\u00020*H\u0002J\u0018\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020\u001cH\u0016J\u000e\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\nJ\b\u00103\u001a\u00020\u001cH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00066"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "_binding", "Lcom/disney/wdpro/mstemplate/databinding/ViewTrafficControllAlertBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/mstemplate/databinding/ViewTrafficControllAlertBinding;", "onActionListener", "Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog$OnActionListener;", "mainHandler", "Landroid/os/Handler;", "countDownJob", "Ljava/lang/Runnable;", "remainSeconds", "", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initAcpData", "initListeners", "startCountDown", "cancelCountDown", "resetRefreshButton", "Landroidx/appcompat/widget/AppCompatButton;", "setTextViewStyles", "textView", "Landroid/widget/TextView;", "positions", "", "onDestroyView", "setOnActionListener", "listener", "onStart", "OnActionListener", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TrafficControlAlertDialog extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ViewTrafficControllAlertBinding _binding;

    @Inject
    public ACPUtils acpUtils;
    private Runnable countDownJob;
    private OnActionListener onActionListener;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private int remainSeconds = 5;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog$Companion;", "", "<init>", "()V", "show", "", ConfigurationName.TCP_PING_HOST, "Landroidx/fragment/app/FragmentActivity;", "listener", "Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog$OnActionListener;", "hide", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void show$default(Companion companion, FragmentActivity fragmentActivity, OnActionListener onActionListener, int i, Object obj) {
            if ((i & 2) != 0) {
                onActionListener = null;
            }
            companion.show(fragmentActivity, onActionListener);
        }

        public final void hide(FragmentActivity host) {
            Intrinsics.checkNotNullParameter(host, "host");
            Fragment fragmentFindFragmentByTag = host.getSupportFragmentManager().findFragmentByTag("TrafficControlAlertDialog");
            TrafficControlAlertDialog trafficControlAlertDialog = fragmentFindFragmentByTag instanceof TrafficControlAlertDialog ? (TrafficControlAlertDialog) fragmentFindFragmentByTag : null;
            if (trafficControlAlertDialog != null) {
                trafficControlAlertDialog.dismiss();
            }
        }

        public final void show(FragmentActivity host, OnActionListener listener) {
            Intrinsics.checkNotNullParameter(host, "host");
            TrafficControlAlertDialog trafficControlAlertDialog = new TrafficControlAlertDialog();
            if (listener != null) {
                trafficControlAlertDialog.setOnActionListener(listener);
            }
            trafficControlAlertDialog.show(host.getSupportFragmentManager(), "TrafficControlAlertDialog");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog$OnActionListener;", "", "onRefresh", "", "onLater", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnActionListener {
        void onLater();

        void onRefresh();
    }

    private final void cancelCountDown() {
        Runnable runnable = this.countDownJob;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.countDownJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTrafficControllAlertBinding getBinding() {
        ViewTrafficControllAlertBinding viewTrafficControllAlertBinding = this._binding;
        Intrinsics.checkNotNull(viewTrafficControllAlertBinding);
        return viewTrafficControllAlertBinding;
    }

    private final ViewTrafficControllAlertBinding initAcpData() {
        ViewTrafficControllAlertBinding binding = getBinding();
        binding.titleTextView.setText(getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupTitle());
        binding.contentTextView.setText(getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupContent());
        binding.btnRefresh.setText(getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupRefreshButtonText());
        binding.btnLater.setText(getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupCancelButtonText());
        MaterialTextView titleTextView = binding.titleTextView;
        Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
        setTextViewStyles(titleTextView, new float[]{0.02f, 0.31f, 0.64f, 0.99f});
        return binding;
    }

    private final ViewTrafficControllAlertBinding initListeners() {
        ViewTrafficControllAlertBinding binding = getBinding();
        binding.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TrafficControlAlertDialog.initListeners$lambda$4$lambda$2(this.f$0, view);
            }
        });
        binding.btnLater.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TrafficControlAlertDialog.initListeners$lambda$4$lambda$3(this.f$0, view);
            }
        });
        return binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$4$lambda$2(TrafficControlAlertDialog trafficControlAlertDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnActionListener onActionListener = trafficControlAlertDialog.onActionListener;
        if (onActionListener != null) {
            onActionListener.onRefresh();
        }
        trafficControlAlertDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$4$lambda$3(TrafficControlAlertDialog trafficControlAlertDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnActionListener onActionListener = trafficControlAlertDialog.onActionListener;
        if (onActionListener != null) {
            onActionListener.onLater();
        }
        VideoTemplateManager.INSTANCE.finishAllActivity();
        trafficControlAlertDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatButton resetRefreshButton() {
        AppCompatButton appCompatButton = getBinding().btnRefresh;
        appCompatButton.setText(getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupRefreshButtonText());
        appCompatButton.setEnabled(true);
        Intrinsics.checkNotNullExpressionValue(appCompatButton, "apply(...)");
        return appCompatButton;
    }

    private final void setTextViewStyles(TextView textView, float[] positions) {
        Resources resources = textView.getContext().getResources();
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()) * 1.0f, 0.0f, new int[]{resources.getColor(R.color.star_tips_color_1, null), resources.getColor(R.color.star_tips_color_2, null), resources.getColor(R.color.star_tips_color_3, null), resources.getColor(R.color.star_tips_color_1, null)}, positions, Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    private final void startCountDown() {
        cancelCountDown();
        this.remainSeconds = 5;
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.startCountDown.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TrafficControlAlertDialog.this.remainSeconds <= 0) {
                    TrafficControlAlertDialog.this.resetRefreshButton();
                } else {
                    TrafficControlAlertDialog.this.getBinding().btnRefresh.setText(TrafficControlAlertDialog.this.getAcpUtils().getGlimmerTrafficControl().getTrafficControlPopupRefreshButtonText() + " (" + TrafficControlAlertDialog.this.remainSeconds + "s)");
                    TrafficControlAlertDialog.this.getBinding().btnRefresh.setEnabled(false);
                    TrafficControlAlertDialog.this.remainSeconds = TrafficControlAlertDialog.this.remainSeconds + (-1);
                    TrafficControlAlertDialog.this.mainHandler.postDelayed(this, 1000L);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mainHandler.post(runnable);
        this.countDownJob = runnable;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider");
        ((VideoTemplateComponentProvider) application).getVideoTemplateComponent().inject(this);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = ViewTrafficControllAlertBinding.inflate(inflater, container, false);
        RelativeLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        cancelCountDown();
        this._binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(com.disney.wdpro.support.R.color.transparent);
            window.setLayout(-1, -1);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(com.disney.wdpro.support.R.color.transparent);
        }
        initAcpData();
        initListeners();
        startCountDown();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final TrafficControlAlertDialog setOnActionListener(OnActionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onActionListener = listener;
        return this;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
