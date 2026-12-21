package C8;

import L7.DataUtilization;
import Y7.LoginSession;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.P, reason: from toString */
/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b*\u0010.R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010B\u001a\u0004\b/\u0010D\"\u0004\bG\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010Y\u001a\u0004\b;\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010]\u001a\u0004\bM\u0010^\"\u0004\b_\u0010`R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010a\u001a\u0004\bA\u0010b\"\u0004\bc\u0010dR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010<\u001a\u0004\b5\u0010>\"\u0004\be\u0010@R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010f\u001a\u0004\bS\u0010g\"\u0004\bh\u0010i¨\u0006j"}, d2 = {"LC8/P;", "Lv8/k;", "Lv8/u;", "requestStatus", "LY7/g;", "loginSession", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "userInfo", "", "LM7/e;", "todaysReservations", "LA8/a;", "ignoredActionsError", "actionsError", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlement", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "photosNew", "", "hasVisitedTicket", "LL7/i;", "dataUtilizations", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "radioNodeToken", "<init>", "(Lv8/u;LY7/g;Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;Ljava/util/List;LA8/a;LA8/a;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;Ljava/lang/Boolean;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "j", "()Lv8/u;", "(Lv8/u;)V", "b", "LY7/g;", "g", "()LY7/g;", "u", "(LY7/g;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "o", "()Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;)V", "d", "Ljava/util/List;", "n", "()Ljava/util/List;", "A", "(Ljava/util/List;)V", "e", "LA8/a;", "f", "()LA8/a;", "t", "(LA8/a;)V", "p", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "m", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "l", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "r", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "v", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "s", "(Ljava/lang/Boolean;)V", "q", "Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class User implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private LoginSession loginSession;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private UserInfoRealmObject userInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends M7.e> todaysReservations;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<User> ignoredActionsError;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<User> actionsError;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private ReservationHistoriesResponseV2 reservation;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private FastPassEntitlementResponseV6 fastPassEntitlement;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoNewImageResponse photosNew;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private Boolean hasVisitedTicket;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private List<DataUtilization> dataUtilizations;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private RadioNodeTokenRealmObject radioNodeToken;

    public User() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public final void A(List<? extends M7.e> list) {
        C4448t.f(list, "<set-?>");
        this.todaysReservations = list;
    }

    public final void B(UserInfoRealmObject userInfoRealmObject) {
        this.userInfo = userInfoRealmObject;
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<User> b() {
        return this.actionsError;
    }

    public final List<DataUtilization> c() {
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
        return C4448t.a(this.requestStatus, user.requestStatus) && C4448t.a(this.loginSession, user.loginSession) && C4448t.a(this.userInfo, user.userInfo) && C4448t.a(this.todaysReservations, user.todaysReservations) && C4448t.a(this.ignoredActionsError, user.ignoredActionsError) && C4448t.a(this.actionsError, user.actionsError) && C4448t.a(this.reservation, user.reservation) && C4448t.a(this.ticketGroup, user.ticketGroup) && C4448t.a(this.ticketEntryHistories, user.ticketEntryHistories) && C4448t.a(this.fastPassEntitlement, user.fastPassEntitlement) && C4448t.a(this.photosNew, user.photosNew) && C4448t.a(this.hasVisitedTicket, user.hasVisitedTicket) && C4448t.a(this.dataUtilizations, user.dataUtilizations) && C4448t.a(this.radioNodeToken, user.radioNodeToken);
    }

    public final A8.a<User> f() {
        return this.ignoredActionsError;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final LoginSession getLoginSession() {
        return this.loginSession;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PhotoNewImageResponse getPhotosNew() {
        return this.photosNew;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        LoginSession loginSession = this.loginSession;
        int iHashCode2 = (iHashCode + (loginSession == null ? 0 : loginSession.hashCode())) * 31;
        UserInfoRealmObject userInfoRealmObject = this.userInfo;
        int iHashCode3 = (((iHashCode2 + (userInfoRealmObject == null ? 0 : userInfoRealmObject.hashCode())) * 31) + this.todaysReservations.hashCode()) * 31;
        A8.a<User> aVar = this.ignoredActionsError;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        A8.a<User> aVar2 = this.actionsError;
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

    public final List<M7.e> n() {
        return this.todaysReservations;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final UserInfoRealmObject getUserInfo() {
        return this.userInfo;
    }

    public final void p(A8.a<User> aVar) {
        this.actionsError = aVar;
    }

    public final void q(List<DataUtilization> list) {
        C4448t.f(list, "<set-?>");
        this.dataUtilizations = list;
    }

    public final void r(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6) {
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
    }

    public final void s(Boolean bool) {
        this.hasVisitedTicket = bool;
    }

    public final void t(A8.a<User> aVar) {
        this.ignoredActionsError = aVar;
    }

    public String toString() {
        return "User(requestStatus=" + this.requestStatus + ", loginSession=" + this.loginSession + ", userInfo=" + this.userInfo + ", todaysReservations=" + this.todaysReservations + ", ignoredActionsError=" + this.ignoredActionsError + ", actionsError=" + this.actionsError + ", reservation=" + this.reservation + ", ticketGroup=" + this.ticketGroup + ", ticketEntryHistories=" + this.ticketEntryHistories + ", fastPassEntitlement=" + this.fastPassEntitlement + ", photosNew=" + this.photosNew + ", hasVisitedTicket=" + this.hasVisitedTicket + ", dataUtilizations=" + this.dataUtilizations + ", radioNodeToken=" + this.radioNodeToken + ")";
    }

    public final void u(LoginSession loginSession) {
        this.loginSession = loginSession;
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

    public User(RequestStatus requestStatus, LoginSession loginSession, UserInfoRealmObject userInfoRealmObject, List<? extends M7.e> todaysReservations, A8.a<User> aVar, A8.a<User> aVar2, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, Boolean bool, List<DataUtilization> dataUtilizations, RadioNodeTokenRealmObject radioNodeTokenRealmObject) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(todaysReservations, "todaysReservations");
        C4448t.f(dataUtilizations, "dataUtilizations");
        this.requestStatus = requestStatus;
        this.loginSession = loginSession;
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

    public /* synthetic */ User(RequestStatus requestStatus, LoginSession loginSession, UserInfoRealmObject userInfoRealmObject, List list, A8.a aVar, A8.a aVar2, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, TicketGroupV3 ticketGroupV3, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, Boolean bool, List list2, RadioNodeTokenRealmObject radioNodeTokenRealmObject, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? null : loginSession, (i10 & 4) != 0 ? null : userInfoRealmObject, (i10 & 8) != 0 ? C4423q.k() : list, (i10 & 16) != 0 ? null : aVar, (i10 & 32) != 0 ? null : aVar2, (i10 & 64) != 0 ? null : reservationHistoriesResponseV2, (i10 & 128) != 0 ? null : ticketGroupV3, (i10 & 256) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i10 & 512) != 0 ? null : fastPassEntitlementResponseV6, (i10 & 1024) != 0 ? null : photoNewImageResponse, (i10 & 2048) != 0 ? null : bool, (i10 & 4096) != 0 ? C4423q.k() : list2, (i10 & 8192) != 0 ? null : radioNodeTokenRealmObject);
    }
}
