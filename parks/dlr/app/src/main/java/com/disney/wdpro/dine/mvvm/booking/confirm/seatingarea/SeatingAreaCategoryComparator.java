package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryRecyclerModel;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaCategoryComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "modelOne", "modelTwo", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaCategoryComparator implements Comparator<SeatingAreaCategoryRecyclerModel> {
    @Override // java.util.Comparator
    public int compare(@NotNull SeatingAreaCategoryRecyclerModel modelOne, @NotNull SeatingAreaCategoryRecyclerModel modelTwo) {
        Intrinsics.checkNotNullParameter(modelOne, "modelOne");
        Intrinsics.checkNotNullParameter(modelTwo, "modelTwo");
        int iCompare = new PriceComparator().compare(modelOne, modelTwo);
        int iCompare2 = new AvailabilityComparator().compare(modelOne, modelTwo);
        return iCompare2 == 0 ? iCompare : iCompare2;
    }
}
