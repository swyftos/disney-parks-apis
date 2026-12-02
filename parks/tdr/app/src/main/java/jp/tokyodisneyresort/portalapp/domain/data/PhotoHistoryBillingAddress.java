package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.Z2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoHistoryBillingAddress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0096\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u001cR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\u001cR\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0019\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\u001c¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "Lio/realm/c0;", "", "lastName", "firstName", "kana", "postalCode", "state", "city", "addressLine", "phoneNumber", "emailAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "en", "setLastName", "(Ljava/lang/String;)V", "b", "cn", "setFirstName", "c", "dn", "setKana", "d", "gn", "setPostalCode", "e", "hn", "setState", "f", "an", "setCity", "g", "Zm", "setAddressLine", "h", "fn", "setPhoneNumber", "i", "bn", "setEmailAddress", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoHistoryBillingAddress extends AbstractC1490c0 implements Z2 {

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

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("emailAddress")
    private String emailAddress;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoHistoryBillingAddress() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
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

    /* JADX INFO: renamed from: Z4, reason: from getter */
    public String getEmailAddress() {
        return this.emailAddress;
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
        return getEmailAddress();
    }

    public void c2(String str) {
        this.postalCode = str;
    }

    public String cn() {
        return getFirstName();
    }

    public String dn() {
        return getKana();
    }

    public String en() {
        return getLastName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoHistoryBillingAddress)) {
            return false;
        }
        PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) other;
        return t.a(en(), photoHistoryBillingAddress.en()) && t.a(cn(), photoHistoryBillingAddress.cn()) && t.a(dn(), photoHistoryBillingAddress.dn()) && t.a(gn(), photoHistoryBillingAddress.gn()) && t.a(hn(), photoHistoryBillingAddress.hn()) && t.a(an(), photoHistoryBillingAddress.an()) && t.a(Zm(), photoHistoryBillingAddress.Zm()) && t.a(fn(), photoHistoryBillingAddress.fn()) && t.a(bn(), photoHistoryBillingAddress.bn());
    }

    public String fn() {
        return getPhoneNumber();
    }

    public String gn() {
        return getPostalCode();
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        return (((((((((((((((en().hashCode() * 31) + cn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0)) * 31) + bn().hashCode();
    }

    public String hn() {
        return getState();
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

    public void q5(String str) {
        this.emailAddress = str;
    }

    public String toString() {
        return "PhotoHistoryBillingAddress(lastName=" + en() + ", firstName=" + cn() + ", kana=" + dn() + ", postalCode=" + gn() + ", state=" + hn() + ", city=" + an() + ", addressLine=" + Zm() + ", phoneNumber=" + fn() + ", emailAddress=" + bn() + ")";
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public String getKana() {
        return this.kana;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoHistoryBillingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? "" : str9);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoHistoryBillingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        t.f(str, "lastName");
        t.f(str2, "firstName");
        t.f(str9, "emailAddress");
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
        q5(str9);
    }
}
