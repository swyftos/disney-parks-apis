package com.disney.wdpro.mblecore.data.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleTokenEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;", "", "", "token", "", "isUsed", "", "expirationTTL", "dropTTL", "<init>", "(Ljava/lang/String;ZJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getToken", "setToken", "(Ljava/lang/String;)V", "Z", "()Z", "setUsed", "(Z)V", "J", "getExpirationTTL", "()J", "setExpirationTTL", "(J)V", "getDropTTL", "setDropTTL", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MbleTokenEntity {
    private long dropTTL;
    private long expirationTTL;
    private boolean isUsed;
    private String token;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MbleTokenEntity)) {
            return false;
        }
        MbleTokenEntity mbleTokenEntity = (MbleTokenEntity) other;
        return Intrinsics.areEqual(this.token, mbleTokenEntity.token) && this.isUsed == mbleTokenEntity.isUsed && this.expirationTTL == mbleTokenEntity.expirationTTL && this.dropTTL == mbleTokenEntity.dropTTL;
    }

    public int hashCode() {
        return (((((this.token.hashCode() * 31) + Boolean.hashCode(this.isUsed)) * 31) + Long.hashCode(this.expirationTTL)) * 31) + Long.hashCode(this.dropTTL);
    }

    public String toString() {
        return "MbleTokenEntity(token=" + this.token + ", isUsed=" + this.isUsed + ", expirationTTL=" + this.expirationTTL + ", dropTTL=" + this.dropTTL + ")";
    }

    public MbleTokenEntity(String token, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.isUsed = z;
        this.expirationTTL = j;
        this.dropTTL = j2;
    }

    public /* synthetic */ MbleTokenEntity(String str, boolean z, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, j, j2);
    }

    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: isUsed, reason: from getter */
    public final boolean getIsUsed() {
        return this.isUsed;
    }

    public final void setUsed(boolean z) {
        this.isUsed = z;
    }

    public final long getExpirationTTL() {
        return this.expirationTTL;
    }

    public final long getDropTTL() {
        return this.dropTTL;
    }
}
