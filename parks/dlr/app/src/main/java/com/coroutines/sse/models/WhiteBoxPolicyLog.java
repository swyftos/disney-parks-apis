package com.coroutines.sse.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/WhiteBoxPolicyLog;", "", "filename", "", "accessStatus", "policies", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAccessStatus", "()Ljava/lang/String;", "setAccessStatus", "(Ljava/lang/String;)V", "getFilename", "getPolicies", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class WhiteBoxPolicyLog {

    /* JADX INFO: renamed from: Є04040404ЄЄЄ0404, reason: contains not printable characters */
    public static int f849040404040404 = 1;

    /* JADX INFO: renamed from: Є0404ЄЄЄЄ0404, reason: contains not printable characters */
    public static int f85004040404 = 42;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄЄ0404, reason: contains not printable characters */
    public static int f85104040404 = 0;

    /* JADX INFO: renamed from: ЄЄЄ0404ЄЄ0404, reason: contains not printable characters */
    public static int f85204040404 = 2;

    @NotNull
    private String accessStatus;

    @NotNull
    private final String filename;

    @NotNull
    private final List<String> policies;

    public WhiteBoxPolicyLog(@NotNull String str, @NotNull String str2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "filename");
        Intrinsics.checkNotNullParameter(str2, "accessStatus");
        Intrinsics.checkNotNullParameter(list, "policies");
        this.filename = str;
        this.accessStatus = str2;
        this.policies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WhiteBoxPolicyLog copy$default(WhiteBoxPolicyLog whiteBoxPolicyLog, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = whiteBoxPolicyLog.filename;
        }
        if ((i & 2) != 0) {
            str2 = whiteBoxPolicyLog.accessStatus;
        }
        int iM1252040404040404 = m1252040404040404();
        if ((iM1252040404040404 * (f849040404040404 + iM1252040404040404)) % m1253040404040404() != 0) {
            f85004040404 = 22;
            f85104040404 = 68;
            if ((22 * (f849040404040404 + 22)) % m1253040404040404() != 0) {
                f85004040404 = 98;
                f85104040404 = 9;
            }
        }
        if ((i & 4) != 0) {
            list = whiteBoxPolicyLog.policies;
        }
        return whiteBoxPolicyLog.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: Є040404040404ЄЄ0404, reason: contains not printable characters */
    public static int m12510404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: Є0404Є0404ЄЄ0404, reason: contains not printable characters */
    public static int m1252040404040404() {
        return 58;
    }

    /* JADX INFO: renamed from: ЄЄ04040404ЄЄ0404, reason: contains not printable characters */
    public static int m1253040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ0404Є0404, reason: contains not printable characters */
    public static int m125404040404() {
        return 1;
    }

    @NotNull
    public final String component1() {
        int i = f85004040404;
        if ((i * (f849040404040404 + i)) % f85204040404 != 0) {
            int iM1252040404040404 = m1252040404040404();
            f85004040404 = iM1252040404040404;
            f85104040404 = 3;
            if (((f849040404040404 + iM1252040404040404) * iM1252040404040404) % f85204040404 != 3) {
                f85004040404 = m1252040404040404();
                f85104040404 = 54;
            }
        }
        return this.filename;
    }

    @NotNull
    public final String component2() {
        int i = f85004040404;
        int i2 = f849040404040404;
        if ((i * (i + i2)) % f85204040404 != 0) {
            f85004040404 = 35;
            f85104040404 = 42;
        }
        int i3 = f85004040404;
        if ((i3 * (i2 + i3)) % m1253040404040404() != 0) {
            f85004040404 = m1252040404040404();
            f85104040404 = 97;
        }
        return this.accessStatus;
    }

    @NotNull
    public final List<String> component3() {
        List<String> list = this.policies;
        int i = f85004040404;
        if ((i * (f849040404040404 + i)) % f85204040404 != 0) {
            f85004040404 = 9;
            f85104040404 = m1252040404040404();
        }
        return list;
    }

    @NotNull
    public final WhiteBoxPolicyLog copy(@NotNull String filename, @NotNull String accessStatus, @NotNull List<String> policies) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(accessStatus, "accessStatus");
        Intrinsics.checkNotNullParameter(policies, "policies");
        WhiteBoxPolicyLog whiteBoxPolicyLog = new WhiteBoxPolicyLog(filename, accessStatus, policies);
        int i = f85004040404;
        if ((i * (f849040404040404 + i)) % f85204040404 != 0) {
            f85004040404 = 56;
            f85104040404 = 81;
        }
        return whiteBoxPolicyLog;
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof WhiteBoxPolicyLog) {
            if (((m1252040404040404() + f849040404040404) * m1252040404040404()) % f85204040404 != f85104040404) {
                int iM1252040404040404 = m1252040404040404();
                f85004040404 = iM1252040404040404;
                f85104040404 = 76;
                if (((f849040404040404 + iM1252040404040404) * iM1252040404040404) % f85204040404 != 76) {
                    f85004040404 = m1252040404040404();
                    f85104040404 = m1252040404040404();
                }
            }
            if (Intrinsics.areEqual(((WhiteBoxPolicyLog) other).filename, this.filename)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getAccessStatus() {
        String str = this.accessStatus;
        int i = f85004040404;
        int i2 = f849040404040404;
        int i3 = (i + i2) * i;
        int i4 = f85204040404;
        if (i3 % i4 != f85104040404) {
            f85004040404 = 55;
            f85104040404 = 42;
            if (((i2 + 55) * 55) % i4 != m12510404040404040404()) {
                f85004040404 = m1252040404040404();
                f85104040404 = 65;
            }
        }
        return str;
    }

    @NotNull
    public final String getFilename() {
        int i = f85004040404;
        int i2 = f849040404040404;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % m1253040404040404() != f85104040404) {
            f85004040404 = m1252040404040404();
            f85104040404 = m1252040404040404();
        }
        if (i3 % f85204040404 != f85104040404) {
            f85004040404 = m1252040404040404();
            f85104040404 = 34;
        }
        return this.filename;
    }

    @NotNull
    public final List<String> getPolicies() {
        List<String> list = this.policies;
        int iM1252040404040404 = m1252040404040404();
        if ((iM1252040404040404 * (f849040404040404 + iM1252040404040404)) % m1253040404040404() != 0) {
            f85004040404 = m1252040404040404();
            f85104040404 = m1252040404040404();
        }
        int i = f85004040404;
        if (((f849040404040404 + i) * i) % f85204040404 != f85104040404) {
            f85004040404 = m1252040404040404();
            f85104040404 = 25;
        }
        return list;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final void setAccessStatus(@NotNull String str) {
        int i = f85004040404;
        int i2 = f849040404040404;
        int i3 = i * (i + i2);
        int i4 = f85204040404;
        if (i3 % i4 != 0) {
            f85004040404 = 68;
            f85104040404 = 24;
            if ((68 * (i2 + 68)) % i4 != 0) {
                f85004040404 = m1252040404040404();
                f85104040404 = 3;
            }
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessStatus = str;
    }

    @NotNull
    public String toString() {
        return "WhiteBoxPolicyLog(filename=" + this.filename + ", accessStatus=" + this.accessStatus + ", policies=" + this.policies + ")";
    }
}
