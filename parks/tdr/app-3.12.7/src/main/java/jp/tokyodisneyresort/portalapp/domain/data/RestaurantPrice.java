package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.J3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RestaurantPrice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantPrice;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TimeDivision;", "timeDivision", "", "lower", "upper", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TimeDivision;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TimeDivision;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/TimeDivision;", "setTimeDivision", "(Ljp/tokyodisneyresort/portalapp/domain/data/TimeDivision;)V", "b", "Ljava/lang/Integer;", "Fn", "()Ljava/lang/Integer;", "setLower", "(Ljava/lang/Integer;)V", "c", "Hn", "setUpper", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantPrice extends AbstractC3465c0 implements J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("timeDivision")
    private TimeDivision timeDivision;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("lower")
    private Integer lower;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("upper")
    private Integer upper;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantPrice() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Ab, reason: from getter */
    public Integer getLower() {
        return this.lower;
    }

    /* JADX INFO: renamed from: Ak, reason: from getter */
    public TimeDivision getTimeDivision() {
        return this.timeDivision;
    }

    public void Ej(Integer num) {
        this.lower = num;
    }

    public Integer Fn() {
        return getLower();
    }

    public TimeDivision Gn() {
        return getTimeDivision();
    }

    public Integer Hn() {
        return getUpper();
    }

    /* JADX INFO: renamed from: Zf, reason: from getter */
    public Integer getUpper() {
        return this.upper;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantPrice)) {
            return false;
        }
        RestaurantPrice restaurantPrice = (RestaurantPrice) other;
        return C4448t.a(Gn(), restaurantPrice.Gn()) && C4448t.a(Fn(), restaurantPrice.Fn()) && C4448t.a(Hn(), restaurantPrice.Hn());
    }

    public int hashCode() {
        return ((((Gn() == null ? 0 : Gn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    public void ih(Integer num) {
        this.upper = num;
    }

    public void rb(TimeDivision timeDivision) {
        this.timeDivision = timeDivision;
    }

    public String toString() {
        return "RestaurantPrice(timeDivision=" + Gn() + ", lower=" + Fn() + ", upper=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantPrice(TimeDivision timeDivision, Integer num, Integer num2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : timeDivision, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantPrice(TimeDivision timeDivision, Integer num, Integer num2) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        rb(timeDivision);
        Ej(num);
        ih(num2);
    }
}
