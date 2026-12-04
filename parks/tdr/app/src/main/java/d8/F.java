package D8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import p066w8.RequestStatus;

/* JADX INFO: compiled from: OtherTabContentStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class F extends r7.a<OtherTabContent> {
    public final hc.a<RequestStatus> b;
    public final hc.a<List<? extends ServiceSpot>> c;
    public final hc.a<Integer> d;
    public final hc.a<List<? extends ServiceSpot>> e;
    public final hc.a<Boolean> f;
    public final hc.a<LatLng> g;

    public F() {
        ((r7.a) this).a = new OtherTabContent();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public OtherTabContent a() {
        OtherTabContent otherTabContent = new OtherTabContent();
        otherTabContent.a(((OtherTabContent) ((r7.a) this).a).getRequestStatus());
        otherTabContent.h(((OtherTabContent) ((r7.a) this).a).b());
        otherTabContent.i(((OtherTabContent) ((r7.a) this).a).getDisplaySize());
        otherTabContent.k(((OtherTabContent) ((r7.a) this).a).f());
        otherTabContent.l(((OtherTabContent) ((r7.a) this).a).getIsShowFooter());
        otherTabContent.j(((OtherTabContent) ((r7.a) this).a).getLatLng());
        return otherTabContent;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(OtherTabContent otherTabContent) {
        if (otherTabContent.getRequestStatus() != null && (((OtherTabContent) ((r7.a) this).a).getRequestStatus() == null || !((OtherTabContent) ((r7.a) this).a).getRequestStatus().equals(otherTabContent.getRequestStatus()))) {
            ((OtherTabContent) ((r7.a) this).a).a(otherTabContent.getRequestStatus());
            this.b.e(otherTabContent.getRequestStatus());
        }
        if (otherTabContent.b() != null && (((OtherTabContent) ((r7.a) this).a).b() == null || !((OtherTabContent) ((r7.a) this).a).b().equals(otherTabContent.b()))) {
            ((OtherTabContent) ((r7.a) this).a).h(otherTabContent.b());
            this.c.e(otherTabContent.b());
        }
        if (((OtherTabContent) ((r7.a) this).a).getDisplaySize() != otherTabContent.getDisplaySize()) {
            ((OtherTabContent) ((r7.a) this).a).i(otherTabContent.getDisplaySize());
            this.d.e(Integer.valueOf(otherTabContent.getDisplaySize()));
        }
        if (otherTabContent.f() != null && (((OtherTabContent) ((r7.a) this).a).f() == null || !((OtherTabContent) ((r7.a) this).a).f().equals(otherTabContent.f()))) {
            ((OtherTabContent) ((r7.a) this).a).k(otherTabContent.f());
            this.e.e(otherTabContent.f());
        }
        if (((OtherTabContent) ((r7.a) this).a).getIsShowFooter() != otherTabContent.getIsShowFooter()) {
            ((OtherTabContent) ((r7.a) this).a).l(otherTabContent.getIsShowFooter());
            this.f.e(Boolean.valueOf(otherTabContent.getIsShowFooter()));
        }
        if (otherTabContent.getLatLng() != null) {
            if (((OtherTabContent) ((r7.a) this).a).getLatLng() == null || !((OtherTabContent) ((r7.a) this).a).getLatLng().equals(otherTabContent.getLatLng())) {
                ((OtherTabContent) ((r7.a) this).a).j(otherTabContent.getLatLng());
                this.g.e(otherTabContent.getLatLng());
            }
        }
    }
}
