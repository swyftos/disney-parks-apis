package yz;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tR\u0011\u0010\f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lyz/a;", "", "", "dollars", "cents", "<init>", "(II)V", "I", "c", "()I", "a", "d", "dollarsAbs", "b", "centsAbs", "", "f", "()Z", "isNegativePrice", "e", "total", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final int cents;
    private final int dollars;

    public a(int i, int i2) {
        this.dollars = i;
        this.cents = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCents() {
        return this.cents;
    }

    public final int b() {
        return (int) Math.abs(this.cents);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDollars() {
        return this.dollars;
    }

    public final int d() {
        return (int) Math.abs(this.dollars);
    }

    public final int e() {
        return (this.dollars * 100) + this.cents;
    }

    public final boolean f() {
        return this.dollars < 0 || this.cents < 0;
    }
}
