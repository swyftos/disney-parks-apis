package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.M0;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoAddressResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u0018¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "Lio/realm/c0;", "", "postalCode", "state", "city", "addressLine1", "addressLine2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setPostalCode", "(Ljava/lang/String;)V", "b", "Jn", "setState", "c", "Hn", "setCity", "d", "Fn", "setAddressLine1", "e", "Gn", "setAddressLine2", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoAddressResponse extends AbstractC3465c0 implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("postalCode")
    private String postalCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("state")
    private String state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("city")
    private String city;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("addressLine1")
    private String addressLine1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("addressLine2")
    private String addressLine2;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAddressResponse() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Dh, reason: from getter */
    public String getAddressLine2() {
        return this.addressLine2;
    }

    public String Fn() {
        return getAddressLine1();
    }

    public String Gn() {
        return getAddressLine2();
    }

    public String Hn() {
        return getCity();
    }

    public String In() {
        return getPostalCode();
    }

    public String Jn() {
        return getState();
    }

    /* JADX INFO: renamed from: Ri, reason: from getter */
    public String getAddressLine1() {
        return this.addressLine1;
    }

    public void V1(String str) {
        this.state = str;
    }

    /* JADX INFO: renamed from: W1, reason: from getter */
    public String getState() {
        return this.state;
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
        if (!(other instanceof PhotoAddressResponse)) {
            return false;
        }
        PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) other;
        return C4448t.a(In(), photoAddressResponse.In()) && C4448t.a(Jn(), photoAddressResponse.Jn()) && C4448t.a(Hn(), photoAddressResponse.Hn()) && C4448t.a(Fn(), photoAddressResponse.Fn()) && C4448t.a(Gn(), photoAddressResponse.Gn());
    }

    public int hashCode() {
        return ((((((((In() == null ? 0 : In().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i2, reason: from getter */
    public String getPostalCode() {
        return this.postalCode;
    }

    public void j2(String str) {
        this.city = str;
    }

    public void qk(String str) {
        this.addressLine2 = str;
    }

    public void rl(String str) {
        this.addressLine1 = str;
    }

    public String toString() {
        return "PhotoAddressResponse(postalCode=" + In() + ", state=" + Jn() + ", city=" + Hn() + ", addressLine1=" + Fn() + ", addressLine2=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoAddressResponse(String str, String str2, String str3, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoAddressResponse(String str, String str2, String str3, String str4, String str5) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        d2(str);
        V1(str2);
        j2(str3);
        rl(str4);
        qk(str5);
    }
}
