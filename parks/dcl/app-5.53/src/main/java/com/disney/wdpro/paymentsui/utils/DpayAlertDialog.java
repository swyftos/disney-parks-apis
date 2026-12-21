package com.disney.wdpro.paymentsui.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.disney.wdpro.R;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DpayAlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0016\u0010\u0017\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u001d\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "builder", "Landroid/app/AlertDialog$Builder;", "dialog", "Landroid/app/AlertDialog;", "message", "", "neutralBtn", "onClickCancel", "Lkotlin/Function0;", "", "onClickPositive", "positiveBtn", "title", "createAlertDialog", "cancellable", "", "onClickCancelBtn", "callBack", "onClickPositiveBtn", "setCancelBtn", "cancelBtn", "setMessage", "setPositiveBtn", "setTitle", "show", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DpayAlertDialog {
    private Activity activity;
    private AlertDialog.Builder builder;
    private AlertDialog dialog;
    private String message;
    private String neutralBtn;
    private Function0<Unit> onClickCancel;
    private Function0<Unit> onClickPositive;
    private String positiveBtn;
    private String title;

    public DpayAlertDialog(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.builder = new AlertDialog.Builder(activity);
        this.onClickPositive = new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.utils.DpayAlertDialog$onClickPositive$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };
        this.onClickCancel = new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.utils.DpayAlertDialog$onClickCancel$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };
        String string = activity.getString(R.string.payment_delete_alert_positive_btn);
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(R.str…elete_alert_positive_btn)");
        this.positiveBtn = string;
        String string2 = activity.getString(R.string.payment_delete_alert_no_comma_cancel_btn);
        Intrinsics.checkNotNullExpressionValue(string2, "activity.getString(R.str…lert_no_comma_cancel_btn)");
        this.neutralBtn = string2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static /* synthetic */ void createAlertDialog$default(DpayAlertDialog dpayAlertDialog, boolean z, int i, Object obj) throws UninitializedPropertyAccessException {
        if ((i & 1) != 0) {
            z = true;
        }
        dpayAlertDialog.createAlertDialog(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void createAlertDialog(boolean cancellable) throws UninitializedPropertyAccessException {
        String str = this.title;
        String str2 = null;
        if (str != null) {
            AlertDialog.Builder builder = this.builder;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                str = null;
            }
            builder.setTitle(str);
        }
        String str3 = this.message;
        if (str3 != null) {
            AlertDialog.Builder builder2 = this.builder;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("message");
            } else {
                str2 = str3;
            }
            builder2.setMessage(str2);
        }
        this.builder.setPositiveButton(this.positiveBtn, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.utils.DpayAlertDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DpayAlertDialog.createAlertDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
        this.builder.setCancelable(true);
        if (cancellable) {
            this.builder.setNegativeButton(this.neutralBtn, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.utils.DpayAlertDialog$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DpayAlertDialog.createAlertDialog$lambda$1(this.f$0, dialogInterface, i);
                }
            });
        }
        AlertDialog alertDialogCreate = this.builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "builder.create()");
        this.dialog = alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAlertDialog$lambda$0(DpayAlertDialog this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickPositive.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAlertDialog$lambda$1(DpayAlertDialog this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClickCancel.invoke();
        dialogInterface.cancel();
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    public final void setMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    public final void setPositiveBtn(String positiveBtn) {
        Intrinsics.checkNotNullParameter(positiveBtn, "positiveBtn");
        this.positiveBtn = positiveBtn;
    }

    public final void onClickPositiveBtn(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickPositive = callBack;
    }

    public final void setCancelBtn(String cancelBtn) {
        Intrinsics.checkNotNullParameter(cancelBtn, "cancelBtn");
        this.neutralBtn = cancelBtn;
    }

    public final void onClickCancelBtn(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickCancel = callBack;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void show() throws UninitializedPropertyAccessException {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        }
        alertDialog.show();
    }
}
