package com.disney.wdpro.zootopia_ui_lib.base;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaViewStandardKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J(\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mMulanDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "onAttach", "", "context", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "getAnalyticsPageName", "", "onDestroy", "showLoading", "isShowLoading", "", "dismissLoading", "showBottomErrorTips", "title", "message", "isAutoClose", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ZootopiaBaseFragment extends BaseFragment {
    protected Context mContext;
    private MulanLoadingDialog mMulanDialog;

    public static /* synthetic */ void showBottomErrorTips$default(ZootopiaBaseFragment zootopiaBaseFragment, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomErrorTips");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        zootopiaBaseFragment.showBottomErrorTips(str, str2, z);
    }

    public void dismissLoading() {
        MulanLoadingDialog mulanLoadingDialog = this.mMulanDialog;
        if (mulanLoadingDialog != null) {
            mulanLoadingDialog.dismiss();
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected final Context getMContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setMContext(context);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dismissLoading();
    }

    protected final void setMContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.mContext = context;
    }

    public void showBottomErrorTips(String title, String message, boolean isAutoClose) {
        ZootopiaViewStandardKt.showBottomTipsBanner$default(this, message, title, false, isAutoClose ? 3000 : -1, null, null, 52, null);
    }

    public void showLoading() {
        MulanLoadingDialog mulanLoadingDialog;
        if (this.mMulanDialog == null) {
            MulanLoadingDialog mulanLoadingDialog2 = new MulanLoadingDialog(getMContext(), R.style.MulanLoadingDialog);
            mulanLoadingDialog2.setCancelable(false);
            this.mMulanDialog = mulanLoadingDialog2;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mMulanDialog;
        if ((mulanLoadingDialog3 == null || !mulanLoadingDialog3.isShowing()) && (mulanLoadingDialog = this.mMulanDialog) != null) {
            mulanLoadingDialog.show();
        }
    }

    public void showLoading(boolean isShowLoading) {
        if (isShowLoading) {
            showLoading();
        } else {
            dismissLoading();
        }
    }
}
