package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/SigFileVersions;", "", "latestRootVersion", "", "latestMalwareVersion", "latestLogConfigVersion", "latestLocalModelVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLatestLocalModelVersion", "()Ljava/lang/String;", "getLatestLogConfigVersion", "getLatestMalwareVersion", "getLatestRootVersion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SigFileVersions {

    /* JADX INFO: renamed from: Є04040404ЄЄЄЄ, reason: contains not printable characters */
    public static int f83304040404 = 1;

    /* JADX INFO: renamed from: Є0404ЄЄЄЄЄ, reason: contains not printable characters */
    public static int f8340404 = 54;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄЄЄ, reason: contains not printable characters */
    public static int f8350404 = 0;

    /* JADX INFO: renamed from: ЄЄЄ0404ЄЄЄ, reason: contains not printable characters */
    public static int f8360404 = 2;

    @SerializedName("latest_local_model_version")
    @NotNull
    private final String latestLocalModelVersion;

    @SerializedName("latest_log_config_version")
    @NotNull
    private final String latestLogConfigVersion;

    @SerializedName("latest_malware_version")
    @NotNull
    private final String latestMalwareVersion;

    @SerializedName("latest_root_version")
    @NotNull
    private final String latestRootVersion;

    public SigFileVersions(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "latestRootVersion");
        Intrinsics.checkNotNullParameter(str2, "latestMalwareVersion");
        Intrinsics.checkNotNullParameter(str3, "latestLogConfigVersion");
        Intrinsics.checkNotNullParameter(str4, "latestLocalModelVersion");
        this.latestRootVersion = str;
        this.latestMalwareVersion = str2;
        this.latestLogConfigVersion = str3;
        this.latestLocalModelVersion = str4;
    }

    public static /* synthetic */ SigFileVersions copy$default(SigFileVersions sigFileVersions, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = f8340404;
        if (((f83304040404 + i2) * i2) % f8360404 != f8350404) {
            f8340404 = m123704040404();
            f8350404 = m123704040404();
        }
        if ((i & 1) != 0) {
            str = sigFileVersions.latestRootVersion;
        }
        if ((i & 2) != 0) {
            str2 = sigFileVersions.latestMalwareVersion;
        }
        if ((i & 4) != 0) {
            str3 = sigFileVersions.latestLogConfigVersion;
        }
        int i3 = f8340404;
        if (((f83304040404 + i3) * i3) % f8360404 != f8350404) {
            f8340404 = 90;
            f8350404 = 69;
        }
        if ((i & 8) != 0) {
            str4 = sigFileVersions.latestLocalModelVersion;
        }
        return sigFileVersions.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: Є040404040404ЄЄЄ, reason: contains not printable characters */
    public static int m1235040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: Є0404Є0404ЄЄЄ, reason: contains not printable characters */
    public static int m123604040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄ04040404ЄЄЄ, reason: contains not printable characters */
    public static int m123704040404() {
        return 22;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ0404ЄЄ, reason: contains not printable characters */
    public static int m12380404() {
        return 0;
    }

    @NotNull
    public final String component1() {
        String str = this.latestRootVersion;
        int i = f8340404;
        int i2 = f83304040404;
        int i3 = f8360404;
        if (((i + i2) * i) % i3 != f8350404) {
            if ((i * (i2 + i)) % i3 != 0) {
                f8340404 = 46;
                f8350404 = m123704040404();
            }
            f8340404 = 17;
            f8350404 = 96;
        }
        return str;
    }

    @NotNull
    public final String component2() {
        String str = this.latestMalwareVersion;
        int i = f8340404;
        int i2 = f83304040404;
        int i3 = (i + i2) * i;
        int i4 = f8360404;
        if (i3 % i4 != f8350404) {
            f8340404 = 62;
            f8350404 = 60;
            if ((62 * (i2 + 62)) % i4 != 0) {
                f8340404 = m123704040404();
                f8350404 = 66;
            }
        }
        return str;
    }

    @NotNull
    public final String component3() {
        int i = f8340404;
        int i2 = f83304040404;
        int i3 = f8360404;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f8350404) {
                f8340404 = m123704040404();
                f8350404 = 18;
            }
            f8340404 = 25;
            f8350404 = m123704040404();
        }
        return this.latestLogConfigVersion;
    }

    @NotNull
    public final String component4() {
        String str = this.latestLocalModelVersion;
        int i = f8340404;
        if (((f83304040404 + i) * i) % f8360404 != m12380404()) {
            int i2 = f8340404;
            if (((f83304040404 + i2) * i2) % f8360404 != f8350404) {
                f8340404 = m123704040404();
                f8350404 = 14;
            }
            f8340404 = m123704040404();
            f8350404 = m123704040404();
        }
        return str;
    }

    @NotNull
    public final SigFileVersions copy(@NotNull String latestRootVersion, @NotNull String latestMalwareVersion, @NotNull String latestLogConfigVersion, @NotNull String latestLocalModelVersion) {
        Intrinsics.checkNotNullParameter(latestRootVersion, "latestRootVersion");
        Intrinsics.checkNotNullParameter(latestMalwareVersion, "latestMalwareVersion");
        Intrinsics.checkNotNullParameter(latestLogConfigVersion, "latestLogConfigVersion");
        if (((m123704040404() + f83304040404) * m123704040404()) % f8360404 != f8350404) {
            f8340404 = m123704040404();
            f8350404 = m123704040404();
        }
        Intrinsics.checkNotNullParameter(latestLocalModelVersion, "latestLocalModelVersion");
        SigFileVersions sigFileVersions = new SigFileVersions(latestRootVersion, latestMalwareVersion, latestLogConfigVersion, latestLocalModelVersion);
        int i = f8340404;
        if ((i * (f83304040404 + i)) % f8360404 != 0) {
            f8340404 = m123704040404();
            f8350404 = m123704040404();
        }
        return sigFileVersions;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof SigFileVersions) {
            SigFileVersions sigFileVersions = (SigFileVersions) other;
            return Intrinsics.areEqual(this.latestRootVersion, sigFileVersions.latestRootVersion) && Intrinsics.areEqual(this.latestMalwareVersion, sigFileVersions.latestMalwareVersion) && Intrinsics.areEqual(this.latestLogConfigVersion, sigFileVersions.latestLogConfigVersion) && Intrinsics.areEqual(this.latestLocalModelVersion, sigFileVersions.latestLocalModelVersion);
        }
        int i = f8340404;
        if (((f83304040404 + i) * i) % f8360404 != f8350404) {
            f8340404 = 71;
            f8350404 = 42;
        }
        return false;
    }

    @NotNull
    public final String getLatestLocalModelVersion() {
        String str = this.latestLocalModelVersion;
        int i = f8340404;
        if (((f83304040404 + i) * i) % m1235040404040404() != f8350404) {
            int iM123704040404 = m123704040404();
            if ((iM123704040404 * (f83304040404 + iM123704040404)) % f8360404 != 0) {
                f8340404 = 3;
                f8350404 = 71;
            }
            f8340404 = 47;
            f8350404 = 36;
        }
        return str;
    }

    @NotNull
    public final String getLatestLogConfigVersion() {
        int i = f8340404;
        int i2 = f83304040404;
        int i3 = f8360404;
        if (((i + i2) * i) % i3 != f8350404) {
            f8340404 = 12;
            f8350404 = 72;
        }
        if (((i + i2) * f8340404) % i3 != f8350404) {
            f8340404 = m123704040404();
            f8350404 = m123704040404();
        }
        return this.latestLogConfigVersion;
    }

    @NotNull
    public final String getLatestMalwareVersion() {
        int i = f8340404;
        if ((i * (f83304040404 + i)) % f8360404 != 0) {
            f8340404 = 7;
            f8350404 = 95;
        }
        return this.latestMalwareVersion;
    }

    @NotNull
    public final String getLatestRootVersion() {
        int i = f8340404;
        if (((f83304040404 + i) * i) % f8360404 != f8350404) {
            if ((i * (m123604040404() + i)) % f8360404 != 0) {
                f8340404 = m123704040404();
                f8350404 = m123704040404();
            }
            f8340404 = 33;
            f8350404 = 29;
        }
        return this.latestRootVersion;
    }

    public int hashCode() {
        String str = this.latestRootVersion;
        if (((m123704040404() + f83304040404) * m123704040404()) % f8360404 != f8350404) {
            f8340404 = 27;
            f8350404 = 66;
        }
        int iHashCode = ((((str.hashCode() * 31) + this.latestMalwareVersion.hashCode()) * 31) + this.latestLogConfigVersion.hashCode()) * 31;
        int iHashCode2 = this.latestLocalModelVersion.hashCode();
        if (((f8340404 + m123604040404()) * f8340404) % m1235040404040404() != f8350404) {
            f8340404 = m123704040404();
            f8350404 = 30;
        }
        return iHashCode + iHashCode2;
    }

    @NotNull
    public String toString() {
        String str = "SigFileVersions(latestRootVersion=" + this.latestRootVersion + ", latestMalwareVersion=" + this.latestMalwareVersion + ", latestLogConfigVersion=" + this.latestLogConfigVersion + ", latestLocalModelVersion=" + this.latestLocalModelVersion + ")";
        int i = f8340404;
        if (((f83304040404 + i) * i) % f8360404 != f8350404) {
            int iM123704040404 = m123704040404();
            int i2 = f8340404;
            if ((i2 * (m123604040404() + i2)) % f8360404 != 0) {
                f8340404 = m123704040404();
                f8350404 = 78;
            }
            f8340404 = iM123704040404;
            f8350404 = m123704040404();
        }
        return str;
    }
}
