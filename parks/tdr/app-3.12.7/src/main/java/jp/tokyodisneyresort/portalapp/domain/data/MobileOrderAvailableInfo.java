package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.J2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: MobileOrderAvailableInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo;", "Lio/realm/c0;", "", "ticketNo", "", "orderableFlag", "reasonForNotOrdering", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "zh", "Jn", "(Ljava/lang/String;)V", "b", "Z", "Fn", "()Z", "Hn", "(Z)V", "c", "Gn", "In", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderAvailableInfo extends AbstractC3465c0 implements J2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("orderableFlag")
    private boolean orderableFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("reasonForNotOrdering")
    private String reasonForNotOrdering;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableInfo() {
        this(null, false, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public boolean Fn() {
        return getOrderableFlag();
    }

    public String Gn() {
        return getReasonForNotOrdering();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public void Hn(boolean z10) {
        gc(z10);
    }

    public void In(String str) {
        pc(str);
    }

    public void Jn(String str) {
        C4448t.f(str, "<set-?>");
        H(str);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderAvailableInfo)) {
            return false;
        }
        MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) other;
        return C4448t.a(zh(), mobileOrderAvailableInfo.zh()) && Fn() == mobileOrderAvailableInfo.Fn() && C4448t.a(Gn(), mobileOrderAvailableInfo.Gn());
    }

    public void gc(boolean z10) {
        this.orderableFlag = z10;
    }

    public int hashCode() {
        return (((zh().hashCode() * 31) + Boolean.hashCode(Fn())) * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    /* JADX INFO: renamed from: ie, reason: from getter */
    public boolean getOrderableFlag() {
        return this.orderableFlag;
    }

    public void pc(String str) {
        this.reasonForNotOrdering = str;
    }

    public String toString() {
        return "MobileOrderAvailableInfo(ticketNo=" + zh() + ", orderableFlag=" + Fn() + ", reasonForNotOrdering=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: vi, reason: from getter */
    public String getReasonForNotOrdering() {
        return this.reasonForNotOrdering;
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderAvailableInfo(String str, boolean z10, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderAvailableInfo(String ticketNo, boolean z10, String str) {
        C4448t.f(ticketNo, "ticketNo");
        if (this instanceof o) {
            ((o) this).jj();
        }
        H(ticketNo);
        gc(z10);
        pc(str);
    }
}
