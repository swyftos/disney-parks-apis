package D8;

import O7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p051r9.IgnoredLoadingError;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.s, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LoadingScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b#\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u00102R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u00100\"\u0004\b7\u00102R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u00108\u001a\u0004\b(\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>\"\u0004\b?\u0010@R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bF\u0010H\"\u0004\bI\u0010JR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010K\u001a\u0004\b5\u0010L\"\u0004\bM\u0010N¨\u0006O"}, d2 = {"LD8/s;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "hasFinishedLoading", "", "Lr9/a;", "ignoredExceptions", "Lta/l;", "ticketDeleteTypes", "LO7/K0;", "ticketSpecificCategories", "LB8/a;", "actionsError", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "photosNew", "<init>", "(Lw8/t;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;LB8/a;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "f", "()Lw8/t;", "(Lw8/t;)V", "b", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "m", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "d", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "h", "q", "e", "k", "t", "LB8/a;", "()LB8/a;", "l", "(LB8/a;)V", "g", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "s", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "r", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "o", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class LoadingScreen implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private Boolean hasFinishedLoading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private List<IgnoredLoadingError> ignoredExceptions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private List<? extends p058ta.l> ticketDeleteTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private List<? extends K0> ticketSpecificCategories;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private B8.a<LoadingScreen> actionsError;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private ReservationHistoriesResponseV2 reservation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private PhotoNewImageResponse photosNew;

    public LoadingScreen() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<LoadingScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getHasFinishedLoading() {
        return this.hasFinishedLoading;
    }

    public final List<IgnoredLoadingError> d() {
        return this.ignoredExceptions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PhotoNewImageResponse getPhotosNew() {
        return this.photosNew;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingScreen)) {
            return false;
        }
        LoadingScreen loadingScreen = (LoadingScreen) other;
        return C1346t.a(this.requestStatus, loadingScreen.requestStatus) && C1346t.a(this.hasFinishedLoading, loadingScreen.hasFinishedLoading) && C1346t.a(this.ignoredExceptions, loadingScreen.ignoredExceptions) && C1346t.a(this.ticketDeleteTypes, loadingScreen.ticketDeleteTypes) && C1346t.a(this.ticketSpecificCategories, loadingScreen.ticketSpecificCategories) && C1346t.a(this.actionsError, loadingScreen.actionsError) && C1346t.a(this.reservation, loadingScreen.reservation) && C1346t.a(this.ticketGroup, loadingScreen.ticketGroup) && C1346t.a(this.ticketEntryHistories, loadingScreen.ticketEntryHistories) && C1346t.a(this.photosNew, loadingScreen.photosNew);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ReservationHistoriesResponseV2 getReservation() {
        return this.reservation;
    }

    public final List<p058ta.l> h() {
        return this.ticketDeleteTypes;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        Boolean bool = this.hasFinishedLoading;
        int iHashCode2 = (((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.ignoredExceptions.hashCode()) * 31) + this.ticketDeleteTypes.hashCode()) * 31) + this.ticketSpecificCategories.hashCode()) * 31;
        B8.a<LoadingScreen> aVar = this.actionsError;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = this.reservation;
        int iHashCode4 = (iHashCode3 + (reservationHistoriesResponseV2 == null ? 0 : reservationHistoriesResponseV2.hashCode())) * 31;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        int iHashCode5 = (iHashCode4 + (ticketGroupV3 == null ? 0 : ticketGroupV3.hashCode())) * 31;
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = this.ticketEntryHistories;
        int iHashCode6 = (iHashCode5 + (getEntryRequestOfferHistoriesResponseV2 == null ? 0 : getEntryRequestOfferHistoriesResponseV2.hashCode())) * 31;
        PhotoNewImageResponse photoNewImageResponse = this.photosNew;
        return iHashCode6 + (photoNewImageResponse != null ? photoNewImageResponse.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public final List<K0> k() {
        return this.ticketSpecificCategories;
    }

    public final void l(B8.a<LoadingScreen> aVar) {
        this.actionsError = aVar;
    }

    public final void m(Boolean bool) {
        this.hasFinishedLoading = bool;
    }

    public final void n(List<IgnoredLoadingError> list) {
        C1346t.f(list, "<set-?>");
        this.ignoredExceptions = list;
    }

    public final void o(PhotoNewImageResponse photoNewImageResponse) {
        this.photosNew = photoNewImageResponse;
    }

    public final void p(ReservationHistoriesResponseV2 reservationHistoriesResponseV2) {
        this.reservation = reservationHistoriesResponseV2;
    }

    public final void q(List<? extends p058ta.l> list) {
        C1346t.f(list, "<set-?>");
        this.ticketDeleteTypes = list;
    }

    public final void r(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2) {
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
    }

    public final void s(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public final void t(List<? extends K0> list) {
        C1346t.f(list, "<set-?>");
        this.ticketSpecificCategories = list;
    }

    public String toString() {
        return "LoadingScreen(requestStatus=" + this.requestStatus + ", hasFinishedLoading=" + this.hasFinishedLoading + ", ignoredExceptions=" + this.ignoredExceptions + ", ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ", actionsError=" + this.actionsError + ", reservation=" + this.reservation + ", ticketGroup=" + this.ticketGroup + ", ticketEntryHistories=" + this.ticketEntryHistories + ", photosNew=" + this.photosNew + ")";
    }

    public LoadingScreen(RequestStatus requestStatus, Boolean bool, List<IgnoredLoadingError> ignoredExceptions, List<? extends p058ta.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories, B8.a<LoadingScreen> aVar, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, PhotoNewImageResponse photoNewImageResponse) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(ignoredExceptions, "ignoredExceptions");
        C1346t.f(ticketDeleteTypes, "ticketDeleteTypes");
        C1346t.f(ticketSpecificCategories, "ticketSpecificCategories");
        this.requestStatus = requestStatus;
        this.hasFinishedLoading = bool;
        this.ignoredExceptions = ignoredExceptions;
        this.ticketDeleteTypes = ticketDeleteTypes;
        this.ticketSpecificCategories = ticketSpecificCategories;
        this.actionsError = aVar;
        this.reservation = reservationHistoriesResponseV2;
        this.ticketGroup = ticketGroupV3;
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
        this.photosNew = photoNewImageResponse;
    }

    public /* synthetic */ LoadingScreen(RequestStatus requestStatus, Boolean bool, List list, List list2, List list3, B8.a aVar, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, PhotoNewImageResponse photoNewImageResponse, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? C1321q.k() : list, (i & 8) != 0 ? C1321q.k() : list2, (i & 16) != 0 ? C1321q.k() : list3, (i & 32) != 0 ? null : aVar, (i & 64) != 0 ? null : reservationHistoriesResponseV2, (i & 128) != 0 ? null : ticketGroupV3, (i & 256) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i & 512) != 0 ? null : photoNewImageResponse);
    }
}
