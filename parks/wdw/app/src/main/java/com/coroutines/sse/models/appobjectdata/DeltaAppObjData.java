package com.coroutines.sse.models.appobjectdata;

import com.coroutines.sse.models.IAppObjectData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/DeltaAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", "type", "", "fromVersion", "toVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFromVersion", "()Ljava/lang/String;", "getToVersion", "getType", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DeltaAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Є04040404ЄЄ04040404, reason: contains not printable characters */
    public static int f8880404040404040404 = 2;

    /* JADX INFO: renamed from: Є0404ЄЄЄ04040404, reason: contains not printable characters */
    public static int f889040404040404 = 32;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄ04040404, reason: contains not printable characters */
    public static int f890040404040404 = 1;

    /* JADX INFO: renamed from: ЄЄЄ0404Є04040404, reason: contains not printable characters */
    public static int f891040404040404;

    @SerializedName("from_version")
    @NotNull
    private final String fromVersion;

    @SerializedName("to_version")
    @Nullable
    private final String toVersion;

    @Nullable
    private String type;

    public DeltaAppObjData(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str2, "fromVersion");
        this.type = str;
        this.fromVersion = str2;
        this.toVersion = str3;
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
        int i2 = f889040404040404;
        if (((f890040404040404 + i2) * i2) % f8880404040404040404 != m13630404040404040404()) {
            f889040404040404 = 26;
            f891040404040404 = m13620404040404040404();
        }
        int i3 = f889040404040404;
        if ((i3 * (m1364040404040404() + i3)) % f8880404040404040404 != 0) {
            f889040404040404 = 65;
            f891040404040404 = 84;
        }
        return deltaAppObjData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: Є040404040404Є04040404, reason: contains not printable characters */
    public static int m136104040404040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: Є0404Є0404Є04040404, reason: contains not printable characters */
    public static int m13620404040404040404() {
        return 67;
    }

    /* JADX INFO: renamed from: ЄЄ04040404Є04040404, reason: contains not printable characters */
    public static int m13630404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ040404040404, reason: contains not printable characters */
    public static int m1364040404040404() {
        return 1;
    }

    @Nullable
    public final String component1() {
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = 36;
            f891040404040404 = 96;
        }
        return getType();
    }

    @NotNull
    public final String component2() {
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != m13630404040404040404()) {
            f889040404040404 = m13620404040404040404();
            f891040404040404 = 93;
        }
        String str = this.fromVersion;
        int i2 = f889040404040404;
        if (((f890040404040404 + i2) * i2) % f8880404040404040404 != m13630404040404040404()) {
            f889040404040404 = 78;
            f891040404040404 = 21;
        }
        return str;
    }

    @Nullable
    public final String component3() {
        int i = f889040404040404;
        if ((i * (f890040404040404 + i)) % m136104040404040404040404() != 0) {
            f889040404040404 = 97;
            f891040404040404 = 51;
        }
        String str = this.toVersion;
        int i2 = f889040404040404;
        if (((f890040404040404 + i2) * i2) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = m13620404040404040404();
            f891040404040404 = 43;
        }
        return str;
    }

    @NotNull
    public final DeltaAppObjData copy(@Nullable String type, @NotNull String fromVersion, @Nullable String toVersion) {
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = 21;
            f891040404040404 = m13620404040404040404();
            int i2 = f889040404040404;
            if ((i2 * (f890040404040404 + i2)) % f8880404040404040404 != 0) {
                f889040404040404 = 91;
                f891040404040404 = m13620404040404040404();
            }
        }
        Intrinsics.checkNotNullParameter(fromVersion, "fromVersion");
        return new DeltaAppObjData(type, fromVersion, toVersion);
    }

    public boolean equals(@Nullable Object other) {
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
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = m13620404040404040404();
            f891040404040404 = m13620404040404040404();
        }
        return Intrinsics.areEqual(this.toVersion, deltaAppObjData.toVersion);
    }

    @NotNull
    public final String getFromVersion() {
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = 18;
            f891040404040404 = 76;
        }
        return this.fromVersion;
    }

    @Nullable
    public final String getToVersion() {
        int i = f889040404040404;
        if ((i * (f890040404040404 + i)) % f8880404040404040404 != 0) {
            f889040404040404 = 60;
            f891040404040404 = m13620404040404040404();
        }
        return this.toVersion;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    @Nullable
    public String getType() {
        String str = this.type;
        int i = f889040404040404;
        int i2 = f890040404040404;
        int i3 = f8880404040404040404;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f889040404040404 = 39;
                f890040404040404 = 14;
            }
            f889040404040404 = 30;
            f890040404040404 = 52;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = ((getType() == null ? 0 : getType().hashCode()) * 31) + this.fromVersion.hashCode();
        int i = f889040404040404;
        if ((i * (m1364040404040404() + i)) % m136104040404040404040404() != 0) {
            f889040404040404 = 40;
            f891040404040404 = m13620404040404040404();
        }
        int i2 = iHashCode * 31;
        int i3 = f889040404040404;
        if (((f890040404040404 + i3) * i3) % f8880404040404040404 != f891040404040404) {
            f889040404040404 = 63;
            f891040404040404 = 50;
        }
        String str = this.toVersion;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    public void setType(@Nullable String str) {
        this.type = str;
        int i = f889040404040404;
        if (((f890040404040404 + i) * i) % f8880404040404040404 != f891040404040404) {
            int iM13620404040404040404 = m13620404040404040404();
            f889040404040404 = iM13620404040404040404;
            f891040404040404 = 10;
            if ((iM13620404040404040404 * (f890040404040404 + iM13620404040404040404)) % f8880404040404040404 != 0) {
                f889040404040404 = m13620404040404040404();
                f891040404040404 = m13620404040404040404();
            }
        }
    }

    @NotNull
    public String toString() {
        String type = getType();
        String str = this.fromVersion;
        int i = f889040404040404;
        int i2 = f890040404040404;
        int i3 = f8880404040404040404;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f891040404040404;
        if ((i * (i2 + i)) % i3 != 0) {
            f889040404040404 = 49;
            f891040404040404 = 65;
        }
        if (i4 != i5) {
            f889040404040404 = m13620404040404040404();
            f891040404040404 = 75;
        }
        return "DeltaAppObjData(type=" + type + ", fromVersion=" + str + ", toVersion=" + this.toVersion + ")";
    }

    public /* synthetic */ DeltaAppObjData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }
}
