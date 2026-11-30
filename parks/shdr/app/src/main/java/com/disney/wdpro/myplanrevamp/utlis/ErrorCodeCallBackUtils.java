package com.disney.wdpro.myplanrevamp.utlis;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HistoryPlanAlert;
import com.disney.wdpro.support.acp.model.MyPlanGengeralConfiguration;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/ErrorCodeCallBackUtils;", "", "<init>", "()V", "showDialogErrorCodeForPlanDateHasBeforeCurrentDay", "", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "callback", "Lcom/disney/wdpro/myplanrevamp/utlis/ButtonClickCallBack;", "isErrorCodeForPlanDateHasBeforeCurrentDay", "", "errorCode", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorCodeCallBackUtils {
    public static final ErrorCodeCallBackUtils INSTANCE = new ErrorCodeCallBackUtils();

    private ErrorCodeCallBackUtils() {
    }

    public final boolean isErrorCodeForPlanDateHasBeforeCurrentDay(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return Intrinsics.areEqual(errorCode, "0602B0003") || Intrinsics.areEqual(errorCode, ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE);
    }

    public final void showDialogErrorCodeForPlanDateHasBeforeCurrentDay(Context context, ACPUtils acpUtils, final ButtonClickCallBack callback) {
        HistoryPlanAlert historyPlanAlert;
        HistoryPlanAlert historyPlanAlert2;
        HistoryPlanAlert historyPlanAlert3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyPlanGengeralConfiguration myPlanGengeralConfiguration = acpUtils.getMyPlanGengeralConfiguration();
        String cancelBtnText = null;
        String title = (myPlanGengeralConfiguration == null || (historyPlanAlert3 = myPlanGengeralConfiguration.getHistoryPlanAlert()) == null) ? null : historyPlanAlert3.getTitle();
        MyPlanGengeralConfiguration myPlanGengeralConfiguration2 = acpUtils.getMyPlanGengeralConfiguration();
        String content = (myPlanGengeralConfiguration2 == null || (historyPlanAlert2 = myPlanGengeralConfiguration2.getHistoryPlanAlert()) == null) ? null : historyPlanAlert2.getContent();
        MyPlanGengeralConfiguration myPlanGengeralConfiguration3 = acpUtils.getMyPlanGengeralConfiguration();
        if (myPlanGengeralConfiguration3 != null && (historyPlanAlert = myPlanGengeralConfiguration3.getHistoryPlanAlert()) != null) {
            cancelBtnText = historyPlanAlert.getCancelBtnText();
        }
        ViewUtils.INSTANCE.showDialog(context, new DialogCopyCase(title, content, cancelBtnText, null, 8, null), new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                callback.clickPositiveButton();
            }
        });
    }
}
