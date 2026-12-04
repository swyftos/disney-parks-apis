package O7;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.p0, reason: from toString */
/* JADX INFO: compiled from: RegisterTicketGroupV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u0018\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"LO7/p0;", "", "", "encryptTicketNo", "ticketOwnershipTypeValue", "", "preDelete", "", "Ljava/util/Date;", "targetDateList", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "getTicketOwnershipTypeValue", "setTicketOwnershipTypeValue", "c", "Z", "getPreDelete", "()Z", "setPreDelete", "(Z)V", "d", "Ljava/util/List;", "()Ljava/util/List;", "setTargetDateList", "(Ljava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RegisterTicketGroupV3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("ownership")
    private String ticketOwnershipTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("preDelete")
    private boolean preDelete;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("targetDateList")
    private List<? extends Date> targetDateList;

    public RegisterTicketGroupV3() {
        this(null, null, false, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    public final List<Date> b() {
        return this.targetDateList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterTicketGroupV3)) {
            return false;
        }
        RegisterTicketGroupV3 registerTicketGroupV3 = (RegisterTicketGroupV3) other;
        return kotlin.jvm.internal.t.a(this.encryptTicketNo, registerTicketGroupV3.encryptTicketNo) && kotlin.jvm.internal.t.a(this.ticketOwnershipTypeValue, registerTicketGroupV3.ticketOwnershipTypeValue) && this.preDelete == registerTicketGroupV3.preDelete && kotlin.jvm.internal.t.a(this.targetDateList, registerTicketGroupV3.targetDateList);
    }

    public int hashCode() {
        return (((((this.encryptTicketNo.hashCode() * 31) + this.ticketOwnershipTypeValue.hashCode()) * 31) + Boolean.hashCode(this.preDelete)) * 31) + this.targetDateList.hashCode();
    }

    public String toString() {
        return "RegisterTicketGroupV3(encryptTicketNo=" + this.encryptTicketNo + ", ticketOwnershipTypeValue=" + this.ticketOwnershipTypeValue + ", preDelete=" + this.preDelete + ", targetDateList=" + this.targetDateList + ")";
    }

    public RegisterTicketGroupV3(String str, String str2, boolean z, List<? extends Date> list) {
        kotlin.jvm.internal.t.f(str, "encryptTicketNo");
        kotlin.jvm.internal.t.f(str2, "ticketOwnershipTypeValue");
        kotlin.jvm.internal.t.f(list, "targetDateList");
        this.encryptTicketNo = str;
        this.ticketOwnershipTypeValue = str2;
        this.preDelete = z;
        this.targetDateList = list;
    }

    public /* synthetic */ RegisterTicketGroupV3(String str, String str2, boolean z, List list, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "PURCHASE" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? kotlin.collections.q.k() : list);
    }
}
