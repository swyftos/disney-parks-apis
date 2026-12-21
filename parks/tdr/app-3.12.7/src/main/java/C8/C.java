package C8;

import L7.K0;
import O9.PhotoPendingPurchaseData;
import R7.FastPassNonStandardInfoV2;
import android.os.Bundle;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p283v8.RequestStatus;
import p296w8.NoticeSmartKeyData;

/* JADX INFO: compiled from: MyTabContentStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C extends p178n7.a<MyTabContent> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final hc.a<SpotlightResponse> f1125A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final hc.a<PhotoPendingPurchaseData> f1126B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final hc.a<String> f1127C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final hc.a<Boolean> f1128D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final hc.a<FastPassNonStandardInfoV2> f1129E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends M7.e>> f1131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<TicketGroupV3> f1132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<Date> f1133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<List<? extends Date>> f1134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<List<? extends p246sa.l>> f1135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<List<? extends K0>> f1136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<p337za.q<? extends Date, ? extends List<? extends TicketInfoV7>>> f1137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hc.a<A8.a<MyTabContent>> f1138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final hc.a<List<? extends M7.e>> f1139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final hc.a<Integer> f1140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final hc.a<Boolean> f1141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final hc.a<Boolean> f1142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final hc.a<List<? extends SmartKeyRealmObject>> f1143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final hc.a<String> f1144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final hc.a<Boolean> f1145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final hc.a<p246sa.d> f1146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final hc.a<NoticeSmartKeyData> f1147s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final hc.a<ReservationHistoriesResponseV2> f1148t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final hc.a<Bundle> f1149u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> f1150v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final hc.a<FastPassEntitlementResponseV6> f1151w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final hc.a<PhotoNewImageResponse> f1152x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final hc.a<PartyGroup> f1153y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final hc.a<PartyGroup> f1154z;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.A, T] */
    public C() {
        this.f48859a = new MyTabContent();
        this.f1130b = hc.a.B();
        this.f1131c = hc.a.B();
        this.f1132d = hc.a.B();
        this.f1133e = hc.a.B();
        this.f1134f = hc.a.B();
        this.f1135g = hc.a.B();
        this.f1136h = hc.a.B();
        this.f1137i = hc.a.B();
        this.f1138j = hc.a.B();
        this.f1139k = hc.a.B();
        this.f1140l = hc.a.B();
        this.f1141m = hc.a.B();
        this.f1142n = hc.a.B();
        this.f1143o = hc.a.B();
        this.f1144p = hc.a.B();
        this.f1145q = hc.a.B();
        this.f1146r = hc.a.B();
        this.f1147s = hc.a.B();
        this.f1148t = hc.a.B();
        this.f1149u = hc.a.B();
        this.f1150v = hc.a.B();
        this.f1151w = hc.a.B();
        this.f1152x = hc.a.B();
        this.f1153y = hc.a.B();
        this.f1154z = hc.a.B();
        this.f1125A = hc.a.B();
        this.f1126B = hc.a.B();
        this.f1127C = hc.a.B();
        this.f1128D = hc.a.B();
        this.f1129E = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MyTabContent a() {
        MyTabContent myTabContent = new MyTabContent();
        myTabContent.a(((MyTabContent) this.f48859a).getRequestStatus());
        myTabContent.Z(((MyTabContent) this.f48859a).s());
        myTabContent.h0(((MyTabContent) this.f48859a).getTicketGroup());
        myTabContent.b0(((MyTabContent) this.f48859a).getSelectedDate());
        myTabContent.a0(((MyTabContent) this.f48859a).t());
        myTabContent.f0(((MyTabContent) this.f48859a).x());
        myTabContent.i0(((MyTabContent) this.f48859a).A());
        myTabContent.V(((MyTabContent) this.f48859a).o());
        myTabContent.G(((MyTabContent) this.f48859a).b());
        myTabContent.N(((MyTabContent) this.f48859a).g());
        myTabContent.X(((MyTabContent) this.f48859a).getReservationAddPosition());
        myTabContent.Y(((MyTabContent) this.f48859a).getIsReservationExisted());
        myTabContent.M(((MyTabContent) this.f48859a).getIsNeededTicketNotice());
        myTabContent.d0(((MyTabContent) this.f48859a).v());
        myTabContent.Q(((MyTabContent) this.f48859a).getPhotoImageUrl());
        myTabContent.c0(((MyTabContent) this.f48859a).getIsShowPhotoNewBadge());
        myTabContent.R(((MyTabContent) this.f48859a).getPhotoKeyRequestResult());
        myTabContent.O(((MyTabContent) this.f48859a).getNoticeSmartKeyDataList());
        myTabContent.W(((MyTabContent) this.f48859a).getReservation());
        myTabContent.j0(((MyTabContent) this.f48859a).getTvc2Data());
        myTabContent.g0(((MyTabContent) this.f48859a).getTicketEntryHistories());
        myTabContent.J(((MyTabContent) this.f48859a).getFastPassEntitlement());
        myTabContent.S(((MyTabContent) this.f48859a).getPhotoNews());
        myTabContent.I(((MyTabContent) this.f48859a).getExperienceShareGroup());
        myTabContent.L(((MyTabContent) this.f48859a).getInvitedExperienceShareGroup());
        myTabContent.e0(((MyTabContent) this.f48859a).getSpotlightResponse());
        myTabContent.T(((MyTabContent) this.f48859a).getPhotoPendingPurchaseData());
        myTabContent.P(((MyTabContent) this.f48859a).getPendingPurchaseToken());
        myTabContent.H(((MyTabContent) this.f48859a).getIsEnabledRadioNodeOptIn());
        myTabContent.K(((MyTabContent) this.f48859a).getFastPassNonStandardInfo());
        return myTabContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MyTabContent myTabContent) {
        if (myTabContent.getRequestStatus() != null && (((MyTabContent) this.f48859a).getRequestStatus() == null || !((MyTabContent) this.f48859a).getRequestStatus().equals(myTabContent.getRequestStatus()))) {
            ((MyTabContent) this.f48859a).a(myTabContent.getRequestStatus());
            this.f1130b.e(myTabContent.getRequestStatus());
        }
        if (myTabContent.s() != null && (((MyTabContent) this.f48859a).s() == null || !((MyTabContent) this.f48859a).s().equals(myTabContent.s()))) {
            ((MyTabContent) this.f48859a).Z(myTabContent.s());
            this.f1131c.e(myTabContent.s());
        }
        if (((MyTabContent) this.f48859a).getTicketGroup() == null || !((MyTabContent) this.f48859a).getTicketGroup().equals(myTabContent.getTicketGroup())) {
            ((MyTabContent) this.f48859a).h0(myTabContent.getTicketGroup());
            this.f1132d.e(myTabContent.getTicketGroup());
        }
        if (((MyTabContent) this.f48859a).getSelectedDate() == null || !((MyTabContent) this.f48859a).getSelectedDate().equals(myTabContent.getSelectedDate())) {
            ((MyTabContent) this.f48859a).b0(myTabContent.getSelectedDate());
            this.f1133e.e(myTabContent.getSelectedDate());
        }
        if (myTabContent.t() != null && (((MyTabContent) this.f48859a).t() == null || !((MyTabContent) this.f48859a).t().equals(myTabContent.t()))) {
            ((MyTabContent) this.f48859a).a0(myTabContent.t());
            this.f1134f.e(myTabContent.t());
        }
        if (myTabContent.x() != null && (((MyTabContent) this.f48859a).x() == null || !((MyTabContent) this.f48859a).x().equals(myTabContent.x()))) {
            ((MyTabContent) this.f48859a).f0(myTabContent.x());
            this.f1135g.e(myTabContent.x());
        }
        if (myTabContent.A() != null && (((MyTabContent) this.f48859a).A() == null || !((MyTabContent) this.f48859a).A().equals(myTabContent.A()))) {
            ((MyTabContent) this.f48859a).i0(myTabContent.A());
            this.f1136h.e(myTabContent.A());
        }
        if (((MyTabContent) this.f48859a).o() == null || !((MyTabContent) this.f48859a).o().equals(myTabContent.o())) {
            ((MyTabContent) this.f48859a).V(myTabContent.o());
            this.f1137i.e(myTabContent.o());
        }
        if (((MyTabContent) this.f48859a).b() == null || !((MyTabContent) this.f48859a).b().equals(myTabContent.b())) {
            ((MyTabContent) this.f48859a).G(myTabContent.b());
            this.f1138j.e(myTabContent.b());
        }
        if (myTabContent.g() != null && (((MyTabContent) this.f48859a).g() == null || !((MyTabContent) this.f48859a).g().equals(myTabContent.g()))) {
            ((MyTabContent) this.f48859a).N(myTabContent.g());
            this.f1139k.e(myTabContent.g());
        }
        if (((MyTabContent) this.f48859a).getReservationAddPosition() != myTabContent.getReservationAddPosition()) {
            ((MyTabContent) this.f48859a).X(myTabContent.getReservationAddPosition());
            this.f1140l.e(Integer.valueOf(myTabContent.getReservationAddPosition()));
        }
        if (((MyTabContent) this.f48859a).getIsReservationExisted() != myTabContent.getIsReservationExisted()) {
            ((MyTabContent) this.f48859a).Y(myTabContent.getIsReservationExisted());
            this.f1141m.e(Boolean.valueOf(myTabContent.getIsReservationExisted()));
        }
        if (((MyTabContent) this.f48859a).getIsNeededTicketNotice() != myTabContent.getIsNeededTicketNotice()) {
            ((MyTabContent) this.f48859a).M(myTabContent.getIsNeededTicketNotice());
            this.f1142n.e(Boolean.valueOf(myTabContent.getIsNeededTicketNotice()));
        }
        if (myTabContent.v() != null && (((MyTabContent) this.f48859a).v() == null || !((MyTabContent) this.f48859a).v().equals(myTabContent.v()))) {
            ((MyTabContent) this.f48859a).d0(myTabContent.v());
            this.f1143o.e(myTabContent.v());
        }
        if (myTabContent.getPhotoImageUrl() != null && (((MyTabContent) this.f48859a).getPhotoImageUrl() == null || !((MyTabContent) this.f48859a).getPhotoImageUrl().equals(myTabContent.getPhotoImageUrl()))) {
            ((MyTabContent) this.f48859a).Q(myTabContent.getPhotoImageUrl());
            this.f1144p.e(myTabContent.getPhotoImageUrl());
        }
        if (((MyTabContent) this.f48859a).getIsShowPhotoNewBadge() != myTabContent.getIsShowPhotoNewBadge()) {
            ((MyTabContent) this.f48859a).c0(myTabContent.getIsShowPhotoNewBadge());
            this.f1145q.e(Boolean.valueOf(myTabContent.getIsShowPhotoNewBadge()));
        }
        if (myTabContent.getPhotoKeyRequestResult() != null && (((MyTabContent) this.f48859a).getPhotoKeyRequestResult() == null || !((MyTabContent) this.f48859a).getPhotoKeyRequestResult().equals(myTabContent.getPhotoKeyRequestResult()))) {
            ((MyTabContent) this.f48859a).R(myTabContent.getPhotoKeyRequestResult());
            this.f1146r.e(myTabContent.getPhotoKeyRequestResult());
        }
        if (myTabContent.getNoticeSmartKeyDataList() != null && (((MyTabContent) this.f48859a).getNoticeSmartKeyDataList() == null || !((MyTabContent) this.f48859a).getNoticeSmartKeyDataList().equals(myTabContent.getNoticeSmartKeyDataList()))) {
            ((MyTabContent) this.f48859a).O(myTabContent.getNoticeSmartKeyDataList());
            this.f1147s.e(myTabContent.getNoticeSmartKeyDataList());
        }
        if (((MyTabContent) this.f48859a).getReservation() == null || !((MyTabContent) this.f48859a).getReservation().equals(myTabContent.getReservation())) {
            ((MyTabContent) this.f48859a).W(myTabContent.getReservation());
            this.f1148t.e(myTabContent.getReservation());
        }
        if (((MyTabContent) this.f48859a).getTvc2Data() == null || !((MyTabContent) this.f48859a).getTvc2Data().equals(myTabContent.getTvc2Data())) {
            ((MyTabContent) this.f48859a).j0(myTabContent.getTvc2Data());
            this.f1149u.e(myTabContent.getTvc2Data());
        }
        if (((MyTabContent) this.f48859a).getTicketEntryHistories() == null || !((MyTabContent) this.f48859a).getTicketEntryHistories().equals(myTabContent.getTicketEntryHistories())) {
            ((MyTabContent) this.f48859a).g0(myTabContent.getTicketEntryHistories());
            this.f1150v.e(myTabContent.getTicketEntryHistories());
        }
        if (((MyTabContent) this.f48859a).getFastPassEntitlement() == null || !((MyTabContent) this.f48859a).getFastPassEntitlement().equals(myTabContent.getFastPassEntitlement())) {
            ((MyTabContent) this.f48859a).J(myTabContent.getFastPassEntitlement());
            this.f1151w.e(myTabContent.getFastPassEntitlement());
        }
        if (((MyTabContent) this.f48859a).getPhotoNews() == null || !((MyTabContent) this.f48859a).getPhotoNews().equals(myTabContent.getPhotoNews())) {
            ((MyTabContent) this.f48859a).S(myTabContent.getPhotoNews());
            this.f1152x.e(myTabContent.getPhotoNews());
        }
        if (((MyTabContent) this.f48859a).getExperienceShareGroup() == null || !((MyTabContent) this.f48859a).getExperienceShareGroup().equals(myTabContent.getExperienceShareGroup())) {
            ((MyTabContent) this.f48859a).I(myTabContent.getExperienceShareGroup());
            this.f1153y.e(myTabContent.getExperienceShareGroup());
        }
        if (((MyTabContent) this.f48859a).getInvitedExperienceShareGroup() == null || !((MyTabContent) this.f48859a).getInvitedExperienceShareGroup().equals(myTabContent.getInvitedExperienceShareGroup())) {
            ((MyTabContent) this.f48859a).L(myTabContent.getInvitedExperienceShareGroup());
            this.f1154z.e(myTabContent.getInvitedExperienceShareGroup());
        }
        if (((MyTabContent) this.f48859a).getSpotlightResponse() == null || !((MyTabContent) this.f48859a).getSpotlightResponse().equals(myTabContent.getSpotlightResponse())) {
            ((MyTabContent) this.f48859a).e0(myTabContent.getSpotlightResponse());
            this.f1125A.e(myTabContent.getSpotlightResponse());
        }
        if (((MyTabContent) this.f48859a).getPhotoPendingPurchaseData() == null || !((MyTabContent) this.f48859a).getPhotoPendingPurchaseData().equals(myTabContent.getPhotoPendingPurchaseData())) {
            ((MyTabContent) this.f48859a).T(myTabContent.getPhotoPendingPurchaseData());
            this.f1126B.e(myTabContent.getPhotoPendingPurchaseData());
        }
        if (((MyTabContent) this.f48859a).getPendingPurchaseToken() == null || !((MyTabContent) this.f48859a).getPendingPurchaseToken().equals(myTabContent.getPendingPurchaseToken())) {
            ((MyTabContent) this.f48859a).P(myTabContent.getPendingPurchaseToken());
            this.f1127C.e(myTabContent.getPendingPurchaseToken());
        }
        if (((MyTabContent) this.f48859a).getIsEnabledRadioNodeOptIn() != myTabContent.getIsEnabledRadioNodeOptIn()) {
            ((MyTabContent) this.f48859a).H(myTabContent.getIsEnabledRadioNodeOptIn());
            this.f1128D.e(Boolean.valueOf(myTabContent.getIsEnabledRadioNodeOptIn()));
        }
        if (((MyTabContent) this.f48859a).getFastPassNonStandardInfo() == null || !((MyTabContent) this.f48859a).getFastPassNonStandardInfo().equals(myTabContent.getFastPassNonStandardInfo())) {
            ((MyTabContent) this.f48859a).K(myTabContent.getFastPassNonStandardInfo());
            this.f1129E.e(myTabContent.getFastPassNonStandardInfo());
        }
    }
}
