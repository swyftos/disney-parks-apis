package A7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.u, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OpenTicketSearchRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"LA7/u;", "", "", "encryptTicketNo", "openTicketParkTypeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEncryptTicketNo", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "getOpenTicketParkTypeValue", "setOpenTicketParkTypeValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenTicketSearchRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("parkType")
    private String openTicketParkTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenTicketSearchRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenTicketSearchRequest)) {
            return false;
        }
        OpenTicketSearchRequest openTicketSearchRequest = (OpenTicketSearchRequest) other;
        return C4448t.a(this.encryptTicketNo, openTicketSearchRequest.encryptTicketNo) && C4448t.a(this.openTicketParkTypeValue, openTicketSearchRequest.openTicketParkTypeValue);
    }

    public int hashCode() {
        return (this.encryptTicketNo.hashCode() * 31) + this.openTicketParkTypeValue.hashCode();
    }

    public String toString() {
        return "OpenTicketSearchRequest(encryptTicketNo=" + this.encryptTicketNo + ", openTicketParkTypeValue=" + this.openTicketParkTypeValue + ")";
    }

    public OpenTicketSearchRequest(String encryptTicketNo, String openTicketParkTypeValue) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(openTicketParkTypeValue, "openTicketParkTypeValue");
        this.encryptTicketNo = encryptTicketNo;
        this.openTicketParkTypeValue = openTicketParkTypeValue;
    }

    public /* synthetic */ OpenTicketSearchRequest(String str, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "TDL" : str2);
    }
}
