package com.disney.wdpro.support.permission.setting;

import android.content.Context;
import android.content.DialogInterface;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.action.SettingService;
import com.disney.wdpro.support.permission.action.SettingsClickAction;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SystemSetting {
    private final Context mContext;
    private SettingsClickAction settingsAction;

    public static /* synthetic */ void $r8$lambda$dbR89Sd6nWCwiw2PvDXSz6izXZM(SystemSetting systemSetting, DialogInterface dialogInterface, int i) {
        SettingsClickAction settingsClickAction = systemSetting.settingsAction;
        if (settingsClickAction != null) {
            settingsClickAction.clickNotAction();
        }
        dialogInterface.dismiss();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    /* JADX INFO: renamed from: $r8$lambda$eoN-WA0a7MaDTqMhewvTNbeLTC0, reason: not valid java name */
    public static /* synthetic */ void m2916$r8$lambda$eoNWA0a7MaDTqMhewvTNbeLTC0(SystemSetting systemSetting, DialogInterface dialogInterface, int i) {
        SettingsClickAction settingsClickAction = systemSetting.settingsAction;
        if (settingsClickAction != null) {
            settingsClickAction.clickNotAction();
        }
        dialogInterface.dismiss();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    /* JADX INFO: renamed from: $r8$lambda$k273vvXxY8i-NdnDjf5yLgyck6Y, reason: not valid java name */
    public static /* synthetic */ void m2917$r8$lambda$k273vvXxY8iNdnDjf5yLgyck6Y(SettingService settingService, DialogInterface dialogInterface, int i) {
        settingService.execute();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static /* synthetic */ void $r8$lambda$mggMt9hinA38Yif273X4Lpt0ers(SettingService settingService, DialogInterface dialogInterface, int i) {
        settingService.execute();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public SystemSetting(Context context) {
        this.mContext = context;
    }

    public void setClickSettingsListerner(SettingsClickAction settingsClickAction) {
        this.settingsAction = settingsClickAction;
    }

    public void showSetting(int i, int i2) {
        final SettingService settingServicePermissionSetting = AndPermission.permissionSetting(this.mContext);
        new DisneyAlertDialog.Builder(this.mContext).setCancelable(false).setTitle(i).setMessage(i2).setPositiveButton(R.string.settings, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.setting.SystemSetting$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                SystemSetting.$r8$lambda$mggMt9hinA38Yif273X4Lpt0ers(settingServicePermissionSetting, dialogInterface, i3);
            }
        }).setNegativeButton(R.string.not_now, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.setting.SystemSetting$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                SystemSetting.$r8$lambda$dbR89Sd6nWCwiw2PvDXSz6izXZM(this.f$0, dialogInterface, i3);
            }
        }).show();
    }

    public void showSetting(String str, String str2) {
        final SettingService settingServicePermissionSetting = AndPermission.permissionSetting(this.mContext);
        new DisneyAlertDialog.Builder(this.mContext).setCancelable(false).setTitle(str).setMessage(str2).setPositiveButton(R.string.settings, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.setting.SystemSetting$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SystemSetting.m2917$r8$lambda$k273vvXxY8iNdnDjf5yLgyck6Y(settingServicePermissionSetting, dialogInterface, i);
            }
        }).setNegativeButton(R.string.not_now, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.setting.SystemSetting$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SystemSetting.m2916$r8$lambda$eoNWA0a7MaDTqMhewvTNbeLTC0(this.f$0, dialogInterface, i);
            }
        }).show();
    }
}
