package com.disney.wdpro.commerce.admissionsoverview.ui.launcher;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commerce.admissionsoverview.ui.activities.AdmissionsOverviewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/launcher/AdmissionsOverviewLauncher;", "", "context", "Landroid/content/Context;", "ticketSalesIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "buildAdmissionOverViewIntent", "Landroid/content/Intent;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewLauncher {

    @NotNull
    private final Context context;

    @NotNull
    private final IntentNavigationEntry ticketSalesIntentNavigationEntry;

    public AdmissionsOverviewLauncher(@NotNull Context context, @NotNull IntentNavigationEntry intentNavigationEntry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentNavigationEntry, "ticketSalesIntentNavigationEntry");
        this.context = context;
        this.ticketSalesIntentNavigationEntry = intentNavigationEntry;
    }

    @NotNull
    public final Intent buildAdmissionOverViewIntent() {
        return AdmissionsOverviewActivity.INSTANCE.createIntent(this.context, this.ticketSalesIntentNavigationEntry);
    }
}
