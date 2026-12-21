package com.inmobile.sse.models;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/ModelVersion;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "version", "", "remoteVersion", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getRemoteVersion", "()Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ModelVersion {

    /* JADX INFO: renamed from: ѝ045Dѝѝѝѝ045D, reason: contains not printable characters */
    public static int f743045D045D = 1;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝѝ045D, reason: contains not printable characters */
    public static int f744045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝѝ045D, reason: contains not printable characters */
    public static int f745045D045D = 2;

    /* JADX INFO: renamed from: ѝѝѝѝѝѝ045D, reason: contains not printable characters */
    public static int f746045D = 25;
    private final int id;
    private final String remoteVersion;
    private String version;

    public ModelVersion(int i, String str, String str2) {
        this.id = i;
        this.version = str;
        this.remoteVersion = str2;
    }

    public /* synthetic */ ModelVersion(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ ModelVersion copy$default(ModelVersion modelVersion, int i, String str, String str2, int i2, Object obj) {
        int i3 = f746045D;
        if (((f743045D045D + i3) * i3) % f745045D045D != f744045D045D045D) {
            f746045D = m851045D045D045D();
            f744045D045D045D = 12;
        }
        if ((i2 & 1) != 0) {
            if (((m851045D045D045D() + f743045D045D) * m851045D045D045D()) % m852045D045D045D() != f744045D045D045D) {
                f746045D = 51;
                f744045D045D045D = m851045D045D045D();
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
    public static int m850045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝѝѝ045D, reason: contains not printable characters */
    public static int m851045D045D045D() {
        return 41;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int m852045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int m853045D045D() {
        return 0;
    }

    public final int component1() {
        int i = this.id;
        int i2 = f746045D;
        if ((i2 * (f743045D045D + i2)) % f745045D045D != 0) {
            f746045D = m851045D045D045D();
            f744045D045D045D = 38;
        }
        return i;
    }

    public final String component2() {
        int i = f746045D;
        if ((i * (f743045D045D + i)) % f745045D045D != 0) {
            f746045D = 52;
            f744045D045D045D = m851045D045D045D();
        }
        return this.version;
    }

    public final String component3() {
        int iM851045D045D045D = m851045D045D045D();
        if ((iM851045D045D045D * (m850045D045D045D045D() + iM851045D045D045D)) % m852045D045D045D() != 0) {
            f746045D = m851045D045D045D();
            f744045D045D045D = 28;
        }
        int i = f746045D;
        if (((f743045D045D + i) * i) % f745045D045D != m853045D045D()) {
            f746045D = 2;
            f744045D045D045D = 16;
        }
        return this.remoteVersion;
    }

    public final ModelVersion copy(int id, String version, String remoteVersion) {
        int i = f746045D;
        if ((i * (f743045D045D + i)) % f745045D045D != 0) {
            f746045D = 39;
            f744045D045D045D = m851045D045D045D();
        }
        ModelVersion modelVersion = new ModelVersion(id, version, remoteVersion);
        int i2 = f746045D;
        if (((f743045D045D + i2) * i2) % f745045D045D != f744045D045D045D) {
            f746045D = 79;
            f744045D045D045D = 14;
        }
        return modelVersion;
    }

    public boolean equals(Object other) {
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
        int i = f746045D;
        if (((f743045D045D + i) * i) % f745045D045D != f744045D045D045D) {
            f746045D = m851045D045D045D();
            f744045D045D045D = m851045D045D045D();
            int iM851045D045D045D = m851045D045D045D();
            if ((iM851045D045D045D * (f743045D045D + iM851045D045D045D)) % f745045D045D != 0) {
                f746045D = m851045D045D045D();
                f744045D045D045D = m851045D045D045D();
            }
        }
        return false;
    }

    public final int getId() {
        int i = f746045D;
        if ((i * (f743045D045D + i)) % f745045D045D != 0) {
            f746045D = m851045D045D045D();
            int iM851045D045D045D = m851045D045D045D();
            f743045D045D = iM851045D045D045D;
            int i2 = f746045D;
            if (((iM851045D045D045D + i2) * i2) % m852045D045D045D() != m853045D045D()) {
                f746045D = m851045D045D045D();
                f743045D045D = 86;
            }
        }
        return this.id;
    }

    public final String getRemoteVersion() {
        int i = f746045D;
        int i2 = f743045D045D;
        int i3 = f745045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f746045D = m851045D045D045D();
                f744045D045D045D = m851045D045D045D();
            }
            f746045D = 3;
            f744045D045D045D = m851045D045D045D();
        }
        return this.remoteVersion;
    }

    public final String getVersion() {
        int iM851045D045D045D = m851045D045D045D();
        if ((iM851045D045D045D * (f743045D045D + iM851045D045D045D)) % f745045D045D != 0) {
            f746045D = 51;
            f743045D045D = m851045D045D045D();
        }
        String str = this.version;
        if (((m851045D045D045D() + f743045D045D) * m851045D045D045D()) % f745045D045D != f744045D045D045D) {
            f746045D = m851045D045D045D();
            f744045D045D045D = m851045D045D045D();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remoteVersion;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        int i = f746045D;
        if ((i * (f743045D045D + i)) % m852045D045D045D() != 0) {
            f746045D = m851045D045D045D();
            f744045D045D045D = m851045D045D045D();
        }
        if (((m851045D045D045D() + f743045D045D) * m851045D045D045D()) % f745045D045D != m853045D045D()) {
            f746045D = m851045D045D045D();
            f744045D045D045D = m851045D045D045D();
        }
        return iHashCode3;
    }

    public final void setVersion(String str) {
        int i = f746045D;
        int i2 = f743045D045D;
        int i3 = f745045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f746045D = m851045D045D045D();
                f744045D045D045D = m851045D045D045D();
            }
            f746045D = 68;
            f744045D045D045D = m851045D045D045D();
        }
        this.version = str;
    }

    public String toString() {
        int i = f746045D;
        if ((i * (f743045D045D + i)) % m852045D045D045D() != 0) {
            f746045D = m851045D045D045D();
            f744045D045D045D = 87;
        }
        int i2 = this.id;
        String str = this.version;
        if (((m851045D045D045D() + f743045D045D) * m851045D045D045D()) % f745045D045D != f744045D045D045D) {
            f746045D = 6;
            f744045D045D045D = m851045D045D045D();
        }
        return "id=" + i2 + ": {version=" + str + ", remoteVersion=" + this.remoteVersion + "}";
    }
}
