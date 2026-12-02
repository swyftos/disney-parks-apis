package jp.tokyodisneyresort.portalapp.domain.data;

import O7.G0;
import io.realm.AbstractC1490c0;
import io.realm.internal.o;
import io.realm.u4;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: TicketUsedStatusResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u001fR\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00105\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u0010/\"\u0004\b4\u00101¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "Lio/realm/c0;", "Ljava/util/Date;", "tdlUseDate", "", "ticketTdlAdmissionStatusValue", "tdsUseDate", "ticketTdsAdmissionStatusValue", "", "assumed", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setTdlUseDate", "(Ljava/util/Date;)V", "b", "Ljava/lang/String;", "en", "setTicketTdlAdmissionStatusValue", "(Ljava/lang/String;)V", "c", "dn", "setTdsUseDate", "d", "fn", "setTicketTdsAdmissionStatusValue", "e", "Z", "Zm", "()Z", "setAssumed", "(Z)V", "LO7/G0;", "value", "an", "()LO7/G0;", "setTdlAdmissionStatus", "(LO7/G0;)V", "tdlAdmissionStatus", "cn", "setTdsAdmissionStatus", "tdsAdmissionStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketUsedStatusResponseV3 extends AbstractC1490c0 implements u4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("tdlUseDate")
    private Date tdlUseDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("tdlAdmissionStatus")
    private String ticketTdlAdmissionStatusValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("tdsUseDate")
    private Date tdsUseDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("tdsAdmissionStatus")
    private String ticketTdsAdmissionStatusValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("assumed")
    private boolean assumed;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketUsedStatusResponseV3() {
        this(null, null, null, null, false, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Dl(Date date) {
        this.tdlUseDate = date;
    }

    public void E7(String str) {
        this.ticketTdlAdmissionStatusValue = str;
    }

    /* JADX INFO: renamed from: Mm, reason: from getter */
    public Date getTdsUseDate() {
        return this.tdsUseDate;
    }

    /* JADX INFO: renamed from: Nb, reason: from getter */
    public String getTicketTdsAdmissionStatusValue() {
        return this.ticketTdsAdmissionStatusValue;
    }

    /* JADX INFO: renamed from: Zc, reason: from getter */
    public String getTicketTdlAdmissionStatusValue() {
        return this.ticketTdlAdmissionStatusValue;
    }

    public boolean Zm() {
        return getAssumed();
    }

    public G0 an() {
        for (G0 g0 : G0.values()) {
            if (t.a(g0.getValue(), en())) {
                return g0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bl, reason: from getter */
    public Date getTdlUseDate() {
        return this.tdlUseDate;
    }

    public Date bn() {
        return getTdlUseDate();
    }

    public G0 cn() {
        for (G0 g0 : G0.values()) {
            if (t.a(g0.getValue(), fn())) {
                return g0;
            }
        }
        return null;
    }

    public Date dn() {
        return getTdsUseDate();
    }

    public String en() {
        return getTicketTdlAdmissionStatusValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketUsedStatusResponseV3)) {
            return false;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3 = (TicketUsedStatusResponseV3) other;
        return t.a(bn(), ticketUsedStatusResponseV3.bn()) && t.a(en(), ticketUsedStatusResponseV3.en()) && t.a(dn(), ticketUsedStatusResponseV3.dn()) && t.a(fn(), ticketUsedStatusResponseV3.fn()) && Zm() == ticketUsedStatusResponseV3.Zm();
    }

    public void fc(String str) {
        this.ticketTdsAdmissionStatusValue = str;
    }

    public void fj(boolean z) {
        this.assumed = z;
    }

    public String fn() {
        return getTicketTdsAdmissionStatusValue();
    }

    public int hashCode() {
        return ((((((((bn() == null ? 0 : bn().hashCode()) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0)) * 31) + Boolean.hashCode(Zm());
    }

    public void kf(Date date) {
        this.tdsUseDate = date;
    }

    public String toString() {
        return "TicketUsedStatusResponseV3(tdlUseDate=" + bn() + ", ticketTdlAdmissionStatusValue=" + en() + ", tdsUseDate=" + dn() + ", ticketTdsAdmissionStatusValue=" + fn() + ", assumed=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: z7, reason: from getter */
    public boolean getAssumed() {
        return this.assumed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketUsedStatusResponseV3(Date date, String str, Date date2, String str2, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? null : date, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : date2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketUsedStatusResponseV3(Date date, String str, Date date2, String str2, boolean z) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Dl(date);
        E7(str);
        kf(date2);
        fc(str2);
        fj(z);
    }
}
