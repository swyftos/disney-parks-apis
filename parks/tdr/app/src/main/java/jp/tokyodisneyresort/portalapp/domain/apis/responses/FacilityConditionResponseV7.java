package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1611u0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilityConditionResponseV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "attractions", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "shops", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "snapPhotos", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "an", "setEntertainments", "c", "bn", "setGreetings", "d", "dn", "setShops", "e", "cn", "setRestaurants", "f", "en", "setSnapPhotos", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityConditionResponseV7 extends AbstractC1490c0 implements InterfaceC1611u0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("attractions")
    private W<AttractionConditionV7> attractions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("entertainments")
    private W<EntertainmentConditionV7> entertainments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("greetings")
    private W<GreetingConditionV5> greetings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("shops")
    private W<ShopConditionV5> shops;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("restaurants")
    private W<RestaurantConditionV5> restaurants;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("snapPhotos")
    private W<SnapPhotoConditionV5> snapPhotos;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityConditionResponseV7() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void C2(W w) {
        this.restaurants = w;
    }

    public void E2(W w) {
        this.entertainments = w;
    }

    public void H4(W w) {
        this.snapPhotos = w;
    }

    public void L3(W w) {
        this.shops = w;
    }

    /* JADX INFO: renamed from: Q1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void V3(W w) {
        this.attractions = w;
    }

    public W<AttractionConditionV7> Zm() {
        return getAttractions();
    }

    public W<EntertainmentConditionV7> an() {
        return getEntertainments();
    }

    public W<GreetingConditionV5> bn() {
        return getGreetings();
    }

    public W<RestaurantConditionV5> cn() {
        return getRestaurants();
    }

    public W<ShopConditionV5> dn() {
        return getShops();
    }

    public W<SnapPhotoConditionV5> en() {
        return getSnapPhotos();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityConditionResponseV7)) {
            return false;
        }
        FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) other;
        return t.a(Zm(), facilityConditionResponseV7.Zm()) && t.a(an(), facilityConditionResponseV7.an()) && t.a(bn(), facilityConditionResponseV7.bn()) && t.a(dn(), facilityConditionResponseV7.dn()) && t.a(cn(), facilityConditionResponseV7.cn()) && t.a(en(), facilityConditionResponseV7.en());
    }

    public int hashCode() {
        return (((((((((Zm().hashCode() * 31) + an().hashCode()) * 31) + bn().hashCode()) * 31) + dn().hashCode()) * 31) + cn().hashCode()) * 31) + en().hashCode();
    }

    public void k2(W w) {
        this.greetings = w;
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
        return "FacilityConditionResponseV7(attractions=" + Zm() + ", entertainments=" + an() + ", greetings=" + bn() + ", shops=" + dn() + ", restaurants=" + cn() + ", snapPhotos=" + en() + ")";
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
    public /* synthetic */ FacilityConditionResponseV7(W w, W w2, W w3, W w8, W w9, W w10, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2, (i & 4) != 0 ? new W() : w3, (i & 8) != 0 ? new W() : w8, (i & 16) != 0 ? new W() : w9, (i & 32) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityConditionResponseV7(W<AttractionConditionV7> w, W<EntertainmentConditionV7> w2, W<GreetingConditionV5> w3, W<ShopConditionV5> w8, W<RestaurantConditionV5> w9, W<SnapPhotoConditionV5> w10) {
        t.f(w, "attractions");
        t.f(w2, "entertainments");
        t.f(w3, "greetings");
        t.f(w8, "shops");
        t.f(w9, "restaurants");
        t.f(w10, "snapPhotos");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        V3(w);
        E2(w2);
        k2(w3);
        L3(w8);
        C2(w9);
        H4(w10);
    }
}
