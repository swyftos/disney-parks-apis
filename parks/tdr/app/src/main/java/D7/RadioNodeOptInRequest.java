package D7;

import kotlin.Metadata;

/* JADX INFO: renamed from: D7.S, reason: from toString */
/* JADX INFO: compiled from: RadioNodeOptInRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"LD7/S;", "", "", "guestOptIn", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getGuestOptIn", "()Z", "setGuestOptIn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RadioNodeOptInRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("guestOptIn")
    private boolean guestOptIn;

    public RadioNodeOptInRequest() {
        this(false, 1, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RadioNodeOptInRequest) && this.guestOptIn == ((RadioNodeOptInRequest) other).guestOptIn;
    }

    public int hashCode() {
        return Boolean.hashCode(this.guestOptIn);
    }

    public String toString() {
        return "RadioNodeOptInRequest(guestOptIn=" + this.guestOptIn + ")";
    }

    public RadioNodeOptInRequest(boolean z) {
        this.guestOptIn = z;
    }

    public /* synthetic */ RadioNodeOptInRequest(boolean z, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? false : z);
    }
}
