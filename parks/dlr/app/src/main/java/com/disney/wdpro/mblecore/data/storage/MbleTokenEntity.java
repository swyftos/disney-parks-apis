package com.disney.wdpro.mblecore.data.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;", "", "token", "", "isUsed", "", "expirationTTL", "", "dropTTL", "<init>", "(Ljava/lang/String;ZJJ)V", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "()Z", "setUsed", "(Z)V", "getExpirationTTL", "()J", "setExpirationTTL", "(J)V", "getDropTTL", "setDropTTL", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MbleTokenEntity {
    private long dropTTL;
    private long expirationTTL;
    private boolean isUsed;

    @NotNull
    private String token;

    public MbleTokenEntity(@NotNull String str, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(str, "token");
        this.token = str;
        this.isUsed = z;
        this.expirationTTL = j;
        this.dropTTL = j2;
    }

    public static /* synthetic */ MbleTokenEntity copy$default(MbleTokenEntity mbleTokenEntity, String str, boolean z, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mbleTokenEntity.token;
        }
        if ((i & 2) != 0) {
            z = mbleTokenEntity.isUsed;
        }
        if ((i & 4) != 0) {
            j = mbleTokenEntity.expirationTTL;
        }
        if ((i & 8) != 0) {
            j2 = mbleTokenEntity.dropTTL;
        }
        long j3 = j2;
        return mbleTokenEntity.copy(str, z, j, j3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsUsed() {
        return this.isUsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpirationTTL() {
        return this.expirationTTL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDropTTL() {
        return this.dropTTL;
    }

    @NotNull
    public final MbleTokenEntity copy(@NotNull String token, boolean isUsed, long expirationTTL, long dropTTL) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new MbleTokenEntity(token, isUsed, expirationTTL, dropTTL);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MbleTokenEntity)) {
            return false;
        }
        MbleTokenEntity mbleTokenEntity = (MbleTokenEntity) other;
        return Intrinsics.areEqual(this.token, mbleTokenEntity.token) && this.isUsed == mbleTokenEntity.isUsed && this.expirationTTL == mbleTokenEntity.expirationTTL && this.dropTTL == mbleTokenEntity.dropTTL;
    }

    public final long getDropTTL() {
        return this.dropTTL;
    }

    public final long getExpirationTTL() {
        return this.expirationTTL;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (((((this.token.hashCode() * 31) + Boolean.hashCode(this.isUsed)) * 31) + Long.hashCode(this.expirationTTL)) * 31) + Long.hashCode(this.dropTTL);
    }

    public final boolean isUsed() {
        return this.isUsed;
    }

    public final void setDropTTL(long j) {
        this.dropTTL = j;
    }

    public final void setExpirationTTL(long j) {
        this.expirationTTL = j;
    }

    public final void setToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final void setUsed(boolean z) {
        this.isUsed = z;
    }

    @NotNull
    public String toString() {
        return "MbleTokenEntity(token=" + this.token + ", isUsed=" + this.isUsed + ", expirationTTL=" + this.expirationTTL + ", dropTTL=" + this.dropTTL + ")";
    }

    public /* synthetic */ MbleTokenEntity(String str, boolean z, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, j, j2);
    }
}
