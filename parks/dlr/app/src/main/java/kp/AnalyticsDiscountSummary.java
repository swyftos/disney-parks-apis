package kp;

import com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kp.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lkp/b;", StringUtils.EMPTY, StringUtils.EMPTY, "numberOfDiscounts", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "total", "tax", "discountedTotal", "<init>", "(ILcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "b", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "d", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "c", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsDiscountSummary {
    public static final int $stable = 0;

    @NotNull
    private final Currency discountedTotal;
    private final int numberOfDiscounts;

    @NotNull
    private final Currency tax;

    @NotNull
    private final Currency total;

    public AnalyticsDiscountSummary(int i, @NotNull Currency currency, @NotNull Currency currency2, @NotNull Currency currency3) {
        Intrinsics.checkNotNullParameter(currency, "total");
        Intrinsics.checkNotNullParameter(currency2, "tax");
        Intrinsics.checkNotNullParameter(currency3, "discountedTotal");
        this.numberOfDiscounts = i;
        this.total = currency;
        this.tax = currency2;
        this.discountedTotal = currency3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Currency getDiscountedTotal() {
        return this.discountedTotal;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getNumberOfDiscounts() {
        return this.numberOfDiscounts;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Currency getTax() {
        return this.tax;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Currency getTotal() {
        return this.total;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsDiscountSummary)) {
            return false;
        }
        AnalyticsDiscountSummary analyticsDiscountSummary = (AnalyticsDiscountSummary) other;
        return this.numberOfDiscounts == analyticsDiscountSummary.numberOfDiscounts && Intrinsics.areEqual(this.total, analyticsDiscountSummary.total) && Intrinsics.areEqual(this.tax, analyticsDiscountSummary.tax) && Intrinsics.areEqual(this.discountedTotal, analyticsDiscountSummary.discountedTotal);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.numberOfDiscounts) * 31) + this.total.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.discountedTotal.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsDiscountSummary(numberOfDiscounts=" + this.numberOfDiscounts + ", total=" + this.total + ", tax=" + this.tax + ", discountedTotal=" + this.discountedTotal + ")";
    }
}
