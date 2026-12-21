package D7;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.g, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: GetTicketInfoResponseV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"LD7/g;", "", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "purchaseList", "readingList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "setPurchaseList", "(Ljava/util/List;)V", "b", "setReadingList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetTicketInfoResponseV7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("purchaseList")
    private List<? extends TicketInfoV7> purchaseList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("readingList")
    private List<? extends TicketInfoV7> readingList;

    /* JADX WARN: Multi-variable type inference failed */
    public GetTicketInfoResponseV7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final List<TicketInfoV7> a() {
        return this.purchaseList;
    }

    public final List<TicketInfoV7> b() {
        return this.readingList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTicketInfoResponseV7)) {
            return false;
        }
        GetTicketInfoResponseV7 getTicketInfoResponseV7 = (GetTicketInfoResponseV7) other;
        return C4448t.a(this.purchaseList, getTicketInfoResponseV7.purchaseList) && C4448t.a(this.readingList, getTicketInfoResponseV7.readingList);
    }

    public int hashCode() {
        return (this.purchaseList.hashCode() * 31) + this.readingList.hashCode();
    }

    public String toString() {
        return "GetTicketInfoResponseV7(purchaseList=" + this.purchaseList + ", readingList=" + this.readingList + ")";
    }

    public GetTicketInfoResponseV7(List<? extends TicketInfoV7> purchaseList, List<? extends TicketInfoV7> readingList) {
        C4448t.f(purchaseList, "purchaseList");
        C4448t.f(readingList, "readingList");
        this.purchaseList = purchaseList;
        this.readingList = readingList;
    }

    public /* synthetic */ GetTicketInfoResponseV7(List list, List list2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? C4423q.k() : list2);
    }
}
