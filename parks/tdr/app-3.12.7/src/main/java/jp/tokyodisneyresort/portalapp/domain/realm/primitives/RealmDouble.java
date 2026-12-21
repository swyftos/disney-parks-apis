package jp.tokyodisneyresort.portalapp.domain.realm.primitives;

import io.realm.AbstractC3465c0;
import io.realm.R4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: RealmDouble.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmDouble;", "Lio/realm/c0;", "", "value", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "Fn", "()D", "setValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RealmDouble extends AbstractC3465c0 implements R4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private double value;

    /* JADX WARN: Multi-variable type inference failed */
    public RealmDouble() {
        this(0.0d, 1, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public double Fn() {
        return getValue();
    }

    public void ad(double d10) {
        this.value = d10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RealmDouble) && Double.compare(Fn(), ((RealmDouble) other).Fn()) == 0;
    }

    public int hashCode() {
        return Double.hashCode(Fn());
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public double getValue() {
        return this.value;
    }

    public String toString() {
        return "RealmDouble(value=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealmDouble(double d10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        ad(d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RealmDouble(double d10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0.0d : d10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }
}
