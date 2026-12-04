package D8;

import O7.K0;
import P9.PhotoPendingPurchaseData;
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
import p066w8.RequestStatus;
import p070x8.NoticeSmartKeyData;

/* JADX INFO: compiled from: MyTabContentStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class B extends r7.a<MyTabContent> {
    public final hc.a<SpotlightResponse> A;
    public final hc.a<PhotoPendingPurchaseData> B;
    public final hc.a<String> C;
    public final hc.a<Boolean> D;
    public final hc.a<U7.o> E;
    public final hc.a<RequestStatus> b;
    public final hc.a<List<? extends P7.e>> c;
    public final hc.a<TicketGroupV3> d;
    public final hc.a<Date> e;
    public final hc.a<List<? extends Date>> f;
    public final hc.a<List<? extends p058ta.l>> g;
    public final hc.a<List<? extends K0>> h;
    public final hc.a<p079za.q<? extends Date, ? extends List<? extends TicketInfoV7>>> i;
    public final hc.a<B8.a<MyTabContent>> j;
    public final hc.a<List<? extends P7.e>> k;
    public final hc.a<Integer> l;
    public final hc.a<Boolean> m;
    public final hc.a<Boolean> n;
    public final hc.a<List<? extends SmartKeyRealmObject>> o;
    public final hc.a<String> p;
    public final hc.a<Boolean> q;
    public final hc.a<p058ta.d> r;
    public final hc.a<NoticeSmartKeyData> s;
    public final hc.a<ReservationHistoriesResponseV2> t;
    public final hc.a<Bundle> u;
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> v;
    public final hc.a<FastPassEntitlementResponseV6> w;
    public final hc.a<PhotoNewImageResponse> x;
    public final hc.a<PartyGroup> y;
    public final hc.a<PartyGroup> z;

    public B() {
        ((r7.a) this).a = new MyTabContent();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
        this.i = hc.a.B();
        this.j = hc.a.B();
        this.k = hc.a.B();
        this.l = hc.a.B();
        this.m = hc.a.B();
        this.n = hc.a.B();
        this.o = hc.a.B();
        this.p = hc.a.B();
        this.q = hc.a.B();
        this.r = hc.a.B();
        this.s = hc.a.B();
        this.t = hc.a.B();
        this.u = hc.a.B();
        this.v = hc.a.B();
        this.w = hc.a.B();
        this.x = hc.a.B();
        this.y = hc.a.B();
        this.z = hc.a.B();
        this.A = hc.a.B();
        this.B = hc.a.B();
        this.C = hc.a.B();
        this.D = hc.a.B();
        this.E = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MyTabContent a() {
        MyTabContent myTabContent = new MyTabContent();
        myTabContent.a(((MyTabContent) ((r7.a) this).a).getRequestStatus());
        myTabContent.X(((MyTabContent) ((r7.a) this).a).r());
        myTabContent.f0(((MyTabContent) ((r7.a) this).a).getTicketGroup());
        myTabContent.Z(((MyTabContent) ((r7.a) this).a).getSelectedDate());
        myTabContent.Y(((MyTabContent) ((r7.a) this).a).s());
        myTabContent.d0(((MyTabContent) ((r7.a) this).a).w());
        myTabContent.g0(((MyTabContent) ((r7.a) this).a).z());
        myTabContent.T(((MyTabContent) ((r7.a) this).a).n());
        myTabContent.F(((MyTabContent) ((r7.a) this).a).b());
        myTabContent.M(((MyTabContent) ((r7.a) this).a).g());
        myTabContent.V(((MyTabContent) ((r7.a) this).a).getReservationAddPosition());
        myTabContent.W(((MyTabContent) ((r7.a) this).a).getIsReservationExisted());
        myTabContent.L(((MyTabContent) ((r7.a) this).a).getIsNeededTicketNotice());
        myTabContent.b0(((MyTabContent) ((r7.a) this).a).u());
        myTabContent.P(((MyTabContent) ((r7.a) this).a).getPhotoImageUrl());
        myTabContent.a0(((MyTabContent) ((r7.a) this).a).getIsShowPhotoNewBadge());
        myTabContent.Q(((MyTabContent) ((r7.a) this).a).getPhotoKeyRequestResult());
        myTabContent.N(((MyTabContent) ((r7.a) this).a).getNoticeSmartKeyDataList());
        myTabContent.U(((MyTabContent) ((r7.a) this).a).getReservation());
        myTabContent.h0(((MyTabContent) ((r7.a) this).a).getTvc2Data());
        myTabContent.e0(((MyTabContent) ((r7.a) this).a).getTicketEntryHistories());
        myTabContent.I(((MyTabContent) ((r7.a) this).a).getFastPassEntitlement());
        myTabContent.R(((MyTabContent) ((r7.a) this).a).getPhotoNews());
        myTabContent.H(((MyTabContent) ((r7.a) this).a).getExperienceShareGroup());
        myTabContent.K(((MyTabContent) ((r7.a) this).a).getInvitedExperienceShareGroup());
        myTabContent.c0(((MyTabContent) ((r7.a) this).a).getSpotlightResponse());
        myTabContent.S(((MyTabContent) ((r7.a) this).a).getPhotoPendingPurchaseData());
        myTabContent.O(((MyTabContent) ((r7.a) this).a).getPendingPurchaseToken());
        myTabContent.G(((MyTabContent) ((r7.a) this).a).getIsEnabledRadioNodeOptIn());
        myTabContent.J(((MyTabContent) ((r7.a) this).a).getFastPassNonStandardInfo());
        return myTabContent;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MyTabContent myTabContent) {
        if (myTabContent.getRequestStatus() != null && (((MyTabContent) ((r7.a) this).a).getRequestStatus() == null || !((MyTabContent) ((r7.a) this).a).getRequestStatus().equals(myTabContent.getRequestStatus()))) {
            ((MyTabContent) ((r7.a) this).a).a(myTabContent.getRequestStatus());
            this.b.e(myTabContent.getRequestStatus());
        }
        if (myTabContent.r() != null && (((MyTabContent) ((r7.a) this).a).r() == null || !((MyTabContent) ((r7.a) this).a).r().equals(myTabContent.r()))) {
            ((MyTabContent) ((r7.a) this).a).X(myTabContent.r());
            this.c.e(myTabContent.r());
        }
        if (((MyTabContent) ((r7.a) this).a).getTicketGroup() == null || !((MyTabContent) ((r7.a) this).a).getTicketGroup().equals(myTabContent.getTicketGroup())) {
            ((MyTabContent) ((r7.a) this).a).f0(myTabContent.getTicketGroup());
            this.d.e(myTabContent.getTicketGroup());
        }
        if (((MyTabContent) ((r7.a) this).a).getSelectedDate() == null || !((MyTabContent) ((r7.a) this).a).getSelectedDate().equals(myTabContent.getSelectedDate())) {
            ((MyTabContent) ((r7.a) this).a).Z(myTabContent.getSelectedDate());
            this.e.e(myTabContent.getSelectedDate());
        }
        if (myTabContent.s() != null && (((MyTabContent) ((r7.a) this).a).s() == null || !((MyTabContent) ((r7.a) this).a).s().equals(myTabContent.s()))) {
            ((MyTabContent) ((r7.a) this).a).Y(myTabContent.s());
            this.f.e(myTabContent.s());
        }
        if (myTabContent.w() != null && (((MyTabContent) ((r7.a) this).a).w() == null || !((MyTabContent) ((r7.a) this).a).w().equals(myTabContent.w()))) {
            ((MyTabContent) ((r7.a) this).a).d0(myTabContent.w());
            this.g.e(myTabContent.w());
        }
        if (myTabContent.z() != null && (((MyTabContent) ((r7.a) this).a).z() == null || !((MyTabContent) ((r7.a) this).a).z().equals(myTabContent.z()))) {
            ((MyTabContent) ((r7.a) this).a).g0(myTabContent.z());
            this.h.e(myTabContent.z());
        }
        if (((MyTabContent) ((r7.a) this).a).n() == null || !((MyTabContent) ((r7.a) this).a).n().equals(myTabContent.n())) {
            ((MyTabContent) ((r7.a) this).a).T(myTabContent.n());
            this.i.e(myTabContent.n());
        }
        if (((MyTabContent) ((r7.a) this).a).b() == null || !((MyTabContent) ((r7.a) this).a).b().equals(myTabContent.b())) {
            ((MyTabContent) ((r7.a) this).a).F(myTabContent.b());
            this.j.e(myTabContent.b());
        }
        if (myTabContent.g() != null && (((MyTabContent) ((r7.a) this).a).g() == null || !((MyTabContent) ((r7.a) this).a).g().equals(myTabContent.g()))) {
            ((MyTabContent) ((r7.a) this).a).M(myTabContent.g());
            this.k.e(myTabContent.g());
        }
        if (((MyTabContent) ((r7.a) this).a).getReservationAddPosition() != myTabContent.getReservationAddPosition()) {
            ((MyTabContent) ((r7.a) this).a).V(myTabContent.getReservationAddPosition());
            this.l.e(Integer.valueOf(myTabContent.getReservationAddPosition()));
        }
        if (((MyTabContent) ((r7.a) this).a).getIsReservationExisted() != myTabContent.getIsReservationExisted()) {
            ((MyTabContent) ((r7.a) this).a).W(myTabContent.getIsReservationExisted());
            this.m.e(Boolean.valueOf(myTabContent.getIsReservationExisted()));
        }
        if (((MyTabContent) ((r7.a) this).a).getIsNeededTicketNotice() != myTabContent.getIsNeededTicketNotice()) {
            ((MyTabContent) ((r7.a) this).a).L(myTabContent.getIsNeededTicketNotice());
            this.n.e(Boolean.valueOf(myTabContent.getIsNeededTicketNotice()));
        }
        if (myTabContent.u() != null && (((MyTabContent) ((r7.a) this).a).u() == null || !((MyTabContent) ((r7.a) this).a).u().equals(myTabContent.u()))) {
            ((MyTabContent) ((r7.a) this).a).b0(myTabContent.u());
            this.o.e(myTabContent.u());
        }
        if (myTabContent.getPhotoImageUrl() != null && (((MyTabContent) ((r7.a) this).a).getPhotoImageUrl() == null || !((MyTabContent) ((r7.a) this).a).getPhotoImageUrl().equals(myTabContent.getPhotoImageUrl()))) {
            ((MyTabContent) ((r7.a) this).a).P(myTabContent.getPhotoImageUrl());
            this.p.e(myTabContent.getPhotoImageUrl());
        }
        if (((MyTabContent) ((r7.a) this).a).getIsShowPhotoNewBadge() != myTabContent.getIsShowPhotoNewBadge()) {
            ((MyTabContent) ((r7.a) this).a).a0(myTabContent.getIsShowPhotoNewBadge());
            this.q.e(Boolean.valueOf(myTabContent.getIsShowPhotoNewBadge()));
        }
        if (myTabContent.getPhotoKeyRequestResult() != null && (((MyTabContent) ((r7.a) this).a).getPhotoKeyRequestResult() == null || !((MyTabContent) ((r7.a) this).a).getPhotoKeyRequestResult().equals(myTabContent.getPhotoKeyRequestResult()))) {
            ((MyTabContent) ((r7.a) this).a).Q(myTabContent.getPhotoKeyRequestResult());
            this.r.e(myTabContent.getPhotoKeyRequestResult());
        }
        if (myTabContent.getNoticeSmartKeyDataList() != null && (((MyTabContent) ((r7.a) this).a).getNoticeSmartKeyDataList() == null || !((MyTabContent) ((r7.a) this).a).getNoticeSmartKeyDataList().equals(myTabContent.getNoticeSmartKeyDataList()))) {
            ((MyTabContent) ((r7.a) this).a).N(myTabContent.getNoticeSmartKeyDataList());
            this.s.e(myTabContent.getNoticeSmartKeyDataList());
        }
        if (((MyTabContent) ((r7.a) this).a).getReservation() == null || !((MyTabContent) ((r7.a) this).a).getReservation().equals(myTabContent.getReservation())) {
            ((MyTabContent) ((r7.a) this).a).U(myTabContent.getReservation());
            this.t.e(myTabContent.getReservation());
        }
        if (((MyTabContent) ((r7.a) this).a).getTvc2Data() == null || !((MyTabContent) ((r7.a) this).a).getTvc2Data().equals(myTabContent.getTvc2Data())) {
            ((MyTabContent) ((r7.a) this).a).h0(myTabContent.getTvc2Data());
            this.u.e(myTabContent.getTvc2Data());
        }
        if (((MyTabContent) ((r7.a) this).a).getTicketEntryHistories() == null || !((MyTabContent) ((r7.a) this).a).getTicketEntryHistories().equals(myTabContent.getTicketEntryHistories())) {
            ((MyTabContent) ((r7.a) this).a).e0(myTabContent.getTicketEntryHistories());
            this.v.e(myTabContent.getTicketEntryHistories());
        }
        if (((MyTabContent) ((r7.a) this).a).getFastPassEntitlement() == null || !((MyTabContent) ((r7.a) this).a).getFastPassEntitlement().equals(myTabContent.getFastPassEntitlement())) {
            ((MyTabContent) ((r7.a) this).a).I(myTabContent.getFastPassEntitlement());
            this.w.e(myTabContent.getFastPassEntitlement());
        }
        if (((MyTabContent) ((r7.a) this).a).getPhotoNews() == null || !((MyTabContent) ((r7.a) this).a).getPhotoNews().equals(myTabContent.getPhotoNews())) {
            ((MyTabContent) ((r7.a) this).a).R(myTabContent.getPhotoNews());
            this.x.e(myTabContent.getPhotoNews());
        }
        if (((MyTabContent) ((r7.a) this).a).getExperienceShareGroup() == null || !((MyTabContent) ((r7.a) this).a).getExperienceShareGroup().equals(myTabContent.getExperienceShareGroup())) {
            ((MyTabContent) ((r7.a) this).a).H(myTabContent.getExperienceShareGroup());
            this.y.e(myTabContent.getExperienceShareGroup());
        }
        if (((MyTabContent) ((r7.a) this).a).getInvitedExperienceShareGroup() == null || !((MyTabContent) ((r7.a) this).a).getInvitedExperienceShareGroup().equals(myTabContent.getInvitedExperienceShareGroup())) {
            ((MyTabContent) ((r7.a) this).a).K(myTabContent.getInvitedExperienceShareGroup());
            this.z.e(myTabContent.getInvitedExperienceShareGroup());
        }
        if (((MyTabContent) ((r7.a) this).a).getSpotlightResponse() == null || !((MyTabContent) ((r7.a) this).a).getSpotlightResponse().equals(myTabContent.getSpotlightResponse())) {
            ((MyTabContent) ((r7.a) this).a).c0(myTabContent.getSpotlightResponse());
            this.A.e(myTabContent.getSpotlightResponse());
        }
        if (((MyTabContent) ((r7.a) this).a).getPhotoPendingPurchaseData() == null || !((MyTabContent) ((r7.a) this).a).getPhotoPendingPurchaseData().equals(myTabContent.getPhotoPendingPurchaseData())) {
            ((MyTabContent) ((r7.a) this).a).S(myTabContent.getPhotoPendingPurchaseData());
            this.B.e(myTabContent.getPhotoPendingPurchaseData());
        }
        if (((MyTabContent) ((r7.a) this).a).getPendingPurchaseToken() == null || !((MyTabContent) ((r7.a) this).a).getPendingPurchaseToken().equals(myTabContent.getPendingPurchaseToken())) {
            ((MyTabContent) ((r7.a) this).a).O(myTabContent.getPendingPurchaseToken());
            this.C.e(myTabContent.getPendingPurchaseToken());
        }
        if (((MyTabContent) ((r7.a) this).a).getIsEnabledRadioNodeOptIn() != myTabContent.getIsEnabledRadioNodeOptIn()) {
            ((MyTabContent) ((r7.a) this).a).G(myTabContent.getIsEnabledRadioNodeOptIn());
            this.D.e(Boolean.valueOf(myTabContent.getIsEnabledRadioNodeOptIn()));
        }
        if (((MyTabContent) ((r7.a) this).a).getFastPassNonStandardInfo() == null || !((MyTabContent) ((r7.a) this).a).getFastPassNonStandardInfo().equals(myTabContent.getFastPassNonStandardInfo())) {
            ((MyTabContent) ((r7.a) this).a).J(myTabContent.getFastPassNonStandardInfo());
            this.E.e(myTabContent.getFastPassNonStandardInfo());
        }
    }
}
