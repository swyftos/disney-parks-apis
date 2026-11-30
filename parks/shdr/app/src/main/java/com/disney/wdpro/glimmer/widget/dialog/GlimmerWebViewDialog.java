package com.disney.wdpro.glimmer.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.glimmer.databinding.DialogGlimmerWebiewBinding;
import com.disney.wdpro.glimmer.widget.GlimmerWebView;
import com.disney.wdpro.support.util.DensityUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerWebViewDialog extends GlimmerBaseDialog {
    private OnDeepLinkResultListener listener;
    private final String url;
    private DialogGlimmerWebiewBinding viewBinding;

    public interface OnDeepLinkResultListener {
        void onDeepLinkResult(String str);
    }

    public GlimmerWebViewDialog(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$1$lambda$0(Dialog dialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dialog.dismiss();
        return true;
    }

    @Override // com.disney.wdpro.glimmer.widget.dialog.GlimmerBaseDialog
    public View createContentLayout() {
        DialogGlimmerWebiewBinding dialogGlimmerWebiewBinding = this.viewBinding;
        if (dialogGlimmerWebiewBinding != null) {
            return dialogGlimmerWebiewBinding.getRoot();
        }
        return null;
    }

    @Override // com.disney.wdpro.glimmer.widget.dialog.GlimmerBaseDialog
    public ViewBinding createViewBinding() {
        DialogGlimmerWebiewBinding dialogGlimmerWebiewBindingInflate = DialogGlimmerWebiewBinding.inflate(getLayoutInflater());
        this.viewBinding = dialogGlimmerWebiewBindingInflate;
        Intrinsics.checkNotNull(dialogGlimmerWebiewBindingInflate);
        return dialogGlimmerWebiewBindingInflate;
    }

    @Override // com.disney.wdpro.glimmer.widget.dialog.GlimmerBaseDialog
    protected void initView(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.initView(dialog);
        final DialogGlimmerWebiewBinding dialogGlimmerWebiewBinding = this.viewBinding;
        if (dialogGlimmerWebiewBinding != null) {
            dialogGlimmerWebiewBinding.webViewLayout.setOnDeepLinkResultListener(new GlimmerWebView.OnDeepLinkResultListener() { // from class: com.disney.wdpro.glimmer.widget.dialog.GlimmerWebViewDialog$initView$1$1
                @Override // com.disney.wdpro.glimmer.widget.GlimmerWebView.OnDeepLinkResultListener
                public void onDeepLinkResult(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    GlimmerWebViewDialog.OnDeepLinkResultListener onDeepLinkResultListener = this.this$0.listener;
                    if (onDeepLinkResultListener != null) {
                        onDeepLinkResultListener.onDeepLinkResult(result);
                    }
                }
            });
            dialogGlimmerWebiewBinding.webViewLayout.load(this.url);
            dialogGlimmerWebiewBinding.webViewLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.glimmer.widget.dialog.GlimmerWebViewDialog$initView$1$2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    int width = view.getWidth();
                    int height = view.getHeight();
                    DensityUtils densityUtils = DensityUtils.INSTANCE;
                    Context context = dialogGlimmerWebiewBinding.webViewLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    outline.setRoundRect(0, 0, width, height, densityUtils.dipToPx(context, 16.0f));
                }
            });
            dialogGlimmerWebiewBinding.webViewLayout.setClipToOutline(true);
        }
    }

    @Override // com.disney.wdpro.glimmer.widget.dialog.GlimmerBaseDialog, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.glimmer.widget.dialog.GlimmerWebViewDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return GlimmerWebViewDialog.onCreateDialog$lambda$1$lambda$0(dialogOnCreateDialog, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final void setOnDeepLinkResultListener(OnDeepLinkResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
