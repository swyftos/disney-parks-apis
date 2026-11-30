package com.disney.wdpro.support.util;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.Banner;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CallDialogUtil {
    private CallDialogUtil() {
    }

    @Deprecated
    public static void showCallDialog(final FragmentActivity activity, final String title, final String phoneNumber, final String message) {
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.call_dialog, (ViewGroup) null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(viewInflate).setTitle(title).setPositiveButton(R.string.dialog_call, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.util.CallDialogUtil$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CallDialogUtil.lambda$showCallDialog$0(activity, phoneNumber, dialogInterface, i);
            }
        }).setNegativeButton(R.string.dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.util.CallDialogUtil$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false);
        ((TextView) viewInflate.findViewById(R.id.telephony_dialog_message)).setText(message);
        builder.show();
    }

    static /* synthetic */ void lambda$showCallDialog$0(FragmentActivity fragmentActivity, String str, DialogInterface dialogInterface, int i) {
        if (fragmentActivity.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:".concat(str)));
            fragmentActivity.startActivity(intent);
            return;
        }
        Banner.from(fragmentActivity.getString(R.string.common_not_supported), "NO_TELEPHONY", fragmentActivity).cancelable().show();
    }
}
