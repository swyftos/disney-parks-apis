package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/HeaderData;", "", "headerDataAntiReplay", "Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "headerDataCrypto", "Lcom/inmobile/sse/models/HeaderDataCrypto;", "(Lcom/inmobile/sse/models/HeaderDataAntiReplay;Lcom/inmobile/sse/models/HeaderDataCrypto;)V", "getHeaderDataAntiReplay", "()Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "getHeaderDataCrypto", "()Lcom/inmobile/sse/models/HeaderDataCrypto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HeaderData {

    /* JADX INFO: renamed from: Ѡ04600460ѠѠѠ0460, reason: contains not printable characters */
    public static int f725046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460ѠѠ0460, reason: contains not printable characters */
    public static int f726046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ0460ѠѠѠ0460, reason: contains not printable characters */
    public static int f72704600460 = 34;

    /* JADX INFO: renamed from: ѠѠѠ0460ѠѠ0460, reason: contains not printable characters */
    public static int f72804600460 = 1;

    @SerializedName("antiReplay")
    @NotNull
    private final HeaderDataAntiReplay headerDataAntiReplay;

    @SerializedName("crypto")
    @NotNull
    private final HeaderDataCrypto headerDataCrypto;

    public HeaderData(@NotNull HeaderDataAntiReplay headerDataAntiReplay, @NotNull HeaderDataCrypto headerDataCrypto) {
        Intrinsics.checkNotNullParameter(headerDataAntiReplay, "headerDataAntiReplay");
        Intrinsics.checkNotNullParameter(headerDataCrypto, "headerDataCrypto");
        this.headerDataAntiReplay = headerDataAntiReplay;
        this.headerDataCrypto = headerDataCrypto;
    }

    public static /* synthetic */ HeaderData copy$default(HeaderData headerData, HeaderDataAntiReplay headerDataAntiReplay, HeaderDataCrypto headerDataCrypto, int i, Object obj) {
        if ((i & 1) != 0) {
            headerDataAntiReplay = headerData.headerDataAntiReplay;
        }
        if ((i & 2) != 0) {
            headerDataCrypto = headerData.headerDataCrypto;
        }
        int i2 = f72704600460;
        if ((i2 * (f72804600460 + i2)) % f726046004600460 != 0) {
            if (((m1129046004600460() + f72804600460) * m1129046004600460()) % f726046004600460 != f725046004600460) {
                f72704600460 = 61;
                f725046004600460 = m1129046004600460();
            }
            f72704600460 = 69;
            f725046004600460 = m1129046004600460();
        }
        return headerData.copy(headerDataAntiReplay, headerDataCrypto);
    }

    /* JADX INFO: renamed from: Ѡ046004600460ѠѠ0460, reason: contains not printable characters */
    public static int m11270460046004600460() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠ0460Ѡ0460, reason: contains not printable characters */
    public static int m1128046004600460() {
        return 2;
    }

    /* JADX INFO: renamed from: ѠѠ04600460ѠѠ0460, reason: contains not printable characters */
    public static int m1129046004600460() {
        return 65;
    }

    /* JADX INFO: renamed from: ѠѠѠѠ0460Ѡ0460, reason: contains not printable characters */
    public static int m113004600460() {
        return 0;
    }

    @NotNull
    public final HeaderDataAntiReplay component1() {
        int i = f72704600460;
        int i2 = f72804600460;
        int i3 = f726046004600460;
        if (((i + i2) * i) % i3 != f725046004600460) {
            if ((i * (i2 + i)) % i3 != 0) {
                f72704600460 = 89;
                f725046004600460 = 83;
            }
            f72704600460 = m1129046004600460();
            f725046004600460 = 51;
        }
        return this.headerDataAntiReplay;
    }

    @NotNull
    public final HeaderDataCrypto component2() {
        int i = f72704600460;
        if (((f72804600460 + i) * i) % f726046004600460 != f725046004600460) {
            f72704600460 = m1129046004600460();
            f725046004600460 = 35;
        }
        return this.headerDataCrypto;
    }

    @NotNull
    public final HeaderData copy(@NotNull HeaderDataAntiReplay headerDataAntiReplay, @NotNull HeaderDataCrypto headerDataCrypto) {
        Intrinsics.checkNotNullParameter(headerDataAntiReplay, "headerDataAntiReplay");
        Intrinsics.checkNotNullParameter(headerDataCrypto, "headerDataCrypto");
        int i = f72704600460;
        int i2 = f72804600460;
        int i3 = f726046004600460;
        if (((i + i2) * i) % i3 != f725046004600460) {
            if ((i * (i2 + i)) % i3 != 0) {
                f72704600460 = 67;
                f725046004600460 = 5;
            }
            f72704600460 = m1129046004600460();
            f725046004600460 = m1129046004600460();
        }
        return new HeaderData(headerDataAntiReplay, headerDataCrypto);
    }

    public boolean equals(@Nullable Object other) {
        int iM1129046004600460 = m1129046004600460();
        if ((iM1129046004600460 * (f72804600460 + iM1129046004600460)) % f726046004600460 != 0) {
            f72704600460 = 98;
            f725046004600460 = 82;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderData)) {
            return false;
        }
        HeaderData headerData = (HeaderData) other;
        return Intrinsics.areEqual(this.headerDataAntiReplay, headerData.headerDataAntiReplay) && Intrinsics.areEqual(this.headerDataCrypto, headerData.headerDataCrypto);
    }

    @NotNull
    public final HeaderDataAntiReplay getHeaderDataAntiReplay() {
        int i = f72704600460;
        if (((f72804600460 + i) * i) % f726046004600460 != f725046004600460) {
            f72704600460 = 81;
            f725046004600460 = m1129046004600460();
            if (((f72704600460 + m11270460046004600460()) * f72704600460) % f726046004600460 != f725046004600460) {
                f72704600460 = m1129046004600460();
                f725046004600460 = m1129046004600460();
            }
        }
        return this.headerDataAntiReplay;
    }

    @NotNull
    public final HeaderDataCrypto getHeaderDataCrypto() {
        int i = f72704600460;
        if (((f72804600460 + i) * i) % m1128046004600460() != m113004600460()) {
            int i2 = f72704600460;
            if ((i2 * (f72804600460 + i2)) % f726046004600460 != 0) {
                f72704600460 = m1129046004600460();
                f725046004600460 = 48;
            }
            f72704600460 = m1129046004600460();
            f725046004600460 = m1129046004600460();
        }
        return this.headerDataCrypto;
    }

    public int hashCode() {
        int iHashCode = this.headerDataAntiReplay.hashCode() * 31;
        int i = f72704600460;
        if (((f72804600460 + i) * i) % f726046004600460 != f725046004600460) {
            int iM1129046004600460 = m1129046004600460();
            f72704600460 = iM1129046004600460;
            f725046004600460 = 64;
            if (((f72804600460 + iM1129046004600460) * iM1129046004600460) % f726046004600460 != 64) {
                f72704600460 = 38;
                f725046004600460 = m1129046004600460();
            }
        }
        return iHashCode + this.headerDataCrypto.hashCode();
    }

    @NotNull
    public String toString() {
        int i = f72704600460;
        if ((i * (f72804600460 + i)) % f726046004600460 != 0) {
            int iM1129046004600460 = m1129046004600460();
            f72704600460 = iM1129046004600460;
            f725046004600460 = 68;
            if (((f72804600460 + iM1129046004600460) * iM1129046004600460) % f726046004600460 != 68) {
                f72704600460 = 27;
                f725046004600460 = 24;
            }
        }
        return "HeaderData(headerDataAntiReplay=" + this.headerDataAntiReplay + ", headerDataCrypto=" + this.headerDataCrypto + ")";
    }
}
