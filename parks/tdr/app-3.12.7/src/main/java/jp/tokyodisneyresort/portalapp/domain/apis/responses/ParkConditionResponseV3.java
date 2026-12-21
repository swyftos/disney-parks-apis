package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.I0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ParkConditionResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001a¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkScheduleV2;", "schedules", "", "outsideParkOpenFlg", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketSaleCondition;", "ticketSales", "<init>", "(Lio/realm/W;ZLio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setSchedules", "(Lio/realm/W;)V", "b", "Z", "Fn", "()Z", "setOutsideParkOpenFlg", "(Z)V", "c", "Hn", "setTicketSales", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkConditionResponseV3 extends AbstractC3465c0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("schedules")
    private W<ParkScheduleV2> schedules;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("outsideParkOpenFlg")
    private boolean outsideParkOpenFlg;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ticketSales")
    private W<TicketSaleCondition> ticketSales;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkConditionResponseV3() {
        this(null, false, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Dc(boolean z10) {
        this.outsideParkOpenFlg = z10;
    }

    public boolean Fn() {
        return getOutsideParkOpenFlg();
    }

    public W<ParkScheduleV2> Gn() {
        return getSchedules();
    }

    public W<TicketSaleCondition> Hn() {
        return getTicketSales();
    }

    public void Sh(W w10) {
        this.ticketSales = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkConditionResponseV3)) {
            return false;
        }
        ParkConditionResponseV3 parkConditionResponseV3 = (ParkConditionResponseV3) other;
        return C4448t.a(Gn(), parkConditionResponseV3.Gn()) && Fn() == parkConditionResponseV3.Fn() && C4448t.a(Hn(), parkConditionResponseV3.Hn());
    }

    public int hashCode() {
        return (((Gn().hashCode() * 31) + Boolean.hashCode(Fn())) * 31) + Hn().hashCode();
    }

    public void jb(W w10) {
        this.schedules = w10;
    }

    /* JADX INFO: renamed from: kg, reason: from getter */
    public boolean getOutsideParkOpenFlg() {
        return this.outsideParkOpenFlg;
    }

    /* JADX INFO: renamed from: lk, reason: from getter */
    public W getSchedules() {
        return this.schedules;
    }

    public String toString() {
        return "ParkConditionResponseV3(schedules=" + Gn() + ", outsideParkOpenFlg=" + Fn() + ", ticketSales=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: ze, reason: from getter */
    public W getTicketSales() {
        return this.ticketSales;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkConditionResponseV3(W w10, boolean z10, W w11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? new W() : w11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkConditionResponseV3(W<ParkScheduleV2> schedules, boolean z10, W<TicketSaleCondition> ticketSales) {
        C4448t.f(schedules, "schedules");
        C4448t.f(ticketSales, "ticketSales");
        if (this instanceof o) {
            ((o) this).jj();
        }
        jb(schedules);
        Dc(z10);
        Sh(ticketSales);
    }
}
