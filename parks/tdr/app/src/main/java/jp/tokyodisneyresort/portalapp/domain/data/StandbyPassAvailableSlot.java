package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1506e4;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: StandbyPassAvailableSlot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableSlot;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "an", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Zm", "setEndAt", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassAvailableSlot extends AbstractC1490c0 implements InterfaceC1506e4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableSlot() {
        Date date = null;
        this(date, date, 3, date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    public Date Zm() {
        return getEndAt();
    }

    public Date an() {
        return getStartAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassAvailableSlot)) {
            return false;
        }
        StandbyPassAvailableSlot standbyPassAvailableSlot = (StandbyPassAvailableSlot) other;
        return t.a(an(), standbyPassAvailableSlot.an()) && t.a(Zm(), standbyPassAvailableSlot.Zm());
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Zm().hashCode();
    }

    public String toString() {
        return "StandbyPassAvailableSlot(startAt=" + an() + ", endAt=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassAvailableSlot(Date date, Date date2, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableSlot(Date date, Date date2) {
        t.f(date, "startAt");
        t.f(date2, "endAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        B(date);
        E(date2);
    }
}
