package A7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.G, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAvailableFacilityRequestV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LA7/G;", "", "", "", "encryptTicketNoList", "", "childNum", "<init>", "(Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getEncryptTicketNoList", "()Ljava/util/List;", "setEncryptTicketNoList", "(Ljava/util/List;)V", "b", "I", "getChildNum", "setChildNum", "(I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAvailableFacilityRequestV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNoList")
    private List<String> encryptTicketNoList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("childNum")
    private int childNum;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessAvailableFacilityRequestV2() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailableFacilityRequestV2)) {
            return false;
        }
        PremierAccessAvailableFacilityRequestV2 premierAccessAvailableFacilityRequestV2 = (PremierAccessAvailableFacilityRequestV2) other;
        return C4448t.a(this.encryptTicketNoList, premierAccessAvailableFacilityRequestV2.encryptTicketNoList) && this.childNum == premierAccessAvailableFacilityRequestV2.childNum;
    }

    public int hashCode() {
        return (this.encryptTicketNoList.hashCode() * 31) + Integer.hashCode(this.childNum);
    }

    public String toString() {
        return "PremierAccessAvailableFacilityRequestV2(encryptTicketNoList=" + this.encryptTicketNoList + ", childNum=" + this.childNum + ")";
    }

    public PremierAccessAvailableFacilityRequestV2(List<String> encryptTicketNoList, int i10) {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        this.encryptTicketNoList = encryptTicketNoList;
        this.childNum = i10;
    }

    public /* synthetic */ PremierAccessAvailableFacilityRequestV2(List list, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? C4423q.k() : list, (i11 & 2) != 0 ? 0 : i10);
    }
}
