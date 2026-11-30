package com.coroutines.sse.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/models/AndroidMessageDigestContainer;", "", "packages", "", "Lcom/inmobile/sse/models/AndroidMessageDigest;", "(Ljava/util/List;)V", "getPackages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AndroidMessageDigestContainer {

    /* JADX INFO: renamed from: я044F044F044F044Fяя, reason: contains not printable characters */
    public static int f689044F044F044F044F = 0;

    /* JADX INFO: renamed from: я044Fяяя044Fя, reason: contains not printable characters */
    public static int f690044F044F = 2;

    /* JADX INFO: renamed from: яя044F044F044Fяя, reason: contains not printable characters */
    public static int f691044F044F044F = 33;

    /* JADX INFO: renamed from: яяяяя044Fя, reason: contains not printable characters */
    public static int f692044F = 1;

    @NotNull
    private final List<AndroidMessageDigest> packages;

    /* JADX WARN: Illegal instructions before constructor call */
    public AndroidMessageDigestContainer() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndroidMessageDigestContainer copy$default(AndroidMessageDigestContainer androidMessageDigestContainer, List list, int i, Object obj) {
        int i2 = f691044F044F044F;
        if (((f692044F + i2) * i2) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = m1084044F044F();
        }
        if ((i2 * (f692044F + i2)) % f690044F044F != 0) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = m1084044F044F();
        }
        if ((i & 1) != 0) {
            list = androidMessageDigestContainer.packages;
        }
        return androidMessageDigestContainer.copy(list);
    }

    /* JADX INFO: renamed from: я044F044Fяя044Fя, reason: contains not printable characters */
    public static int m1081044F044F044F() {
        return 2;
    }

    /* JADX INFO: renamed from: я044Fя044Fя044Fя, reason: contains not printable characters */
    public static int m1082044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яя044Fяя044Fя, reason: contains not printable characters */
    public static int m1083044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: яяя044Fя044Fя, reason: contains not printable characters */
    public static int m1084044F044F() {
        return 24;
    }

    @NotNull
    public final List<AndroidMessageDigest> component1() {
        return this.packages;
    }

    @NotNull
    public final AndroidMessageDigestContainer copy(@NotNull List<AndroidMessageDigest> packages) {
        int i = f691044F044F044F;
        int iM1083044F044F = m1083044F044F();
        int i2 = f691044F044F044F;
        if ((i2 * (f692044F + i2)) % f690044F044F != 0) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = 90;
        }
        if (((i + iM1083044F044F) * f691044F044F044F) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = 66;
            f689044F044F044F044F = 34;
        }
        Intrinsics.checkNotNullParameter(packages, "packages");
        return new AndroidMessageDigestContainer(packages);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        int i = f691044F044F044F;
        if (((f692044F + i) * i) % f690044F044F != m1082044F044F044F()) {
            int i2 = f691044F044F044F;
            if (((f692044F + i2) * i2) % f690044F044F != f689044F044F044F044F) {
                f691044F044F044F = 1;
                f689044F044F044F044F = m1084044F044F();
            }
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = m1084044F044F();
        }
        return (other instanceof AndroidMessageDigestContainer) && Intrinsics.areEqual(this.packages, ((AndroidMessageDigestContainer) other).packages);
    }

    @NotNull
    public final List<AndroidMessageDigest> getPackages() {
        int i = f691044F044F044F;
        if (((f692044F + i) * i) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = 14;
            f689044F044F044F044F = 41;
            if ((14 * (m1083044F044F() + 14)) % m1081044F044F044F() != 0) {
                f691044F044F044F = m1084044F044F();
                f689044F044F044F044F = m1084044F044F();
            }
        }
        return this.packages;
    }

    public int hashCode() {
        int i = f691044F044F044F;
        if (((f692044F + i) * i) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = 6;
        }
        int i2 = f691044F044F044F;
        if (((f692044F + i2) * i2) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = 41;
        }
        return this.packages.hashCode();
    }

    @NotNull
    public String toString() {
        int i = f691044F044F044F;
        if (((f692044F + i) * i) % f690044F044F != f689044F044F044F044F) {
            f691044F044F044F = m1084044F044F();
            f689044F044F044F044F = 56;
            if (((m1084044F044F() + f692044F) * m1084044F044F()) % f690044F044F != f689044F044F044F044F) {
                f691044F044F044F = 75;
                f689044F044F044F044F = 59;
            }
        }
        return "AndroidMessageDigestContainer(packages=" + this.packages + ")";
    }

    public AndroidMessageDigestContainer(@NotNull List<AndroidMessageDigest> list) {
        Intrinsics.checkNotNullParameter(list, "packages");
        this.packages = list;
    }

    public /* synthetic */ AndroidMessageDigestContainer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
