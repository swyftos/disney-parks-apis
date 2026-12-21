package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.util;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/util/AlertDialog;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "message", "Lkotlin/Function0;", "", "actionNo", "actionYes", "showPermissionAlert", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AlertDialog {
    public static final AlertDialog INSTANCE = new AlertDialog();

    private AlertDialog() {
    }

    public final void showPermissionAlert(Context context, String message, final Function0<Unit> actionNo, final Function0<Unit> actionYes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(actionNo, "actionNo");
        Intrinsics.checkNotNullParameter(actionYes, "actionYes");
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R$layout.dialog_two_action);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        AppCompatTextView appCompatTextViewFindViewById = dialog.findViewById(R$id.textViewMessage);
        AppCompatTextView appCompatTextViewFindViewById2 = dialog.findViewById(R$id.textViewTitle);
        AppCompatTextView appCompatTextViewFindViewById3 = dialog.findViewById(R$id.btnYes);
        AppCompatTextView appCompatTextViewFindViewById4 = dialog.findViewById(R$id.btnNo);
        appCompatTextViewFindViewById3.setText(context.getString(R.string.action_settings));
        appCompatTextViewFindViewById4.setText(context.getString(R$string.action_sheet_close_button));
        appCompatTextViewFindViewById.setText(message);
        appCompatTextViewFindViewById2.setVisibility(8);
        appCompatTextViewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.util.AlertDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialog.showPermissionAlert$lambda$2(actionNo, dialog, view);
            }
        });
        appCompatTextViewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.util.AlertDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialog.showPermissionAlert$lambda$3(actionYes, dialog, view);
            }
        });
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionAlert$lambda$2(Function0 function0, Dialog dialog, View view) {
        function0.invoke();
        dialog.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionAlert$lambda$3(Function0 function0, Dialog dialog, View view) {
        function0.invoke();
        dialog.cancel();
    }
}
