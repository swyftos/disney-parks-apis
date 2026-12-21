package p179n8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: n8.t, reason: from toString */
/* JADX INFO: compiled from: ReservationTicketSyncResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0014\u0010\u001bR\u001b\u0010\u001e\u001a\f\u0012\b\u0012\u00060\u001cj\u0002`\u001d0\u00048F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001f"}, d2 = {"Ln8/t;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservationResponse", "", "", "registeredTicketEncryptNos", "Ln8/b;", "errors", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "getReservationResponse", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exceptions", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReservationTicketSyncResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ReservationHistoriesResponseV2 reservationResponse;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> registeredTicketEncryptNos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ReservationTicketSyncError> errors;

    public ReservationTicketSyncResult() {
        this(null, null, null, 7, null);
    }

    public final List<ReservationTicketSyncError> a() {
        return this.errors;
    }

    public final List<Exception> b() {
        List<ReservationTicketSyncError> list = this.errors;
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReservationTicketSyncError) it.next()).getException());
        }
        return arrayList;
    }

    public final List<String> c() {
        return this.registeredTicketEncryptNos;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationTicketSyncResult)) {
            return false;
        }
        ReservationTicketSyncResult reservationTicketSyncResult = (ReservationTicketSyncResult) other;
        return C4448t.a(this.reservationResponse, reservationTicketSyncResult.reservationResponse) && C4448t.a(this.registeredTicketEncryptNos, reservationTicketSyncResult.registeredTicketEncryptNos) && C4448t.a(this.errors, reservationTicketSyncResult.errors);
    }

    public int hashCode() {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = this.reservationResponse;
        return ((((reservationHistoriesResponseV2 == null ? 0 : reservationHistoriesResponseV2.hashCode()) * 31) + this.registeredTicketEncryptNos.hashCode()) * 31) + this.errors.hashCode();
    }

    public String toString() {
        return "ReservationTicketSyncResult(reservationResponse=" + this.reservationResponse + ", registeredTicketEncryptNos=" + this.registeredTicketEncryptNos + ", errors=" + this.errors + ")";
    }

    public ReservationTicketSyncResult(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, List<String> registeredTicketEncryptNos, List<ReservationTicketSyncError> errors) {
        C4448t.f(registeredTicketEncryptNos, "registeredTicketEncryptNos");
        C4448t.f(errors, "errors");
        this.reservationResponse = reservationHistoriesResponseV2;
        this.registeredTicketEncryptNos = registeredTicketEncryptNos;
        this.errors = errors;
    }

    public /* synthetic */ ReservationTicketSyncResult(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, List list, List list2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : reservationHistoriesResponseV2, (i10 & 2) != 0 ? C4423q.k() : list, (i10 & 4) != 0 ? C4423q.k() : list2);
    }
}
