package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3547m3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoShippingAddress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001bR\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010\u001bR\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u001bR\"\u0010\n\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u001b¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "Lio/realm/c0;", "", "lastName", "firstName", "kana", "postalCode", "state", "city", "addressLine", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Jn", "setLastName", "(Ljava/lang/String;)V", "b", "Hn", "setFirstName", "c", "In", "setKana", "d", "Ln", "setPostalCode", "e", "Mn", "setState", "f", "Gn", "setCity", "g", "Fn", "setAddressLine", "h", "Kn", "setPhoneNumber", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoShippingAddress extends AbstractC3465c0 implements InterfaceC3547m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("kana")
    private String kana;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("postalCode")
    private String postalCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("state")
    private String state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("city")
    private String city;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("addressLine")
    private String addressLine;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("phoneNumber")
    private String phoneNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoShippingAddress() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void A2(String str) {
        this.addressLine = str;
    }

    public String Fn() {
        return getAddressLine();
    }

    public String Gn() {
        return getCity();
    }

    public String Hn() {
        return getFirstName();
    }

    public String In() {
        return getKana();
    }

    public String Jn() {
        return getLastName();
    }

    public String Kn() {
        return getPhoneNumber();
    }

    public String Ln() {
        return getPostalCode();
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String Mn() {
        return getState();
    }

    public void Q2(String str) {
        this.kana = str;
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void V1(String str) {
        this.state = str;
    }

    /* JADX INFO: renamed from: W1, reason: from getter */
    public String getState() {
        return this.state;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    /* JADX INFO: renamed from: c2, reason: from getter */
    public String getCity() {
        return this.city;
    }

    public void d2(String str) {
        this.postalCode = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoShippingAddress)) {
            return false;
        }
        PhotoShippingAddress photoShippingAddress = (PhotoShippingAddress) other;
        return C4448t.a(Jn(), photoShippingAddress.Jn()) && C4448t.a(Hn(), photoShippingAddress.Hn()) && C4448t.a(In(), photoShippingAddress.In()) && C4448t.a(Ln(), photoShippingAddress.Ln()) && C4448t.a(Mn(), photoShippingAddress.Mn()) && C4448t.a(Gn(), photoShippingAddress.Gn()) && C4448t.a(Fn(), photoShippingAddress.Fn()) && C4448t.a(Kn(), photoShippingAddress.Kn());
    }

    public int hashCode() {
        return (((((((((((((Jn().hashCode() * 31) + Hn().hashCode()) * 31) + In().hashCode()) * 31) + Ln().hashCode()) * 31) + Mn().hashCode()) * 31) + Gn().hashCode()) * 31) + Fn().hashCode()) * 31) + Kn().hashCode();
    }

    /* JADX INFO: renamed from: i2, reason: from getter */
    public String getPostalCode() {
        return this.postalCode;
    }

    public void j0(String str) {
        this.lastName = str;
    }

    public void j2(String str) {
        this.city = str;
    }

    public void o2(String str) {
        this.phoneNumber = str;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public String getLastName() {
        return this.lastName;
    }

    public String toString() {
        return "PhotoShippingAddress(lastName=" + Jn() + ", firstName=" + Hn() + ", kana=" + In() + ", postalCode=" + Ln() + ", state=" + Mn() + ", city=" + Gn() + ", addressLine=" + Fn() + ", phoneNumber=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public String getKana() {
        return this.kana;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoShippingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? "" : str7, (i10 & 128) != 0 ? "" : str8);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoShippingAddress(String lastName, String firstName, String kana, String postalCode, String state, String city, String addressLine, String phoneNumber) {
        C4448t.f(lastName, "lastName");
        C4448t.f(firstName, "firstName");
        C4448t.f(kana, "kana");
        C4448t.f(postalCode, "postalCode");
        C4448t.f(state, "state");
        C4448t.f(city, "city");
        C4448t.f(addressLine, "addressLine");
        C4448t.f(phoneNumber, "phoneNumber");
        if (this instanceof o) {
            ((o) this).jj();
        }
        j0(lastName);
        Y(firstName);
        Q2(kana);
        d2(postalCode);
        V1(state);
        j2(city);
        A2(addressLine);
        o2(phoneNumber);
    }
}
