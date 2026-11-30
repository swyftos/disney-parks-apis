package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final /* synthetic */ class s implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Objects.nonNull((TotalWithPayments) obj);
    }
}
