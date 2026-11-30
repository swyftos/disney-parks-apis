package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/inmobile/sse/models/PayloadHeader;", "", "data", "", "digest", "gzip", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "getDigest", "setDigest", "getGzip", "()Z", "setGzip", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PayloadHeader {

    /* JADX INFO: renamed from: ѳ0473ѳѳѳ0473ѳ, reason: contains not printable characters */
    public static int f77304730473 = 0;

    /* JADX INFO: renamed from: ѳѳ0473ѳ0473ѳѳ, reason: contains not printable characters */
    public static int f77404730473 = 28;

    /* JADX INFO: renamed from: ѳѳѳ04730473ѳѳ, reason: contains not printable characters */
    public static int f77504730473 = 1;

    /* JADX INFO: renamed from: ѳѳѳѳѳ0473ѳ, reason: contains not printable characters */
    public static int f7760473 = 2;

    @SerializedName("data")
    @NotNull
    private String data;

    @SerializedName("digest")
    @NotNull
    private String digest;

    @SerializedName("gzip")
    private boolean gzip;

    public PayloadHeader(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(str2, "digest");
        this.data = str;
        this.digest = str2;
        this.gzip = z;
    }

    public static /* synthetic */ PayloadHeader copy$default(PayloadHeader payloadHeader, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payloadHeader.data;
            int i2 = f77404730473;
            if ((i2 * (m11790473047304730473() + i2)) % f7760473 != 0) {
                f77404730473 = 34;
                f77304730473 = 72;
            }
        }
        if ((i & 2) != 0) {
            str2 = payloadHeader.digest;
        }
        if ((i & 4) != 0) {
            z = payloadHeader.gzip;
        }
        int i3 = f77404730473;
        if ((i3 * (f77504730473 + i3)) % m1181047304730473() != 0) {
            f77404730473 = m1182047304730473();
            f77304730473 = 85;
        }
        return payloadHeader.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: ѳ0473047304730473ѳѳ, reason: contains not printable characters */
    public static int m11790473047304730473() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳ04730473ѳ0473ѳѳ, reason: contains not printable characters */
    public static int m1180047304730473() {
        return 0;
    }

    /* JADX INFO: renamed from: ѳ0473ѳ04730473ѳѳ, reason: contains not printable characters */
    public static int m1181047304730473() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳѳ047304730473ѳѳ, reason: contains not printable characters */
    public static int m1182047304730473() {
        return 31;
    }

    @NotNull
    public final String component1() {
        String str = this.data;
        int i = f77404730473;
        if (((f77504730473 + i) * i) % f7760473 != f77304730473) {
            f77404730473 = m1182047304730473();
            int iM1182047304730473 = m1182047304730473();
            int i2 = f77404730473;
            if ((i2 * (f77504730473 + i2)) % f7760473 != 0) {
                f77404730473 = m1182047304730473();
                f77304730473 = 0;
            }
            f77304730473 = iM1182047304730473;
        }
        return str;
    }

    @NotNull
    public final String component2() {
        int i = f77404730473;
        int i2 = f77504730473;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f7760473 != f77304730473) {
            f77404730473 = m1182047304730473();
            f77304730473 = 72;
        }
        if (i3 % f7760473 != 0) {
            f77404730473 = m1182047304730473();
            f77304730473 = 54;
        }
        return this.digest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getGzip() {
        return this.gzip;
    }

    @NotNull
    public final PayloadHeader copy(@NotNull String data, @NotNull String digest, boolean gzip) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(digest, "digest");
        PayloadHeader payloadHeader = new PayloadHeader(data, digest, gzip);
        int i = f77404730473;
        if ((i * (f77504730473 + i)) % f7760473 != 0) {
            f77404730473 = 26;
            f77304730473 = m1182047304730473();
            int i2 = f77404730473;
            if ((i2 * (f77504730473 + i2)) % f7760473 != 0) {
                f77404730473 = m1182047304730473();
                f77304730473 = m1182047304730473();
            }
        }
        return payloadHeader;
    }

    public boolean equals(@Nullable Object other) {
        int iM1182047304730473;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayloadHeader)) {
            return false;
        }
        PayloadHeader payloadHeader = (PayloadHeader) other;
        if (!Intrinsics.areEqual(this.data, payloadHeader.data)) {
            int i = f77404730473;
            if ((i * (f77504730473 + i)) % f7760473 != 0) {
                f77404730473 = 3;
                iM1182047304730473 = m1182047304730473();
            }
            return false;
        }
        if (Intrinsics.areEqual(this.digest, payloadHeader.digest)) {
            return this.gzip == payloadHeader.gzip;
        }
        int i2 = f77404730473;
        if ((i2 * (f77504730473 + i2)) % f7760473 == 0) {
            return false;
        }
        f77404730473 = m1182047304730473();
        iM1182047304730473 = 66;
        f77304730473 = iM1182047304730473;
        return false;
    }

    @NotNull
    public final String getData() {
        int i = f77404730473;
        if (((f77504730473 + i) * i) % m1181047304730473() != m1180047304730473()) {
            f77404730473 = 58;
            f77504730473 = m1182047304730473();
        }
        String str = this.data;
        int i2 = f77404730473;
        if ((i2 * (m11790473047304730473() + i2)) % f7760473 != 0) {
            f77404730473 = 70;
            f77504730473 = m1182047304730473();
        }
        return str;
    }

    @NotNull
    public final String getDigest() {
        if (((f77404730473 + m11790473047304730473()) * f77404730473) % f7760473 != f77304730473) {
            f77404730473 = 43;
            f77304730473 = 86;
        }
        return this.digest;
    }

    public final boolean getGzip() {
        int iM1182047304730473 = (m1182047304730473() + f77504730473) * m1182047304730473();
        int i = f7760473;
        int i2 = iM1182047304730473 % i;
        int i3 = f77304730473;
        int i4 = f77404730473;
        if (((f77504730473 + i4) * i4) % i != m1180047304730473()) {
            f77404730473 = 31;
            f77304730473 = 46;
        }
        if (i2 != i3) {
            f77404730473 = m1182047304730473();
            f77304730473 = 72;
        }
        return this.gzip;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public int hashCode() {
        int iHashCode = this.data.hashCode();
        int i = f77404730473;
        if (((f77504730473 + i) * i) % m1181047304730473() != f77304730473) {
            f77404730473 = m1182047304730473();
            f77304730473 = 84;
        }
        int iHashCode2 = ((iHashCode * 31) + this.digest.hashCode()) * 31;
        boolean z = this.gzip;
        ?? r3 = z;
        if (z) {
            int i2 = f77404730473;
            if (((f77504730473 + i2) * i2) % f7760473 != f77304730473) {
                f77404730473 = 12;
                f77304730473 = 45;
            }
            r3 = 1;
        }
        return iHashCode2 + r3;
    }

    public final void setData(@NotNull String str) {
        if (((f77404730473 + m11790473047304730473()) * f77404730473) % f7760473 != f77304730473) {
            f77404730473 = m1182047304730473();
            f77304730473 = 91;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f77404730473;
        if (((f77504730473 + i) * i) % f7760473 != f77304730473) {
            f77404730473 = m1182047304730473();
            f77304730473 = 81;
        }
        this.data = str;
    }

    public final void setDigest(@NotNull String str) {
        int i = f77404730473;
        if (((f77504730473 + i) * i) % f7760473 != f77304730473) {
            f77404730473 = 97;
            f77304730473 = m1182047304730473();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.digest = str;
    }

    public final void setGzip(boolean z) {
        int i = f77404730473;
        if (((f77504730473 + i) * i) % f7760473 != f77304730473) {
            int iM1182047304730473 = m1182047304730473();
            f77404730473 = iM1182047304730473;
            if ((iM1182047304730473 * (f77504730473 + iM1182047304730473)) % f7760473 != 0) {
                f77404730473 = 96;
                f77304730473 = 33;
            }
            f77304730473 = 46;
        }
        this.gzip = z;
    }

    @NotNull
    public String toString() {
        int i = f77404730473;
        if ((i * (f77504730473 + i)) % f7760473 != 0) {
            f77404730473 = 60;
            f77304730473 = m1182047304730473();
        }
        String str = "PayloadHeader(data=" + this.data + ", digest=" + this.digest + ", gzip=" + this.gzip + ")";
        int i2 = f77404730473;
        if (((f77504730473 + i2) * i2) % m1181047304730473() != f77304730473) {
            f77404730473 = 90;
            f77304730473 = 65;
        }
        return str;
    }

    public /* synthetic */ PayloadHeader(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }
}
