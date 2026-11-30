package com.disney.wdpro.support.permission;

import android.content.Context;
import android.content.DialogInterface;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.permission.action.CancelAction;
import com.disney.wdpro.support.permission.action.ClickAction;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyAlterTipReadOnlyDialog {
    /* JADX WARN: Type inference failed for: r1v5, types: [android.app.Dialog, androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog] */
    public static void show(Context context, int i, int i2, final ClickAction clickAction, boolean z, final CancelAction cancelAction) {
        ?? Show = new DisneyAlertDialog.Builder(context).setTitle(i).setCancelable(z).setMessage(i2).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipReadOnlyDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            @SensorsDataInstrumented
            public void onClick(DialogInterface dialogInterface, int i3) {
                ClickAction clickAction2 = clickAction;
                if (clickAction2 != null) {
                    clickAction2.clickOKAction();
                }
                SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i3);
            }
        }).show();
        if (z && cancelAction != null) {
            Show.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipReadOnlyDialog.2
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    cancelAction.onCancelAction();
                }
            });
        }
        ((TextView) Show.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
    }
}
