package com.coroutines;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b!J-\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012¨\u0006)"}, d2 = {"Lcom/inmobile/RootLog;", "", "sdkVersion", "", "rootVersion", "sigFileVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "<set-?>", "", "rootList", "getRootList", "()Ljava/util/List;", "setRootList$sse_stNormalRelease", "(Ljava/util/List;)V", "rootReasonCode", "getRootReasonCode", "()Ljava/lang/String;", "setRootReasonCode$sse_stNormalRelease", "(Ljava/lang/String;)V", "rootStatus", "getRootStatus", "setRootStatus$sse_stNormalRelease", "getRootVersion$sse_stNormalRelease", "setRootVersion$sse_stNormalRelease", "getSdkVersion$sse_stNormalRelease", "setSdkVersion$sse_stNormalRelease", "getSigFileVersion$sse_stNormalRelease", "setSigFileVersion$sse_stNormalRelease", "component1", "component1$sse_stNormalRelease", "component2", "component2$sse_stNormalRelease", "component3", "component3$sse_stNormalRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RootLog {

    /* JADX INFO: renamed from: Ё040104010401ЁЁ0401, reason: contains not printable characters */
    public static int f3230401040104010401 = 1;

    /* JADX INFO: renamed from: Ё0401Ё0401ЁЁ0401, reason: contains not printable characters */
    public static int f324040104010401 = 98;

    /* JADX INFO: renamed from: ЁЁ04010401ЁЁ0401, reason: contains not printable characters */
    public static int f325040104010401 = 0;

    /* JADX INFO: renamed from: ЁЁЁЁ0401Ё0401, reason: contains not printable characters */
    public static int f32604010401 = 2;

    @NotNull
    private List<String> rootList;

    @Nullable
    private String rootReasonCode;

    @Nullable
    private String rootStatus;

    @Nullable
    private String rootVersion;

    @Nullable
    private String sdkVersion;

    @Nullable
    private String sigFileVersion;

    public RootLog() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RootLog copy$default(RootLog rootLog, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f324040104010401;
            int i3 = (f3230401040104010401 + i2) * i2;
            int iM8080401040104010401 = i2 * (m8080401040104010401() + i2);
            int i4 = f32604010401;
            if (iM8080401040104010401 % i4 != 0) {
                f324040104010401 = 65;
                f325040104010401 = 54;
            }
            if (i3 % i4 != 0) {
                f324040104010401 = 5;
                f325040104010401 = 26;
            }
            str = rootLog.sdkVersion;
        }
        if ((i & 2) != 0) {
            str2 = rootLog.rootVersion;
        }
        if ((i & 4) != 0) {
            str3 = rootLog.sigFileVersion;
        }
        return rootLog.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: Ё04010401Ё0401Ё0401, reason: contains not printable characters */
    public static int m8080401040104010401() {
        return 1;
    }

    /* JADX INFO: renamed from: Ё0401ЁЁ0401Ё0401, reason: contains not printable characters */
    public static int m809040104010401() {
        return 6;
    }

    /* JADX INFO: renamed from: ЁЁ0401Ё0401Ё0401, reason: contains not printable characters */
    public static int m810040104010401() {
        return 0;
    }

    /* JADX INFO: renamed from: ЁЁЁ04010401Ё0401, reason: contains not printable characters */
    public static int m811040104010401() {
        return 2;
    }

    @Nullable
    public final String component1$sse_stNormalRelease() {
        String str = this.sdkVersion;
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % m811040104010401() != 0) {
            int iM809040104010401 = m809040104010401();
            f324040104010401 = iM809040104010401;
            f325040104010401 = 10;
            if (((f3230401040104010401 + iM809040104010401) * iM809040104010401) % f32604010401 != 10) {
                f324040104010401 = 75;
                f325040104010401 = m809040104010401();
            }
        }
        return str;
    }

    @Nullable
    public final String component2$sse_stNormalRelease() {
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % f32604010401 != f325040104010401) {
            if (((m809040104010401() + f3230401040104010401) * m809040104010401()) % f32604010401 != f325040104010401) {
                f324040104010401 = m809040104010401();
                f325040104010401 = 53;
            }
            f324040104010401 = m809040104010401();
            f325040104010401 = 46;
        }
        return this.rootVersion;
    }

    @Nullable
    public final String component3$sse_stNormalRelease() {
        String str = this.sigFileVersion;
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % f32604010401 != f325040104010401) {
            f324040104010401 = m809040104010401();
            f325040104010401 = 32;
        }
        return str;
    }

    @NotNull
    public final RootLog copy(@Nullable String sdkVersion, @Nullable String rootVersion, @Nullable String sigFileVersion) {
        if (((m809040104010401() + f3230401040104010401) * m809040104010401()) % f32604010401 != m810040104010401()) {
            int i = f324040104010401;
            if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
                f324040104010401 = 30;
                f325040104010401 = 69;
            }
            f324040104010401 = m809040104010401();
            f325040104010401 = 98;
        }
        return new RootLog(sdkVersion, rootVersion, sigFileVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % m811040104010401() != f325040104010401) {
            f324040104010401 = m809040104010401();
            f325040104010401 = m809040104010401();
        }
        if (!(other instanceof RootLog)) {
            return false;
        }
        RootLog rootLog = (RootLog) other;
        if (!Intrinsics.areEqual(this.sdkVersion, rootLog.sdkVersion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.rootVersion, rootLog.rootVersion)) {
            return Intrinsics.areEqual(this.sigFileVersion, rootLog.sigFileVersion);
        }
        int i2 = f324040104010401;
        if ((i2 * (f3230401040104010401 + i2)) % f32604010401 != 0) {
            f324040104010401 = m809040104010401();
            f325040104010401 = 18;
        }
        return false;
    }

    @NotNull
    public final List<String> getRootList() {
        List<String> list = this.rootList;
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % f32604010401 != f325040104010401) {
            f324040104010401 = 29;
            f325040104010401 = m809040104010401();
        }
        return list;
    }

    @Nullable
    public final String getRootReasonCode() {
        int i = f324040104010401;
        if ((i * (m8080401040104010401() + i)) % f32604010401 != 0) {
            f324040104010401 = m809040104010401();
            f325040104010401 = 7;
        }
        int i2 = f324040104010401;
        if (((f3230401040104010401 + i2) * i2) % f32604010401 != f325040104010401) {
            f324040104010401 = 51;
            f325040104010401 = 67;
        }
        return this.rootReasonCode;
    }

    @Nullable
    public final String getRootStatus() {
        String str = this.rootStatus;
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            f324040104010401 = m809040104010401();
            f325040104010401 = 93;
        }
        if (((f324040104010401 + m8080401040104010401()) * f324040104010401) % m811040104010401() != f325040104010401) {
            f324040104010401 = m809040104010401();
            f325040104010401 = m809040104010401();
        }
        return str;
    }

    @Nullable
    public final String getRootVersion$sse_stNormalRelease() {
        int i = f324040104010401;
        int i2 = f3230401040104010401;
        int i3 = f32604010401;
        if (((i + i2) * i) % i3 != f325040104010401) {
            if ((i * (i2 + i)) % i3 != 0) {
                f324040104010401 = m809040104010401();
                f325040104010401 = 55;
            }
            f324040104010401 = 33;
            f325040104010401 = m809040104010401();
        }
        return this.rootVersion;
    }

    @Nullable
    public final String getSdkVersion$sse_stNormalRelease() {
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % f32604010401 != f325040104010401) {
            f324040104010401 = 58;
            f325040104010401 = m809040104010401();
        }
        return this.sdkVersion;
    }

    @Nullable
    public final String getSigFileVersion$sse_stNormalRelease() {
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            int iM809040104010401 = m809040104010401();
            if ((iM809040104010401 * (f3230401040104010401 + iM809040104010401)) % f32604010401 != 0) {
                f324040104010401 = m809040104010401();
                f325040104010401 = 45;
            }
            f324040104010401 = m809040104010401();
            f325040104010401 = m809040104010401();
        }
        return this.sigFileVersion;
    }

    public int hashCode() {
        String str = this.sdkVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rootVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sigFileVersion;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setRootList$sse_stNormalRelease(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        int iM809040104010401 = m809040104010401();
        if ((iM809040104010401 * (m8080401040104010401() + iM809040104010401)) % f32604010401 != 0) {
            f324040104010401 = 80;
            f325040104010401 = m809040104010401();
        }
        this.rootList = list;
    }

    public final void setRootReasonCode$sse_stNormalRelease(@Nullable String str) {
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            f324040104010401 = 50;
            f325040104010401 = m809040104010401();
        }
        int i2 = f324040104010401;
        if ((i2 * (f3230401040104010401 + i2)) % f32604010401 != 0) {
            f324040104010401 = 54;
            f325040104010401 = m809040104010401();
        }
        this.rootReasonCode = str;
    }

    public final void setRootStatus$sse_stNormalRelease(@Nullable String str) {
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            f324040104010401 = 53;
            if (((53 + m8080401040104010401()) * f324040104010401) % f32604010401 != f325040104010401) {
                f324040104010401 = 13;
                f325040104010401 = 48;
            }
            f325040104010401 = 65;
        }
        this.rootStatus = str;
    }

    public final void setRootVersion$sse_stNormalRelease(@Nullable String str) {
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            f324040104010401 = m809040104010401();
            f325040104010401 = m809040104010401();
        }
        int i2 = f324040104010401;
        if ((i2 * (f3230401040104010401 + i2)) % f32604010401 != 0) {
            f324040104010401 = m809040104010401();
            f325040104010401 = 4;
        }
        this.rootVersion = str;
    }

    public final void setSdkVersion$sse_stNormalRelease(@Nullable String str) {
        int i = f324040104010401;
        if (((f3230401040104010401 + i) * i) % f32604010401 != m810040104010401()) {
            f324040104010401 = 2;
            f325040104010401 = 43;
            if (((f3230401040104010401 + 2) * 2) % f32604010401 != 43) {
                f324040104010401 = 49;
                f325040104010401 = m809040104010401();
            }
        }
        this.sdkVersion = str;
    }

    public final void setSigFileVersion$sse_stNormalRelease(@Nullable String str) {
        this.sigFileVersion = str;
    }

    @NotNull
    public String toString() {
        String str = this.sdkVersion;
        String str2 = this.rootVersion;
        String str3 = this.sigFileVersion;
        int i = f324040104010401;
        if ((i * (f3230401040104010401 + i)) % f32604010401 != 0) {
            f324040104010401 = 33;
            f325040104010401 = 71;
        }
        return "RootLog(sdkVersion=" + str + ", rootVersion=" + str2 + ", sigFileVersion=" + str3 + ")";
    }

    public RootLog(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.sdkVersion = str;
        this.rootVersion = str2;
        this.sigFileVersion = str3;
        this.rootList = CollectionsKt.emptyList();
    }

    public /* synthetic */ RootLog(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
