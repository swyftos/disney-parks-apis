package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3619z2;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: HotelRoomGuideRoute.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "Lio/realm/c0;", "", "startPoint", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeSteps", "", "weight", "<init>", "(Ljava/lang/String;Lio/realm/W;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setStartPoint", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setRouteSteps", "(Lio/realm/W;)V", "c", "I", "Hn", "setWeight", "(I)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoomGuideRoute extends AbstractC3465c0 implements InterfaceC3619z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startPoint")
    private String startPoint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("routeSteps")
    private W<HotelRoomGuideRouteStep> routeSteps;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private int weight;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRoute() {
        this(null, null, 0, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public W<HotelRoomGuideRouteStep> Fn() {
        return getRouteSteps();
    }

    public String Gn() {
        return getStartPoint();
    }

    public int Hn() {
        return getWeight();
    }

    public void Jh(W w10) {
        this.routeSteps = w10;
    }

    /* JADX INFO: renamed from: Qh, reason: from getter */
    public String getStartPoint() {
        return this.startPoint;
    }

    public void Ug(String str) {
        this.startPoint = str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoomGuideRoute)) {
            return false;
        }
        HotelRoomGuideRoute hotelRoomGuideRoute = (HotelRoomGuideRoute) other;
        return C4448t.a(Gn(), hotelRoomGuideRoute.Gn()) && C4448t.a(Fn(), hotelRoomGuideRoute.Fn()) && Hn() == hotelRoomGuideRoute.Hn();
    }

    public int hashCode() {
        return (((Gn().hashCode() * 31) + Fn().hashCode()) * 31) + Integer.hashCode(Hn());
    }

    public void s1(int i10) {
        this.weight = i10;
    }

    public String toString() {
        return "HotelRoomGuideRoute(startPoint=" + Gn() + ", routeSteps=" + Fn() + ", weight=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: ug, reason: from getter */
    public W getRouteSteps() {
        return this.routeSteps;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoomGuideRoute(String str, W w10, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? new W() : w10, (i11 & 4) != 0 ? 0 : i10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRoute(String startPoint, W<HotelRoomGuideRouteStep> routeSteps, int i10) {
        C4448t.f(startPoint, "startPoint");
        C4448t.f(routeSteps, "routeSteps");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Ug(startPoint);
        Jh(routeSteps);
        s1(i10);
    }
}
