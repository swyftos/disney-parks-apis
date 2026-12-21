package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1451l;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3485f2;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FastPassNonStandardAvailableFacility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001bR\"\u0010\n\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001bR(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardAvailableFacility;", "Lio/realm/c0;", "", "code", "name", "facilityCategoryValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "parkTypeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setCode", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Hn", "setFacilityCategoryValue", "d", "Lio/realm/W;", "mn", "()Lio/realm/W;", "setImages", "(Lio/realm/W;)V", "e", "Hh", "setThumbnail", "f", "In", "setParkTypeValue", "LL7/l;", "value", "Fn", "()LL7/l;", "setCategory", "(LL7/l;)V", "category", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardAvailableFacility extends AbstractC3465c0 implements InterfaceC3485f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("code")
    private String code;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("category")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardAvailableFacility() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public EnumC1451l Fn() {
        for (EnumC1451l enumC1451l : EnumC1451l.values()) {
            if (C4448t.a(enumC1451l.getValue(), Hn())) {
                return enumC1451l;
            }
        }
        return null;
    }

    public String Gn() {
        return getCode();
    }

    public String Hh() {
        return getThumbnail();
    }

    public String Hn() {
        return getFacilityCategoryValue();
    }

    public String In() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void U(W w10) {
        this.images = w10;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: aj, reason: from getter */
    public String getCode() {
        return this.code;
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
        if (!(other instanceof FastPassNonStandardAvailableFacility)) {
            return false;
        }
        FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) other;
        return C4448t.a(Gn(), fastPassNonStandardAvailableFacility.Gn()) && C4448t.a(getName(), fastPassNonStandardAvailableFacility.getName()) && C4448t.a(Hn(), fastPassNonStandardAvailableFacility.Hn()) && C4448t.a(mn(), fastPassNonStandardAvailableFacility.mn()) && C4448t.a(Hh(), fastPassNonStandardAvailableFacility.Hh()) && C4448t.a(In(), fastPassNonStandardAvailableFacility.In());
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((Gn().hashCode() * 31) + getName().hashCode()) * 31) + Hn().hashCode()) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + In().hashCode();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public W<RealmString> mn() {
        return getImages();
    }

    public void ok(String str) {
        this.code = str;
    }

    public String toString() {
        return "FastPassNonStandardAvailableFacility(code=" + Gn() + ", name=" + getName() + ", facilityCategoryValue=" + Hn() + ", images=" + mn() + ", thumbnail=" + Hh() + ", parkTypeValue=" + In() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardAvailableFacility(String str, String str2, String str3, W w10, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "ATTRACTION" : str3, (i10 & 8) != 0 ? new W() : w10, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? "TDL" : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardAvailableFacility(String code, String name, String facilityCategoryValue, W<RealmString> images, String str, String parkTypeValue) {
        C4448t.f(code, "code");
        C4448t.f(name, "name");
        C4448t.f(facilityCategoryValue, "facilityCategoryValue");
        C4448t.f(images, "images");
        C4448t.f(parkTypeValue, "parkTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        ok(code);
        b(name);
        V0(facilityCategoryValue);
        U(images);
        S(str);
        l(parkTypeValue);
    }
}
