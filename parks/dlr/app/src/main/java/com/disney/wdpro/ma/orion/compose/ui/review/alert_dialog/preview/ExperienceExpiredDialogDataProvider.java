package com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.preview;

import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ExperienceExpiredModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ShowDialog;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/preview/ExperienceExpiredDialogDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/alert_dialog/ExperienceExpiredModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExperienceExpiredDialogDataProvider implements a<ExperienceExpiredModel> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<ExperienceExpiredModel> values = SequencesKt.sequenceOf(new ExperienceExpiredModel[]{new ExperienceExpiredModel(new TextWithAccessibility("Experience Expired", "Experience Expired"), new TextWithAccessibility("We’re Sorry, this selection has expired. Please go back to your plan and try again. [FPO]", "We’re Sorry, this selection has expired. Please go back to your plan and try again."), new TextWithAccessibility("Start Over", "Start Over"), new ShowDialog(true), false, false, null, null, null, 496, null), new ExperienceExpiredModel(new TextWithAccessibility("Experience Expired", "Experience Expired"), new TextWithAccessibility("We’re Sorry, this selection has expired. Please go back to your plan and try again. [FPO]", "We’re Sorry, this selection has expired. Please go back to your plan and try again."), new TextWithAccessibility("Start Over", "Start Over"), new ShowDialog(true), true, true, null, null, null, 448, null)});

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<ExperienceExpiredModel> getValues() {
        return this.values;
    }
}
