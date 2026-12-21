package com.disney.cruise.disneycruise.feature.menu.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pricing.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/Pricing;", "", "", "singlePricing", "", "Lcom/disney/cruise/disneycruise/feature/menu/model/MultiplePricing;", "multiplePricing", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSinglePricing", "setSinglePricing", "(I)V", "Ljava/util/List;", "getMultiplePricing", "()Ljava/util/List;", "setMultiplePricing", "(Ljava/util/List;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Pricing {
    private List<MultiplePricing> multiplePricing;
    private int singlePricing;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pricing)) {
            return false;
        }
        Pricing pricing = (Pricing) other;
        return this.singlePricing == pricing.singlePricing && Intrinsics.areEqual(this.multiplePricing, pricing.multiplePricing);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.singlePricing) * 31;
        List<MultiplePricing> list = this.multiplePricing;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "Pricing(singlePricing=" + this.singlePricing + ", multiplePricing=" + this.multiplePricing + ")";
    }

    public Pricing(int i, List<MultiplePricing> list) {
        this.singlePricing = i;
        this.multiplePricing = list;
    }

    public final List<MultiplePricing> getMultiplePricing() {
        return this.multiplePricing;
    }

    public final int getSinglePricing() {
        return this.singlePricing;
    }
}
