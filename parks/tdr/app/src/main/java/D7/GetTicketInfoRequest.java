package D7;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.j, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: GetTicketInfoRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0011\u0010\u0015R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0016\u0010\u0015¨\u0006\u0018"}, d2 = {"LD7/j;", "", "", "", "purchase", "reading", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getPurchase", "()Ljava/util/List;", "(Ljava/util/List;)V", "b", "getReading", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetTicketInfoRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("purchase")
    private List<String> purchase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("reading")
    private List<String> reading;

    /* JADX WARN: Illegal instructions before constructor call */
    public GetTicketInfoRequest() {
        List list = null;
        this(list, list, 3, list);
    }

    public final void a(List<String> list) {
        kotlin.jvm.internal.t.f(list, "<set-?>");
        this.purchase = list;
    }

    public final void b(List<String> list) {
        kotlin.jvm.internal.t.f(list, "<set-?>");
        this.reading = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTicketInfoRequest)) {
            return false;
        }
        GetTicketInfoRequest getTicketInfoRequest = (GetTicketInfoRequest) other;
        return kotlin.jvm.internal.t.a(this.purchase, getTicketInfoRequest.purchase) && kotlin.jvm.internal.t.a(this.reading, getTicketInfoRequest.reading);
    }

    public int hashCode() {
        return (this.purchase.hashCode() * 31) + this.reading.hashCode();
    }

    public String toString() {
        return "GetTicketInfoRequest(purchase=" + this.purchase + ", reading=" + this.reading + ")";
    }

    public GetTicketInfoRequest(List<String> list, List<String> list2) {
        kotlin.jvm.internal.t.f(list, "purchase");
        kotlin.jvm.internal.t.f(list2, "reading");
        this.purchase = list;
        this.reading = list2;
    }

    public /* synthetic */ GetTicketInfoRequest(List list, List list2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? kotlin.collections.q.k() : list, (i & 2) != 0 ? kotlin.collections.q.k() : list2);
    }
}
