package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/models/AndroidMessageDigest;", "", "name", "", "versionCode", "digests", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDigests", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getVersionCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AndroidMessageDigest {

    /* JADX INFO: renamed from: я044F044F044Fяяя, reason: contains not printable characters */
    public static int f685044F044F044F = 0;

    /* JADX INFO: renamed from: я044Fяя044Fяя, reason: contains not printable characters */
    public static int f686044F044F = 2;

    /* JADX INFO: renamed from: яя044F044Fяяя, reason: contains not printable characters */
    public static int f687044F044F = 1;

    /* JADX INFO: renamed from: яяяя044Fяя, reason: contains not printable characters */
    public static int f688044F = 1;

    @NotNull
    private final List<String> digests;

    @Nullable
    private final String name;

    @SerializedName("version_code")
    @Nullable
    private final String versionCode;

    public AndroidMessageDigest() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndroidMessageDigest copy$default(AndroidMessageDigest androidMessageDigest, String str, String str2, List list, int i, Object obj) {
        int iM1079044F044F = m1079044F044F() + m1077044F044F044F();
        int iM1079044F044F2 = m1079044F044F();
        int i2 = f687044F044F;
        if ((i2 * (m1077044F044F044F() + i2)) % f686044F044F != 0) {
            f687044F044F = m1079044F044F();
            f685044F044F044F = 22;
        }
        if ((iM1079044F044F * iM1079044F044F2) % f686044F044F != m1078044F044F044F()) {
            f687044F044F = 98;
            f685044F044F044F = 67;
        }
        if ((i & 1) != 0) {
            str = androidMessageDigest.name;
        }
        if ((i & 2) != 0) {
            str2 = androidMessageDigest.versionCode;
        }
        if ((i & 4) != 0) {
            list = androidMessageDigest.digests;
        }
        return androidMessageDigest.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: я044F044Fя044Fяя, reason: contains not printable characters */
    public static int m1077044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044F044Fяя, reason: contains not printable characters */
    public static int m1078044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яя044Fя044Fяя, reason: contains not printable characters */
    public static int m1079044F044F() {
        return 71;
    }

    /* JADX INFO: renamed from: яяя044F044Fяя, reason: contains not printable characters */
    public static int m1080044F044F() {
        return 2;
    }

    @Nullable
    public final String component1() {
        String str = this.name;
        int i = f687044F044F;
        if ((i * (f688044F + i)) % f686044F044F != 0) {
            f687044F044F = 65;
            f685044F044F044F = m1079044F044F();
        }
        int i2 = f687044F044F;
        if (((f688044F + i2) * i2) % f686044F044F != f685044F044F044F) {
            f687044F044F = 98;
            f685044F044F044F = m1079044F044F();
        }
        return str;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersionCode() {
        return this.versionCode;
    }

    @NotNull
    public final List<String> component3() {
        return this.digests;
    }

    @NotNull
    public final AndroidMessageDigest copy(@Nullable String name, @Nullable String versionCode, @NotNull List<String> digests) {
        int i = f687044F044F;
        if ((i * (f688044F + i)) % f686044F044F != 0) {
            f687044F044F = m1079044F044F();
            int iM1079044F044F = m1079044F044F();
            f685044F044F044F = iM1079044F044F;
            int i2 = f687044F044F;
            if (((f688044F + i2) * i2) % f686044F044F != iM1079044F044F) {
                f687044F044F = m1079044F044F();
                f685044F044F044F = m1079044F044F();
            }
        }
        Intrinsics.checkNotNullParameter(digests, "digests");
        return new AndroidMessageDigest(name, versionCode, digests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidMessageDigest)) {
            return false;
        }
        AndroidMessageDigest androidMessageDigest = (AndroidMessageDigest) other;
        return Intrinsics.areEqual(this.name, androidMessageDigest.name) && Intrinsics.areEqual(this.versionCode, androidMessageDigest.versionCode) && Intrinsics.areEqual(this.digests, androidMessageDigest.digests);
    }

    @NotNull
    public final List<String> getDigests() {
        int i = f687044F044F;
        int i2 = f688044F;
        int i3 = f686044F044F;
        if (((i + i2) * i) % i3 != 0) {
            f687044F044F = 46;
            f685044F044F044F = 96;
        }
        if (((i + i2) * f687044F044F) % i3 != f685044F044F044F) {
            f687044F044F = m1079044F044F();
            f685044F044F044F = 9;
        }
        return this.digests;
    }

    @Nullable
    public final String getName() {
        int i = f687044F044F;
        if ((i * (f688044F + i)) % f686044F044F != 0) {
            f687044F044F = m1079044F044F();
            f685044F044F044F = 48;
        }
        int i2 = f687044F044F;
        if (((f688044F + i2) * i2) % f686044F044F != f685044F044F044F) {
            f687044F044F = 8;
            f685044F044F044F = 94;
        }
        return this.name;
    }

    @Nullable
    public final String getVersionCode() {
        int i = f687044F044F;
        if ((i * (f688044F + i)) % f686044F044F != 0) {
            f687044F044F = 38;
            f685044F044F044F = 36;
            if (((38 + m1077044F044F044F()) * f687044F044F) % f686044F044F != f685044F044F044F) {
                f687044F044F = 94;
                f685044F044F044F = m1079044F044F();
            }
        }
        return this.versionCode;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = 0;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.versionCode;
        if (str2 != null) {
            iHashCode = str2.hashCode();
            int i = f687044F044F;
            if (((f688044F + i) * i) % f686044F044F != f685044F044F044F) {
                f687044F044F = 29;
                int iM1079044F044F = m1079044F044F();
                f685044F044F044F = iM1079044F044F;
                int i2 = f687044F044F;
                if (((f688044F + i2) * i2) % f686044F044F != iM1079044F044F) {
                    f687044F044F = 96;
                    f685044F044F044F = 43;
                }
            }
        }
        return ((iHashCode2 + iHashCode) * 31) + this.digests.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.name;
        int i = f687044F044F;
        if (((f688044F + i) * i) % f686044F044F != f685044F044F044F) {
            f687044F044F = m1079044F044F();
            f685044F044F044F = 78;
        }
        String str2 = this.versionCode;
        int i2 = f687044F044F;
        if ((i2 * (m1077044F044F044F() + i2)) % f686044F044F != 0) {
            f687044F044F = m1079044F044F();
            f685044F044F044F = m1079044F044F();
        }
        return "AndroidMessageDigest(name=" + str + ", versionCode=" + str2 + ", digests=" + this.digests + ")";
    }

    public AndroidMessageDigest(@Nullable String str, @Nullable String str2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "digests");
        this.name = str;
        this.versionCode = str2;
        this.digests = list;
    }

    public /* synthetic */ AndroidMessageDigest(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
