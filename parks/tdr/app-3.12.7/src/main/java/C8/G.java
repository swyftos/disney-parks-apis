package C8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import p283v8.RequestStatus;

/* JADX INFO: compiled from: OtherTabContentStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class G extends p178n7.a<OtherTabContent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends ServiceSpot>> f1168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<Integer> f1169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<List<? extends ServiceSpot>> f1170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<Boolean> f1171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<LatLng> f1172g;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.F, T] */
    public G() {
        this.f48859a = new OtherTabContent();
        this.f1167b = hc.a.B();
        this.f1168c = hc.a.B();
        this.f1169d = hc.a.B();
        this.f1170e = hc.a.B();
        this.f1171f = hc.a.B();
        this.f1172g = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public OtherTabContent a() {
        OtherTabContent otherTabContent = new OtherTabContent();
        otherTabContent.a(((OtherTabContent) this.f48859a).getRequestStatus());
        otherTabContent.h(((OtherTabContent) this.f48859a).b());
        otherTabContent.i(((OtherTabContent) this.f48859a).getDisplaySize());
        otherTabContent.k(((OtherTabContent) this.f48859a).f());
        otherTabContent.l(((OtherTabContent) this.f48859a).getIsShowFooter());
        otherTabContent.j(((OtherTabContent) this.f48859a).getLatLng());
        return otherTabContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(OtherTabContent otherTabContent) {
        if (otherTabContent.getRequestStatus() != null && (((OtherTabContent) this.f48859a).getRequestStatus() == null || !((OtherTabContent) this.f48859a).getRequestStatus().equals(otherTabContent.getRequestStatus()))) {
            ((OtherTabContent) this.f48859a).a(otherTabContent.getRequestStatus());
            this.f1167b.e(otherTabContent.getRequestStatus());
        }
        if (otherTabContent.b() != null && (((OtherTabContent) this.f48859a).b() == null || !((OtherTabContent) this.f48859a).b().equals(otherTabContent.b()))) {
            ((OtherTabContent) this.f48859a).h(otherTabContent.b());
            this.f1168c.e(otherTabContent.b());
        }
        if (((OtherTabContent) this.f48859a).getDisplaySize() != otherTabContent.getDisplaySize()) {
            ((OtherTabContent) this.f48859a).i(otherTabContent.getDisplaySize());
            this.f1169d.e(Integer.valueOf(otherTabContent.getDisplaySize()));
        }
        if (otherTabContent.f() != null && (((OtherTabContent) this.f48859a).f() == null || !((OtherTabContent) this.f48859a).f().equals(otherTabContent.f()))) {
            ((OtherTabContent) this.f48859a).k(otherTabContent.f());
            this.f1170e.e(otherTabContent.f());
        }
        if (((OtherTabContent) this.f48859a).getIsShowFooter() != otherTabContent.getIsShowFooter()) {
            ((OtherTabContent) this.f48859a).l(otherTabContent.getIsShowFooter());
            this.f1171f.e(Boolean.valueOf(otherTabContent.getIsShowFooter()));
        }
        if (otherTabContent.getLatLng() != null) {
            if (((OtherTabContent) this.f48859a).getLatLng() == null || !((OtherTabContent) this.f48859a).getLatLng().equals(otherTabContent.getLatLng())) {
                ((OtherTabContent) this.f48859a).j(otherTabContent.getLatLng());
                this.f1172g.e(otherTabContent.getLatLng());
            }
        }
    }
}
