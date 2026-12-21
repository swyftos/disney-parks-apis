package jp.tokyodisneyresort.portalapp.domain.data;

import L7.G0;
import io.realm.AbstractC3465c0;
import io.realm.internal.o;
import io.realm.z4;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: TicketUsedStatusResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u001fR\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00105\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u0010/\"\u0004\b4\u00101¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "Lio/realm/c0;", "Ljava/util/Date;", "tdlUseDate", "", "ticketTdlAdmissionStatusValue", "tdsUseDate", "ticketTdsAdmissionStatusValue", "", "assumed", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setTdlUseDate", "(Ljava/util/Date;)V", "b", "Ljava/lang/String;", "Kn", "setTicketTdlAdmissionStatusValue", "(Ljava/lang/String;)V", "c", "Jn", "setTdsUseDate", "d", "Ln", "setTicketTdsAdmissionStatusValue", "e", "Z", "Fn", "()Z", "setAssumed", "(Z)V", "LL7/G0;", "value", "Gn", "()LL7/G0;", "setTdlAdmissionStatus", "(LL7/G0;)V", "tdlAdmissionStatus", "In", "setTdsAdmissionStatus", "tdsAdmissionStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketUsedStatusResponseV3 extends AbstractC3465c0 implements z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("tdlUseDate")
    private Date tdlUseDate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("tdlAdmissionStatus")
    private String ticketTdlAdmissionStatusValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("tdsUseDate")
    private Date tdsUseDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("tdsAdmissionStatus")
    private String ticketTdsAdmissionStatusValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("assumed")
    private boolean assumed;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketUsedStatusResponseV3() {
        this(null, null, null, null, false, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Af(Date date) {
        this.tdsUseDate = date;
    }

    /* JADX INFO: renamed from: B7, reason: from getter */
    public boolean getAssumed() {
        return this.assumed;
    }

    /* JADX INFO: renamed from: Dl, reason: from getter */
    public Date getTdlUseDate() {
        return this.tdlUseDate;
    }

    public void Fj(boolean z10) {
        this.assumed = z10;
    }

    public boolean Fn() {
        return getAssumed();
    }

    public void G7(String str) {
        this.ticketTdlAdmissionStatusValue = str;
    }

    public G0 Gn() {
        for (G0 g10 : G0.values()) {
            if (C4448t.a(g10.getValue(), Kn())) {
                return g10;
            }
        }
        return null;
    }

    public Date Hn() {
        return getTdlUseDate();
    }

    public G0 In() {
        for (G0 g10 : G0.values()) {
            if (C4448t.a(g10.getValue(), Ln())) {
                return g10;
            }
        }
        return null;
    }

    public Date Jn() {
        return getTdsUseDate();
    }

    public String Kn() {
        return getTicketTdlAdmissionStatusValue();
    }

    public String Ln() {
        return getTicketTdsAdmissionStatusValue();
    }

    /* JADX INFO: renamed from: Yb, reason: from getter */
    public String getTicketTdsAdmissionStatusValue() {
        return this.ticketTdsAdmissionStatusValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketUsedStatusResponseV3)) {
            return false;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3 = (TicketUsedStatusResponseV3) other;
        return C4448t.a(Hn(), ticketUsedStatusResponseV3.Hn()) && C4448t.a(Kn(), ticketUsedStatusResponseV3.Kn()) && C4448t.a(Jn(), ticketUsedStatusResponseV3.Jn()) && C4448t.a(Ln(), ticketUsedStatusResponseV3.Ln()) && Fn() == ticketUsedStatusResponseV3.Fn();
    }

    public void gm(Date date) {
        this.tdlUseDate = date;
    }

    public int hashCode() {
        return ((((((((Hn() == null ? 0 : Hn().hashCode()) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0)) * 31) + Boolean.hashCode(Fn());
    }

    /* JADX INFO: renamed from: md, reason: from getter */
    public String getTicketTdlAdmissionStatusValue() {
        return this.ticketTdlAdmissionStatusValue;
    }

    public void rc(String str) {
        this.ticketTdsAdmissionStatusValue = str;
    }

    /* JADX INFO: renamed from: sn, reason: from getter */
    public Date getTdsUseDate() {
        return this.tdsUseDate;
    }

    public String toString() {
        return "TicketUsedStatusResponseV3(tdlUseDate=" + Hn() + ", ticketTdlAdmissionStatusValue=" + Kn() + ", tdsUseDate=" + Jn() + ", ticketTdsAdmissionStatusValue=" + Ln() + ", assumed=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketUsedStatusResponseV3(Date date, String str, Date date2, String str2, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : date, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : date2, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketUsedStatusResponseV3(Date date, String str, Date date2, String str2, boolean z10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        gm(date);
        G7(str);
        Af(date2);
        rc(str2);
        Fj(z10);
    }
}
