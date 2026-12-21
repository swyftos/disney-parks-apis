package com.inmobile.sse.models.appobjectdata;

import com.google.gson.annotations.SerializedName;
import com.inmobile.sse.models.IAppObjectData;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/DeltaAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "fromVersion", "toVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFromVersion", "()Ljava/lang/String;", "getToVersion", "getType", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DeltaAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Є04040404ЄЄ04040404, reason: contains not printable characters */
    public static int f8470404040404040404 = 2;

    /* JADX INFO: renamed from: Є0404ЄЄЄ04040404, reason: contains not printable characters */
    public static int f848040404040404 = 32;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄ04040404, reason: contains not printable characters */
    public static int f849040404040404 = 1;

    /* JADX INFO: renamed from: ЄЄЄ0404Є04040404, reason: contains not printable characters */
    public static int f850040404040404;

    @SerializedName("from_version")
    private final String fromVersion;

    @SerializedName("to_version")
    private final String toVersion;
    private String type;

    public DeltaAppObjData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "fromVersion");
        this.type = str;
        this.fromVersion = str2;
        this.toVersion = str3;
    }

    public /* synthetic */ DeltaAppObjData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ DeltaAppObjData copy$default(DeltaAppObjData deltaAppObjData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deltaAppObjData.getType();
        }
        if ((i & 2) != 0) {
            str2 = deltaAppObjData.fromVersion;
        }
        if ((i & 4) != 0) {
            str3 = deltaAppObjData.toVersion;
        }
        int i2 = f848040404040404;
        if (((f849040404040404 + i2) * i2) % f8470404040404040404 != m9520404040404040404()) {
            f848040404040404 = 26;
            f850040404040404 = m9510404040404040404();
        }
        int i3 = f848040404040404;
        if ((i3 * (m953040404040404() + i3)) % f8470404040404040404 != 0) {
            f848040404040404 = 65;
            f850040404040404 = 84;
        }
        return deltaAppObjData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: Є040404040404Є04040404, reason: contains not printable characters */
    public static int m95004040404040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: Є0404Є0404Є04040404, reason: contains not printable characters */
    public static int m9510404040404040404() {
        return 67;
    }

    /* JADX INFO: renamed from: ЄЄ04040404Є04040404, reason: contains not printable characters */
    public static int m9520404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ040404040404, reason: contains not printable characters */
    public static int m953040404040404() {
        return 1;
    }

    public final String component1() {
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = 36;
            f850040404040404 = 96;
        }
        return getType();
    }

    public final String component2() {
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != m9520404040404040404()) {
            f848040404040404 = m9510404040404040404();
            f850040404040404 = 93;
        }
        String str = this.fromVersion;
        int i2 = f848040404040404;
        if (((f849040404040404 + i2) * i2) % f8470404040404040404 != m9520404040404040404()) {
            f848040404040404 = 78;
            f850040404040404 = 21;
        }
        return str;
    }

    public final String component3() {
        int i = f848040404040404;
        if ((i * (f849040404040404 + i)) % m95004040404040404040404() != 0) {
            f848040404040404 = 97;
            f850040404040404 = 51;
        }
        String str = this.toVersion;
        int i2 = f848040404040404;
        if (((f849040404040404 + i2) * i2) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = m9510404040404040404();
            f850040404040404 = 43;
        }
        return str;
    }

    public final DeltaAppObjData copy(String type, String fromVersion, String toVersion) {
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = 21;
            f850040404040404 = m9510404040404040404();
            int i2 = f848040404040404;
            if ((i2 * (f849040404040404 + i2)) % f8470404040404040404 != 0) {
                f848040404040404 = 91;
                f850040404040404 = m9510404040404040404();
            }
        }
        Intrinsics.checkNotNullParameter(fromVersion, "fromVersion");
        return new DeltaAppObjData(type, fromVersion, toVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeltaAppObjData)) {
            return false;
        }
        DeltaAppObjData deltaAppObjData = (DeltaAppObjData) other;
        if (!Intrinsics.areEqual(getType(), deltaAppObjData.getType()) || !Intrinsics.areEqual(this.fromVersion, deltaAppObjData.fromVersion)) {
            return false;
        }
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = m9510404040404040404();
            f850040404040404 = m9510404040404040404();
        }
        return Intrinsics.areEqual(this.toVersion, deltaAppObjData.toVersion);
    }

    public final String getFromVersion() {
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = 18;
            f850040404040404 = 76;
        }
        return this.fromVersion;
    }

    public final String getToVersion() {
        int i = f848040404040404;
        if ((i * (f849040404040404 + i)) % f8470404040404040404 != 0) {
            f848040404040404 = 60;
            f850040404040404 = m9510404040404040404();
        }
        return this.toVersion;
    }

    @Override // com.inmobile.sse.models.IAppObjectData
    public String getType() {
        String str = this.type;
        int i = f848040404040404;
        int i2 = f849040404040404;
        int i3 = f8470404040404040404;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f848040404040404 = 39;
                f849040404040404 = 14;
            }
            f848040404040404 = 30;
            f849040404040404 = 52;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = ((getType() == null ? 0 : getType().hashCode()) * 31) + this.fromVersion.hashCode();
        int i = f848040404040404;
        if ((i * (m953040404040404() + i)) % m95004040404040404040404() != 0) {
            f848040404040404 = 40;
            f850040404040404 = m9510404040404040404();
        }
        int i2 = iHashCode * 31;
        int i3 = f848040404040404;
        if (((f849040404040404 + i3) * i3) % f8470404040404040404 != f850040404040404) {
            f848040404040404 = 63;
            f850040404040404 = 50;
        }
        String str = this.toVersion;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.inmobile.sse.models.IAppObjectData
    public void setType(String str) {
        this.type = str;
        int i = f848040404040404;
        if (((f849040404040404 + i) * i) % f8470404040404040404 != f850040404040404) {
            int iM9510404040404040404 = m9510404040404040404();
            f848040404040404 = iM9510404040404040404;
            f850040404040404 = 10;
            if ((iM9510404040404040404 * (f849040404040404 + iM9510404040404040404)) % f8470404040404040404 != 0) {
                f848040404040404 = m9510404040404040404();
                f850040404040404 = m9510404040404040404();
            }
        }
    }

    public String toString() {
        String type = getType();
        String str = this.fromVersion;
        int i = f848040404040404;
        int i2 = f849040404040404;
        int i3 = f8470404040404040404;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f850040404040404;
        if ((i * (i2 + i)) % i3 != 0) {
            f848040404040404 = 49;
            f850040404040404 = 65;
        }
        if (i4 != i5) {
            f848040404040404 = m9510404040404040404();
            f850040404040404 = 75;
        }
        return "DeltaAppObjData(type=" + type + ", fromVersion=" + str + ", toVersion=" + this.toVersion + ")";
    }
}
