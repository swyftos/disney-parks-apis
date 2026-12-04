package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.O, reason: from toString */
/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b*\u0010.R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010B\u001a\u0004\b/\u0010D\"\u0004\bG\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010Y\u001a\u0004\b;\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010]\u001a\u0004\bM\u0010^\"\u0004\b_\u0010`R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010a\u001a\u0004\bA\u0010b\"\u0004\bc\u0010dR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010<\u001a\u0004\b5\u0010>\"\u0004\be\u0010@R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010f\u001a\u0004\bS\u0010g\"\u0004\bh\u0010i¨\u0006j"}, d2 = {"LD8/O;", "Lw8/j;", "Lw8/t;", "requestStatus", "LZ7/g;", "loginSession", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "userInfo", "", "LP7/e;", "todaysReservations", "LB8/a;", "ignoredActionsError", "actionsError", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlement", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "photosNew", "", "hasVisitedTicket", "LO7/i;", "dataUtilizations", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "radioNodeToken", "<init>", "(Lw8/t;LZ7/g;Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;Ljava/util/List;LB8/a;LB8/a;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;Ljava/lang/Boolean;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "j", "()Lw8/t;", "(Lw8/t;)V", "b", "LZ7/g;", "g", "()LZ7/g;", "u", "(LZ7/g;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "o", "()Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;)V", "d", "Ljava/util/List;", "n", "()Ljava/util/List;", "A", "(Ljava/util/List;)V", "e", "LB8/a;", "f", "()LB8/a;", "t", "(LB8/a;)V", "p", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "m", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "l", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "r", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "v", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "s", "(Ljava/lang/Boolean;)V", "q", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class User implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private Z7.g loginSession;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private UserInfoRealmObject userInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private List<? extends P7.e> todaysReservations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private B8.a<User> ignoredActionsError;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private B8.a<User> actionsError;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private ReservationHistoriesResponseV2 reservation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private FastPassEntitlementResponseV6 fastPassEntitlement;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private PhotoNewImageResponse photosNew;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private Boolean hasVisitedTicket;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private List<O7.i> dataUtilizations;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private RadioNodeTokenRealmObject radioNodeToken;

    public User() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public final void A(List<? extends P7.e> list) {
        C1346t.f(list, "<set-?>");
        this.todaysReservations = list;
    }

    public final void B(UserInfoRealmObject userInfoRealmObject) {
        this.userInfo = userInfoRealmObject;
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<User> b() {
        return this.actionsError;
    }

    public final List<O7.i> c() {
        return this.dataUtilizations;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FastPassEntitlementResponseV6 getFastPassEntitlement() {
        return this.fastPassEntitlement;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getHasVisitedTicket() {
        return this.hasVisitedTicket;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return C1346t.a(this.requestStatus, user.requestStatus) && C1346t.a(this.loginSession, user.loginSession) && C1346t.a(this.userInfo, user.userInfo) && C1346t.a(this.todaysReservations, user.todaysReservations) && C1346t.a(this.ignoredActionsError, user.ignoredActionsError) && C1346t.a(this.actionsError, user.actionsError) && C1346t.a(this.reservation, user.reservation) && C1346t.a(this.ticketGroup, user.ticketGroup) && C1346t.a(this.ticketEntryHistories, user.ticketEntryHistories) && C1346t.a(this.fastPassEntitlement, user.fastPassEntitlement) && C1346t.a(this.photosNew, user.photosNew) && C1346t.a(this.hasVisitedTicket, user.hasVisitedTicket) && C1346t.a(this.dataUtilizations, user.dataUtilizations) && C1346t.a(this.radioNodeToken, user.radioNodeToken);
    }

    public final B8.a<User> f() {
        return this.ignoredActionsError;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Z7.g getLoginSession() {
        return this.loginSession;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PhotoNewImageResponse getPhotosNew() {
        return this.photosNew;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        Z7.g gVar = this.loginSession;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        UserInfoRealmObject userInfoRealmObject = this.userInfo;
        int iHashCode3 = (((iHashCode2 + (userInfoRealmObject == null ? 0 : userInfoRealmObject.hashCode())) * 31) + this.todaysReservations.hashCode()) * 31;
        B8.a<User> aVar = this.ignoredActionsError;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        B8.a<User> aVar2 = this.actionsError;
        int iHashCode5 = (iHashCode4 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = this.reservation;
        int iHashCode6 = (iHashCode5 + (reservationHistoriesResponseV2 == null ? 0 : reservationHistoriesResponseV2.hashCode())) * 31;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        int iHashCode7 = (iHashCode6 + (ticketGroupV3 == null ? 0 : ticketGroupV3.hashCode())) * 31;
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = this.ticketEntryHistories;
        int iHashCode8 = (iHashCode7 + (getEntryRequestOfferHistoriesResponseV2 == null ? 0 : getEntryRequestOfferHistoriesResponseV2.hashCode())) * 31;
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = this.fastPassEntitlement;
        int iHashCode9 = (iHashCode8 + (fastPassEntitlementResponseV6 == null ? 0 : fastPassEntitlementResponseV6.hashCode())) * 31;
        PhotoNewImageResponse photoNewImageResponse = this.photosNew;
        int iHashCode10 = (iHashCode9 + (photoNewImageResponse == null ? 0 : photoNewImageResponse.hashCode())) * 31;
        Boolean bool = this.hasVisitedTicket;
        int iHashCode11 = (((iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31) + this.dataUtilizations.hashCode()) * 31;
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = this.radioNodeToken;
        return iHashCode11 + (radioNodeTokenRealmObject != null ? radioNodeTokenRealmObject.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final RadioNodeTokenRealmObject getRadioNodeToken() {
        return this.radioNodeToken;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ReservationHistoriesResponseV2 getReservation() {
        return this.reservation;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public final List<P7.e> n() {
        return this.todaysReservations;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final UserInfoRealmObject getUserInfo() {
        return this.userInfo;
    }

    public final void p(B8.a<User> aVar) {
        this.actionsError = aVar;
    }

    public final void q(List<O7.i> list) {
        C1346t.f(list, "<set-?>");
        this.dataUtilizations = list;
    }

    public final void r(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6) {
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
    }

    public final void s(Boolean bool) {
        this.hasVisitedTicket = bool;
    }

    public final void t(B8.a<User> aVar) {
        this.ignoredActionsError = aVar;
    }

    public String toString() {
        return "User(requestStatus=" + this.requestStatus + ", loginSession=" + this.loginSession + ", userInfo=" + this.userInfo + ", todaysReservations=" + this.todaysReservations + ", ignoredActionsError=" + this.ignoredActionsError + ", actionsError=" + this.actionsError + ", reservation=" + this.reservation + ", ticketGroup=" + this.ticketGroup + ", ticketEntryHistories=" + this.ticketEntryHistories + ", fastPassEntitlement=" + this.fastPassEntitlement + ", photosNew=" + this.photosNew + ", hasVisitedTicket=" + this.hasVisitedTicket + ", dataUtilizations=" + this.dataUtilizations + ", radioNodeToken=" + this.radioNodeToken + ")";
    }

    public final void u(Z7.g gVar) {
        this.loginSession = gVar;
    }

    public final void v(PhotoNewImageResponse photoNewImageResponse) {
        this.photosNew = photoNewImageResponse;
    }

    public final void w(RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        this.radioNodeToken = radioNodeTokenRealmObject;
    }

    public final void x(ReservationHistoriesResponseV2 reservationHistoriesResponseV2) {
        this.reservation = reservationHistoriesResponseV2;
    }

    public final void y(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2) {
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
    }

    public final void z(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public User(RequestStatus requestStatus, Z7.g gVar, UserInfoRealmObject userInfoRealmObject, List<? extends P7.e> todaysReservations, B8.a<User> aVar, B8.a<User> aVar2, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, Boolean bool, List<O7.i> dataUtilizations, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(todaysReservations, "todaysReservations");
        C1346t.f(dataUtilizations, "dataUtilizations");
        this.requestStatus = requestStatus;
        this.loginSession = gVar;
        this.userInfo = userInfoRealmObject;
        this.todaysReservations = todaysReservations;
        this.ignoredActionsError = aVar;
        this.actionsError = aVar2;
        this.reservation = reservationHistoriesResponseV2;
        this.ticketGroup = ticketGroupV3;
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
        this.photosNew = photoNewImageResponse;
        this.hasVisitedTicket = bool;
        this.dataUtilizations = dataUtilizations;
        this.radioNodeToken = radioNodeTokenRealmObject;
    }

    public /* synthetic */ User(RequestStatus requestStatus, Z7.g gVar, UserInfoRealmObject userInfoRealmObject, List list, B8.a aVar, B8.a aVar2, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, Boolean bool, List list2, RadioNodeTokenRealmObject radioNodeTokenRealmObject, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i & 2) != 0 ? null : gVar, (i & 4) != 0 ? null : userInfoRealmObject, (i & 8) != 0 ? C1321q.k() : list, (i & 16) != 0 ? null : aVar, (i & 32) != 0 ? null : aVar2, (i & 64) != 0 ? null : reservationHistoriesResponseV2, (i & 128) != 0 ? null : ticketGroupV3, (i & 256) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i & 512) != 0 ? null : fastPassEntitlementResponseV6, (i & 1024) != 0 ? null : photoNewImageResponse, (i & 2048) != 0 ? null : bool, (i & 4096) != 0 ? C1321q.k() : list2, (i & 8192) != 0 ? null : radioNodeTokenRealmObject);
    }
}
