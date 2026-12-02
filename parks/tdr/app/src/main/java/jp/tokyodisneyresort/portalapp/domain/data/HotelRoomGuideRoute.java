package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1623w2;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: HotelRoomGuideRoute.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "Lio/realm/c0;", "", "startPoint", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeSteps", "", "weight", "<init>", "(Ljava/lang/String;Lio/realm/W;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setStartPoint", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setRouteSteps", "(Lio/realm/W;)V", "c", "I", "bn", "setWeight", "(I)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoomGuideRoute extends AbstractC1490c0 implements InterfaceC1623w2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startPoint")
    private String startPoint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("routeSteps")
    private W<HotelRoomGuideRouteStep> routeSteps;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("weight")
    private int weight;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRoute() {
        this(null, null, 0, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Bg(String str) {
        this.startPoint = str;
    }

    public W<HotelRoomGuideRouteStep> Zm() {
        return getRouteSteps();
    }

    public String an() {
        return getStartPoint();
    }

    public int bn() {
        return getWeight();
    }

    /* JADX INFO: renamed from: cg, reason: from getter */
    public W getRouteSteps() {
        return this.routeSteps;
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
        return t.a(an(), hotelRoomGuideRoute.an()) && t.a(Zm(), hotelRoomGuideRoute.Zm()) && bn() == hotelRoomGuideRoute.bn();
    }

    public int hashCode() {
        return (((an().hashCode() * 31) + Zm().hashCode()) * 31) + Integer.hashCode(bn());
    }

    public void oh(W w) {
        this.routeSteps = w;
    }

    public void s1(int i) {
        this.weight = i;
    }

    public String toString() {
        return "HotelRoomGuideRoute(startPoint=" + an() + ", routeSteps=" + Zm() + ", weight=" + bn() + ")";
    }

    /* JADX INFO: renamed from: vh, reason: from getter */
    public String getStartPoint() {
        return this.startPoint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoomGuideRoute(String str, W w, int i, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? new W() : w, (i2 & 4) != 0 ? 0 : i);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRoute(String str, W<HotelRoomGuideRouteStep> w, int i) {
        t.f(str, "startPoint");
        t.f(w, "routeSteps");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Bg(str);
        oh(w);
        s1(i);
    }
}
