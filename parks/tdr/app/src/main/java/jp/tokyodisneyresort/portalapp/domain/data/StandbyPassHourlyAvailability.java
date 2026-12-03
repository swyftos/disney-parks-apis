package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1524h4;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: StandbyPassHourlyAvailability.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassHourlyAvailability;", "Lio/realm/c0;", "Ljava/util/Date;", "hour", "", "available", "<init>", "(Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "an", "()Ljava/util/Date;", "setHour", "(Ljava/util/Date;)V", "b", "Z", "Zm", "()Z", "setAvailable", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassHourlyAvailability extends AbstractC1490c0 implements InterfaceC1524h4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("hour")
    private Date hour;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("available")
    private boolean available;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassHourlyAvailability() {
        Date date = null;
        this(date, false, 3, date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void A4(boolean z) {
        this.available = z;
    }

    /* JADX INFO: renamed from: R4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    public boolean Zm() {
        return getAvailable();
    }

    public Date an() {
        return getHour();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassHourlyAvailability)) {
            return false;
        }
        StandbyPassHourlyAvailability standbyPassHourlyAvailability = (StandbyPassHourlyAvailability) other;
        return t.a(an(), standbyPassHourlyAvailability.an()) && Zm() == standbyPassHourlyAvailability.Zm();
    }

    /* JADX INFO: renamed from: h7, reason: from getter */
    public Date getHour() {
        return this.hour;
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Boolean.hashCode(Zm());
    }

    public void tg(Date date) {
        this.hour = date;
    }

    public String toString() {
        return "StandbyPassHourlyAvailability(hour=" + an() + ", available=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassHourlyAvailability(Date date, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassHourlyAvailability(Date date, boolean z) {
        t.f(date, "hour");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        tg(date);
        A4(z);
    }
}
