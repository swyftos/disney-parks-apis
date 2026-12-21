package com.disney.messaging.mobile.android.lib.ui.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.disney.messaging.mobile.android.lib.R$string;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UIUtils {
    private static ProgressDialog WAIT_DIALOG;

    public static void showDialog(String str, String str2, Context context) {
        showDialog(str, str2, context, new DialogInterface.OnClickListener() { // from class: com.disney.messaging.mobile.android.lib.ui.util.UIUtils.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
    }

    public static void showDialog(String str, String str2, Context context, DialogInterface.OnClickListener onClickListener) {
        if (isContextStillValid(context)) {
            String string = context.getResources().getString(R$string.error_dialog_negative_bttn);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str).setMessage(str2).setCancelable(false).setNegativeButton(string, onClickListener);
            builder.create().show();
        }
    }

    private static boolean isContextStillValid(Context context) {
        return ((context instanceof Activity) && ((Activity) context).isFinishing()) ? false : true;
    }

    public static void showPleaseWaitDialog(Context context) {
        String string = context.getResources().getString(R$string.please_wait_text);
        ProgressDialog progressDialog = WAIT_DIALOG;
        if (progressDialog == null || !progressDialog.isShowing()) {
            WAIT_DIALOG = ProgressDialog.show(context, "", string, true);
        }
    }

    public static void dismissPleaseWaitDialog() {
        ProgressDialog progressDialog = WAIT_DIALOG;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        WAIT_DIALOG.dismiss();
    }
}
