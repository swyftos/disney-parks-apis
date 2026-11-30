package com.disney.wdpro.support.permission;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsConstants;
import com.disney.wdpro.support.permission.Analytics.PermissionAnalyticsHelper;
import com.disney.wdpro.support.permission.action.ClickAction;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.util.JumpPermissionManager;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyAlterTipDialog {
    public static /* synthetic */ void $r8$lambda$G02ppEIpgCZJVxe7Qc693lRfFGo(PermissionModel permissionModel, Context context, PermissionModel permissionModel2, AnalyticsHelper analyticsHelper, ClickAction clickAction, PermissionAnalyticsHelper permissionAnalyticsHelper, String str, DialogInterface dialogInterface, int i) {
        if (permissionModel != null) {
            show(context, permissionModel2.getNextModel(), analyticsHelper, clickAction);
        } else {
            clickAction.clickOKAction();
        }
        permissionAnalyticsHelper.trackAction(permissionModel != null ? PermissionAnalyticsConstants.ACTION_PERMISSIONS_NEXT : PermissionAnalyticsConstants.ACTION_PERMISSIONS_OK, analyticsHelper, str);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static /* synthetic */ void $r8$lambda$eN_3qmtoJyiQLgGd8PHKGWznE3M(PermissionModel permissionModel, Context context, PermissionModel permissionModel2, AnalyticsHelper analyticsHelper, ClickAction clickAction, PermissionAnalyticsHelper permissionAnalyticsHelper, String str, DialogInterface dialogInterface, int i) {
        if (permissionModel != null) {
            show(context, permissionModel2.getNextModel(), analyticsHelper, clickAction);
        } else {
            clickAction.clickOKAction();
        }
        permissionAnalyticsHelper.trackAction(permissionModel != null ? PermissionAnalyticsConstants.ACTION_PERMISSIONS_NEXT : PermissionAnalyticsConstants.ACTION_PERMISSIONS_OK, analyticsHelper, str);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static /* synthetic */ void $r8$lambda$rqmZmP37tuc0A1CibCiVy_xPhJs(PermissionModel permissionModel, Context context, PermissionModel permissionModel2, AnalyticsHelper analyticsHelper, ClickAction clickAction, DialogInterface dialogInterface, int i) {
        if (permissionModel != null) {
            show(context, permissionModel2.getNextModel(), analyticsHelper, clickAction);
        } else {
            clickAction.clickOKAction();
        }
        JumpPermissionManager.INSTANCE.goNotificationPermissionSetting((Activity) context);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static void show(final Context context, final PermissionModel permissionModel, AnalyticsHelper analyticsHelper, final ClickAction clickAction) {
        final AnalyticsHelper analyticsHelper2;
        AlertDialog alertDialogShow;
        if (permissionModel == null) {
            clickAction.clickOKAction();
            return;
        }
        final PermissionModel nextModel = permissionModel.getNextModel();
        final PermissionAnalyticsHelper permissionAnalyticsHelper = PermissionAnalyticsHelper.getInstance();
        DisneyAlertDialog.Builder builder = new DisneyAlertDialog.Builder(context);
        final String analyticsConstant = permissionModel.getAnalyticsConstant();
        if (TextUtils.isEmpty(permissionModel.getTitleString()) || TextUtils.isEmpty(permissionModel.getMessageString())) {
            analyticsHelper2 = analyticsHelper;
            if (permissionModel.getTitle() == 0) {
                return;
            } else {
                alertDialogShow = builder.setTitle(permissionModel.getTitle()).setCancelable(false).setMessage(permissionModel.getMessage()).setNeutralButton(permissionModel.getGoSettingMessage(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipDialog$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DisneyAlterTipDialog.$r8$lambda$rqmZmP37tuc0A1CibCiVy_xPhJs(nextModel, context, permissionModel, analyticsHelper2, clickAction, dialogInterface, i);
                    }
                }).setPositiveButton(nextModel != null ? permissionModel.getNextMessage() : permissionModel.getOkMessage(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipDialog$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DisneyAlterTipDialog.$r8$lambda$eN_3qmtoJyiQLgGd8PHKGWznE3M(nextModel, context, permissionModel, analyticsHelper2, clickAction, permissionAnalyticsHelper, analyticsConstant, dialogInterface, i);
                    }
                }).show();
            }
        } else if (permissionModel.getPermissionType() == PermissionModel.PermissionType.Location) {
            new MulanBottomDialog.Builder(context).setMulanTitle(permissionModel.getTitleString()).setCloseButtonVisibility(0).setMulanSpanMessage(new SpannableString(Html.fromHtml(permissionModel.getMessageString(), 0))).setPositiveButton(context.getString(R.string.premium_continue)).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipDialog.1
                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCloseButtonClick() {
                    clickAction.clickOKAction();
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    clickAction.clickOKAction();
                }
            }).show();
            alertDialogShow = null;
            analyticsHelper2 = analyticsHelper;
        } else {
            analyticsHelper2 = analyticsHelper;
            alertDialogShow = builder.setTitle(permissionModel.getTitleString()).setCancelable(false).setMessage(permissionModel.getMessageString()).setPositiveButton(nextModel != null ? permissionModel.getNextMessage() : permissionModel.getOkMessage(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.permission.DisneyAlterTipDialog$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DisneyAlterTipDialog.$r8$lambda$G02ppEIpgCZJVxe7Qc693lRfFGo(nextModel, context, permissionModel, analyticsHelper2, clickAction, permissionAnalyticsHelper, analyticsConstant, dialogInterface, i);
                }
            }).show();
        }
        if (analyticsConstant == PermissionAnalyticsConstants.DEVICE_INFO && alertDialogShow != null) {
            ((TextView) alertDialogShow.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
        }
        permissionAnalyticsHelper.trackAction(PermissionAnalyticsConstants.ACTION_PERMISSIONS, analyticsHelper2, analyticsConstant);
    }
}
