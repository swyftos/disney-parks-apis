package V7;

import L7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.V, reason: from toString */
/* JADX INFO: compiled from: TicketPostProcessingLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0007\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0019\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"LV7/V;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ticketGroupUpdateException", "entryRequestException", "", "Lsa/l;", "ticketDeleteTypes", "LL7/K0;", "ticketSpecificCategories", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljava/lang/Exception;Ljava/lang/Exception;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "b", "Ljava/lang/Exception;", "d", "()Ljava/lang/Exception;", "Ljava/util/List;", "()Ljava/util/List;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TicketPostProcessingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception ticketGroupUpdateException;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception entryRequestException;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<p246sa.l> ticketDeleteTypes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<K0> ticketSpecificCategories;

    public TicketPostProcessingResult() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getEntryRequestException() {
        return this.entryRequestException;
    }

    public final List<p246sa.l> b() {
        return this.ticketDeleteTypes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Exception getTicketGroupUpdateException() {
        return this.ticketGroupUpdateException;
    }

    public final List<K0> e() {
        return this.ticketSpecificCategories;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketPostProcessingResult)) {
            return false;
        }
        TicketPostProcessingResult ticketPostProcessingResult = (TicketPostProcessingResult) other;
        return C4448t.a(this.ticketEntryHistories, ticketPostProcessingResult.ticketEntryHistories) && C4448t.a(this.ticketGroupUpdateException, ticketPostProcessingResult.ticketGroupUpdateException) && C4448t.a(this.entryRequestException, ticketPostProcessingResult.entryRequestException) && C4448t.a(this.ticketDeleteTypes, ticketPostProcessingResult.ticketDeleteTypes) && C4448t.a(this.ticketSpecificCategories, ticketPostProcessingResult.ticketSpecificCategories);
    }

    public int hashCode() {
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = this.ticketEntryHistories;
        int iHashCode = (getEntryRequestOfferHistoriesResponseV2 == null ? 0 : getEntryRequestOfferHistoriesResponseV2.hashCode()) * 31;
        Exception exc = this.ticketGroupUpdateException;
        int iHashCode2 = (iHashCode + (exc == null ? 0 : exc.hashCode())) * 31;
        Exception exc2 = this.entryRequestException;
        return ((((iHashCode2 + (exc2 != null ? exc2.hashCode() : 0)) * 31) + this.ticketDeleteTypes.hashCode()) * 31) + this.ticketSpecificCategories.hashCode();
    }

    public String toString() {
        return "TicketPostProcessingResult(ticketEntryHistories=" + this.ticketEntryHistories + ", ticketGroupUpdateException=" + this.ticketGroupUpdateException + ", entryRequestException=" + this.entryRequestException + ", ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketPostProcessingResult(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, Exception exc, Exception exc2, List<? extends p246sa.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories) {
        C4448t.f(ticketDeleteTypes, "ticketDeleteTypes");
        C4448t.f(ticketSpecificCategories, "ticketSpecificCategories");
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
        this.ticketGroupUpdateException = exc;
        this.entryRequestException = exc2;
        this.ticketDeleteTypes = ticketDeleteTypes;
        this.ticketSpecificCategories = ticketSpecificCategories;
    }

    public /* synthetic */ TicketPostProcessingResult(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, Exception exc, Exception exc2, List list, List list2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i10 & 2) != 0 ? null : exc, (i10 & 4) != 0 ? null : exc2, (i10 & 8) != 0 ? C4423q.k() : list, (i10 & 16) != 0 ? C4423q.k() : list2);
    }
}
