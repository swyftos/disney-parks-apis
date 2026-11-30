package com.disney.wdpro.paymentsui.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rJ\u0016\u0010\u0019\u001a\u00020\n2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\rJ\u0016\u0010\u001d\u001a\u00020\n2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\u001e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "builder", "Landroid/app/AlertDialog$Builder;", "onClickPositive", "Lkotlin/Function0;", "", "onClickCancel", "title", "", "message", "positiveBtn", "neutralBtn", "dialog", "Landroid/app/AlertDialog;", "createAlertDialog", "cancellable", "", "setTitle", "setMessage", "setPositiveBtn", "onClickPositiveBtn", "callBack", "setCancelBtn", "cancelBtn", "onClickCancelBtn", "show", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DpayAlertDialog {

    @NotNull
    private Activity activity;

    @NotNull
    private AlertDialog.Builder builder;
    private AlertDialog dialog;
    private String message;
    private String neutralBtn;

    @NotNull
    private Function0<Unit> onClickCancel;

    @NotNull
    private Function0<Unit> onClickPositive;
    private String positiveBtn;
    private String title;

    public DpayAlertDialog(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.builder = new AlertDialog.Builder(activity);
        this.onClickPositive = new Function0() { // from class: com.disney.wdpro.paymentsui.utils.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onClickCancel = new Function0() { // from class: com.disney.wdpro.paymentsui.utils.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
    }

    public static /* synthetic */ void createAlertDialog$default(DpayAlertDialog dpayAlertDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        dpayAlertDialog.createAlertDialog(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAlertDialog$lambda$0(DpayAlertDialog dpayAlertDialog, DialogInterface dialogInterface, int i) {
        dpayAlertDialog.onClickPositive.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAlertDialog$lambda$1(DpayAlertDialog dpayAlertDialog, DialogInterface dialogInterface, int i) {
        dpayAlertDialog.onClickCancel.invoke();
        dialogInterface.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onClickCancelBtn$default(DpayAlertDialog dpayAlertDialog, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.paymentsui.utils.c
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        dpayAlertDialog.onClickCancelBtn(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onClickPositiveBtn$default(DpayAlertDialog dpayAlertDialog, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.paymentsui.utils.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        dpayAlertDialog.onClickPositiveBtn(function0);
    }

    public final void createAlertDialog(boolean cancellable) {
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
                str3 = null;
            }
            builder2.setMessage(str3);
        }
        this.positiveBtn = PaymentCopyTextKt.paymentCopy(this.activity, "payment_delete_alert_positive_btn");
        this.neutralBtn = PaymentCopyTextKt.paymentCopy(this.activity, "payment_delete_alert_no_comma_cancel_btn");
        AlertDialog.Builder builder3 = this.builder;
        String str4 = this.positiveBtn;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveBtn");
            str4 = null;
        }
        builder3.setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.utils.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DpayAlertDialog.createAlertDialog$lambda$0(this.a, dialogInterface, i);
            }
        });
        this.builder.setCancelable(true);
        if (cancellable) {
            AlertDialog.Builder builder4 = this.builder;
            String str5 = this.neutralBtn;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("neutralBtn");
            } else {
                str2 = str5;
            }
            builder4.setNegativeButton(str2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.utils.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DpayAlertDialog.createAlertDialog$lambda$1(this.a, dialogInterface, i);
                }
            });
        }
        AlertDialog alertDialogCreate = this.builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.dialog = alertDialogCreate;
    }

    public final void onClickCancelBtn(@NotNull Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickCancel = callBack;
    }

    public final void onClickPositiveBtn(@NotNull Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickPositive = callBack;
    }

    public final void setCancelBtn(@NotNull String cancelBtn) {
        Intrinsics.checkNotNullParameter(cancelBtn, "cancelBtn");
        this.neutralBtn = cancelBtn;
    }

    public final void setMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    public final void setPositiveBtn(@NotNull String positiveBtn) {
        Intrinsics.checkNotNullParameter(positiveBtn, "positiveBtn");
        this.positiveBtn = positiveBtn;
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    public final void show() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        }
        alertDialog.show();
    }
}
