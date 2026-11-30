package com.disney.wdpro.my_plans_ui.util;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/ItineraryComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "<init>", "()V", "compare", "", "uiItineraryItem1", "uiItineraryItem2", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryComparator implements Comparator<UIItineraryItem> {
    @Override // java.util.Comparator
    public int compare(@NotNull UIItineraryItem uiItineraryItem1, @NotNull UIItineraryItem uiItineraryItem2) {
        Intrinsics.checkNotNullParameter(uiItineraryItem1, "uiItineraryItem1");
        Intrinsics.checkNotNullParameter(uiItineraryItem2, "uiItineraryItem2");
        return z.k().g(uiItineraryItem1.getStartDate(), uiItineraryItem2.getStartDate(), d2.natural().nullsLast()).g(Integer.valueOf(uiItineraryItem1.getCommitmentLevel()), Integer.valueOf(uiItineraryItem2.getCommitmentLevel()), d2.natural()).g(uiItineraryItem1.getEndDate(), uiItineraryItem2.getEndDate(), d2.natural().nullsLast()).g(uiItineraryItem1.getName(), uiItineraryItem2.getName(), d2.natural().nullsLast()).g(uiItineraryItem1.getFacilityName(), uiItineraryItem2.getFacilityName(), d2.natural().nullsLast()).j();
    }
}
