package com.coroutines.sse.models.appobjectdata;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/GdisAppObjData;", "", "drmId", "", "(Ljava/lang/String;)V", "getDrmId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class GdisAppObjData {

    /* JADX INFO: renamed from: Є04040404Є040404040404, reason: contains not printable characters */
    public static int f86104040404040404040404 = 1;

    /* JADX INFO: renamed from: Є0404ЄЄ040404040404, reason: contains not printable characters */
    public static int f8620404040404040404 = 43;

    /* JADX INFO: renamed from: ЄЄ0404Є040404040404, reason: contains not printable characters */
    public static int f8630404040404040404 = 0;

    /* JADX INFO: renamed from: ЄЄЄ0404040404040404, reason: contains not printable characters */
    public static int f8640404040404040404 = 2;

    @SerializedName("device_id_1")
    @Nullable
    private final String drmId;

    /* JADX WARN: Illegal instructions before constructor call */
    public GdisAppObjData() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ GdisAppObjData copy$default(GdisAppObjData gdisAppObjData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gdisAppObjData.drmId;
        }
        if (((f8620404040404040404 + m12650470()) * f8620404040404040404) % m12660470() != f8630404040404040404) {
            int iM126304040404040404040404 = m126304040404040404040404();
            int i2 = f8620404040404040404;
            if ((i2 * (m12650470() + i2)) % f8640404040404040404 != 0) {
                f8620404040404040404 = 23;
                f8630404040404040404 = 21;
            }
            f8620404040404040404 = iM126304040404040404040404;
            f8630404040404040404 = 27;
        }
        return gdisAppObjData.copy(str);
    }

    /* JADX INFO: renamed from: Є0404Є0404040404040404, reason: contains not printable characters */
    public static int m126304040404040404040404() {
        return 68;
    }

    /* JADX INFO: renamed from: ЄЄ04040404040404040404, reason: contains not printable characters */
    public static int m126404040404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѱ0470ѰѰѰѰѰ, reason: contains not printable characters */
    public static int m12650470() {
        return 1;
    }

    /* JADX INFO: renamed from: ѰѰ0470ѰѰѰѰ, reason: contains not printable characters */
    public static int m12660470() {
        return 2;
    }

    @Nullable
    public final String component1() {
        int i = f8620404040404040404;
        if (((f86104040404040404040404 + i) * i) % f8640404040404040404 != m126404040404040404040404()) {
            f8620404040404040404 = 34;
            f8630404040404040404 = m126304040404040404040404();
        }
        String str = this.drmId;
        int i2 = f8620404040404040404;
        if (((f86104040404040404040404 + i2) * i2) % f8640404040404040404 != f8630404040404040404) {
            f8620404040404040404 = 34;
            f8630404040404040404 = 84;
        }
        return str;
    }

    @NotNull
    public final GdisAppObjData copy(@Nullable String drmId) {
        if (((f8620404040404040404 + m12650470()) * f8620404040404040404) % f8640404040404040404 != f8630404040404040404) {
            f8620404040404040404 = m126304040404040404040404();
            f8630404040404040404 = m126304040404040404040404();
        }
        GdisAppObjData gdisAppObjData = new GdisAppObjData(drmId);
        int i = f8620404040404040404;
        if (((f86104040404040404040404 + i) * i) % f8640404040404040404 != f8630404040404040404) {
            f8620404040404040404 = 5;
            f8630404040404040404 = 54;
        }
        return gdisAppObjData;
    }

    public boolean equals(@Nullable Object other) {
        int i = f8620404040404040404;
        if ((i * (f86104040404040404040404 + i)) % f8640404040404040404 != 0) {
            f8620404040404040404 = 97;
            f8630404040404040404 = 78;
        }
        if (this == other) {
            return true;
        }
        return (other instanceof GdisAppObjData) && Intrinsics.areEqual(this.drmId, ((GdisAppObjData) other).drmId);
    }

    @Nullable
    public final String getDrmId() {
        int i = f8620404040404040404;
        if (((f86104040404040404040404 + i) * i) % f8640404040404040404 != f8630404040404040404) {
            f8620404040404040404 = m126304040404040404040404();
            f8630404040404040404 = 85;
        }
        String str = this.drmId;
        int i2 = f8620404040404040404;
        if (((f86104040404040404040404 + i2) * i2) % f8640404040404040404 != f8630404040404040404) {
            f8620404040404040404 = 45;
            f8630404040404040404 = 32;
        }
        return str;
    }

    public int hashCode() {
        if (this.drmId != null) {
            if (((m126304040404040404040404() + f86104040404040404040404) * m126304040404040404040404()) % f8640404040404040404 != f8630404040404040404) {
                f8620404040404040404 = 9;
                f8630404040404040404 = 54;
            }
            return this.drmId.hashCode();
        }
        int i = f8620404040404040404;
        if ((i * (m12650470() + i)) % f8640404040404040404 != 0) {
            f8620404040404040404 = 52;
            f8630404040404040404 = 23;
        }
        return 0;
    }

    @NotNull
    public String toString() {
        String str = this.drmId;
        int iM12650470 = f8620404040404040404 + m12650470();
        int i = f8620404040404040404;
        int i2 = f8640404040404040404;
        if ((iM12650470 * i) % i2 != f8630404040404040404) {
            if ((i * (f86104040404040404040404 + i)) % i2 != 0) {
                f8620404040404040404 = m126304040404040404040404();
                f8630404040404040404 = m126304040404040404040404();
            }
            f8620404040404040404 = m126304040404040404040404();
            f8630404040404040404 = 13;
        }
        return "GdisAppObjData(drmId=" + str + ")";
    }

    public GdisAppObjData(@Nullable String str) {
        this.drmId = str;
    }

    public /* synthetic */ GdisAppObjData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
