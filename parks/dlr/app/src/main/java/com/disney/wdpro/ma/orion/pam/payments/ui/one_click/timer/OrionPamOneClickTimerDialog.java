package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialog;", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "dialogContent", "Lkotlin/Function0;", "", "buttonAction", "", "secondsUntilExpiry", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Integer;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPamOneClickTimerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickTimerDialog.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class OrionPamOneClickTimerDialog extends l implements MACouchbaseStringExtensions, TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Nullable
    private final Function0<Unit> buttonAction;

    @NotNull
    private final OrionPamOneClickPaymentScreenContent.OrderReviewDialog dialogContent;

    @Nullable
    private final Integer secondsUntilExpiry;

    public OrionPamOneClickTimerDialog(@NotNull OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog, @Nullable Function0<Unit> function0, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(orderReviewDialog, "dialogContent");
        this.dialogContent = orderReviewDialog;
        this.buttonAction = function0;
        this.secondsUntilExpiry = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$0(OrionPamOneClickTimerDialog orionPamOneClickTimerDialog, DialogInterface dialogInterface, int i) {
        Function0<Unit> function0 = orionPamOneClickTimerDialog.buttonAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$0$1(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$2(OrionPamOneClickTimerDialog orionPamOneClickTimerDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
        ((androidx.appcompat.app.c) dialogInterface).getButton(-1).setContentDescription(orionPamOneClickTimerDialog.dialogContent.getCta().getAccessibilityText());
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        r activity = getActivity();
        if (activity == null) {
            throw new IllegalStateException("Activity cannot be null");
        }
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(activity, R.style.one_click_timer_dialog_theme);
        aVar.setTitle(this.dialogContent.getTitle().getText());
        Integer num = this.secondsUntilExpiry;
        int iIntValue = (num != null ? num.intValue() : 0) / 60;
        aVar.h(MACouchbaseStringExtensions.replacePlurals$default(this, StringsKt.replace$default(this.dialogContent.getDescription().getText(), "{minutes}", String.valueOf(iIntValue), false, 4, (Object) null), iIntValue, (String) null, 2, (Object) null)).o(this.dialogContent.getCta().getText(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OrionPamOneClickTimerDialog.onCreateDialog$lambda$0$0(this.a, dialogInterface, i);
            }
        });
        androidx.appcompat.app.c cVarCreate = aVar.create();
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "create(...)");
        cVarCreate.setCanceledOnTouchOutside(false);
        cVarCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return OrionPamOneClickTimerDialog.onCreateDialog$lambda$0$1(dialogInterface, i, keyEvent);
            }
        });
        cVarCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.c
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OrionPamOneClickTimerDialog.onCreateDialog$lambda$0$2(this.a, dialogInterface);
            }
        });
        return cVarCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }
}
