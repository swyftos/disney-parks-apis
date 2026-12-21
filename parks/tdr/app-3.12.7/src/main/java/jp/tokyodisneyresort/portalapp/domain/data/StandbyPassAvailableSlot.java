package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3505i4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: StandbyPassAvailableSlot.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableSlot;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Gn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Fn", "setEndAt", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassAvailableSlot extends AbstractC3465c0 implements InterfaceC3505i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableSlot() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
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

    public Date Fn() {
        return getEndAt();
    }

    public Date Gn() {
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
        return C4448t.a(Gn(), standbyPassAvailableSlot.Gn()) && C4448t.a(Fn(), standbyPassAvailableSlot.Fn());
    }

    public int hashCode() {
        return (Gn().hashCode() * 31) + Fn().hashCode();
    }

    public String toString() {
        return "StandbyPassAvailableSlot(startAt=" + Gn() + ", endAt=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassAvailableSlot(Date date, Date date2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableSlot(Date startAt, Date endAt) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        B(startAt);
        E(endAt);
    }
}
