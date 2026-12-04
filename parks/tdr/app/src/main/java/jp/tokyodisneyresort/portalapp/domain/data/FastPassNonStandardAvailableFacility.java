package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0719l;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1504e2;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FastPassNonStandardAvailableFacility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001bR\"\u0010\n\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001bR(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardAvailableFacility;", "Lio/realm/c0;", "", "code", "name", "facilityCategoryValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "parkTypeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setCode", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "bn", "setFacilityCategoryValue", "d", "Lio/realm/W;", "Hm", "()Lio/realm/W;", "setImages", "(Lio/realm/W;)V", "e", "mh", "setThumbnail", "f", "cn", "setParkTypeValue", "LO7/l;", "value", "Zm", "()LO7/l;", "setCategory", "(LO7/l;)V", "category", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardAvailableFacility extends AbstractC1490c0 implements InterfaceC1504e2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("code")
    private String code;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("category")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardAvailableFacility() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Ci, reason: from getter */
    public String getCode() {
        return this.code;
    }

    public W<RealmString> Hm() {
        return getImages();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    public void Oj(String str) {
        this.code = str;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void U(W w) {
        this.images = w;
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

    public EnumC0719l Zm() {
        for (EnumC0719l enumC0719l : EnumC0719l.values()) {
            if (t.a(enumC0719l.getValue(), bn())) {
                return enumC0719l;
            }
        }
        return null;
    }

    public String an() {
        return getCode();
    }

    public void b(String str) {
        this.name = str;
    }

    public String bn() {
        return getFacilityCategoryValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public String cn() {
        return getParkTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardAvailableFacility)) {
            return false;
        }
        FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) other;
        return t.a(an(), fastPassNonStandardAvailableFacility.an()) && t.a(getName(), fastPassNonStandardAvailableFacility.getName()) && t.a(bn(), fastPassNonStandardAvailableFacility.bn()) && t.a(Hm(), fastPassNonStandardAvailableFacility.Hm()) && t.a(mh(), fastPassNonStandardAvailableFacility.mh()) && t.a(cn(), fastPassNonStandardAvailableFacility.cn());
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((an().hashCode() * 31) + getName().hashCode()) * 31) + bn().hashCode()) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + cn().hashCode();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String mh() {
        return getThumbnail();
    }

    public String toString() {
        return "FastPassNonStandardAvailableFacility(code=" + an() + ", name=" + getName() + ", facilityCategoryValue=" + bn() + ", images=" + Hm() + ", thumbnail=" + mh() + ", parkTypeValue=" + cn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardAvailableFacility(String str, String str2, String str3, W w, String str4, String str5, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "ATTRACTION" : str3, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? "TDL" : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardAvailableFacility(String str, String str2, String str3, W<RealmString> w, String str4, String str5) {
        t.f(str, "code");
        t.f(str2, "name");
        t.f(str3, "facilityCategoryValue");
        t.f(w, "images");
        t.f(str5, "parkTypeValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Oj(str);
        b(str2);
        V0(str3);
        U(w);
        S(str4);
        l(str5);
    }
}
