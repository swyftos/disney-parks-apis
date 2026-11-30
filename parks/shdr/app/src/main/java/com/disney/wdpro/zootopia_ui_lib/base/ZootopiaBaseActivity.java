package com.disney.wdpro.zootopia_ui_lib.base;

import android.os.Bundle;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "mulanDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "showLoading", "dismissLoading", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ZootopiaBaseActivity extends BaseActivity {
    private MulanLoadingDialog mulanDialog;

    public void dismissLoading() {
        MulanLoadingDialog mulanLoadingDialog = this.mulanDialog;
        if (mulanLoadingDialog != null) {
            mulanLoadingDialog.dismiss();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        dismissLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showLoading() {
        MulanLoadingDialog mulanLoadingDialog;
        if (this.mulanDialog == null) {
            MulanLoadingDialog mulanLoadingDialog2 = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
            mulanLoadingDialog2.setCancelable(false);
            this.mulanDialog = mulanLoadingDialog2;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanDialog;
        if ((mulanLoadingDialog3 == null || !mulanLoadingDialog3.isShowing()) && (mulanLoadingDialog = this.mulanDialog) != null) {
            mulanLoadingDialog.show();
        }
    }
}
