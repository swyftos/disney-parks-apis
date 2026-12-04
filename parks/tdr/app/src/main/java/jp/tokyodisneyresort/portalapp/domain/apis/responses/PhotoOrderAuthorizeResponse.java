package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.T0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoOrderAuthorizeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "Lio/realm/c0;", "", "responseContents", "successUrl", "errorUrl", "cancelUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setResponseContents", "(Ljava/lang/String;)V", "b", "cn", "setSuccessUrl", "c", "an", "setErrorUrl", "d", "Zm", "setCancelUrl", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderAuthorizeResponse extends AbstractC1490c0 implements T0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("responseContents")
    private String responseContents;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("successUrl")
    private String successUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("errorUrl")
    private String errorUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("cancelUrl")
    private String cancelUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderAuthorizeResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Gc(String str) {
        this.errorUrl = str;
    }

    public void K8(String str) {
        this.responseContents = str;
    }

    /* JADX INFO: renamed from: Ne, reason: from getter */
    public String getResponseContents() {
        return this.responseContents;
    }

    public void Sc(String str) {
        this.cancelUrl = str;
    }

    /* JADX INFO: renamed from: Yd, reason: from getter */
    public String getErrorUrl() {
        return this.errorUrl;
    }

    public String Zm() {
        return getCancelUrl();
    }

    public String an() {
        return getErrorUrl();
    }

    public String bn() {
        return getResponseContents();
    }

    public String cn() {
        return getSuccessUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderAuthorizeResponse)) {
            return false;
        }
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) other;
        return t.a(bn(), photoOrderAuthorizeResponse.bn()) && t.a(cn(), photoOrderAuthorizeResponse.cn()) && t.a(an(), photoOrderAuthorizeResponse.an()) && t.a(Zm(), photoOrderAuthorizeResponse.Zm());
    }

    public int hashCode() {
        return (((((bn().hashCode() * 31) + cn().hashCode()) * 31) + an().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode());
    }

    public void sj(String str) {
        this.successUrl = str;
    }

    /* JADX INFO: renamed from: tc, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    /* JADX INFO: renamed from: tf, reason: from getter */
    public String getCancelUrl() {
        return this.cancelUrl;
    }

    public String toString() {
        return "PhotoOrderAuthorizeResponse(responseContents=" + bn() + ", successUrl=" + cn() + ", errorUrl=" + an() + ", cancelUrl=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderAuthorizeResponse(String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderAuthorizeResponse(String str, String str2, String str3, String str4) {
        t.f(str, "responseContents");
        t.f(str2, "successUrl");
        t.f(str3, "errorUrl");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        K8(str);
        sj(str2);
        Gc(str3);
        Sc(str4);
    }
}
