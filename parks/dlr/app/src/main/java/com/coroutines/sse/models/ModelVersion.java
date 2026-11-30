package com.coroutines.sse.models;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/ModelVersion;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "version", "", "remoteVersion", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getRemoteVersion", "()Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ModelVersion {

    /* JADX INFO: renamed from: ѝ045Dѝѝѝѝ045D, reason: contains not printable characters */
    public static int f753045D045D = 1;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝѝ045D, reason: contains not printable characters */
    public static int f754045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝѝ045D, reason: contains not printable characters */
    public static int f755045D045D = 2;

    /* JADX INFO: renamed from: ѝѝѝѝѝѝ045D, reason: contains not printable characters */
    public static int f756045D = 25;
    private final int id;

    @Nullable
    private final String remoteVersion;

    @Nullable
    private String version;

    public ModelVersion(int i, @Nullable String str, @Nullable String str2) {
        this.id = i;
        this.version = str;
        this.remoteVersion = str2;
    }

    public static /* synthetic */ ModelVersion copy$default(ModelVersion modelVersion, int i, String str, String str2, int i2, Object obj) {
        int i3 = f756045D;
        if (((f753045D045D + i3) * i3) % f755045D045D != f754045D045D045D) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = 12;
        }
        if ((i2 & 1) != 0) {
            if (((m1160045D045D045D() + f753045D045D) * m1160045D045D045D()) % m1161045D045D045D() != f754045D045D045D) {
                f756045D = 51;
                f754045D045D045D = m1160045D045D045D();
            }
            i = modelVersion.id;
        }
        if ((i2 & 2) != 0) {
            str = modelVersion.version;
        }
        if ((i2 & 4) != 0) {
            str2 = modelVersion.remoteVersion;
        }
        return modelVersion.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: ѝ045D045D045Dѝѝ045D, reason: contains not printable characters */
    public static int m1159045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝѝѝ045D, reason: contains not printable characters */
    public static int m1160045D045D045D() {
        return 41;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int m1161045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int m1162045D045D() {
        return 0;
    }

    public final int component1() {
        int i = this.id;
        int i2 = f756045D;
        if ((i2 * (f753045D045D + i2)) % f755045D045D != 0) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = 38;
        }
        return i;
    }

    @Nullable
    public final String component2() {
        int i = f756045D;
        if ((i * (f753045D045D + i)) % f755045D045D != 0) {
            f756045D = 52;
            f754045D045D045D = m1160045D045D045D();
        }
        return this.version;
    }

    @Nullable
    public final String component3() {
        int iM1160045D045D045D = m1160045D045D045D();
        if ((iM1160045D045D045D * (m1159045D045D045D045D() + iM1160045D045D045D)) % m1161045D045D045D() != 0) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = 28;
        }
        int i = f756045D;
        if (((f753045D045D + i) * i) % f755045D045D != m1162045D045D()) {
            f756045D = 2;
            f754045D045D045D = 16;
        }
        return this.remoteVersion;
    }

    @NotNull
    public final ModelVersion copy(int id, @Nullable String version, @Nullable String remoteVersion) {
        int i = f756045D;
        if ((i * (f753045D045D + i)) % f755045D045D != 0) {
            f756045D = 39;
            f754045D045D045D = m1160045D045D045D();
        }
        ModelVersion modelVersion = new ModelVersion(id, version, remoteVersion);
        int i2 = f756045D;
        if (((f753045D045D + i2) * i2) % f755045D045D != f754045D045D045D) {
            f756045D = 79;
            f754045D045D045D = 14;
        }
        return modelVersion;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelVersion)) {
            return false;
        }
        ModelVersion modelVersion = (ModelVersion) other;
        if (this.id != modelVersion.id || !Intrinsics.areEqual(this.version, modelVersion.version)) {
            return false;
        }
        if (Intrinsics.areEqual(this.remoteVersion, modelVersion.remoteVersion)) {
            return true;
        }
        int i = f756045D;
        if (((f753045D045D + i) * i) % f755045D045D != f754045D045D045D) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = m1160045D045D045D();
            int iM1160045D045D045D = m1160045D045D045D();
            if ((iM1160045D045D045D * (f753045D045D + iM1160045D045D045D)) % f755045D045D != 0) {
                f756045D = m1160045D045D045D();
                f754045D045D045D = m1160045D045D045D();
            }
        }
        return false;
    }

    public final int getId() {
        int i = f756045D;
        if ((i * (f753045D045D + i)) % f755045D045D != 0) {
            f756045D = m1160045D045D045D();
            int iM1160045D045D045D = m1160045D045D045D();
            f753045D045D = iM1160045D045D045D;
            int i2 = f756045D;
            if (((iM1160045D045D045D + i2) * i2) % m1161045D045D045D() != m1162045D045D()) {
                f756045D = m1160045D045D045D();
                f753045D045D = 86;
            }
        }
        return this.id;
    }

    @Nullable
    public final String getRemoteVersion() {
        int i = f756045D;
        int i2 = f753045D045D;
        int i3 = f755045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f756045D = m1160045D045D045D();
                f754045D045D045D = m1160045D045D045D();
            }
            f756045D = 3;
            f754045D045D045D = m1160045D045D045D();
        }
        return this.remoteVersion;
    }

    @Nullable
    public final String getVersion() {
        int iM1160045D045D045D = m1160045D045D045D();
        if ((iM1160045D045D045D * (f753045D045D + iM1160045D045D045D)) % f755045D045D != 0) {
            f756045D = 51;
            f753045D045D = m1160045D045D045D();
        }
        String str = this.version;
        if (((m1160045D045D045D() + f753045D045D) * m1160045D045D045D()) % f755045D045D != f754045D045D045D) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = m1160045D045D045D();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remoteVersion;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        int i = f756045D;
        if ((i * (f753045D045D + i)) % m1161045D045D045D() != 0) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = m1160045D045D045D();
        }
        if (((m1160045D045D045D() + f753045D045D) * m1160045D045D045D()) % f755045D045D != m1162045D045D()) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = m1160045D045D045D();
        }
        return iHashCode3;
    }

    public final void setVersion(@Nullable String str) {
        int i = f756045D;
        int i2 = f753045D045D;
        int i3 = f755045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f756045D = m1160045D045D045D();
                f754045D045D045D = m1160045D045D045D();
            }
            f756045D = 68;
            f754045D045D045D = m1160045D045D045D();
        }
        this.version = str;
    }

    @NotNull
    public String toString() {
        int i = f756045D;
        if ((i * (f753045D045D + i)) % m1161045D045D045D() != 0) {
            f756045D = m1160045D045D045D();
            f754045D045D045D = 87;
        }
        int i2 = this.id;
        String str = this.version;
        if (((m1160045D045D045D() + f753045D045D) * m1160045D045D045D()) % f755045D045D != f754045D045D045D) {
            f756045D = 6;
            f754045D045D045D = m1160045D045D045D();
        }
        return "id=" + i2 + ": {version=" + str + ", remoteVersion=" + this.remoteVersion + "}";
    }

    public /* synthetic */ ModelVersion(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }
}
