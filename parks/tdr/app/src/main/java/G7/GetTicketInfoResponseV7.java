package G7;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.g, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: GetTicketInfoResponseV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"LG7/g;", "", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "purchaseList", "readingList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "setPurchaseList", "(Ljava/util/List;)V", "b", "setReadingList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetTicketInfoResponseV7 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("purchaseList")
    private List<? extends TicketInfoV7> purchaseList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("readingList")
    private List<? extends TicketInfoV7> readingList;

    /* JADX WARN: Illegal instructions before constructor call */
    public GetTicketInfoResponseV7() {
        List list = null;
        this(list, list, 3, list);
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
        return kotlin.jvm.internal.t.a(this.purchaseList, getTicketInfoResponseV7.purchaseList) && kotlin.jvm.internal.t.a(this.readingList, getTicketInfoResponseV7.readingList);
    }

    public int hashCode() {
        return (this.purchaseList.hashCode() * 31) + this.readingList.hashCode();
    }

    public String toString() {
        return "GetTicketInfoResponseV7(purchaseList=" + this.purchaseList + ", readingList=" + this.readingList + ")";
    }

    public GetTicketInfoResponseV7(List<? extends TicketInfoV7> list, List<? extends TicketInfoV7> list2) {
        kotlin.jvm.internal.t.f(list, "purchaseList");
        kotlin.jvm.internal.t.f(list2, "readingList");
        this.purchaseList = list;
        this.readingList = list2;
    }

    public /* synthetic */ GetTicketInfoResponseV7(List list, List list2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list, (i & 2) != 0 ? kotlin.collections.q.k() : list2);
    }
}
