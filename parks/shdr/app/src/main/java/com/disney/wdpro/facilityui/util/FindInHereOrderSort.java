package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facilityui.model.NearbyFacility;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FindInHereOrderSort;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/facilityui/model/NearbyFacility;", "<init>", "()V", "compare", "", "o1", "o2", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FindInHereOrderSort implements Comparator<NearbyFacility> {
    @Override // java.util.Comparator
    public int compare(NearbyFacility o1, NearbyFacility o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return ((int) o1.getDistance().doubleValue()) - ((int) o2.getDistance().doubleValue());
    }
}
