package L7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.e0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessCardParamV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"LL7/e0;", "", "", "httpAccept", "httpUserAgent", "emailAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setHttpAccept", "(Ljava/lang/String;)V", "b", "setHttpUserAgent", "c", "getEmailAddress", "setEmailAddress", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessCardParamV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("httpAccept")
    private String httpAccept;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("httpUserAgent")
    private String httpUserAgent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("emailAddress")
    private String emailAddress;

    public PremierAccessCardParamV2() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHttpAccept() {
        return this.httpAccept;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHttpUserAgent() {
        return this.httpUserAgent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessCardParamV2)) {
            return false;
        }
        PremierAccessCardParamV2 premierAccessCardParamV2 = (PremierAccessCardParamV2) other;
        return C4448t.a(this.httpAccept, premierAccessCardParamV2.httpAccept) && C4448t.a(this.httpUserAgent, premierAccessCardParamV2.httpUserAgent) && C4448t.a(this.emailAddress, premierAccessCardParamV2.emailAddress);
    }

    public int hashCode() {
        return (((this.httpAccept.hashCode() * 31) + this.httpUserAgent.hashCode()) * 31) + this.emailAddress.hashCode();
    }

    public String toString() {
        return "PremierAccessCardParamV2(httpAccept=" + this.httpAccept + ", httpUserAgent=" + this.httpUserAgent + ", emailAddress=" + this.emailAddress + ")";
    }

    public PremierAccessCardParamV2(String httpAccept, String httpUserAgent, String emailAddress) {
        C4448t.f(httpAccept, "httpAccept");
        C4448t.f(httpUserAgent, "httpUserAgent");
        C4448t.f(emailAddress, "emailAddress");
        this.httpAccept = httpAccept;
        this.httpUserAgent = httpUserAgent;
        this.emailAddress = emailAddress;
    }

    public /* synthetic */ PremierAccessCardParamV2(String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }
}
