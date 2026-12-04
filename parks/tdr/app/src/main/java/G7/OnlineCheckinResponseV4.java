package G7;

import O7.OnlineCheckinKeyStatus;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.n, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"LG7/n;", "", "LO7/F;", "keyStatus", "<init>", "(LO7/F;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/F;", "()LO7/F;", "setKeyStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinResponseV4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("keyStatus")
    private OnlineCheckinKeyStatus keyStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    public OnlineCheckinResponseV4() {
        OnlineCheckinKeyStatus onlineCheckinKeyStatus = null;
        this(onlineCheckinKeyStatus, 1, onlineCheckinKeyStatus);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OnlineCheckinKeyStatus getKeyStatus() {
        return this.keyStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnlineCheckinResponseV4) && kotlin.jvm.internal.t.a(this.keyStatus, ((OnlineCheckinResponseV4) other).keyStatus);
    }

    public int hashCode() {
        return this.keyStatus.hashCode();
    }

    public String toString() {
        return "OnlineCheckinResponseV4(keyStatus=" + this.keyStatus + ")";
    }

    public OnlineCheckinResponseV4(OnlineCheckinKeyStatus onlineCheckinKeyStatus) {
        kotlin.jvm.internal.t.f(onlineCheckinKeyStatus, "keyStatus");
        this.keyStatus = onlineCheckinKeyStatus;
    }

    public /* synthetic */ OnlineCheckinResponseV4(OnlineCheckinKeyStatus onlineCheckinKeyStatus, int i, kotlin.jvm.internal.k kVar) {
        OnlineCheckinKeyStatus onlineCheckinKeyStatus2;
        if ((i & 1) != 0) {
            onlineCheckinKeyStatus2 = new OnlineCheckinKeyStatus(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
        } else {
            onlineCheckinKeyStatus2 = onlineCheckinKeyStatus;
        }
        this(onlineCheckinKeyStatus2);
    }
}
