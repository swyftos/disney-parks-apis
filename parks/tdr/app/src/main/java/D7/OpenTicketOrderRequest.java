package D7;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.t, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OpenTicketOrderRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006 "}, d2 = {"LD7/t;", "", "", "encryptTicketNo", "Ljava/util/Date;", "targetDate", "openTicketParkTypeValue", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEncryptTicketNo", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "getTargetDate", "()Ljava/util/Date;", "setTargetDate", "(Ljava/util/Date;)V", "c", "getOpenTicketParkTypeValue", "setOpenTicketParkTypeValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenTicketOrderRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("targetDate")
    private Date targetDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("parkType")
    private String openTicketParkTypeValue;

    public OpenTicketOrderRequest() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenTicketOrderRequest)) {
            return false;
        }
        OpenTicketOrderRequest openTicketOrderRequest = (OpenTicketOrderRequest) other;
        return kotlin.jvm.internal.t.a(this.encryptTicketNo, openTicketOrderRequest.encryptTicketNo) && kotlin.jvm.internal.t.a(this.targetDate, openTicketOrderRequest.targetDate) && kotlin.jvm.internal.t.a(this.openTicketParkTypeValue, openTicketOrderRequest.openTicketParkTypeValue);
    }

    public int hashCode() {
        return (((this.encryptTicketNo.hashCode() * 31) + this.targetDate.hashCode()) * 31) + this.openTicketParkTypeValue.hashCode();
    }

    public String toString() {
        return "OpenTicketOrderRequest(encryptTicketNo=" + this.encryptTicketNo + ", targetDate=" + this.targetDate + ", openTicketParkTypeValue=" + this.openTicketParkTypeValue + ")";
    }

    public OpenTicketOrderRequest(String str, Date date, String str2) {
        kotlin.jvm.internal.t.f(str, "encryptTicketNo");
        kotlin.jvm.internal.t.f(date, "targetDate");
        kotlin.jvm.internal.t.f(str2, "openTicketParkTypeValue");
        this.encryptTicketNo = str;
        this.targetDate = date;
        this.openTicketParkTypeValue = str2;
    }

    public /* synthetic */ OpenTicketOrderRequest(String str, Date date, String str2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? "TDL" : str2);
    }
}
