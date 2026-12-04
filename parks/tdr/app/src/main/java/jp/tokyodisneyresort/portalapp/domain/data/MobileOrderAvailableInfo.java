package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.F2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: MobileOrderAvailableInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo;", "Lio/realm/c0;", "", "ticketNo", "", "orderableFlag", "reasonForNotOrdering", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "dn", "(Ljava/lang/String;)V", "b", "Z", "Zm", "()Z", "bn", "(Z)V", "c", "an", "cn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderAvailableInfo extends AbstractC1490c0 implements F2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("orderableFlag")
    private boolean orderableFlag;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("reasonForNotOrdering")
    private String reasonForNotOrdering;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableInfo() {
        this(null, false, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    /* JADX INFO: renamed from: Ud, reason: from getter */
    public boolean getOrderableFlag() {
        return this.orderableFlag;
    }

    public void Vb(boolean z) {
        this.orderableFlag = z;
    }

    /* JADX INFO: renamed from: Zh, reason: from getter */
    public String getReasonForNotOrdering() {
        return this.reasonForNotOrdering;
    }

    public boolean Zm() {
        return getOrderableFlag();
    }

    public String an() {
        return getReasonForNotOrdering();
    }

    public void bn(boolean z) {
        Vb(z);
    }

    public void cn(String str) {
        dc(str);
    }

    public void dc(String str) {
        this.reasonForNotOrdering = str;
    }

    public void dn(String str) {
        t.f(str, "<set-?>");
        H(str);
    }

    public String eh() {
        return getTicketNo();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderAvailableInfo)) {
            return false;
        }
        MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) other;
        return t.a(eh(), mobileOrderAvailableInfo.eh()) && Zm() == mobileOrderAvailableInfo.Zm() && t.a(an(), mobileOrderAvailableInfo.an());
    }

    public int hashCode() {
        return (((eh().hashCode() * 31) + Boolean.hashCode(Zm())) * 31) + (an() == null ? 0 : an().hashCode());
    }

    public String toString() {
        return "MobileOrderAvailableInfo(ticketNo=" + eh() + ", orderableFlag=" + Zm() + ", reasonForNotOrdering=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderAvailableInfo(String str, boolean z, String str2, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableInfo(String str, boolean z, String str2) {
        t.f(str, "ticketNo");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        H(str);
        Vb(z);
        dc(str2);
    }
}
