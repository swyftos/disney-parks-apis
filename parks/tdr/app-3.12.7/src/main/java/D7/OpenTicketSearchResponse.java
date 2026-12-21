package D7;

import L7.OpenTicketSearchAvailableDate;
import io.realm.W;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.p, reason: from toString */
/* JADX INFO: compiled from: OpenTicketSearchResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LD7/p;", "", "", "encryptTicketNo", "Lio/realm/W;", "LL7/K;", "availableDates", "<init>", "(Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEncryptTicketNo", "setEncryptTicketNo", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "()Lio/realm/W;", "setAvailableDates", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenTicketSearchResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("availableDates")
    private W<OpenTicketSearchAvailableDate> availableDates;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenTicketSearchResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final W<OpenTicketSearchAvailableDate> a() {
        return this.availableDates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenTicketSearchResponse)) {
            return false;
        }
        OpenTicketSearchResponse openTicketSearchResponse = (OpenTicketSearchResponse) other;
        return C4448t.a(this.encryptTicketNo, openTicketSearchResponse.encryptTicketNo) && C4448t.a(this.availableDates, openTicketSearchResponse.availableDates);
    }

    public int hashCode() {
        return (this.encryptTicketNo.hashCode() * 31) + this.availableDates.hashCode();
    }

    public String toString() {
        return "OpenTicketSearchResponse(encryptTicketNo=" + this.encryptTicketNo + ", availableDates=" + this.availableDates + ")";
    }

    public OpenTicketSearchResponse(String encryptTicketNo, W<OpenTicketSearchAvailableDate> availableDates) {
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(availableDates, "availableDates");
        this.encryptTicketNo = encryptTicketNo;
        this.availableDates = availableDates;
    }

    public /* synthetic */ OpenTicketSearchResponse(String str, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new W() : w10);
    }
}
