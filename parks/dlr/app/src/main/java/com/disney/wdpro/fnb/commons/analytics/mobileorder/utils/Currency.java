package com.disney.wdpro.fnb.commons.analytics.mobileorder.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", StringUtils.EMPTY, StringUtils.EMPTY, "cents", "<init>", "(I)V", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "(I)Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "I", "a", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "absoluteValue", "b", "centsValue", StringUtils.EMPTY, "c", "()D", "dollarsValue", "Companion", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Currency {
    public static final int $stable = 0;

    @NotNull
    private static final Currency zero = new Currency(0);
    private final int cents;

    public Currency(int i) {
        this.cents = i;
    }

    @NotNull
    public final Currency a() {
        return new Currency(Math.abs(this.cents));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCents() {
        return this.cents;
    }

    public final double c() {
        return ((double) this.cents) / 100.0d;
    }

    @NotNull
    public final Currency d(int other) {
        return new Currency(this.cents * other);
    }

    public boolean equals(@Nullable Object other) {
        int i = this.cents;
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.Currency");
        return i == ((Currency) other).cents;
    }

    public int hashCode() {
        return this.cents;
    }

    @NotNull
    public String toString() {
        return "Currency(cents = " + this.cents + ")";
    }
}
