package com.disney.cruise.disneycruise.views;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.disney.cruise.disneycruise.activities.OnMinorDeactivatedListener;
import com.disney.cruise.disneycruise.cache.DeactivatedMinorDialogShownCache;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.disney.cruise.disneycruise.notifications.RemindersNotificationHelper;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeactivatedMinorDialog {
    private DeactivatedMinorDialog() {
    }

    public static Dialog show(final Context context) {
        MinorPermissionsSettings minorPermissionsSettingsProvideMinorPermissionsSettings = context.getApplicationContext().getDclOnBoardCommonsComponent().provideMinorPermissionsSettings();
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(minorPermissionsSettingsProvideMinorPermissionsSettings.isMinorPermissionFeatureEnabled() ? R.string.account_not_enabled : R.string.minor_deactivation_alert_title);
        builder.setMessage(minorPermissionsSettingsProvideMinorPermissionsSettings.isMinorPermissionFeatureEnabled() ? R.string.account_not_enabled_alert_message : R.string.minor_deactivation_alert_message);
        builder.setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.views.DeactivatedMinorDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DeactivatedMinorDialog.m976$r8$lambda$5xnwZkBy5AbWBDl_amfA3lzDlE(context, dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.cruise.disneycruise.views.DeactivatedMinorDialog$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DeactivatedMinorDialog.m977$r8$lambda$LhvpYF2A0fYlxDi04nz9a80TcA(context, dialogInterface);
            }
        });
        alertDialogCreate.show();
        return alertDialogCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: $r8$lambda$5xnwZkBy5AbWBDl_amfA3l-zDlE, reason: not valid java name */
    public static /* synthetic */ void m976$r8$lambda$5xnwZkBy5AbWBDl_amfA3lzDlE(Context context, DialogInterface dialogInterface, int i) {
        if (context instanceof OnMinorDeactivatedListener) {
            ((OnMinorDeactivatedListener) context).onMinorDeactivated();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$LhvpYF2A0-fYlxDi04nz9a80TcA, reason: not valid java name */
    public static /* synthetic */ void m977$r8$lambda$LhvpYF2A0fYlxDi04nz9a80TcA(Context context, DialogInterface dialogInterface) {
        DeactivatedMinorDialogShownCache.getInstance().saveData(Boolean.TRUE);
        RemindersManager.getInstance().cancelAllAlarms();
        RemindersManager.getInstance().deleteLocalReminders();
        RemindersNotificationHelper.clearReminderNotifications(context);
    }
}
