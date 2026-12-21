package D7;

import L7.OnlineCheckinKeyData;
import L7.OnlineCheckinKeyStatus;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.l, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinKeyResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LD7/l;", "", "LL7/E;", "keyData", "LL7/F;", "keyStatus", "<init>", "(LL7/E;LL7/F;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/E;", "()LL7/E;", "setKeyData", "(LL7/E;)V", "b", "LL7/F;", "()LL7/F;", "setKeyStatus", "(LL7/F;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinKeyResponseV4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("keyData")
    private OnlineCheckinKeyData keyData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("keyStatus")
    private OnlineCheckinKeyStatus keyStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinKeyResponseV4() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OnlineCheckinKeyData getKeyData() {
        return this.keyData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final OnlineCheckinKeyStatus getKeyStatus() {
        return this.keyStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinKeyResponseV4)) {
            return false;
        }
        OnlineCheckinKeyResponseV4 onlineCheckinKeyResponseV4 = (OnlineCheckinKeyResponseV4) other;
        return C4448t.a(this.keyData, onlineCheckinKeyResponseV4.keyData) && C4448t.a(this.keyStatus, onlineCheckinKeyResponseV4.keyStatus);
    }

    public int hashCode() {
        return (this.keyData.hashCode() * 31) + this.keyStatus.hashCode();
    }

    public String toString() {
        return "OnlineCheckinKeyResponseV4(keyData=" + this.keyData + ", keyStatus=" + this.keyStatus + ")";
    }

    public OnlineCheckinKeyResponseV4(OnlineCheckinKeyData keyData, OnlineCheckinKeyStatus keyStatus) {
        C4448t.f(keyData, "keyData");
        C4448t.f(keyStatus, "keyStatus");
        this.keyData = keyData;
        this.keyStatus = keyStatus;
    }

    public /* synthetic */ OnlineCheckinKeyResponseV4(OnlineCheckinKeyData onlineCheckinKeyData, OnlineCheckinKeyStatus onlineCheckinKeyStatus, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new OnlineCheckinKeyData(null, null, null, 0, 0, null, null, null, null, null, false, null, 4095, null) : onlineCheckinKeyData, (i10 & 2) != 0 ? new OnlineCheckinKeyStatus(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null) : onlineCheckinKeyStatus);
    }
}
