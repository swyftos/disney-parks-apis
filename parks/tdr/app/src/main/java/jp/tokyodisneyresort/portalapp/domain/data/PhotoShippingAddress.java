package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1529i3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoShippingAddress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001bR\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001bR\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001bR\"\u0010\n\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u001b¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "Lio/realm/c0;", "", "lastName", "firstName", "kana", "postalCode", "state", "city", "addressLine", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "dn", "setLastName", "(Ljava/lang/String;)V", "b", "bn", "setFirstName", "c", "cn", "setKana", "d", "fn", "setPostalCode", "e", "gn", "setState", "f", "an", "setCity", "g", "Zm", "setAddressLine", "h", "en", "setPhoneNumber", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoShippingAddress extends AbstractC1490c0 implements InterfaceC1529i3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("kana")
    private String kana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("postalCode")
    private String postalCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("state")
    private String state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("city")
    private String city;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("addressLine")
    private String addressLine;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("phoneNumber")
    private String phoneNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoShippingAddress() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void A2(String str) {
        this.addressLine = str;
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void Q2(String str) {
        this.kana = str;
    }

    public void T1(String str) {
        this.state = str;
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public String Zm() {
        return getAddressLine();
    }

    public String an() {
        return getCity();
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public String getCity() {
        return this.city;
    }

    public String bn() {
        return getFirstName();
    }

    public void c2(String str) {
        this.postalCode = str;
    }

    public String cn() {
        return getKana();
    }

    public String dn() {
        return getLastName();
    }

    public String en() {
        return getPhoneNumber();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoShippingAddress)) {
            return false;
        }
        PhotoShippingAddress photoShippingAddress = (PhotoShippingAddress) other;
        return t.a(dn(), photoShippingAddress.dn()) && t.a(bn(), photoShippingAddress.bn()) && t.a(cn(), photoShippingAddress.cn()) && t.a(fn(), photoShippingAddress.fn()) && t.a(gn(), photoShippingAddress.gn()) && t.a(an(), photoShippingAddress.an()) && t.a(Zm(), photoShippingAddress.Zm()) && t.a(en(), photoShippingAddress.en());
    }

    public String fn() {
        return getPostalCode();
    }

    public String gn() {
        return getState();
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        return (((((((((((((dn().hashCode() * 31) + bn().hashCode()) * 31) + cn().hashCode()) * 31) + fn().hashCode()) * 31) + gn().hashCode()) * 31) + an().hashCode()) * 31) + Zm().hashCode()) * 31) + en().hashCode();
    }

    public void i2(String str) {
        this.city = str;
    }

    public void j0(String str) {
        this.lastName = str;
    }

    public void o2(String str) {
        this.phoneNumber = str;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public String getLastName() {
        return this.lastName;
    }

    public String toString() {
        return "PhotoShippingAddress(lastName=" + dn() + ", firstName=" + bn() + ", kana=" + cn() + ", postalCode=" + fn() + ", state=" + gn() + ", city=" + an() + ", addressLine=" + Zm() + ", phoneNumber=" + en() + ")";
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public String getKana() {
        return this.kana;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoShippingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoShippingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        t.f(str, "lastName");
        t.f(str2, "firstName");
        t.f(str3, "kana");
        t.f(str4, "postalCode");
        t.f(str5, "state");
        t.f(str6, "city");
        t.f(str7, "addressLine");
        t.f(str8, "phoneNumber");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j0(str);
        Y(str2);
        Q2(str3);
        c2(str4);
        T1(str5);
        i2(str6);
        A2(str7);
        o2(str8);
    }
}
