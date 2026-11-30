package com.disney.wdpro.facialpass.ui.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.DensityUtils;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0014J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H&J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J\b\u0010\u001c\u001a\u00020\u000fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialBaseDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "getRatio", "()F", "setRatio", "(F)V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "dialog", "initDialogWindow", "initContentHeigh", "initLayoutParams", "context", "Landroid/content/Context;", "contentHeight", "", "createViewBinding", "Landroidx/viewbinding/ViewBinding;", "createContentLayout", "Landroid/view/View;", "initListener", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FacialBaseDialog extends DialogFragment {
    public static final float CONTENT_MARGIN_BOTTOM = -10.0f;
    public static final float DEFAULT_HEIGHT_RATIO = 0.63f;
    public static final int NO_MARGIN_SIZE = 0;
    private float ratio = 0.63f;

    private final void initContentHeigh() {
        int i = (int) (requireContext().getResources().getDisplayMetrics().heightPixels * this.ratio);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        initLayoutParams(contextRequireContext, i);
    }

    private final void initDialogWindow(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setDimAmount(0.8f);
            window.setWindowAnimations(com.disney.wdpro.facialpass.R.style.PopupAnimationStyle);
        }
        Window window2 = dialog.getWindow();
        WindowManager.LayoutParams attributes = window2 != null ? window2.getAttributes() : null;
        if (attributes != null) {
            attributes.gravity = 80;
        }
    }

    private final void initLayoutParams(Context context, int contentHeight) {
        View viewCreateContentLayout = createContentLayout();
        ViewGroup.LayoutParams layoutParams = viewCreateContentLayout != null ? viewCreateContentLayout.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, DensityUtils.INSTANCE.dipToPx(context, -10.0f));
        marginLayoutParams.width = -1;
        marginLayoutParams.height = contentHeight;
        View viewCreateContentLayout2 = createContentLayout();
        if (viewCreateContentLayout2 != null) {
            viewCreateContentLayout2.setLayoutParams(marginLayoutParams);
        }
    }

    public abstract View createContentLayout();

    public abstract ViewBinding createViewBinding();

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected final float getRatio() {
        return this.ratio;
    }

    public void initListener() {
    }

    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        initDialogWindow(dialog);
        initContentHeigh();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(createViewBinding().getRoot());
        initView(dialog);
        initListener();
        return dialog;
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
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    protected final void setRatio(float f) {
        this.ratio = f;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
