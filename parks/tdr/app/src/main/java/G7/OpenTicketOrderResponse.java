package G7;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.o, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OpenTicketOrderResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"LG7/o;", "", "", "encryptTicketNo", "Ljava/util/Date;", "useDate", "originalUseDate", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEncryptTicketNo", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "getUseDate", "()Ljava/util/Date;", "setUseDate", "(Ljava/util/Date;)V", "c", "getOriginalUseDate", "setOriginalUseDate", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenTicketOrderResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("originalUseDate")
    private Date originalUseDate;

    public OpenTicketOrderResponse() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenTicketOrderResponse)) {
            return false;
        }
        OpenTicketOrderResponse openTicketOrderResponse = (OpenTicketOrderResponse) other;
        return kotlin.jvm.internal.t.a(this.encryptTicketNo, openTicketOrderResponse.encryptTicketNo) && kotlin.jvm.internal.t.a(this.useDate, openTicketOrderResponse.useDate) && kotlin.jvm.internal.t.a(this.originalUseDate, openTicketOrderResponse.originalUseDate);
    }

    public int hashCode() {
        int iHashCode = ((this.encryptTicketNo.hashCode() * 31) + this.useDate.hashCode()) * 31;
        Date date = this.originalUseDate;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "OpenTicketOrderResponse(encryptTicketNo=" + this.encryptTicketNo + ", useDate=" + this.useDate + ", originalUseDate=" + this.originalUseDate + ")";
    }

    public OpenTicketOrderResponse(String str, Date date, Date date2) {
        kotlin.jvm.internal.t.f(str, "encryptTicketNo");
        kotlin.jvm.internal.t.f(date, "useDate");
        this.encryptTicketNo = str;
        this.useDate = date;
        this.originalUseDate = date2;
    }

    public /* synthetic */ OpenTicketOrderResponse(String str, Date date, Date date2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? null : date2);
    }
}
