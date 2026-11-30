package com.braze.ui.actions.brazeactions.steps;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&\u0082\u0001\u0002\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/braze/ui/actions/brazeactions/steps/IBrazeActionStep;", ResidentOffersDataFactory.EMPTY_STRING, "isValid", ResidentOffersDataFactory.EMPTY_STRING, "data", "Lcom/braze/ui/actions/brazeactions/steps/StepData;", "run", ResidentOffersDataFactory.EMPTY_STRING, "context", "Landroid/content/Context;", "Lcom/braze/ui/actions/brazeactions/steps/BaseBrazeActionStep;", "Lcom/braze/ui/actions/brazeactions/steps/NoOpStep;", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBrazeActionStep {
    boolean isValid(@NotNull StepData data);

    void run(@NotNull Context context, @NotNull StepData data);
}
