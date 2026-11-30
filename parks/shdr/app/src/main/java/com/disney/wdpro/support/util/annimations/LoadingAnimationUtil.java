package com.disney.wdpro.support.util.annimations;

import android.view.Window;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/util/annimations/LoadingAnimationUtil;", "", "<init>", "()V", "showLoadingPage", "", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingAnimationUtil {
    public static final LoadingAnimationUtil INSTANCE = new LoadingAnimationUtil();

    private LoadingAnimationUtil() {
    }

    public final void showLoadingPage(MulanLoadingDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.nullAnimationDialog);
        }
    }
}
