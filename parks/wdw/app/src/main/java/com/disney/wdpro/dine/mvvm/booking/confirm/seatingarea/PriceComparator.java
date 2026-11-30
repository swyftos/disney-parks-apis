package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryRecyclerModel;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/PriceComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "modelOne", "modelTwo", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PriceComparator implements Comparator<SeatingAreaCategoryRecyclerModel> {
    @Override // java.util.Comparator
    public int compare(@NotNull SeatingAreaCategoryRecyclerModel modelOne, @NotNull SeatingAreaCategoryRecyclerModel modelTwo) {
        Map<String, String> prices;
        Collection<String> collectionValues;
        String str;
        String strRemovePrefix;
        Collection<String> collectionValues2;
        String str2;
        String strRemovePrefix2;
        Collection<String> collectionValues3;
        String str3;
        Collection<String> collectionValues4;
        String str4;
        Intrinsics.checkNotNullParameter(modelOne, "modelOne");
        Intrinsics.checkNotNullParameter(modelTwo, "modelTwo");
        Map<String, String> prices2 = modelOne.getPrices();
        if ((prices2 != null && (collectionValues4 = prices2.values()) != null && (str4 = (String) CollectionsKt.firstOrNull(collectionValues4)) != null && str4.length() == 0) || ((prices = modelTwo.getPrices()) != null && (collectionValues3 = prices.values()) != null && (str3 = (String) CollectionsKt.firstOrNull(collectionValues3)) != null && str3.length() == 0)) {
            return 0;
        }
        try {
            Map<String, String> prices3 = modelTwo.getPrices();
            Double dValueOf = null;
            Double dValueOf2 = (prices3 == null || (collectionValues2 = prices3.values()) == null || (str2 = (String) CollectionsKt.firstOrNull(collectionValues2)) == null || (strRemovePrefix2 = StringsKt.removePrefix(str2, APCommerceConstants.DOLLAR_SIGN)) == null) ? null : Double.valueOf(Double.parseDouble(strRemovePrefix2));
            Intrinsics.checkNotNull(dValueOf2);
            double dDoubleValue = dValueOf2.doubleValue();
            Map<String, String> prices4 = modelOne.getPrices();
            if (prices4 != null && (collectionValues = prices4.values()) != null && (str = (String) CollectionsKt.firstOrNull(collectionValues)) != null && (strRemovePrefix = StringsKt.removePrefix(str, APCommerceConstants.DOLLAR_SIGN)) != null) {
                dValueOf = Double.valueOf(Double.parseDouble(strRemovePrefix));
            }
            Intrinsics.checkNotNull(dValueOf);
            return Double.compare(dDoubleValue, dValueOf.doubleValue());
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
