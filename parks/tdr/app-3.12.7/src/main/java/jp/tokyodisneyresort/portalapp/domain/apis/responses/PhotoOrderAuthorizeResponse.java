package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.T0;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderAuthorizeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "Lio/realm/c0;", "", "responseContents", "successUrl", "errorUrl", "cancelUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setResponseContents", "(Ljava/lang/String;)V", "b", "In", "setSuccessUrl", "c", "Gn", "setErrorUrl", "d", "Fn", "setCancelUrl", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderAuthorizeResponse extends AbstractC3465c0 implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("responseContents")
    private String responseContents;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("successUrl")
    private String successUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("errorUrl")
    private String errorUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("cancelUrl")
    private String cancelUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderAuthorizeResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Fc, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    public String Fn() {
        return getCancelUrl();
    }

    public String Gn() {
        return getErrorUrl();
    }

    public String Hn() {
        return getResponseContents();
    }

    public String In() {
        return getSuccessUrl();
    }

    /* JADX INFO: renamed from: Jf, reason: from getter */
    public String getCancelUrl() {
        return this.cancelUrl;
    }

    public void O8(String str) {
        this.responseContents = str;
    }

    public void Sj(String str) {
        this.successUrl = str;
    }

    public void Tc(String str) {
        this.errorUrl = str;
    }

    /* JADX INFO: renamed from: df, reason: from getter */
    public String getResponseContents() {
        return this.responseContents;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderAuthorizeResponse)) {
            return false;
        }
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) other;
        return C4448t.a(Hn(), photoOrderAuthorizeResponse.Hn()) && C4448t.a(In(), photoOrderAuthorizeResponse.In()) && C4448t.a(Gn(), photoOrderAuthorizeResponse.Gn()) && C4448t.a(Fn(), photoOrderAuthorizeResponse.Fn());
    }

    public void fd(String str) {
        this.cancelUrl = str;
    }

    public int hashCode() {
        return (((((Hn().hashCode() * 31) + In().hashCode()) * 31) + Gn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode());
    }

    /* JADX INFO: renamed from: me, reason: from getter */
    public String getErrorUrl() {
        return this.errorUrl;
    }

    public String toString() {
        return "PhotoOrderAuthorizeResponse(responseContents=" + Hn() + ", successUrl=" + In() + ", errorUrl=" + Gn() + ", cancelUrl=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderAuthorizeResponse(String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderAuthorizeResponse(String responseContents, String successUrl, String errorUrl, String str) {
        C4448t.f(responseContents, "responseContents");
        C4448t.f(successUrl, "successUrl");
        C4448t.f(errorUrl, "errorUrl");
        if (this instanceof o) {
            ((o) this).jj();
        }
        O8(responseContents);
        Sj(successUrl);
        Tc(errorUrl);
        fd(str);
    }
}
