package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.M0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoAddressResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u0018¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "Lio/realm/c0;", "", "postalCode", "state", "city", "addressLine1", "addressLine2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setPostalCode", "(Ljava/lang/String;)V", "b", "dn", "setState", "c", "bn", "setCity", "d", "Zm", "setAddressLine1", "e", "an", "setAddressLine2", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoAddressResponse extends AbstractC1490c0 implements M0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("postalCode")
    private String postalCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("state")
    private String state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("city")
    private String city;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("addressLine1")
    private String addressLine1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("addressLine2")
    private String addressLine2;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAddressResponse() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Pk(String str) {
        this.addressLine1 = str;
    }

    public void Qj(String str) {
        this.addressLine2 = str;
    }

    public void T1(String str) {
        this.state = str;
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public String getState() {
        return this.state;
    }

    public String Zm() {
        return getAddressLine1();
    }

    public String an() {
        return getAddressLine2();
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public String getCity() {
        return this.city;
    }

    public String bn() {
        return getCity();
    }

    public void c2(String str) {
        this.postalCode = str;
    }

    public String cn() {
        return getPostalCode();
    }

    public String dn() {
        return getState();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAddressResponse)) {
            return false;
        }
        PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) other;
        return t.a(cn(), photoAddressResponse.cn()) && t.a(dn(), photoAddressResponse.dn()) && t.a(bn(), photoAddressResponse.bn()) && t.a(Zm(), photoAddressResponse.Zm()) && t.a(an(), photoAddressResponse.an());
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        return ((((((((cn() == null ? 0 : cn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void i2(String str) {
        this.city = str;
    }

    /* JADX INFO: renamed from: ih, reason: from getter */
    public String getAddressLine2() {
        return this.addressLine2;
    }

    /* JADX INFO: renamed from: ti, reason: from getter */
    public String getAddressLine1() {
        return this.addressLine1;
    }

    public String toString() {
        return "PhotoAddressResponse(postalCode=" + cn() + ", state=" + dn() + ", city=" + bn() + ", addressLine1=" + Zm() + ", addressLine2=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoAddressResponse(String str, String str2, String str3, String str4, String str5, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAddressResponse(String str, String str2, String str3, String str4, String str5) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        c2(str);
        T1(str2);
        i2(str3);
        Pk(str4);
        Qj(str5);
    }
}
