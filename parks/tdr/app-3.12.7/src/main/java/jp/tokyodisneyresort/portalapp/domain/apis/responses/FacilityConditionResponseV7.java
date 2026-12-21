package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3591u0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilityConditionResponseV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "attractions", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "shops", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "snapPhotos", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "Gn", "setEntertainments", "c", "Hn", "setGreetings", "d", "Jn", "setShops", "e", "In", "setRestaurants", "f", "Kn", "setSnapPhotos", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityConditionResponseV7 extends AbstractC3465c0 implements InterfaceC3591u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("attractions")
    private W<AttractionConditionV7> attractions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("entertainments")
    private W<EntertainmentConditionV7> entertainments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("greetings")
    private W<GreetingConditionV5> greetings;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("shops")
    private W<ShopConditionV5> shops;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("restaurants")
    private W<RestaurantConditionV5> restaurants;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("snapPhotos")
    private W<SnapPhotoConditionV5> snapPhotos;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityConditionResponseV7() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void C2(W w10) {
        this.restaurants = w10;
    }

    public void E2(W w10) {
        this.entertainments = w10;
    }

    public W<AttractionConditionV7> Fn() {
        return getAttractions();
    }

    public W<EntertainmentConditionV7> Gn() {
        return getEntertainments();
    }

    public void H4(W w10) {
        this.snapPhotos = w10;
    }

    public W<GreetingConditionV5> Hn() {
        return getGreetings();
    }

    public W<RestaurantConditionV5> In() {
        return getRestaurants();
    }

    public W<ShopConditionV5> Jn() {
        return getShops();
    }

    public W<SnapPhotoConditionV5> Kn() {
        return getSnapPhotos();
    }

    public void L3(W w10) {
        this.shops = w10;
    }

    /* JADX INFO: renamed from: S1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void V3(W w10) {
        this.attractions = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityConditionResponseV7)) {
            return false;
        }
        FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) other;
        return C4448t.a(Fn(), facilityConditionResponseV7.Fn()) && C4448t.a(Gn(), facilityConditionResponseV7.Gn()) && C4448t.a(Hn(), facilityConditionResponseV7.Hn()) && C4448t.a(Jn(), facilityConditionResponseV7.Jn()) && C4448t.a(In(), facilityConditionResponseV7.In()) && C4448t.a(Kn(), facilityConditionResponseV7.Kn());
    }

    public int hashCode() {
        return (((((((((Fn().hashCode() * 31) + Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + Jn().hashCode()) * 31) + In().hashCode()) * 31) + Kn().hashCode();
    }

    public void k2(W w10) {
        this.greetings = w10;
    }

    /* JADX INFO: renamed from: l3, reason: from getter */
    public W getShops() {
        return this.shops;
    }

    /* JADX INFO: renamed from: p2, reason: from getter */
    public W getEntertainments() {
        return this.entertainments;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public W getRestaurants() {
        return this.restaurants;
    }

    public String toString() {
        return "FacilityConditionResponseV7(attractions=" + Fn() + ", entertainments=" + Gn() + ", greetings=" + Hn() + ", shops=" + Jn() + ", restaurants=" + In() + ", snapPhotos=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: v4, reason: from getter */
    public W getSnapPhotos() {
        return this.snapPhotos;
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public W getAttractions() {
        return this.attractions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityConditionResponseV7(W w10, W w11, W w12, W w13, W w14, W w15, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11, (i10 & 4) != 0 ? new W() : w12, (i10 & 8) != 0 ? new W() : w13, (i10 & 16) != 0 ? new W() : w14, (i10 & 32) != 0 ? new W() : w15);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityConditionResponseV7(W<AttractionConditionV7> attractions, W<EntertainmentConditionV7> entertainments, W<GreetingConditionV5> greetings, W<ShopConditionV5> shops, W<RestaurantConditionV5> restaurants, W<SnapPhotoConditionV5> snapPhotos) {
        C4448t.f(attractions, "attractions");
        C4448t.f(entertainments, "entertainments");
        C4448t.f(greetings, "greetings");
        C4448t.f(shops, "shops");
        C4448t.f(restaurants, "restaurants");
        C4448t.f(snapPhotos, "snapPhotos");
        if (this instanceof o) {
            ((o) this).jj();
        }
        V3(attractions);
        E2(entertainments);
        k2(greetings);
        L3(shops);
        C2(restaurants);
        H4(snapPhotos);
    }
}
