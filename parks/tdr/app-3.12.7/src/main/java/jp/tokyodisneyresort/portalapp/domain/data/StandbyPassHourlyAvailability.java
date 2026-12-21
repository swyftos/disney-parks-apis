package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3542l4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: StandbyPassHourlyAvailability.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassHourlyAvailability;", "Lio/realm/c0;", "Ljava/util/Date;", "hour", "", "available", "<init>", "(Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Gn", "()Ljava/util/Date;", "setHour", "(Ljava/util/Date;)V", "b", "Z", "Fn", "()Z", "setAvailable", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassHourlyAvailability extends AbstractC3465c0 implements InterfaceC3542l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("hour")
    private Date hour;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("available")
    private boolean available;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassHourlyAvailability() {
        this(null, false, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void A4(boolean z10) {
        this.available = z10;
    }

    public boolean Fn() {
        return getAvailable();
    }

    public Date Gn() {
        return getHour();
    }

    public void Lg(Date date) {
        this.hour = date;
    }

    /* JADX INFO: renamed from: R4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassHourlyAvailability)) {
            return false;
        }
        StandbyPassHourlyAvailability standbyPassHourlyAvailability = (StandbyPassHourlyAvailability) other;
        return C4448t.a(Gn(), standbyPassHourlyAvailability.Gn()) && Fn() == standbyPassHourlyAvailability.Fn();
    }

    public int hashCode() {
        return (Gn().hashCode() * 31) + Boolean.hashCode(Fn());
    }

    /* JADX INFO: renamed from: i7, reason: from getter */
    public Date getHour() {
        return this.hour;
    }

    public String toString() {
        return "StandbyPassHourlyAvailability(hour=" + Gn() + ", available=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassHourlyAvailability(Date date, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassHourlyAvailability(Date hour, boolean z10) {
        C4448t.f(hour, "hour");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Lg(hour);
        A4(z10);
    }
}
