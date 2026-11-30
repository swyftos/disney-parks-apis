package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0003\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/common/OrionPamOneClickCommonDialog;", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ItineraryHybridActivity.TITlE_PARAM, "description", "ctaText", "Lkotlin/Function0;", "", "buttonAction", "", "dialogStyle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;I)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lkotlin/jvm/functions/Function0;", "I", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPamOneClickCommonDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickCommonDialog.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/common/OrionPamOneClickCommonDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class OrionPamOneClickCommonDialog extends l implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Nullable
    private final Function0<Unit> buttonAction;

    @NotNull
    private final TextWithAccessibility ctaText;

    @NotNull
    private final TextWithAccessibility description;
    private final int dialogStyle;

    @NotNull
    private final TextWithAccessibility title;

    public OrionPamOneClickCommonDialog(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @Nullable Function0<Unit> function0, int i) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, ItineraryHybridActivity.TITlE_PARAM);
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaText");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.ctaText = textWithAccessibility3;
        this.buttonAction = function0;
        this.dialogStyle = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$0(OrionPamOneClickCommonDialog orionPamOneClickCommonDialog, DialogInterface dialogInterface, int i) {
        Function0<Unit> function0 = orionPamOneClickCommonDialog.buttonAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$0$1(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$2(OrionPamOneClickCommonDialog orionPamOneClickCommonDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type android.app.AlertDialog");
        ((AlertDialog) dialogInterface).getButton(-1).setContentDescription(orionPamOneClickCommonDialog.ctaText.getAccessibilityText());
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        r activity = getActivity();
        if (activity == null) {
            throw new IllegalStateException("Activity cannot be null");
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity, this.dialogStyle).setTitle(this.title.getText()).setMessage(this.description.getText()).setPositiveButton(this.ctaText.getText(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.common.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OrionPamOneClickCommonDialog.onCreateDialog$lambda$0$0(this.a, dialogInterface, i);
            }
        }).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.common.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return OrionPamOneClickCommonDialog.onCreateDialog$lambda$0$1(dialogInterface, i, keyEvent);
            }
        });
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.common.c
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OrionPamOneClickCommonDialog.onCreateDialog$lambda$0$2(this.a, dialogInterface);
            }
        });
        Intrinsics.checkNotNull(alertDialogCreate);
        return alertDialogCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public /* synthetic */ OrionPamOneClickCommonDialog(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Function0 function0, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, function0, (i2 & 16) != 0 ? R.style.default_one_click_dialog_theme : i);
    }
}
