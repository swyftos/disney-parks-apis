package L7;

import java.util.Date;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.p0, reason: from toString */
/* JADX INFO: compiled from: RegisterTicketGroupV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"LL7/p0;", "", "", "encryptTicketNo", "ticketOwnershipTypeValue", "", "preDelete", "", "Ljava/util/Date;", "targetDateList", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "c", "setTicketOwnershipTypeValue", "Z", "getPreDelete", "()Z", "setPreDelete", "(Z)V", "d", "Ljava/util/List;", "()Ljava/util/List;", "setTargetDateList", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RegisterTicketGroupV3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("ownership")
    private String ticketOwnershipTypeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("preDelete")
    private boolean preDelete;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("targetDateList")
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

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTicketOwnershipTypeValue() {
        return this.ticketOwnershipTypeValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterTicketGroupV3)) {
            return false;
        }
        RegisterTicketGroupV3 registerTicketGroupV3 = (RegisterTicketGroupV3) other;
        return C4448t.a(this.encryptTicketNo, registerTicketGroupV3.encryptTicketNo) && C4448t.a(this.ticketOwnershipTypeValue, registerTicketGroupV3.ticketOwnershipTypeValue) && this.preDelete == registerTicketGroupV3.preDelete && C4448t.a(this.targetDateList, registerTicketGroupV3.targetDateList);
    }

    public int hashCode() {
        return (((((this.encryptTicketNo.hashCode() * 31) + this.ticketOwnershipTypeValue.hashCode()) * 31) + Boolean.hashCode(this.preDelete)) * 31) + this.targetDateList.hashCode();
    }

    public String toString() {
        return "RegisterTicketGroupV3(encryptTicketNo=" + this.encryptTicketNo + ", ticketOwnershipTypeValue=" + this.ticketOwnershipTypeValue + ", preDelete=" + this.preDelete + ", targetDateList=" + this.targetDateList + ")";
    }

    public RegisterTicketGroupV3(String encryptTicketNo, String ticketOwnershipTypeValue, boolean z10, List<? extends Date> targetDateList) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(ticketOwnershipTypeValue, "ticketOwnershipTypeValue");
        C4448t.f(targetDateList, "targetDateList");
        this.encryptTicketNo = encryptTicketNo;
        this.ticketOwnershipTypeValue = ticketOwnershipTypeValue;
        this.preDelete = z10;
        this.targetDateList = targetDateList;
    }

    public /* synthetic */ RegisterTicketGroupV3(String str, String str2, boolean z10, List list, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "PURCHASE" : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? C4423q.k() : list);
    }
}
