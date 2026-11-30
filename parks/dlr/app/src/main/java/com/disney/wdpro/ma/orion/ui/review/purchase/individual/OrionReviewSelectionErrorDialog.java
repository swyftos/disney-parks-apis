package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionErrorDialog;", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "screenContent", "Lkotlin/Function0;", "", "buttonAction", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "Lkotlin/jvm/functions/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class OrionReviewSelectionErrorDialog extends androidx.fragment.app.l implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @NotNull
    private final Function0<Unit> buttonAction;

    @NotNull
    private final OrionReviewOrderContent.OrionOfferNotAvailableDialog screenContent;

    public OrionReviewSelectionErrorDialog(@NotNull OrionReviewOrderContent.OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionOfferNotAvailableDialog, "screenContent");
        Intrinsics.checkNotNullParameter(function0, "buttonAction");
        this.screenContent = orionOfferNotAvailableDialog;
        this.buttonAction = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$0(OrionReviewSelectionErrorDialog orionReviewSelectionErrorDialog, DialogInterface dialogInterface, int i) {
        orionReviewSelectionErrorDialog.buttonAction.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$1(OrionReviewSelectionErrorDialog orionReviewSelectionErrorDialog, DialogInterface dialogInterface) {
        orionReviewSelectionErrorDialog.buttonAction.invoke();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        r activity = getActivity();
        if (activity != null) {
            androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(activity, R.style.review_selection_dialog_theme);
            aVar.setTitle(this.screenContent.getTitle());
            aVar.h(this.screenContent.getDescription()).o(this.screenContent.getConfirmationButton(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    OrionReviewSelectionErrorDialog.onCreateDialog$lambda$0$0(this.a, dialogInterface, i);
                }
            });
            aVar.m(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    OrionReviewSelectionErrorDialog.onCreateDialog$lambda$0$1(this.a, dialogInterface);
                }
            });
            androidx.appcompat.app.c cVarCreate = aVar.create();
            if (cVarCreate != null) {
                return cVarCreate;
            }
        }
        throw new IllegalStateException("Activity cannot be null");
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
