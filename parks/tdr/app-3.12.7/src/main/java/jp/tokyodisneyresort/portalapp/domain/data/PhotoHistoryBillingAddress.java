package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3474d3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoHistoryBillingAddress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0096\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u001cR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\u001cR\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0019\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\u001c¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "Lio/realm/c0;", "", "lastName", "firstName", "kana", "postalCode", "state", "city", "addressLine", "phoneNumber", "emailAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Kn", "setLastName", "(Ljava/lang/String;)V", "b", "In", "setFirstName", "c", "Jn", "setKana", "d", "Mn", "setPostalCode", "e", "Nn", "setState", "f", "Gn", "setCity", "g", "Fn", "setAddressLine", "h", "Ln", "setPhoneNumber", "i", "Hn", "setEmailAddress", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoHistoryBillingAddress extends AbstractC3465c0 implements InterfaceC3474d3 {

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

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("emailAddress")
    private String emailAddress;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoHistoryBillingAddress() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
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
        return getEmailAddress();
    }

    public String In() {
        return getFirstName();
    }

    public String Jn() {
        return getKana();
    }

    public String Kn() {
        return getLastName();
    }

    public String Ln() {
        return getPhoneNumber();
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String Mn() {
        return getPostalCode();
    }

    public String Nn() {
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

    /* JADX INFO: renamed from: Z4, reason: from getter */
    public String getEmailAddress() {
        return this.emailAddress;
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
        if (!(other instanceof PhotoHistoryBillingAddress)) {
            return false;
        }
        PhotoHistoryBillingAddress photoHistoryBillingAddress = (PhotoHistoryBillingAddress) other;
        return C4448t.a(Kn(), photoHistoryBillingAddress.Kn()) && C4448t.a(In(), photoHistoryBillingAddress.In()) && C4448t.a(Jn(), photoHistoryBillingAddress.Jn()) && C4448t.a(Mn(), photoHistoryBillingAddress.Mn()) && C4448t.a(Nn(), photoHistoryBillingAddress.Nn()) && C4448t.a(Gn(), photoHistoryBillingAddress.Gn()) && C4448t.a(Fn(), photoHistoryBillingAddress.Fn()) && C4448t.a(Ln(), photoHistoryBillingAddress.Ln()) && C4448t.a(Hn(), photoHistoryBillingAddress.Hn());
    }

    public int hashCode() {
        return (((((((((((((((Kn().hashCode() * 31) + In().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0)) * 31) + Hn().hashCode();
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

    public void q5(String str) {
        this.emailAddress = str;
    }

    public String toString() {
        return "PhotoHistoryBillingAddress(lastName=" + Kn() + ", firstName=" + In() + ", kana=" + Jn() + ", postalCode=" + Mn() + ", state=" + Nn() + ", city=" + Gn() + ", addressLine=" + Fn() + ", phoneNumber=" + Ln() + ", emailAddress=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public String getKana() {
        return this.kana;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoHistoryBillingAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? "" : str9);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoHistoryBillingAddress(String lastName, String firstName, String str, String str2, String str3, String str4, String str5, String str6, String emailAddress) {
        C4448t.f(lastName, "lastName");
        C4448t.f(firstName, "firstName");
        C4448t.f(emailAddress, "emailAddress");
        if (this instanceof o) {
            ((o) this).jj();
        }
        j0(lastName);
        Y(firstName);
        Q2(str);
        d2(str2);
        V1(str3);
        j2(str4);
        A2(str5);
        o2(str6);
        q5(emailAddress);
    }
}
