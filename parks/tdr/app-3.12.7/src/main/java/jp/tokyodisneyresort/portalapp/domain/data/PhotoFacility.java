package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3468c3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoFacility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u0018R(\u0010+\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "Lio/realm/c0;", "", "facilityCode", "name", "parkTypeValue", "thumbnail", "facilityImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Gn", "setParkTypeValue", "d", "Hh", "setThumbnail", "e", "Fn", "setFacilityImage", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoFacility extends AbstractC3465c0 implements InterfaceC3468c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("facilityImage")
    private String facilityImage;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoFacility() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getFacilityImage();
    }

    public String Gn() {
        return getParkTypeValue();
    }

    public String Hh() {
        return getThumbnail();
    }

    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Gn())) {
                return n10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    /* JADX INFO: renamed from: Ti, reason: from getter */
    public String getFacilityImage() {
        return this.facilityImage;
    }

    public String a4() {
        return getFacilityCode();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoFacility)) {
            return false;
        }
        PhotoFacility photoFacility = (PhotoFacility) other;
        return C4448t.a(a4(), photoFacility.a4()) && C4448t.a(getName(), photoFacility.getName()) && C4448t.a(Gn(), photoFacility.Gn()) && C4448t.a(Hh(), photoFacility.Hh()) && C4448t.a(Fn(), photoFacility.Fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((a4().hashCode() * 31) + getName().hashCode()) * 31) + Gn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String toString() {
        return "PhotoFacility(facilityCode=" + a4() + ", name=" + getName() + ", parkTypeValue=" + Gn() + ", thumbnail=" + Hh() + ", facilityImage=" + Fn() + ")";
    }

    public void zj(String str) {
        this.facilityImage = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoFacility(String str, String str2, String str3, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "TDL" : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoFacility(String facilityCode, String name, String parkTypeValue, String str, String str2) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(name, "name");
        C4448t.f(parkTypeValue, "parkTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        g(facilityCode);
        b(name);
        l(parkTypeValue);
        S(str);
        zj(str2);
    }
}
