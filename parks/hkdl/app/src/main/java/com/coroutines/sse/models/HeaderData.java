package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/HeaderData;", MMEConstants.EMPTY, "headerDataAntiReplay", "Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "headerDataCrypto", "Lcom/inmobile/sse/models/HeaderDataCrypto;", "(Lcom/inmobile/sse/models/HeaderDataAntiReplay;Lcom/inmobile/sse/models/HeaderDataCrypto;)V", "getHeaderDataAntiReplay", "()Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "getHeaderDataCrypto", "()Lcom/inmobile/sse/models/HeaderDataCrypto;", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class HeaderData {

    /* JADX INFO: renamed from: Ѡ04600460ѠѠѠ0460, reason: contains not printable characters */
    public static int f715046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460ѠѠ0460, reason: contains not printable characters */
    public static int f716046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ0460ѠѠѠ0460, reason: contains not printable characters */
    public static int f71704600460 = 34;

    /* JADX INFO: renamed from: ѠѠѠ0460ѠѠ0460, reason: contains not printable characters */
    public static int f71804600460 = 1;

    @SerializedName("antiReplay")
    private final HeaderDataAntiReplay headerDataAntiReplay;

    @SerializedName("crypto")
    private final HeaderDataCrypto headerDataCrypto;

    public HeaderData(HeaderDataAntiReplay headerDataAntiReplay, HeaderDataCrypto headerDataCrypto) {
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
        int i2 = f71704600460;
        if ((i2 * (f71804600460 + i2)) % f716046004600460 != 0) {
            if (((m793046004600460() + f71804600460) * m793046004600460()) % f716046004600460 != f715046004600460) {
                f71704600460 = 61;
                f715046004600460 = m793046004600460();
            }
            f71704600460 = 69;
            f715046004600460 = m793046004600460();
        }
        return headerData.copy(headerDataAntiReplay, headerDataCrypto);
    }

    /* JADX INFO: renamed from: Ѡ046004600460ѠѠ0460, reason: contains not printable characters */
    public static int m7910460046004600460() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠ0460Ѡ0460, reason: contains not printable characters */
    public static int m792046004600460() {
        return 2;
    }

    /* JADX INFO: renamed from: ѠѠ04600460ѠѠ0460, reason: contains not printable characters */
    public static int m793046004600460() {
        return 65;
    }

    /* JADX INFO: renamed from: ѠѠѠѠ0460Ѡ0460, reason: contains not printable characters */
    public static int m79404600460() {
        return 0;
    }

    public final HeaderDataAntiReplay component1() {
        int i = f71704600460;
        int i2 = f71804600460;
        int i3 = f716046004600460;
        if (((i + i2) * i) % i3 != f715046004600460) {
            if ((i * (i2 + i)) % i3 != 0) {
                f71704600460 = 89;
                f715046004600460 = 83;
            }
            f71704600460 = m793046004600460();
            f715046004600460 = 51;
        }
        return this.headerDataAntiReplay;
    }

    public final HeaderDataCrypto component2() {
        int i = f71704600460;
        if (((f71804600460 + i) * i) % f716046004600460 != f715046004600460) {
            f71704600460 = m793046004600460();
            f715046004600460 = 35;
        }
        return this.headerDataCrypto;
    }

    public final HeaderData copy(HeaderDataAntiReplay headerDataAntiReplay, HeaderDataCrypto headerDataCrypto) {
        Intrinsics.checkNotNullParameter(headerDataAntiReplay, "headerDataAntiReplay");
        Intrinsics.checkNotNullParameter(headerDataCrypto, "headerDataCrypto");
        int i = f71704600460;
        int i2 = f71804600460;
        int i3 = f716046004600460;
        if (((i + i2) * i) % i3 != f715046004600460) {
            if ((i * (i2 + i)) % i3 != 0) {
                f71704600460 = 67;
                f715046004600460 = 5;
            }
            f71704600460 = m793046004600460();
            f715046004600460 = m793046004600460();
        }
        return new HeaderData(headerDataAntiReplay, headerDataCrypto);
    }

    public boolean equals(Object other) {
        int iM793046004600460 = m793046004600460();
        if ((iM793046004600460 * (f71804600460 + iM793046004600460)) % f716046004600460 != 0) {
            f71704600460 = 98;
            f715046004600460 = 82;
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

    public final HeaderDataAntiReplay getHeaderDataAntiReplay() {
        int i = f71704600460;
        if (((f71804600460 + i) * i) % f716046004600460 != f715046004600460) {
            f71704600460 = 81;
            f715046004600460 = m793046004600460();
            if (((f71704600460 + m7910460046004600460()) * f71704600460) % f716046004600460 != f715046004600460) {
                f71704600460 = m793046004600460();
                f715046004600460 = m793046004600460();
            }
        }
        return this.headerDataAntiReplay;
    }

    public final HeaderDataCrypto getHeaderDataCrypto() {
        int i = f71704600460;
        if (((f71804600460 + i) * i) % m792046004600460() != m79404600460()) {
            int i2 = f71704600460;
            if ((i2 * (f71804600460 + i2)) % f716046004600460 != 0) {
                f71704600460 = m793046004600460();
                f715046004600460 = 48;
            }
            f71704600460 = m793046004600460();
            f715046004600460 = m793046004600460();
        }
        return this.headerDataCrypto;
    }

    public int hashCode() {
        int iHashCode = this.headerDataAntiReplay.hashCode() * 31;
        int i = f71704600460;
        if (((f71804600460 + i) * i) % f716046004600460 != f715046004600460) {
            int iM793046004600460 = m793046004600460();
            f71704600460 = iM793046004600460;
            f715046004600460 = 64;
            if (((f71804600460 + iM793046004600460) * iM793046004600460) % f716046004600460 != 64) {
                f71704600460 = 38;
                f715046004600460 = m793046004600460();
            }
        }
        return iHashCode + this.headerDataCrypto.hashCode();
    }

    public String toString() {
        int i = f71704600460;
        if ((i * (f71804600460 + i)) % f716046004600460 != 0) {
            int iM793046004600460 = m793046004600460();
            f71704600460 = iM793046004600460;
            f715046004600460 = 68;
            if (((f71804600460 + iM793046004600460) * iM793046004600460) % f716046004600460 != 68) {
                f71704600460 = 27;
                f715046004600460 = 24;
            }
        }
        return "HeaderData(headerDataAntiReplay=" + this.headerDataAntiReplay + ", headerDataCrypto=" + this.headerDataCrypto + ")";
    }
}
